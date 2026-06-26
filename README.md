# Wasm-plantilla


## Description
Una plantilla básica para proyectos de WebAssembly con TeaVM.

## Installation
El proyecto usa Maven para generar un war para fácil despliegue.

## Usage
Como su nombre indica. Para usar como plantilla.


## Roadmap
Sólo es una plantilla. Puede alcanzar cualquier objetivo..

## Integrate with your tools

- [ ] [Set up project integrations](https://git.ic.sgai.csic.es/25707045Z/wasm-plantilla/-/settings/integrations)

## Run configurations

Para abrir chome:
    start chrome "http://localhost:8080"

## Conversiones en wasm

Dirección	Tipo de Dato	¿Necesita conversión?	Función a usar  
JS -> Java (Parámetro)	int / double	NO	Se pasa directo 
JS -> Java (Parámetro)	String	SÍ	_jsToWasm(...)  
Java -> JS (Return)	int / double	NO	Se lee directo  
Java -> JS (Return)	String	SÍ	_wasmToJs(...)  

## License
  Apache License
                           Version 2.0, January 2004
                        http://www.apache.org/licenses/


