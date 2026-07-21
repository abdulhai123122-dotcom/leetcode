//#2618. Check if Object Instance of Class
/**
 * @param {any} obj
 * @param {any} classFunction
 * @return {boolean}
 */
var checkIfInstanceOf = function(obj, classFunction) {
    // If obj is null/undefined or classFunction is not a function/class, it cannot be an instance
    if (obj === null || obj === undefined || typeof classFunction !== 'function') {
        return false;
    }

    // Get the prototype of the current object
    let currentProto = Object.getPrototypeOf(obj);

    // Traverse up the prototype chain
    while (currentProto !== null) {
        if (currentProto === classFunction.prototype) {
            return true;
        }
        currentProto = Object.getPrototypeOf(currentProto);
    }

    return false;
};