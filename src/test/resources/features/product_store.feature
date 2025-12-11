Feature: Product - Store

  Scenario: Validación del precio de un producto
    Dado estoy en la página de la tienda
    Y me logueo con mi usuario "josecarrera@gmail.com" y clave "1234"
    Cuando navego a la categoria "Clothes" y subcategoria "Men"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito
    Y vuelvo a validar el calculo de precios en el carrito

  Scenario: Login con credenciales inválidas
  Dado estoy en la página de la tienda
  Y me logueo con mi usuario "usuario_invalido@test.com" y clave "clave_invalida"
  Entonces valido que no ingreso a la pagina principal

  Scenario: Navegar a categoria inexistente
  Dado estoy en la página de la tienda
  Y me logueo con mi usuario "josecarrera@gmail.com" y clave "1234"
  Cuando navego a la categoria "Autos" y subcategoria "Men"
  Entonces valido que no se puede continuar con la compra
