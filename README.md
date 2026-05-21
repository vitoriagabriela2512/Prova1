📱 Descrição do Projeto

O APP SPORT é um aplicativo Android desenvolvido em Java no Android Studio que estima a distância percorrida com base na quantidade de passos informada pelo usuário.

O aplicativo permite selecionar:

Tipo de passo:
Curto
Médio
Longo

Também é possível informar se a atividade foi uma corrida, aumentando automaticamente a distância estimada em 10%.

O projeto foi desenvolvido como atividade prática da disciplina de Desenvolvimento Mobile.

🚀 Funcionalidades

✅ Inserção da quantidade de passos

✅ Seleção do tamanho do passo

✅ Opção de corrida utilizando CheckBox

✅ Cálculo automático da distância percorrida

✅ Exibição do resultado na tela

✅ Botão para limpar os campos

✅ Interface intuitiva e organizada

🧮 Fórmula Utilizada
Distância Percorrida

Dist
a
ˆ
ncia=Passos×Tamanho do Passo

Tamanho médio do passo:
Curto = 0,5m
Médio = 0,7m
Longo = 1,0m
🏃 Ajuste para Corrida

Se a opção Corrida estiver marcada:

Dist
a
ˆ
ncia Final=Dist
a
ˆ
ncia×1.10

Ou seja:

✅ A distância aumenta em 10%.

📲 Exemplo de Simulação
Entrada
Passos: 2000
Tipo de passo: Médio
Corrida: Sim
Cálculo
Distância = 2000 × 0,7
Distância = 1400 metros

Corrida:
1400 × 1,10 = 1540 metros
Resultado
Corrida

Distância percorrida:
1540,00 metros
🖥️ Interface do Aplicativo
Componentes Utilizados
EditText
RadioButton
CheckBox
TextView
Button
ImageView
🎨 Design do Aplicativo

O aplicativo possui:

🎨 Fundo personalizado

🖼️ Imagens ilustrativas

📱 Interface simples e intuitiva

🔠 Fontes em tamanho médio

💜 Layout organizado para melhor usabilidade

🛠️ Tecnologias Utilizadas
Java
XML
Android Studio
Android SDK
📂 Estrutura do Projeto
APPSPORT/

│

├── app/

│   ├── java/br/ulbra/prova1/

│   │   └── MainActivity.java

│   │

│   ├── res/

│   │   ├── layout/

│   │   │   └── activity_main.xml

│   │   │

│   │   ├── drawable/

│   │   │   └── imagens do aplicativo

│   │   │

│   │   └── values/

│   │       └── strings.xml

│

├── AndroidManifest.xml

│

└── README.md
⚙️ Funcionamento do Sistema
O usuário informa a quantidade de passos
Seleciona o tamanho médio do passo
Marca se estava correndo
O sistema calcula automaticamente a distância
O resultado é exibido na tela
✅ Requisitos Funcionais

✔ Inserir quantidade de passos

✔ Selecionar tamanho do passo

✔ Calcular distância percorrida

✔ Aplicar aumento de 10% em corrida

✔ Exibir resultado formatado

✔ Limpar os campos

⚙️ Requisitos Não Funcionais

✔ Interface amigável

✔ Layout responsivo

✔ Fácil utilização

✔ Código organizado

✔ Compatível com Android 7.0+

▶️ Como Executar o Projeto
Requisitos
Android Studio
Java JDK
Emulador Android ou celular físico
Passos
Abra o Android Studio
Clique em:
Open Project
Selecione a pasta do projeto
Aguarde o Gradle sincronizar
Execute o aplicativo
👨‍💻 Autor

Desenvolvido por Vitória Gabriela Fernandes da Luz
