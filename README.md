# Demo: FontIcon estourando no iOS (Vaadin)

Este projeto demonstra um problema visual no Vaadin ao utilizar ícones baseados em fonte (FontIcon / Font Awesome) no iOS (iPhone/iPad). O objetivo é servir de repositório de reprodução mínima (MCVE) para abrir uma issue no Vaadin.

## Resumo do problema
- Ambiente afetado: iOS. Em navegadores desktop e Android o problema não ocorre.
- Sintoma: quando um FontIcon é usado diretamente dentro de componentes como Button ou em layouts (ex.: HorizontalLayout), o ícone “estoura” para fora do container, ocupando a tela inteira ou grande parte dela.
- Comportamento correto: quando o mesmo ícone é colocado dentro de um <span>, o tamanho e posicionamento ficam corretos.

## Reproduzir
O projeto possui três rotas que mostram o mesmo conjunto de ícones em contextos diferentes:

1) Buttons (rota "/" ou "/buttons")
   - Classe: com.example.application.views.ButtonView
   - Os ícones são usados como icon do componente Button.

2) Spans (rota "/spans")
   - Classe: com.example.application.views.SpanView
   - Os ícones são renderizados dentro de um elemento <span>.

3) Direct (rota "/direct")
   - Classe: com.example.application.views.DirectView
   - Os ícones são adicionados diretamente ao Layout.

## Ambiente onde foi observado
- iOS 16 e 17, Safari e Chrome.
