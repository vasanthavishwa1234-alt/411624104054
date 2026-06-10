console.log("Hello")

const a = 20;
const b = 30;
console.log(a + b)

const str = "Vishnu";
console.log(str)

for(let i = 0; i < 5; i++) {
    console.log(i)
}
const arr = [];
arr[0] = 10;
console.log(arr[0])
arr.push(40);
console.log(arr)

arr.pop()
console.log(arr)

function add() {
    console.log("Function called")
};


const first=document.createElement("p")
first.innerHTML = "This is a new paragraph"
document.body.appendChild(first)
first.remove()