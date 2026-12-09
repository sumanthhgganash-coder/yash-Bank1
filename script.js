let users = {};
let names = {};
let balances = {};
let history = [];
let currentAcc = "";

// Splash shows 2 seconds like Java code
setTimeout(() => { show('welcome'); }, 2000);

function show(id){
  ['splash','welcome','register','login','dash'].forEach(s => {
    document.getElementById(s).classList.add('hidden');
  });
  document.getElementById(id).classList.remove('hidden');
}

function register(){
  let name = document.getElementById('regName').value;
  let acc = document.getElementById('regAcc').value;
  let pin = document.getElementById('regPin').value;
  let amt = document.getElementById('regAmt').value;

  if(!name || !acc || !pin || !amt){
    alert("Please Fill All Fields!");
    return;
  }
  if(users[acc]){
    alert("Account Already Exists!");
    return;
  }
  users[acc] = pin;
  names[acc] = name;
  balances[acc] = Number(amt);
  history.push("Account " + acc + " Created with Rs. " + amt);
  alert("Account Created! Now Login with Acc: " + acc);
  show('login');
}

function login(){
  let acc = document.getElementById('loginAcc').value;
  let pin = document.getElementById('loginPin').value;

  if(users[acc] && users[acc] === pin){
    currentAcc = acc;
    document.getElementById('welcomeLabel').innerText = "Hello, " + names[acc];
    document.getElementById('dashName').innerText = "Account No: " + acc + " | Name: " + names[acc];
    updateBal();
    show('dash');
  } else {
    alert("Wrong Account No or PIN!\nFirst Create Account");
  }
}

function updateBal(){
  document.getElementById('dashBal').innerText = "Balance: Rs. " + balances[currentAcc];
}

function deposit(){
  let amt = Number(document.getElementById('amtField').value);
  if(!amt || amt <= 0){ alert("Enter Valid Amount!"); return; }
  balances[currentAcc] += amt;
  history.push("Deposited Rs. " + amt + " to " + currentAcc);
  updateBal();
  document.getElementById('msg').innerText = "Deposited Rs. " + amt + " Successfully!";
}

function withdraw(){
  let amt = Number(document.getElementById('amtField').value);
  if(amt > balances[currentAcc]){ alert("Not Enough Balance!"); return; }
  balances[currentAcc] -= amt;
  history.push("Withdrawn Rs. " + amt + " from " + currentAcc);
  updateBal();
  document.getElementById('msg').innerText = "Withdrawn Rs. " + amt + " Successfully!";
}

function checkBal(){
  updateBal();
}

function statement(){
  let msg = "MINI STATEMENT\n\n" + history.join("\n");
  if(history.length === 0) msg += "No Transactions Yet";
  alert(msg);
}