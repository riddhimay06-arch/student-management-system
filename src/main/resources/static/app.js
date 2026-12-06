const post=(u,b)=>fetch(u,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(b)}).then(r=>r.text());
const get=u=>fetch(u).then(r=>r.json());
const del=u=>fetch(u,{method:'DELETE'}).then(r=>r.text());
const $=id=>document.getElementById(id);
const esc=s=>String(s??'').replace(/[&<>"]/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c]));
const rs=n=>'₹'+Number(n||0).toLocaleString('en-IN');
const fmt=d=>String(d).replace('T',' ').slice(0,16);

function toast(t){const m=$('msg');m.textContent=t;m.style.display='block';setTimeout(()=>m.style.display='none',2500)}
function need(role){if(localStorage.getItem('role')!==role)location.href='login.html'}
function logout(){localStorage.clear();location.href='login.html'}

function statsHTML(d){
 const p=d.pendingFee;
 return `<div class="grid"><div class="stat"><small>Total fee</small><b>${rs(d.totalFee)}</b></div>
 <div class="stat"><small>Paid</small><b class="ok">${rs(d.paidFee)}</b></div>
 <div class="stat"><small>Pending</small><b class="${p>0?'bad':'ok'}">${rs(p)}</b></div>
 <div class="stat"><small>Fee status</small><b class="${p>0?'bad':'ok'}">${p>0?'Pending':'Paid'}</b></div></div>`}

function resultsHTML(l){
 if(!l.length)return '<p>No results added yet.</p>';
 let m=0,t=0;
 const rows=l.map(r=>{m+=r.marks;t+=r.maxMarks;
  return `<tr><td>${r.semester}</td><td>${esc(r.subject)}</td><td>${r.marks}</td><td>${r.maxMarks}</td><td>${(r.marks/r.maxMarks*100).toFixed(1)}%</td></tr>`}).join('');
 const p=t?m/t*100:0;
 return `<div class="wrap"><table><tr><th>Semester</th><th>Subject</th><th>Marks</th><th>Out of</th><th>Percent</th></tr>${rows}</table></div>
 <p><b>Total ${m}/${t}, ${p.toFixed(1)}%, <span class="${p>=40?'ok':'bad'}">${p>=40?'Pass':'Fail'}</span></b></p>`}

function paymentsHTML(l){
 if(!l.length)return '<p>No payments recorded yet.</p>';
 return `<div class="wrap"><table><tr><th>Date</th><th>Description</th><th>Paid</th><th>Pending after</th></tr>
 ${l.map(p=>`<tr><td>${esc(fmt(p.date))}</td><td>${esc(p.description)}</td><td>${rs(p.amount)}</td><td>${rs(p.pendingFee)}</td></tr>`).join('')}</table></div>`}
