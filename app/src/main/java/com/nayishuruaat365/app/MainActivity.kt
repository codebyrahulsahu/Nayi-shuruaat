package com.nayishuruaat365.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NayiApp() }
    }
}

data class Routine(
    val id: String,
    val hi: String,
    val en: String,
    val category: String,
    val time: String,
    val duration: String,
    val startDay: Int = 1,
    val days: List<Int> = (1..7).toList(),
    val enabled: Boolean = true,
    val custom: Boolean = false
)

data class AppData(
    val startDate: String = LocalDate.now().toString(),
    val language: String = "hi",
    val theme: String = "dark",
    val routines: List<Routine> = defaultRoutines(),
    val completed: Map<String, List<String>> = emptyMap(),
    val notes: Map<String, String> = emptyMap(),
    val water: Map<String, Int> = emptyMap(),
    val weight: Map<String, String> = emptyMap()
)

private fun defaultRoutines() = listOf(
    Routine("water", "पानी पीना", "Drink water", "health", "7:35 AM", "2 मिनट"),
    Routine("brush-am", "ब्रश और जीभ की सफाई", "Brush & clean tongue", "dental", "7:40 AM", "4 मिनट"),
    Routine("walk-1", "हल्की सुबह की वॉक", "Easy morning walk", "fitness", "7:50 AM", "5 मिनट"),
    Routine("breakfast", "नाश्ता करना", "Have breakfast", "food", "8:00 AM", "20 मिनट"),
    Routine("toilet", "आराम से टॉयलेट की कोशिश", "Relaxed toilet routine", "gut", "8:20 AM", "5–10 मिनट"),
    Routine("learn", "पढ़ाई या स्किल सीखना", "Study or learn a skill", "career", "9:00 AM", "20 मिनट"),
    Routine("fruit", "फल या हल्का नाश्ता", "Fruit or light snack", "food", "11:00 AM", "10 मिनट"),
    Routine("lunch", "दोपहर का संतुलित भोजन", "Balanced lunch", "food", "1:00 PM", "30 मिनट"),
    Routine("walk-2", "भोजन के बाद टहलना", "Short walk after meal", "fitness", "1:30 PM", "5 मिनट"),
    Routine("outside", "घर से बाहर छोटा काम", "Small outdoor activity", "social", "5:30 PM", "10 मिनट"),
    Routine("dinner", "रात का भोजन", "Dinner", "food", "8:00 PM", "30 मिनट"),
    Routine("brush-pm", "रात को ब्रश और फ्लॉस", "Night brush & floss", "dental", "9:30 PM", "4 मिनट"),
    Routine("screen", "सोने से पहले स्क्रीन कम करना", "Reduce screen before bed", "sleep", "10:00 PM", "30 मिनट"),
    Routine("sleep", "सोने की तैयारी", "Prepare for sleep", "sleep", "10:30 PM", "15 मिनट"),
    Routine("strength", "हल्की ताकत वाली एक्सरसाइज", "Gentle strength exercise", "fitness", "5:00 PM", "5 मिनट", 8, listOf(1,3,5)),
    Routine("stretch", "हल्की स्ट्रेचिंग", "Gentle stretching", "fitness", "5:10 PM", "3 मिनट", 15),
    Routine("reading", "10 मिनट पढ़ना", "Read for 10 minutes", "learning", "6:00 PM", "10 मिनट", 31),
    Routine("english", "अंग्रेजी बोलने का अभ्यास", "English speaking practice", "learning", "6:15 PM", "5 मिनट", 61),
    Routine("social", "किसी से बातचीत करना", "Talk to someone", "social", "6:30 PM", "5 मिनट", 61),
    Routine("journal", "आज की छोटी डायरी", "Short daily journal", "mind", "9:15 PM", "3 मिनट", 1)
)

private class Store(context: Context) {
    private val prefs = context.getSharedPreferences("nayi_shuruaat", Context.MODE_PRIVATE)
    fun load(): AppData {
        val raw = prefs.getString("data", null) ?: return AppData().also { save(it) }
        return runCatching { decode(JSONObject(raw)) }.getOrElse { AppData().also { save(it) } }
    }
    fun save(data: AppData) { prefs.edit().putString("data", encode(data).toString()).apply() }
    fun export(): String = encode(load()).toString(2)
    fun import(raw: String) { save(decode(JSONObject(raw))) }

    private fun encode(d: AppData): JSONObject {
        val routines = JSONArray()
        d.routines.forEach { r -> routines.put(JSONObject().apply {
            put("id", r.id); put("hi", r.hi); put("en", r.en); put("category", r.category)
            put("time", r.time); put("duration", r.duration); put("startDay", r.startDay)
            put("days", JSONArray(r.days)); put("enabled", r.enabled); put("custom", r.custom)
        }) }
        val completed = JSONObject(); d.completed.forEach { (k,v) -> completed.put(k, JSONArray(v)) }
        val notes = JSONObject(); d.notes.forEach { (k,v) -> notes.put(k,v) }
        val water = JSONObject(); d.water.forEach { (k,v) -> water.put(k,v) }
        val weight = JSONObject(); d.weight.forEach { (k,v) -> weight.put(k,v) }
        return JSONObject().put("version",1).put("startDate",d.startDate).put("language",d.language).put("theme",d.theme)
            .put("routines",routines).put("completed",completed).put("notes",notes).put("water",water).put("weight",weight)
    }
    private fun decode(o: JSONObject): AppData {
        val rs = mutableListOf<Routine>(); val arr = o.optJSONArray("routines") ?: JSONArray()
        for (i in 0 until arr.length()) { val x=arr.getJSONObject(i); val ds=x.optJSONArray("days") ?: JSONArray()
            rs.add(Routine(x.optString("id"),x.optString("hi"),x.optString("en"),x.optString("category"),x.optString("time"),x.optString("duration"),x.optInt("startDay",1),(0 until ds.length()).map{ds.optInt(it)},x.optBoolean("enabled",true),x.optBoolean("custom",false))) }
        val comp=mutableMapOf<String,List<String>>(); val co=o.optJSONObject("completed") ?: JSONObject()
        co.keys().forEach { k -> val a=co.optJSONArray(k) ?: JSONArray(); comp[k]=(0 until a.length()).map{a.optString(it)} }
        fun stringMap(key:String):Map<String,String>{ val x=o.optJSONObject(key)?:JSONObject(); return x.keys().asSequence().associateWith{x.optString(it)} }
        val waterObj=o.optJSONObject("water")?:JSONObject(); val water=waterObj.keys().asSequence().associateWith{waterObj.optInt(it)}
        return AppData(o.optString("startDate",LocalDate.now().toString()),o.optString("language","hi"),o.optString("theme","dark"),rs,comp,stringMap("notes"),water,stringMap("weight"))
    }
}

private enum class Tab { HOME, ROUTINE, PROGRESS, JOURNEY, SETTINGS }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NayiApp() {
    val context= LocalContext.current
    val store= remember { Store(context) }
    var data by remember { mutableStateOf(store.load()) }
    var tab by remember { mutableStateOf(Tab.HOME) }
    var showEditor by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Routine?>(null) }
    var showWater by remember { mutableStateOf(false) }
    var waterInput by remember { mutableStateOf("250") }
    var toast by remember { mutableStateOf("") }
    val today=LocalDate.now().toString()
    val day=(ChronoUnit.DAYS.between(LocalDate.parse(data.startDate),LocalDate.now()).toInt()+1).coerceAtLeast(1)
    val systemDark = isSystemInDarkTheme()
    val dark = when(data.theme) { "light" -> false; "dark" -> true; else -> systemDark }
    val bg=if(dark) Color(0xFF0B1220) else Color(0xFFF5F7FA)
    val card=if(dark) Color(0xFF172235) else Color.White
    val fg=if(dark) Color(0xFFF4F7FB) else Color(0xFF172033)
    val muted=if(dark) Color(0xFFA6B3C5) else Color(0xFF667085)
    val accent=Color(0xFF32C98B)
    val completed=data.completed[today].orEmpty()
    fun update(next:AppData){ data=next; store.save(next) }
    val active=data.routines.filter { it.enabled && it.startDay<=day && LocalDate.now().dayOfWeek.value in it.days }
    val createBackup= rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri -> if(uri!=null) runCatching { context.contentResolver.openOutputStream(uri)?.use{it.write(store.export().toByteArray())}; toast=if(data.language=="hi") "बैकअप सेव हो गया" else "Backup saved" }.onFailure{toast="Backup failed"} }
    val restoreBackup= rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> if(uri!=null) runCatching { val raw=context.contentResolver.openInputStream(uri)!!.bufferedReader().use{it.readText()}; store.import(raw); data=store.load(); toast=if(data.language=="hi") "डेटा Restore हो गया" else "Data restored" }.onFailure{toast="Invalid backup file"} }
    val hi=data.language=="hi"
    val title=when(tab){Tab.HOME->if(hi)"नई शुरुआत" else "New Beginning";Tab.ROUTINE->if(hi)"मेरा रूटीन" else "My Routine";Tab.PROGRESS->if(hi)"मेरी प्रोग्रेस" else "My Progress";Tab.JOURNEY->if(hi)"365 दिन की यात्रा" else "365-Day Journey";Tab.SETTINGS->if(hi)"सेटिंग्स" else "Settings"}
    MaterialTheme(colorScheme=if(dark) darkColorScheme(primary=accent,background=bg,surface=card,onSurface=fg,onBackground=fg) else lightColorScheme(primary=Color(0xFF13865C),background=bg,surface=card,onSurface=fg,onBackground=fg)) {
        Scaffold(containerColor=bg, topBar={ TopAppBar(title={Text(title,fontWeight=FontWeight.Bold,color=fg)}, colors=TopAppBarDefaults.topAppBarColors(containerColor=bg), actions={ if(tab==Tab.ROUTINE) IconButton(onClick={editing=null;showEditor=true}){Icon(Icons.Default.Add,null,tint=accent)} }) },
            bottomBar={ NavigationBar(containerColor=card) { listOf(Tab.HOME,Tab.ROUTINE,Tab.PROGRESS,Tab.JOURNEY,Tab.SETTINGS).forEach { t ->
                val selected=tab==t; val label=when(t){Tab.HOME->if(hi)"होम" else "Home";Tab.ROUTINE->if(hi)"रूटीन" else "Routine";Tab.PROGRESS->if(hi)"प्रोग्रेस" else "Progress";Tab.JOURNEY->if(hi)"365 दिन" else "365 Days";Tab.SETTINGS->if(hi)"सेटिंग्स" else "Settings"}
                val icon=when(t){Tab.HOME->Icons.Default.Home;Tab.ROUTINE->Icons.Default.CheckCircle;Tab.PROGRESS->Icons.Default.BarChart;Tab.JOURNEY->Icons.Default.CalendarMonth;Tab.SETTINGS->Icons.Default.Settings}
                NavigationBarItem(selected=selected,onClick={tab=t},icon={Icon(icon,null)},label={Text(label,fontSize=10.sp)},colors=NavigationBarItemDefaults.colors(selectedIconColor=accent,selectedTextColor=accent,indicatorColor=accent.copy(alpha=.12f)))
            } } }) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when(tab){
                    Tab.HOME -> HomeScreen(data,day,active,completed,today,card,fg,muted,accent,hi,{id,checked -> val list=completed.toMutableSet().apply{if(checked)add(id)else remove(id)};update(data.copy(completed=data.completed+(today to list.toList())))},{tab=Tab.ROUTINE},{showWater=true;waterInput="250"})
                    Tab.ROUTINE -> RoutineScreen(data,day,active,card,fg,muted,accent,hi,{r->editing=r;showEditor=true},{id,en->update(data.copy(routines=data.routines.map{if(it.id==id)it.copy(enabled=en)else it}))},{id->update(data.copy(routines=data.routines.filterNot{it.id==id}))})
                    Tab.PROGRESS -> ProgressScreen(data,day,card,fg,muted,accent,hi,{value->update(data.copy(weight=data.weight+(today to value)))})
                    Tab.JOURNEY -> JourneyScreen(day,card,fg,muted,accent,hi)
                    Tab.SETTINGS -> SettingsScreen(data,card,fg,muted,hi,{lang->update(data.copy(language=lang))},{theme->update(data.copy(theme=theme))},{createBackup.launch("nayi-shuruaat-backup.json")},{restoreBackup.launch(arrayOf("application/json","text/json"))},{update(AppData())})
                }
            }
        }
        if(showEditor) RoutineEditor(editing,hi,card,fg,{showEditor=false},{r-> val list=if(editing==null)data.routines+r else data.routines.map{if(it.id==r.id)r else it};update(data.copy(routines=list));showEditor=false })
        if(showWater) AlertDialog(onDismissRequest={showWater=false},title={Text(if(hi)"पानी रिकॉर्ड करें" else "Log water")},text={OutlinedTextField(value=waterInput,onValueChange={waterInput=it.filter(Char::isDigit)},label={Text(if(hi)"मिलीलीटर" else "Millilitres")})},confirmButton={TextButton(onClick={val n=waterInput.toIntOrNull()?:0;update(data.copy(water=data.water+(today to ((data.water[today]?:0)+n))));showWater=false}){Text(if(hi)"सेव" else "Save")} },dismissButton={TextButton(onClick={showWater=false}){Text(if(hi)"रद्द" else "Cancel")}})
        if(toast.isNotBlank()) AlertDialog(onDismissRequest={toast=""},confirmButton={TextButton(onClick={toast=""}){Text("OK")}},text={Text(toast)})
    }
}

@Composable private fun PageColumn(content:@Composable ColumnScope.()->Unit){ Column(Modifier.fillMaxSize().padding(horizontal=16.dp, vertical=10.dp),verticalArrangement=Arrangement.spacedBy(12.dp),content=content) }
@Composable private fun Panel(color:Color,content:@Composable ColumnScope.()->Unit){ Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(color).padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp),content=content) }
@Composable private fun HomeScreen(d:AppData,day:Int,active:List<Routine>,done:List<String>,today:String,card:Color,fg:Color,muted:Color,accent:Color,hi:Boolean,onCheck:(String,Boolean)->Unit,onAll:()->Unit,onWater:()->Unit){
    val percent=if(active.isEmpty())0 else (done.count{ id->active.any{it.id==id} }*100/active.size)
    LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
        item { Panel(card){Text(if(hi)"हर दिन एक छोटा कदम 🌱" else "One small step every day 🌱",color=muted);Row(verticalAlignment=Alignment.Bottom,horizontalArrangement=Arrangement.SpaceBetween,modifier=Modifier.fillMaxWidth()){Text(if(hi)"दिन $day" else "Day $day",fontSize=30.sp,fontWeight=FontWeight.Bold,color=fg);Text("365",color=accent,fontWeight=FontWeight.Bold)};LinearProgressIndicator(progress={ (day.coerceAtMost(365)/365f) },modifier=Modifier.fillMaxWidth(),color=accent,trackColor=muted.copy(alpha=.2f));Text(if(hi)"तुम्हारी यात्रा जारी है" else "Your journey is in progress",color=muted,fontSize=12.sp)} }
        item { Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){ StatCard(card,if(hi)"आज पूरे" else "Completed", "${done.count{ id->active.any{it.id==id}}}/${active.size}",Icons.Default.CheckCircle,fg,muted,Modifier.weight(1f));StatCard(card,if(hi)"आज की प्रोग्रेस" else "Today's progress","$percent%",Icons.Default.TrendingUp,fg,muted,Modifier.weight(1f)) } }
        item { Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.SpaceBetween,modifier=Modifier.fillMaxWidth()){Text(if(hi)"आज का रूटीन" else "Today's routine",fontSize=19.sp,fontWeight=FontWeight.Bold,color=fg);TextButton(onClick=onAll){Text(if(hi)"सभी देखें" else "View all")}} }
        items(active.sortedBy{it.time}) { r -> Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).clickable{onCheck(r.id,!done.contains(r.id))}.padding(14.dp),verticalAlignment=Alignment.CenterVertically){Checkbox(checked=done.contains(r.id),onCheckedChange={onCheck(r.id,it)},colors=CheckboxDefaults.colors(checkedColor=accent));Column(Modifier.weight(1f)){Text(if(hi)r.hi else r.en,color=fg,fontWeight=FontWeight.Medium);Text("${r.time} · ${r.duration}",color=muted,fontSize=12.sp)};if(done.contains(r.id))Icon(Icons.Default.CheckCircle,null,tint=accent)} }
        item { OutlinedButton(onClick=onWater,modifier=Modifier.fillMaxWidth()){Icon(Icons.Default.WaterDrop,null);Spacer(Modifier.width(8.dp));Text(if(hi)"पानी रिकॉर्ड करें · ${d.water[today]?:0} ml" else "Log water · ${d.water[today]?:0} ml")} }
    }
}
@Composable private fun StatCard(bg:Color,label:String,value:String,icon: androidx.compose.ui.graphics.vector.ImageVector,fg:Color,muted:Color,modifier:Modifier=Modifier){Column(modifier.clip(RoundedCornerShape(18.dp)).background(bg).padding(14.dp)){Icon(icon,null,tint=Color(0xFF32C98B));Text(value,fontSize=24.sp,fontWeight=FontWeight.Bold,color=fg);Text(label,fontSize=12.sp,color=muted)}}

@Composable private fun RoutineScreen(d:AppData,day:Int,active:List<Routine>,card:Color,fg:Color,muted:Color,accent:Color,hi:Boolean,onEdit:(Routine)->Unit,onToggle:(String,Boolean)->Unit,onDelete:(String)->Unit){
    var filter by remember{mutableStateOf("all")}
    val categories=listOf("all","health","gut","dental","food","fitness","learning","career","social","sleep","mind")
    LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
        item { Text(if(hi)"रूटीन को अपनी जरूरत के अनुसार बदलें" else "Customize routines to fit your life",color=muted,fontSize=13.sp) }
        item { Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){categories.take(5).forEach{c->FilterChip(selected=filter==c,onClick={filter=c},label={Text(if(c=="all")if(hi)"सभी" else "All" else c.replaceFirstChar{it.uppercase()})})}} }
        items(d.routines.filter{filter=="all"||it.category==filter}){r->Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(14.dp),verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text(if(hi)r.hi else r.en,color=fg,fontWeight=FontWeight.SemiBold);Text("${r.time} · ${r.duration} · Day ${r.startDay}+",color=muted,fontSize=12.sp);Text(if(r.custom)"Custom" else "Default",color=accent,fontSize=11.sp)};Switch(checked=r.enabled,onCheckedChange={onToggle(r.id,it)});IconButton(onClick={onEdit(r)}){Icon(Icons.Default.Edit,null,tint=accent)};if(r.custom)IconButton(onClick={onDelete(r.id)}){Icon(Icons.Default.Delete,null,tint=Color(0xFFE57373))}} }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun RoutineEditor(existing:Routine?,hi:Boolean,card:Color,fg:Color,onClose:()->Unit,onSave:(Routine)->Unit){
    var name by remember{mutableStateOf(existing?.let{if(hi)it.hi else it.en}?:"")};var time by remember{mutableStateOf(existing?.time?:"7:00 AM")};var duration by remember{mutableStateOf(existing?.duration?:"10 मिनट")};var category by remember{mutableStateOf(existing?.category?:"health")};var start by remember{mutableStateOf((existing?.startDay?:1).toString())}
    AlertDialog(onDismissRequest=onClose,title={Text(if(existing==null)if(hi)"नया रूटीन" else "Add routine" else if(hi)"रूटीन बदलें" else "Edit routine")},text={Column(verticalArrangement=Arrangement.spacedBy(8.dp)){OutlinedTextField(name,{name=it},label={Text(if(hi)"रूटीन का नाम" else "Routine name")});OutlinedTextField(time,{time=it},label={Text(if(hi)"समय" else "Time")});OutlinedTextField(duration,{duration=it},label={Text(if(hi)"अवधि" else "Duration")});OutlinedTextField(category,{category=it.lowercase()},label={Text("Category")});OutlinedTextField(start,{start=it.filter(Char::isDigit)},label={Text(if(hi)"किस दिन से (1–365)" else "Start day (1–365)")})}},confirmButton={TextButton(onClick={if(name.isNotBlank()){val old=existing;val id=old?.id?:UUID.randomUUID().toString();onSave(Routine(id,if(hi)name else old?.hi?:name,if(!hi)name else old?.en?:name,category,time,duration,(start.toIntOrNull()?:1).coerceIn(1,365),old?.days?: (1..7).toList(),true,old?.custom?:true))}}){Text(if(hi)"सेव" else "Save")}},dismissButton={TextButton(onClick=onClose){Text(if(hi)"रद्द" else "Cancel")}})
}

@Composable private fun ProgressScreen(d:AppData,day:Int,card:Color,fg:Color,muted:Color,accent:Color,hi:Boolean,onWeight:(String)->Unit){
    var weight by remember{mutableStateOf("")};val last7=(0..6).map{LocalDate.now().minusDays(it.toLong()).toString()}.reversed();val counts=last7.map{date->d.completed[date]?.size?:0};val max=(counts.maxOrNull()?:0).coerceAtLeast(1)
    LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
        item{Panel(card){Text(if(hi)"तुम्हारी यात्रा" else "Your journey",color=muted);Text(if(hi)"दिन $day / 365" else "Day $day / 365",fontSize=28.sp,fontWeight=FontWeight.Bold,color=fg);LinearProgressIndicator(progress={(day.coerceAtMost(365)/365f)},modifier=Modifier.fillMaxWidth(),color=accent);Text(if(hi)"हर पूरा किया गया काम मायने रखता है।" else "Every completed task counts.",color=muted)}}
        item{Panel(card){Text(if(hi)"पिछले 7 दिनों के पूरे किए काम" else "Completed tasks · Last 7 days",color=fg,fontWeight=FontWeight.Bold);Row(Modifier.fillMaxWidth().height(120.dp),horizontalArrangement=Arrangement.SpaceEvenly,verticalAlignment=Alignment.Bottom){counts.forEachIndexed{i,v->Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Bottom,modifier=Modifier.weight(1f)){Text("$v",fontSize=10.sp,color=muted);Box(Modifier.width(20.dp).height((90f*v/max).coerceAtLeast(4f).dp).clip(RoundedCornerShape(6.dp)).background(accent));Text(listOf("M","T","W","T","F","S","S")[i],fontSize=10.sp,color=muted)}}}}}
        item{Panel(card){Text(if(hi)"वजन रिकॉर्ड" else "Weight log",color=fg,fontWeight=FontWeight.Bold);OutlinedTextField(value=weight,onValueChange={weight=it.filter{c->c.isDigit()||c=='.'}},label={Text(if(hi)"वजन (kg)" else "Weight (kg)")},singleLine=true);Button(onClick={if(weight.isNotBlank())onWeight(weight)},enabled=weight.isNotBlank()){Text(if(hi)"आज का वजन सेव करें" else "Save today's weight")};Text("${d.weight.size} ${if(hi)"रिकॉर्ड" else "entries"}",color=muted,fontSize=12.sp)}}
        item{Panel(card){Text(if(hi)"पानी का रिकॉर्ड" else "Water records",color=fg,fontWeight=FontWeight.Bold);Text("${d.water.values.sum()} ml · ${if(hi)"कुल रिकॉर्डेड पानी" else "total logged water"}",color=muted)}}
    }
}

private val milestones=listOf(
    "पहला महीना" to "नींद, भोजन, दांत, पेट और छोटी वॉक की आदत।" to "Sleep, meals, dental and gut care, easy walks.",
    "दूसरा महीना" to "पाचन की डायरी और नियमित दिनचर्या।" to "Gut diary and consistent daily rhythm.",
    "तीसरा महीना" to "वॉक और शुरुआती Strength Training।" to "Walking and beginner strength training.",
    "चौथा महीना" to "योग और शरीर की गतिशीलता।" to "Yoga and mobility.",
    "पांचवां महीना" to "स्टैमिना और रोजमर्रा की स्वतंत्रता।" to "Stamina and everyday independence.",
    "छठा महीना" to "फिटनेस की स्थायी आदतें।" to "Sustainable fitness habits.",
    "सातवां महीना" to "लोगों से बातचीत और सामाजिक आत्मविश्वास।" to "Conversation and social confidence.",
    "आठवां महीना" to "पढ़ना, अंग्रेजी और मानसिक विकास।" to "Reading, English and mental growth.",
    "नौवां महीना" to "स्किल और नौकरी की तैयारी।" to "Skills and job preparation.",
    "दसवां महीना" to "समय और पैसों की जिम्मेदारी।" to "Time and money management.",
    "ग्यारहवां महीना" to "फिटनेस और काम में निरंतरता।" to "Consistency in fitness and work.",
    "बारहवां महीना" to "साल की समीक्षा और अगले लक्ष्य।" to "Review and next-year goals."
)
@Composable private fun JourneyScreen(day:Int,card:Color,fg:Color,muted:Color,accent:Color,hi:Boolean){LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){item{Panel(card){Text(if(hi)"365 दिन, छोटे-छोटे कदम" else "365 days, one step at a time",fontSize=20.sp,fontWeight=FontWeight.Bold,color=fg);Text(if(hi)"आज तुम्हारा दिन $day है। आगे बढ़ते रहो।" else "You are on day $day. Keep going.",color=muted)}};items(milestones.withIndex().toList()){(i,m)->val unlocked=day>=(i*30+1);Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(14.dp),verticalAlignment=Alignment.CenterVertically){Box(Modifier.size(38.dp).clip(CircleShape).background(if(unlocked)accent.copy(alpha=.18f)else muted.copy(alpha=.12f)),contentAlignment=Alignment.Center){Icon(if(unlocked)Icons.Default.Check else Icons.Default.Lock,null,tint=if(unlocked)accent else muted)};Spacer(Modifier.width(12.dp));Column(Modifier.weight(1f)){Text(if(hi)m.first.first else "Month ${i+1}",fontWeight=FontWeight.Bold,color=fg);Text(if(hi)m.first.second else m.second,color=muted,fontSize=12.sp)};Text(if(unlocked)if(hi)"शुरू" else "Active" else if(hi)"बाद में" else "Later",fontSize=11.sp,color=if(unlocked)accent else muted)}}}}

@Composable private fun SettingsScreen(d:AppData,card:Color,fg:Color,muted:Color,hi:Boolean,onLanguage:(String)->Unit,onTheme:(String)->Unit,onBackup:()->Unit,onRestore:()->Unit,onReset:()->Unit){var confirm by remember{mutableStateOf(false)};LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){item{Panel(card){Text(if(hi)"भाषा" else "Language",fontWeight=FontWeight.Bold,color=fg);Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){FilterChip(selected=d.language=="hi",onClick={onLanguage("hi")},label={Text("हिंदी")});FilterChip(selected=d.language=="en",onClick={onLanguage("en")},label={Text("English")})}}};item{Panel(card){Text(if(hi)"दिखावट" else "Appearance",fontWeight=FontWeight.Bold,color=fg);Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){FilterChip(selected=d.theme=="dark",onClick={onTheme("dark")},label={Text(if(hi)"डार्क" else "Dark")});FilterChip(selected=d.theme=="light",onClick={onTheme("light")},label={Text(if(hi)"लाइट" else "Light")});FilterChip(selected=d.theme=="system",onClick={onTheme("system")},label={Text(if(hi)"सिस्टम" else "System")})}}};item{Panel(card){Text(if(hi)"डेटा और बैकअप" else "Data & backup",fontWeight=FontWeight.Bold,color=fg);Text(if(hi)"अपना डेटा फोन में रखें और JSON बैकअप बनाएं।" else "Keep data on this phone and export a JSON backup.",color=muted,fontSize=12.sp);Button(onClick=onBackup,modifier=Modifier.fillMaxWidth()){Icon(Icons.Default.Download,null);Spacer(Modifier.width(8.dp));Text(if(hi)"बैकअप सेव करें" else "Export backup")};OutlinedButton(onClick=onRestore,modifier=Modifier.fillMaxWidth()){Icon(Icons.Default.Upload,null);Spacer(Modifier.width(8.dp));Text(if(hi)"बैकअप Restore करें" else "Restore backup")}}};item{Panel(card){Text(if(hi)"Journey Settings" else "Journey settings",fontWeight=FontWeight.Bold,color=fg);Text(if(hi)"रीसेट करने से रूटीन और प्रोग्रेस मिट जाएगी। पहले बैकअप बनाएं।" else "Reset clears routines and progress. Export a backup first.",color=muted,fontSize=12.sp);OutlinedButton(onClick={confirm=true},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.outlinedButtonColors(contentColor=Color(0xFFE57373))){Text(if(hi)"पूरा डेटा रीसेट करें" else "Reset all data")}})}};if(confirm)AlertDialog(onDismissRequest={confirm=false},title={Text(if(hi)"पक्का रीसेट करें?" else "Reset everything?")},text={Text(if(hi)"यह सभी कस्टम रूटीन और प्रोग्रेस मिटा देगा।" else "This deletes custom routines and all progress.")},confirmButton={TextButton(onClick={onReset;confirm=false}){Text(if(hi)"रीसेट" else "Reset")}},dismissButton={TextButton(onClick={confirm=false}){Text(if(hi)"रद्द" else "Cancel")}})}
