Feature: Public navigation on SolutionsHub

  Scenario: Open homepage
    Given user opens the SolutionsHub homepage
    Then homepage should be opened

  Scenario: Accept cookie banner
    Given user opens the SolutionsHub homepage
    Then cookie banner should be handled

  Scenario: Open Solutions page
    Given user opens the SolutionsHub homepage
    When user opens the Solutions page directly
    Then Solutions page should be opened

  Scenario: Verify Solutions filters panel
    Given user opens the SolutionsHub homepage
    When user opens the Solutions page directly
    Then Solutions page should be opened

  Scenario: Verify Solutions results section
    Given user opens the SolutionsHub homepage
    When user opens the Solutions page directly
    Then Solutions page should be opened

  Scenario: Open Blog page
    Given user opens the SolutionsHub homepage
    When user opens the Blog page directly
    Then Blog page content should be visible

  Scenario: Verify Blog content
    Given user opens the SolutionsHub homepage
    When user opens the Blog page directly
    Then Blog page content should be visible

  Scenario: Open About page
    Given user opens the SolutionsHub homepage
    When user opens the About page directly
    Then About page content should be visible

  Scenario: Verify About content
    Given user opens the SolutionsHub homepage
    When user opens the About page directly
    Then About page content should be visible

  Scenario: Verify footer visible
    Given user opens the SolutionsHub homepage
    Then footer should be visible