package com.example.expensetracker;

import android.app.*;import android.os.*;import android.content.*;import android.database.*;import android.database.sqlite.*;import android.graphics.Color;import android.graphics.Bitmap;import android.graphics.BitmapFactory;import android.graphics.Typeface;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.widget.*;import java.text.*;import java.util.*;import java.io.*;import android.util.Base64;

public class MainActivity extends Activity {
 int PUR=0xff7822c5, PUR2=0xff9c45dc, BG=0xfff7f3fc, INK=0xff211d2d, MUT=0xff85818e, WHITE=Color.WHITE, GREEN=0xff159765, RED=0xffdc5262; LinearLayout root,body; DB db; String email="",name="User"; String screen="welcome"; String filter="All"; String reportFilter="Monthly"; ImageView profilePhoto; static final int PICK_PHOTO=101, TAKE_PHOTO=102; 
 public void onCreate(Bundle b){super.onCreate(b);db=new DB(this);getWindow().setStatusBarColor(BG);getWindow().setNavigationBarColor(BG);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);if(getSharedPreferences("s",0).getBoolean("logged",false)){email=getSharedPreferences("s",0).getString("email","");name=db.name(email);}welcome();}
 void welcome(){screen="welcome";setup(null);body.setGravity(Gravity.CENTER);LinearLayout panel=col();panel.setGravity(Gravity.CENTER);panel.setBackground(shape(0xffeee2ff,30));pad(panel,24,32,24,32);body.addView(panel,new LinearLayout.LayoutParams(-1,0,1));TextView illustration=txt("👛\n💰",72,PUR,true);illustration.setGravity(Gravity.CENTER);panel.addView(illustration);gap(panel,22);TextView title=txt("Expense Tracker",30,INK,true);title.setGravity(Gravity.CENTER);panel.addView(title);TextView sub=txt("Track your income, expenses\nand manage your budget easily.",17,MUT,false);sub.setGravity(Gravity.CENTER);panel.addView(sub);gap(panel,30);Button start=btn("Get Started  →");panel.addView(start,new LinearLayout.LayoutParams(-1,dp(56)));start.setOnClickListener(v->{if(getSharedPreferences("s",0).getBoolean("logged",false)){email=getSharedPreferences("s",0).getString("email","");name=db.name(email);home();}else login();});}
 int dp(float x){return (int)(x*getResources().getDisplayMetrics().density+.5f);} GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;} GradientDrawable stroke(int c,int s,int r){GradientDrawable d=shape(c,r);d.setStroke(dp(1),s);return d;}
 TextView txt(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(null,Typeface.BOLD);return t;} LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;} LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;} void pad(View v,int a,int b,int c,int d){v.setPadding(dp(a),dp(b),dp(c),dp(d));} void gap(LinearLayout l,int h){View v=new View(this);v.setLayoutParams(new LinearLayout.LayoutParams(1,dp(h)));l.addView(v);} void setup(String title){root=col();root.setBackgroundColor(BG);setContentView(root); if(title!=null){LinearLayout head=row();TextView back=txt("‹",34,INK,true);back.setGravity(Gravity.CENTER);head.addView(back,new LinearLayout.LayoutParams(dp(48),dp(56)));back.setOnClickListener(v->goBack());TextView h=txt(title,27,INK,true);pad(h,8,12,16,12);head.addView(h,new LinearLayout.LayoutParams(0,-2,1));root.addView(head);}ScrollView sc=new ScrollView(this);sc.setFillViewport(true);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));body=col();body.setPadding(dp(18),dp(4),dp(18),dp(8));sc.addView(body);}
 void goBack(){if(getSharedPreferences("s",0).getBoolean("logged",false)){email=getSharedPreferences("s",0).getString("email",email);name=db.name(email);home();}else welcome();}
 EditText field(String hint,boolean pass){EditText e=new EditText(this);e.setSingleLine(true);e.setTextSize(16);e.setHint(hint);e.setPadding(dp(16),dp(12),dp(16),dp(12));e.setBackground(stroke(WHITE,0xffded8e8,16));if(pass)e.setInputType(129);else if(hint.toLowerCase().contains("email"))e.setInputType(33);return e;} Button btn(String label){Button b=new Button(this);b.setText(label);b.setTextColor(WHITE);b.setTextSize(16);b.setAllCaps(false);b.setTypeface(null,Typeface.BOLD);b.setBackground(shape(PUR,16));return b;} void card(LinearLayout parent,View child){pad(child,16,16,16,16);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(12);parent.addView(child,p);} void clickableText(LinearLayout l,String s,Runnable r){TextView t=txt(s,15,PUR,true);t.setGravity(Gravity.CENTER);t.setPadding(0,dp(12),0,dp(12));t.setOnClickListener(v->r.run());l.addView(t);}
 void login(){screen="login";setup(null);body.setGravity(Gravity.CENTER);LinearLayout box=col();box.setBackground(stroke(WHITE,0xffe5ddeb,28));pad(box,22,26,22,24);body.addView(box,new LinearLayout.LayoutParams(-1,-2));TextView brand=txt("Expense Tracker",27,PUR,true);brand.setGravity(Gravity.CENTER);box.addView(brand);gap(box,22);TextView h=txt("Welcome Back!",28,INK,true);h.setGravity(Gravity.CENTER);box.addView(h);TextView sub=txt("Login to your account",16,MUT,false);sub.setGravity(Gravity.CENTER);box.addView(sub);gap(box,24);EditText em=field("Email",false),pw=field("Password",true);box.addView(em);gap(box,12);box.addView(pw);eye(pw);gap(box,18);Button b=btn("Login");box.addView(b,new LinearLayout.LayoutParams(-1,dp(54)));b.setOnClickListener(v->{String e=em.getText().toString().trim(),p=pw.getText().toString();if(db.login(e,p)){email=e;name=db.name(e);getSharedPreferences("s",0).edit().putBoolean("logged",true).putString("email",e).apply();home();}else Toast.makeText(this,"Email or password incorrect. Please sign up if you are new.",Toast.LENGTH_LONG).show();});clickableText(box,"Don't have an account? Sign Up",()->register()); }
 void eye(EditText e){e.setCompoundDrawablesWithIntrinsicBounds(0,0,android.R.drawable.ic_menu_view,0);e.setCompoundDrawablePadding(dp(8));e.setOnTouchListener((v,event)->{if(event.getAction()==1){e.setInputType(e.getInputType()==129?android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD:android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);e.setSelection(e.length());}return false;});}
 void register(){screen="register";setup("Create Account");EditText nm=field("Full Name",false),em=field("Email",false),pw=field("Password",true),cp=field("Confirm Password",true);eye(pw);eye(cp);body.addView(nm);gap(body,12);body.addView(em);gap(body,12);body.addView(pw);gap(body,12);body.addView(cp);gap(body,18);Button b=btn("Create Account");body.addView(b,new LinearLayout.LayoutParams(-1,dp(54)));b.setOnClickListener(v->{String n=nm.getText().toString().trim(),e=em.getText().toString().trim(),p=pw.getText().toString();if(n.isEmpty()||e.isEmpty()||p.length()<4||!p.equals(cp.getText().toString())){Toast.makeText(this,"Fill all fields and ensure passwords match (4+ characters).",Toast.LENGTH_LONG).show();return;}if(db.register(n,e,p)){Toast.makeText(this,"Account created. Please login.",Toast.LENGTH_SHORT).show();login();}else Toast.makeText(this,"This email already has an account.",Toast.LENGTH_SHORT).show();});clickableText(body,"Already have an account? Login",()->login());}
 void home(){
  screen="home";
  setup(null);
  LinearLayout header=row();
  TextView greet=txt("Hi, "+name+" 👋",22,INK,true);
  header.addView(greet);
  body.addView(header);
  gap(body,10);
  
  String currentMonth = new SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(new Date());
  double income=db.monthlyTotal("Income", currentMonth), expense=db.monthlyTotal("Expense", currentMonth);
  if(income == 0 && expense == 0){
   income = db.total("Income");
   expense = db.total("Expense");
  }
  
  LinearLayout bal=col();
  GradientDrawable balanceBg=new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,new int[]{PUR,PUR2});
  balanceBg.setCornerRadius(dp(24));
  bal.setBackground(balanceBg);
  pad(bal,20,20,20,20);
  bal.addView(txt("Total Balance (This Month)",15,WHITE,false));
  bal.addView(txt(money(income-expense),30,WHITE,true));
  card(body,bal);
  
  LinearLayout stats=row();
  stats.addView(stat("↑ Income",money(income),GREEN),new LinearLayout.LayoutParams(0,-2,1));
  stats.addView(stat("↓ Expense",money(expense),RED),new LinearLayout.LayoutParams(0,-2,1));
  body.addView(stats);
  gap(body,14);
  
  LinearLayout actions=row();
  String[] acts={"＋\nAdd Expense","＋\nAdd Income","▥\nBudget"};
  for(int i=0;i<3;i++){
   final int k=i;
   TextView a=txt(acts[i],15,PUR,true);
   a.setGravity(Gravity.CENTER);
   a.setBackground(shape(WHITE,18));
   LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(78),1);
   p.setMargins(dp(4),0,dp(4),0);
   actions.addView(a,p);
   a.setOnClickListener(v->{
    if(k==0)add("Expense");
    else if(k==1)add("Income");
    else budget();
   });
  }
  body.addView(actions);
  gap(body,20);
  body.addView(txt("Recent Transactions",20,INK,true));
  gap(body,8);
  for(String[] t:db.recent(5))transactionRow(body,t);
  nav();
 }
 View stat(String title,String value,int color){LinearLayout c=col();c.setBackground(shape(WHITE,18));pad(c,14,14,14,14);c.addView(txt(title,14,INK,false));c.addView(txt(value,18,color,true));return c;} String money(double v){return "₹ "+String.format(Locale.getDefault(),"%,.0f",v);} 
 void add(String type){
  add(type, null, 0, "", "", new SimpleDateFormat("dd MMM yyyy",Locale.getDefault()).format(new Date()));
 }
 void add(String type, String editId, double editAmount, String editCat, String editNote, String editDate){
  screen="add";
  boolean isEdit = editId != null;
  setup((isEdit ? "Edit " : "Add ") + type);
  EditText amount=field("Amount ₹",false);
  if(isEdit) amount.setText(String.valueOf(editAmount));
  EditText note=field("Note (optional)",false);
  if(isEdit) note.setText(editNote);
  body.addView(amount);
  gap(body,16);
  body.addView(txt("Category",16,INK,true));
  gap(body,8);
  ArrayList<String> catsList = db.getCategories(type);
  String[] cats = catsList.toArray(new String[0]);
  Spinner sp=new Spinner(this);
  ArrayAdapter<String> ad=new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,cats);
  sp.setAdapter(ad);
  if(isEdit){
   for(int i=0;i<cats.length;i++){
    if(cats[i].equals(editCat)){sp.setSelection(i);break;}
   }
  }
  body.addView(sp);
  gap(body,16);
  body.addView(note);
  gap(body,16);
  TextView date=txt(isEdit ? editDate : new SimpleDateFormat("dd MMM yyyy",Locale.getDefault()).format(new Date()),16,INK,false);
  date.setBackground(shape(WHITE,16));
  pad(date,16,18,16,18);
  body.addView(date);
  date.setOnClickListener(v->{
   Calendar c=Calendar.getInstance();
   new DatePickerDialog(this,(x,y,m,d)->date.setText(String.format(Locale.getDefault(),"%02d %s %d",d,new SimpleDateFormat("MMM",Locale.getDefault()).format(new Date(y-1900,m,1)),y)),c.get(Calendar.YEAR),c.get(Calendar.MONTH),c.get(Calendar.DAY_OF_MONTH)).show();
  });
  gap(body,24);
  Button save=btn(isEdit ? ("Update "+type) : ("Save "+type));
  body.addView(save,new LinearLayout.LayoutParams(-1,dp(54)));
  save.setOnClickListener(v->{
   try{
    double a=Double.parseDouble(amount.getText().toString());
    if(a<=0)throw new Exception();
    if(isEdit){
     db.updateTx(editId, type, a, sp.getSelectedItem().toString(), note.getText().toString(), date.getText().toString());
     Toast.makeText(this,type+" updated",Toast.LENGTH_SHORT).show();
    }else{
     db.add(type,a,sp.getSelectedItem().toString(),note.getText().toString(),date.getText().toString());
     Toast.makeText(this,type+" saved",Toast.LENGTH_SHORT).show();
    }
    home();
   }catch(Exception ex){
    Toast.makeText(this,"Enter a valid amount.",Toast.LENGTH_SHORT).show();
   }
  });
 }
 void transactions(){screen="transactions";setup("Transactions");LinearLayout f=row();for(String s:new String[]{"All","Expense","Income"}){TextView t=txt(s,16,PUR,true);t.setGravity(Gravity.CENTER);t.setBackground(shape(WHITE,30));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(48),1);p.setMargins(dp(3),0,dp(3),0);f.addView(t,p);t.setOnClickListener(v->{filter=s;transactions();});}body.addView(f);gap(body,16);for(String[] t:db.all(filter))transactionRow(body,t);nav();}
 void transactionRow(LinearLayout parent,String[] t){
  LinearLayout c=row();
  c.setBackground(shape(WHITE,18));
  pad(c,14,14,14,14);
  TextView icon=txt(t[2].equals("Income")?"＋":"•",22,t[2].equals("Income")?GREEN:PUR,true);
  icon.setGravity(Gravity.CENTER);
  icon.setBackground(shape(BG,14));
  c.addView(icon,new LinearLayout.LayoutParams(dp(44),dp(44)));
  LinearLayout mid=col();
  mid.setPadding(dp(12),0,0,0);
  mid.addView(txt(t[3].isEmpty()?t[1]:t[3],16,INK,true));
  mid.addView(txt(t[1]+" · "+t[4],12,MUT,false));
  c.addView(mid,new LinearLayout.LayoutParams(0,-2,1));
  c.addView(txt((t[2].equals("Income")?"+":"−")+money(Double.parseDouble(t[0])),16,t[2].equals("Income")?GREEN:RED,true));
  parent.addView(c);
  
  c.setOnClickListener(v->{
   try{
    add(t[2], t[5], Double.parseDouble(t[0]), t[1], t[3], t[4]);
   }catch(Exception ignored){}
  });

  c.setOnLongClickListener(v->{
   new AlertDialog.Builder(this)
    .setTitle("Transaction options")
    .setMessage("Choose an action for this transaction:")
    .setNegativeButton("Cancel",null)
    .setNeutralButton("Edit",(d,w)->add(t[2], t[5], Double.parseDouble(t[0]), t[1], t[3], t[4]))
    .setPositiveButton("Delete",(dialog,which)->{
     db.deleteTx(t[5]);
     if(screen.equals("transactions"))transactions();
     else home();
     Toast.makeText(this,"Transaction deleted",Toast.LENGTH_SHORT).show();
    }).show();
   return true;
  });
  gap(parent,8);
 }
 void budget(){
  screen="budget";
  setup("Budget");
  String currentMonth = new SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(new Date());
  double total=db.monthlyTotal("Expense", currentMonth);
  if(total == 0) total = db.total("Expense");
  
  body.addView(txt("Monthly Budget ("+currentMonth+")",18,INK,true));
  gap(body,8);
  EditText e=field("Set monthly limit ₹",false);
  double savedLimit = db.getMonthlyBudget(currentMonth);
  if(savedLimit == 0) savedLimit = getSharedPreferences("s",0).getFloat("budget",0);
  if(savedLimit > 0) e.setText(String.valueOf(savedLimit));
  
  body.addView(e);
  gap(body,12);
  Button b=btn("Save Budget");
  body.addView(b);
  b.setOnClickListener(v->{
   try{
    float lim = Float.parseFloat(e.getText().toString());
    db.setMonthlyBudget(currentMonth, lim);
    getSharedPreferences("s",0).edit().putFloat("budget",lim).apply();
    Toast.makeText(this,"Budget saved",Toast.LENGTH_SHORT).show();
    budget();
   }catch(Exception x){
    Toast.makeText(this,"Enter budget amount",Toast.LENGTH_SHORT).show();
   }
  });
  gap(body,18);
  
  float limit = (float) db.getMonthlyBudget(currentMonth);
  if(limit == 0) limit = getSharedPreferences("s",0).getFloat("budget",0);
  
  body.addView(txt("Spent: "+money(total),20,RED,true));
  body.addView(txt("Budget: "+money(limit),18,INK,true));
  if(limit > 0){
   double remaining = limit - total;
   double percentage = (total / limit) * 100;
   body.addView(txt("Remaining: "+money(remaining),16,remaining >= 0 ? GREEN : RED,true));
   body.addView(txt(String.format(Locale.getDefault(),"Usage: %.1f%%", percentage),15,MUT,false));
   if(total > limit){
    body.addView(txt("⚠ Warning: Monthly budget exceeded!",15,RED,true));
   }
   ProgressBar pb=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);
   pb.setMax(100);
   pb.setProgress((int)Math.min(100,percentage));
   body.addView(pb);
  }
  nav();
 }
 void reports(){
  screen="reports";
  setup("Reports");
  
  LinearLayout tabs = row();
  for(String mode : new String[]{"Monthly", "Daily", "Weekly", "Category"}){
   TextView t = txt(mode, 14, reportFilter.equals(mode)? WHITE : PUR, true);
   t.setGravity(Gravity.CENTER);
   t.setBackground(shape(reportFilter.equals(mode)? PUR : WHITE, 18));
   LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(40), 1);
   p.setMargins(dp(2), 0, dp(2), 0);
   tabs.addView(t, p);
   t.setOnClickListener(v -> {
    reportFilter = mode;
    reports();
   });
  }
  body.addView(tabs);
  gap(body, 16);
  
  String currentMonth = new SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(new Date());
  String today = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
  
  double inc = 0, exp = 0;
  if(reportFilter.equals("Daily")){
   for(String[] tx : db.all("All")){
    if(tx[4].equals(today)){
     if(tx[2].equals("Income")) inc += Double.parseDouble(tx[0]);
     else exp += Double.parseDouble(tx[0]);
    }
   }
  } else if(reportFilter.equals("Weekly")){
   Calendar cal = Calendar.getInstance();
   cal.add(Calendar.DAY_OF_YEAR, -7);
   Date weekAgo = cal.getTime();
   SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
   for(String[] tx : db.all("All")){
    try{
     Date txDate = sdf.parse(tx[4]);
     if(txDate != null && !txDate.before(weekAgo)){
      if(tx[2].equals("Income")) inc += Double.parseDouble(tx[0]);
      else exp += Double.parseDouble(tx[0]);
     }
    }catch(Exception ignored){}
   }
  } else {
   inc = db.monthlyTotal("Income", currentMonth);
   exp = db.monthlyTotal("Expense", currentMonth);
   if(inc == 0 && exp == 0){
    inc = db.total("Income");
    exp = db.total("Expense");
   }
  }
  
  if(!reportFilter.equals("Category")){
   LinearLayout summary=col();
   summary.setBackground(shape(WHITE,20));
   pad(summary,18,18,18,18);
   summary.addView(txt(reportFilter + " Income",14,MUT,false));
   summary.addView(txt(money(inc),24,GREEN,true));
   gap(summary,10);
   summary.addView(txt(reportFilter + " Expenses",14,MUT,false));
   summary.addView(txt(money(exp),24,RED,true));
   gap(summary,10);
   summary.addView(txt(reportFilter + " Balance",14,MUT,false));
   summary.addView(txt(money(inc - exp),24,PUR,true));
   card(body,summary);
  }
  
  gap(body,18);
  body.addView(txt("Category Wise Expense (" + (reportFilter.equals("Monthly") ? currentMonth : "All Time") + ")",20,INK,true));
  gap(body,10);
  
  ArrayList<String> expenseCats = db.getCategories("Expense");
  for(String cat: expenseCats){
   LinearLayout item=row();
   item.setBackground(shape(WHITE,16));
   pad(item,14,12,14,12);
   item.addView(txt(cat,16,INK,true),new LinearLayout.LayoutParams(0,-2,1));
   double catAmt = reportFilter.equals("Monthly") ? db.categoryMonthly(cat, currentMonth) : db.category(cat);
   item.addView(txt(money(catAmt),16,PUR,true));
   body.addView(item);
   gap(body,8);
  }
  nav();
 }
 void profile(){
  screen="profile";
  setup("Profile");
  profilePhoto=new ImageView(this);
  profilePhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
  profilePhoto.setBackground(shape(0xffeadcff,100));
  profilePhoto.setClipToOutline(true);
  LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(dp(112),dp(112));
  ap.gravity=Gravity.CENTER;
  body.addView(profilePhoto,ap);
  loadProfilePhoto(profilePhoto);
  profilePhoto.setOnClickListener(v->photoOptions());
  TextView change=txt("＋  Add / Change Photo",14,PUR,true);
  change.setGravity(Gravity.CENTER);
  body.addView(change);
  change.setOnClickListener(v->photoOptions());
  TextView nm=txt(name,22,INK,true);
  nm.setGravity(Gravity.CENTER);
  body.addView(nm);
  TextView em=txt(email,15,MUT,false);
  em.setGravity(Gravity.CENTER);
  body.addView(em);
  gap(body,22);
  for(String s:new String[]{"Edit Profile","Change Password","Manage Categories","Logout"}){
   TextView t=txt("›   "+s,18,INK,true);
   t.setBackground(shape(WHITE,18));
   pad(t,16,18,16,18);
   body.addView(t);
   gap(body,10);
   t.setOnClickListener(v->{
    if(s.equals("Logout")){getSharedPreferences("s",0).edit().clear().apply();welcome();}
    else if(s.equals("Edit Profile")){editProfile();}
    else if(s.equals("Change Password")){changePass();}
    else if(s.equals("Manage Categories")){manageCategories();}
   });
  }
  nav();
 }
 void manageCategories(){
  LinearLayout l = col();
  l.setPadding(dp(16), dp(16), dp(16), dp(16));
  
  Spinner typeSpinner = new Spinner(this);
  ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[]{"Expense", "Income"});
  typeSpinner.setAdapter(typeAdapter);
  l.addView(typeSpinner);
  gap(l, 12);
  
  EditText catNameField = field("Category Name", false);
  l.addView(catNameField);
  gap(l, 12);
  
  Button addCatBtn = btn("Add Custom Category");
  l.addView(addCatBtn);
  gap(l, 12);
  
  LinearLayout listLayout = col();
  l.addView(listLayout);
  
  final Runnable[] refreshList = new Runnable[1];
  refreshList[0] = () -> {
   listLayout.removeAllViews();
   String type = typeSpinner.getSelectedItem().toString();
   ArrayList<String> cats = db.getCategories(type);
   listLayout.addView(txt("Available " + type + " Categories:", 16, INK, true));
   gap(listLayout, 8);
   for(String c : cats){
    LinearLayout itemRow = row();
    itemRow.setBackground(shape(0xfff0ebf8, 12));
    pad(itemRow, 12, 10, 12, 10);
    itemRow.addView(txt(c, 15, INK, false), new LinearLayout.LayoutParams(0, -2, 1));
    
    boolean isDefault = type.equals("Expense") ? (c.equals("Food")||c.equals("Shopping")||c.equals("Transport")||c.equals("Bills")||c.equals("Others")) : (c.equals("Salary")||c.equals("Freelance")||c.equals("Business")||c.equals("Gift")||c.equals("Others"));
    if(!isDefault){
     TextView del = txt("Delete", 14, RED, true);
     del.setOnClickListener(v -> {
      db.deleteCategory(c, type);
      Toast.makeText(this, "Category deleted", Toast.LENGTH_SHORT).show();
      refreshList[0].run();
     });
     itemRow.addView(del);
    } else {
     itemRow.addView(txt("(Default)", 12, MUT, false));
    }
    listLayout.addView(itemRow);
    gap(listLayout, 6);
   }
  };
  
  typeSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){
   public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id){ refreshList[0].run(); }
   public void onNothingSelected(android.widget.AdapterView<?> parent){}
  });
  
  addCatBtn.setOnClickListener(v -> {
   String name = catNameField.getText().toString().trim();
   if(name.isEmpty()){
    Toast.makeText(this, "Enter category name", Toast.LENGTH_SHORT).show();
    return;
   }
   String type = typeSpinner.getSelectedItem().toString();
   db.addCategory(name, type);
   catNameField.setText("");
   Toast.makeText(this, "Category added", Toast.LENGTH_SHORT).show();
   refreshList[0].run();
  });
  
  refreshList[0].run();

  new AlertDialog.Builder(this)
   .setTitle("Manage Categories")
   .setView(l)
   .setPositiveButton("Close", null)
   .show();
 }
 void photoOptions(){new AlertDialog.Builder(this).setTitle("Profile photo").setItems(new String[]{"Choose from Gallery","Take Photo"},(d,w)->{if(w==0){Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("image/*");startActivityForResult(i,PICK_PHOTO);}else{Intent i=new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);if(i.resolveActivity(getPackageManager())!=null)startActivityForResult(i,TAKE_PHOTO);else Toast.makeText(this,"Camera not available",Toast.LENGTH_SHORT).show();}}).show();}
 void loadProfilePhoto(ImageView v){String encoded=getSharedPreferences("s",0).getString("photo_"+email,"");if(!encoded.isEmpty()){try{byte[] b=Base64.decode(encoded,Base64.DEFAULT);Bitmap bm=BitmapFactory.decodeByteArray(b,0,b.length);if(bm!=null)v.setImageBitmap(bm);}catch(Exception ignored){}}else{v.setImageResource(android.R.drawable.ic_menu_myplaces);v.setBackground(shape(0xffeadcff,100));}}
 protected void onActivityResult(int requestCode,int resultCode,Intent data){super.onActivityResult(requestCode,resultCode,data);if(resultCode!=RESULT_OK)return;Bitmap bm=null;if(requestCode==PICK_PHOTO&&data!=null&&data.getData()!=null){try{bm=BitmapFactory.decodeStream(getContentResolver().openInputStream(data.getData()));}catch(Exception ignored){}}else if(requestCode==TAKE_PHOTO&&data!=null&&data.getExtras()!=null){Object o=data.getExtras().get("data");if(o instanceof Bitmap)bm=(Bitmap)o;}if(bm!=null){try{int max=600;if(bm.getWidth()>max||bm.getHeight()>max){float scale=Math.min((float)max/bm.getWidth(),(float)max/bm.getHeight());bm=Bitmap.createScaledBitmap(bm,Math.max(1,(int)(bm.getWidth()*scale)),Math.max(1,(int)(bm.getHeight()*scale)),true);}ByteArrayOutputStream out=new ByteArrayOutputStream();bm.compress(Bitmap.CompressFormat.JPEG,82,out);String enc=Base64.encodeToString(out.toByteArray(),Base64.DEFAULT);getSharedPreferences("s",0).edit().putString("photo_"+email,enc).apply();if(screen.equals("profile")){profile();}Toast.makeText(this,"Profile photo updated",Toast.LENGTH_SHORT).show();}catch(Exception ex){Toast.makeText(this,"Could not save photo",Toast.LENGTH_SHORT).show();}}}
 void editProfile(){LinearLayout l=col();EditText n=field("Name",false);n.setText(name);l.addView(n);new AlertDialog.Builder(this).setTitle("Edit Profile").setView(l).setPositiveButton("Save",(d,w)->{name=n.getText().toString();db.setName(email,name);profile();}).setNegativeButton("Cancel",null).show();}void changePass(){LinearLayout l=col();EditText old=field("Current password",true),nw=field("New password",true);l.addView(old);l.addView(nw);new AlertDialog.Builder(this).setTitle("Change Password").setView(l).setPositiveButton("Update",(d,w)->{if(db.passChange(email,old.getText().toString(),nw.getText().toString()))Toast.makeText(this,"Password changed",Toast.LENGTH_SHORT).show();else Toast.makeText(this,"Current password incorrect",Toast.LENGTH_SHORT).show();}).setNegativeButton("Cancel",null).show();}
 void nav(){LinearLayout n=row();n.setBackgroundColor(WHITE);String[] items={"⌂\nHome","▤\nTransactions","◉\nReports","♙\nProfile"};for(int i=0;i<4;i++){final int k=i;TextView t=txt(items[i],13,PUR,true);t.setGravity(Gravity.CENTER);n.addView(t,new LinearLayout.LayoutParams(0,dp(64),1));t.setOnClickListener(v->{switch(k){case 0:home();break;case 1:transactions();break;case 2:reports();break;case 3:profile();}});}root.addView(n);}
 class DB extends SQLiteOpenHelper{
  DB(Context c){super(c,"expense_ref.db",null,3);}
  public void onCreate(SQLiteDatabase x){
   x.execSQL("CREATE TABLE users(email TEXT PRIMARY KEY,name TEXT,pass TEXT)");
   x.execSQL("CREATE TABLE tx(id INTEGER PRIMARY KEY,type TEXT,amount REAL,cat TEXT,note TEXT,date TEXT,owner TEXT)");
   x.execSQL("CREATE TABLE categories(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, type TEXT, owner TEXT)");
   x.execSQL("CREATE TABLE budgets(id INTEGER PRIMARY KEY AUTOINCREMENT, month TEXT, amount REAL, owner TEXT)");
  }
  public void onUpgrade(SQLiteDatabase x,int a,int b){
   if(a<2){try{x.execSQL("ALTER TABLE tx ADD COLUMN owner TEXT DEFAULT ''");}catch(Exception ignored){}}
   if(a<3){
    try{x.execSQL("CREATE TABLE IF NOT EXISTS categories(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, type TEXT, owner TEXT)");}catch(Exception ignored){}
    try{x.execSQL("CREATE TABLE IF NOT EXISTS budgets(id INTEGER PRIMARY KEY AUTOINCREMENT, month TEXT, amount REAL, owner TEXT)");}catch(Exception ignored){}
   }
  }
  boolean register(String n,String e,String p){try{ContentValues c=new ContentValues();c.put("email",e.toLowerCase());c.put("name",n);c.put("pass",p);getWritableDatabase().insertOrThrow("users",null,c);return true;}catch(Exception ex){return false;}}
  boolean login(String e,String p){Cursor c=getReadableDatabase().rawQuery("SELECT pass FROM users WHERE email=?",new String[]{e.toLowerCase()});boolean ok=c.moveToFirst()&&c.getString(0).equals(p);c.close();return ok;}
  String name(String e){Cursor c=getReadableDatabase().rawQuery("SELECT name FROM users WHERE email=?",new String[]{e.toLowerCase()});String n=c.moveToFirst()?c.getString(0):"User";c.close();return n;}
  void setName(String e,String n){ContentValues v=new ContentValues();v.put("name",n);getWritableDatabase().update("users",v,"email=?",new String[]{e.toLowerCase()});}
  boolean passChange(String e,String o,String n){if(!login(e,o)||n.length()<4)return false;ContentValues v=new ContentValues();v.put("pass",n);getWritableDatabase().update("users",v,"email=?",new String[]{e.toLowerCase()});return true;}
  void deleteTx(String id){getWritableDatabase().delete("tx","id=? AND owner=?",new String[]{id,email.toLowerCase()});}
  void add(String t,double a,String c,String n,String d){ContentValues v=new ContentValues();v.put("type",t);v.put("amount",a);v.put("cat",c);v.put("note",n);v.put("date",d);v.put("owner",email.toLowerCase());getWritableDatabase().insert("tx",null,v);}
  void updateTx(String id,String t,double a,String c,String n,String d){ContentValues v=new ContentValues();v.put("type",t);v.put("amount",a);v.put("cat",c);v.put("note",n);v.put("date",d);getWritableDatabase().update("tx",v,"id=? AND owner=?",new String[]{id,email.toLowerCase()});}
  double total(String type){Cursor c=getReadableDatabase().rawQuery("SELECT COALESCE(SUM(amount),0) FROM tx WHERE type=? AND owner=?",new String[]{type,email.toLowerCase()});c.moveToFirst();double a=c.getDouble(0);c.close();return a;}
  double category(String cat){Cursor c=getReadableDatabase().rawQuery("SELECT COALESCE(SUM(amount),0) FROM tx WHERE type='Expense' AND cat=? AND owner=?",new String[]{cat,email.toLowerCase()});c.moveToFirst();double a=c.getDouble(0);c.close();return a;}
  ArrayList<String[]> all(String f){ArrayList<String[]> a=new ArrayList<>();String q=f.equals("All")?"SELECT amount,cat,type,note,date,id FROM tx WHERE owner=? ORDER BY id DESC":"SELECT amount,cat,type,note,date,id FROM tx WHERE type=? AND owner=? ORDER BY id DESC";Cursor c=f.equals("All")?getReadableDatabase().rawQuery(q,new String[]{email.toLowerCase()}):getReadableDatabase().rawQuery(q,new String[]{f,email.toLowerCase()});while(c.moveToNext())a.add(new String[]{c.getString(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5)});c.close();return a;}
  ArrayList<String[]> recent(int count){ArrayList<String[]>a=new ArrayList<>();Cursor c=getReadableDatabase().rawQuery("SELECT amount,cat,type,note,date,id FROM tx WHERE owner=? ORDER BY id DESC LIMIT "+count,new String[]{email.toLowerCase()});while(c.moveToNext())a.add(new String[]{c.getString(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5)});c.close();return a;}
  
  ArrayList<String> getCategories(String type){
   ArrayList<String> list=new ArrayList<>();
   if(type.equals("Expense")){list.add("Food");list.add("Shopping");list.add("Transport");list.add("Bills");list.add("Others");}
   else{list.add("Salary");list.add("Freelance");list.add("Business");list.add("Gift");list.add("Others");}
   Cursor c=getReadableDatabase().rawQuery("SELECT name FROM categories WHERE type=? AND owner=?",new String[]{type,email.toLowerCase()});
   while(c.moveToNext()){String cat=c.getString(0);if(!list.contains(cat))list.add(cat);}
   c.close();
   return list;
  }
  void addCategory(String name,String type){try{ContentValues v=new ContentValues();v.put("name",name);v.put("type",type);v.put("owner",email.toLowerCase());getWritableDatabase().insert("categories",null,v);}catch(Exception ignored){}}
  void deleteCategory(String name,String type){getWritableDatabase().delete("categories","name=? AND type=? AND owner=?",new String[]{name,type,email.toLowerCase()});}
  double getMonthlyBudget(String month){Cursor c=getReadableDatabase().rawQuery("SELECT amount FROM budgets WHERE month=? AND owner=?",new String[]{month,email.toLowerCase()});double amt=0;if(c.moveToFirst())amt=c.getDouble(0);c.close();return amt;}
  void setMonthlyBudget(String month,double amount){Cursor c=getReadableDatabase().rawQuery("SELECT id FROM budgets WHERE month=? AND owner=?",new String[]{month,email.toLowerCase()});ContentValues v=new ContentValues();v.put("month",month);v.put("amount",amount);v.put("owner",email.toLowerCase());if(c.moveToFirst()){getWritableDatabase().update("budgets",v,"month=? AND owner=?",new String[]{month,email.toLowerCase()});}else{getWritableDatabase().insert("budgets",null,v);}c.close();}
  double monthlyTotal(String type,String monthYear){Cursor c=getReadableDatabase().rawQuery("SELECT COALESCE(SUM(amount),0) FROM tx WHERE type=? AND owner=? AND date LIKE ?",new String[]{type,email.toLowerCase(),"%"+monthYear+"%"});c.moveToFirst();double a=c.getDouble(0);c.close();return a;}
  double categoryMonthly(String cat,String monthYear){Cursor c=getReadableDatabase().rawQuery("SELECT COALESCE(SUM(amount),0) FROM tx WHERE type='Expense' AND cat=? AND owner=? AND date LIKE ?",new String[]{cat,email.toLowerCase(),"%"+monthYear+"%"});c.moveToFirst();double a=c.getDouble(0);c.close();return a;}
 }
}

