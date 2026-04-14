document.addEventListener('DOMContentLoaded', () => {
    let cart = [];

    function addToCart(productName, price, button) {
        const quantityInput = button.previousElementSibling;
        const quantity = parseInt(quantityInput.value);
        
        if (isNaN(quantity) || quantity < 1) {
            alert("Please enter a valid quantity");
            return;
        }

        const existingItem = cart.find(item => item.name === productName);
        
        if (existingItem) {
            existingItem.quantity += quantity;
        } else {
            cart.push({ name: productName, price: price, quantity: quantity });
        }
        
        updateCart();
        alert(`Added ${quantity} x ${productName} to cart`);
    }

    function updateCart() {
        document.getElementById('cart-count').textContent = cart.reduce((sum, item) => sum + item.quantity, 0);
        
        const cartItems = document.getElementById('cart-items');
        cartItems.innerHTML = '';
        
        cart.forEach(item => {
            const li = document.createElement('li');
            li.className = 'cart-item';
            li.innerHTML = `
                <span>${item.name} x${item.quantity}</span>
                <span>$${(item.price * item.quantity).toFixed(2)}</span>
            `;
            cartItems.appendChild(li);
        });
        
        const total = cart.reduce((sum, item) => sum + (item.price * item.quantity), 0).toFixed(2);
        document.getElementById('cart-total').textContent = total;
    }

    function toggleCart() {
        document.getElementById('cartModal').style.display = 
            document.getElementById('cartModal').style.display === 'block' ? 'none' : 'block';
    }

    function checkout() {
        if (cart.length === 0) {
            alert('Your cart is empty!');
            return;
        }
        
        alert(`Thank you for your purchase!\nTotal amount: $${cart.reduce((sum, item) => sum + (item.price * item.quantity), 0).toFixed(2)}`);
        cart = [];
        updateCart();
        toggleCart();
    }

    // Expose functions to global scope for HTML onclick
    window.addToCart = addToCart;
    window.toggleCart = toggleCart;
    window.checkout = checkout;
});