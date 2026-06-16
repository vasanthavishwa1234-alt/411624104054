const success = true;
    
    const promise = new Promise((resolve, reject) => {
    
});

/*promise.then((data) => {
    console.log(data);
});
    if(success){
        console.log("Done")
    }
    else{
        console.log("No")
    }
promise.then(res=>{console.log(res)})
.catch(err=>(console.log(err)))*/

promise.then(res=>{console.log(res)}).catch(err=>{console.log(err)})
console.log(1)
console.log(2)

function example() {
    console.log("Hello")
}
const examine = () => {
    const a = 1;
    const b = 2;
    console.log(a + b);
}

setTimeout(example, 3000);
setTimeout(examine, 3000);