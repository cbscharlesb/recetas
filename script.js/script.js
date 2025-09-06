// Taxas de câmbio padrão
const defaultRates = {
    "USD": { "EUR": 0.9, "COP": 4000 },
    "EUR": { "USD": 1.1, "COP": 4500 },
    "COP": { "USD": 0.00025, "EUR": 0.00022 }
};

// Moedas disponíveis
const currencies = ["USD", "EUR", "COP"];

// Obter taxas do localStorage ou usar as padrão
let exchangeRates = JSON.parse(localStorage.getItem('currencyRates')) || JSON.parse(JSON.stringify(defaultRates));

// Elementos DOM
const conversionScreen = document.getElementById('conversion-screen');
const settingsScreen = document.getElementById('settings-screen');
const settingsBtn = document.getElementById('settings-btn');
const backBtn = document.getElementById('back-btn');
const amountInput = document.getElementById('amount');
const fromCurrencySelect = document.getElementById('from-currency');
const toCurrencySelect = document.getElementById('to-currency');
const convertBtn = document.getElementById('convert-btn');
const resultDiv = document.getElementById('result');
const amountError = document.getElementById('amount-error');
const ratesList = document.getElementById('rates-list');
const saveRatesBtn = document.getElementById('save-rates-btn');
const resetRatesBtn = document.getElementById('reset-rates-btn');

// Inicializar a aplicação
function initApp() {
    // Preencher seletores de moedas
    populateCurrencySelects();
    
    // Definir valores padrão
    fromCurrencySelect.value = 'USD';
    toCurrencySelect.value = 'COP';
    
    // Gerar lista de taxas editável
    renderRatesList();
    
    // Configurar event listeners
    setupEventListeners();
    
    // Realizar uma conversão inicial
    convertCurrency();
}

// Preencher os selects de moedas
function populateCurrencySelects() {
    // Limpar selects existentes
    fromCurrencySelect.innerHTML = '';
    toCurrencySelect.innerHTML = '';
    
    // Adicionar opções para cada moeda
    currencies.forEach(currency => {
        fromCurrencySelect.innerHTML += `<option value="${currency}">${currency}</option>`;
        toCurrencySelect.innerHTML += `<option value="${currency}">${currency}</option>`;
    });
}

// Configurar event listeners
function setupEventListeners() {
    settingsBtn.addEventListener('click', showSettingsScreen);
    backBtn.addEventListener('click', showConversionScreen);
    convertBtn.addEventListener('click', convertCurrency);
    saveRatesBtn.addEventListener('click', saveRates);
    resetRatesBtn.addEventListener('click', resetRates);
}

// Mostrar tela de configuração
function showSettingsScreen() {
    conversionScreen.style.display = 'none';
    settingsScreen.style.display = 'block';
    renderRatesList();
}

// Mostrar tela de conversão
function showConversionScreen() {
    settingsScreen.style.display = 'none';
    conversionScreen.style.display = 'block';
}

// Renderizar lista de taxas editável
function renderRatesList() {
    ratesList.innerHTML = '';
    
    for (const fromCurrency in exchangeRates) {
        for (const toCurrency in exchangeRates[fromCurrency]) {
            const rateItem = document.createElement('div');
            rateItem.className = 'rate-item';
            
            rateItem.innerHTML = `
                <div class="rate-info">${fromCurrency} → ${toCurrency}</div>
                <input type="number" step="0.00001" class="rate-value" 
                       value="${exchangeRates[fromCurrency][toCurrency]}" 
                       data-from="${fromCurrency}" data-to="${toCurrency}">
            `;
            
            ratesList.appendChild(rateItem);
        }
    }
}

// Converter moeda
function convertCurrency() {
    // Reiniciar mensagens de erro
    amountError.textContent = '';
    resultDiv.textContent = '';
    
    // Validações
    const amount = parseFloat(amountInput.value);
    const fromCurrency = fromCurrencySelect.value;
    const toCurrency = toCurrencySelect.value;
    
    if (!amount || amount <= 0) {
        amountError.textContent = '⚠️ O valor não pode estar vazio nem ser negativo';
        return;
    }
    
    if (fromCurrency === toCurrency) {
        resultDiv.textContent = '⚠️ A moeda de origem e destino não podem ser iguais';
        resultDiv.style.color = '#e74c3c';
        return;
    }
    
    // Verificar se a taxa de conversão existe
    if (!exchangeRates[fromCurrency] || !exchangeRates[fromCurrency][toCurrency]) {
        resultDiv.textContent = '⚠️ Taxa de conversão não disponível';
        resultDiv.style.color = '#e74c3c';
        return;
    }
    
    // Realizar conversão
    const rate = exchangeRates[fromCurrency][toCurrency];
    const result = amount * rate;
    
    // Formatar resultado
    const formattedResult = result.toLocaleString('pt-BR', {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });
    
    // Mostrar resultado
    resultDiv.textContent = `${amount} ${fromCurrency} = ${formattedResult} ${toCurrency}`;
    resultDiv.style.color = '#2c3e50';
}

// Salvar taxas modificadas
function saveRates() {
    const rateInputs = document.querySelectorAll('.rate-value');
    
    rateInputs.forEach(input => {
        const fromCurrency = input.dataset.from;
        const toCurrency = input.dataset.to;
        const newValue = parseFloat(input.value);
        
        if (!isNaN(newValue) && newValue > 0) {
            // Garantir que o objeto existe
            if (!exchangeRates[fromCurrency]) {
                exchangeRates[fromCurrency] = {};
            }
            exchangeRates[fromCurrency][toCurrency] = newValue;
        }
    });
    
    // Salvar no localStorage
    localStorage.setItem('currencyRates', JSON.stringify(exchangeRates));
    
    // Mostrar mensagem de sucesso
    alert('✅ Taxas salvas com sucesso');
}

// Restaurar taxas para valores padrão
function resetRates() {
    if (confirm('Tem certeza de que deseja restaurar as taxas para os valores padrão?')) {
        exchangeRates = JSON.parse(JSON.stringify(defaultRates));
        localStorage.setItem('currencyRates', JSON.stringify(exchangeRates));
        renderRatesList();
        alert('✅ Taxas restauradas com sucesso');
    }
}

// Inicializar a aplicação quando o DOM estiver pronto
document.addEventListener('DOMContentLoaded', initApp);