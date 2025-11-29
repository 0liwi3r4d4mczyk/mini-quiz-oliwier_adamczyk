# Mini Quiz – Autor Oliwier Adamczyk

## Opis projektu
Mini Quiz to mobilna aplikacja edukacyjna umożliwiająca użytkownikowi rozwiązanie prostego quizu wielokrotnego wyboru.  
Aplikacja pozwala rozpocząć quiz, odpowiadać na pytania, naliczać punkty oraz resetować wyniki.

Quiz składa się z 5 losowych pytań z tablicy wbudowanej w kod. Po każdym pytaniu wynik jest aktualizowany, a po zakończeniu quizu wyświetlany jest końcowy wynik.

---

## Funkcjonalności
- Rozpoczęcie quizu przyciskiem „ROZPOCZNIJ QUIZ”
- Wyświetlanie pytań oraz 3 możliwych odpowiedzi (A, B, C)
- Aktualizacja wyniku po każdym pytaniu
- Wyświetlenie końcowego wyniku po ostatnim pytaniu: „Koniec quizu! Twój wynik: X / 5”
- Resetowanie quizu przyciskiem „RESETUJ QUIZ”
- Pionowy, centralnie wyrównany układ elementów interfejsu z marginesami min. 10 px
- Tytuł z największym rozmiarem czcionki

---

## Uruchomienie
1. Sklonuj repozytorium:

   ```bash
   git clone https://github.com/0liwi3r4d4mczyk/mini-quiz-oliwier_adamczyk
   ```

2. Otwórz projekt w środowisku Android Studio.
3. Zbuduj projekt i uruchom w emulatorze lub na urządzeniu mobilnym.
4. Po uruchomieniu aplikacji kliknij „ROZPOCZNIJ QUIZ”, odpowiadaj na pytania, a wynik będzie aktualizowany w czasie rzeczywistym.
5. Po zakończeniu quizu kliknij „RESETUJ QUIZ”, aby rozpocząć ponownie.

---

## Zrzuty ekranu
1. Stan początkowy: wyświetla się tytuł, przycisk „ROZPOCZNIJ QUIZ” i wynik = 0.

![Stan początkowy](/screenshots/initial-state.png)

2. Przykładowe pytanie: pytanie z trzema przyciskami odpowiedzi A, B, C.

![Pytanie](/screenshots/question.png)

![Poprawna odpowiedz](/screenshots/after-correct-answer.png)

3. Wynik końcowy: komunikat „Koniec quizu! Twój wynik: X / 5”.

![Koniec quizu](/screenshots/final.png)