Feature: Search and Place the Order for Products

  Scenario: Search experience for product search in both home and offers pages
    Given User is on GreenKart landing page
    When User searched  with shortname "Tom" and extracted  actual name of product
    Then User searched  for "Tom" shortname in Offers page and extracted expected name of product
    And validate product name in Landing Page matches with the product name in Offers page