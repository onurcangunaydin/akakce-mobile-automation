Feature: Akakçe Ürün Arama ve Filtreleme

  Scenario: Kullanıcı Laptop arar, filtreler ve satıcıya gider
    Given uygulama açılır
    And kullanıcı üye olmadan devam eder
    When arama kutusuna "Laptop" yazılır
    And Filtrele butonuna tıklanır
    And 4K seçeneği seçilir
    And Ürünleri Gör butonuna tıklanır
    And En Yüksek Fiyat sıralaması seçilir
    And 10. ürüne tıklanır
    And Ürüne Git butonuna tıklanır
    Then Satıcıya Git butonu görüntülenir
