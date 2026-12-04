## 1. Per què s'atura l'execució al cap d'un temps?
Encara que els fils tinguin un bucle infinit, arriba un moment en què els 10 assistents decideixen reservar alhora. Com que només hi ha 5 places, s'omplen totes i la resta es queden esperant al wait(). Com que tots estan adormits esperant una plaça lliure, no queda ningú despert per cancel·lar i fer el notifyAll(), així que el programa es queda bloquejat per sempre.
## 2. Què passaria si en lloc d'una probabilitat 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats?
2.1 70% reservar - 30% cancel·lar:
    El programa es bloqueja molt més ràpid. Com que casi sempre intenten reservar i molt poques vegades cancel·lar, les 5 places s'omplen en un segon i els 10 assistents es queden clavats al wait() de seguida.
    Codi cambiat: if (rnd.nextFloat() < 0.7f)
    Sortida: 
    Assistent-2 ha fet una reserva. Places disponibles: 4
    Assistent-0 ha fet una reserva. Places disponibles: 3
    Assistent-4 ha fet una reserva. Places disponibles: 2
    Assistent-1 ha fet una reserva. Places disponibles: 1
    Assistent-8 ha fet una reserva. Places disponibles: 0
    Assistent-4 ha cancel·lat una reserva. Places disponibles: 1
    Assistent-3 ha fet una reserva. Places disponibles: 0

2.2 30% reservar - 70% cancel·lar:
    El programa no es para o triga moltíssim a fer-ho. Com que gairebé sempre intenten cancel·lar, les places es buiden molt ràpid i quasi mai s'arriba a 0 places disponibles. Per això ningú es queda esperant al wait() i veiem tot el temps missatges de "no ha pogut cancel·lar una reserva inexistent"
    Codi cambiat: if (rnd.nextFloat() < 0.3f)
    Sortida:
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
    Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
    Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
    Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
    Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
    Assistent-2 ha fet una reserva. Places disponibles: 4
    Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
    Assistent-7 ha fet una reserva. Places disponibles: 3
    Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
    ...


## 3. Per què creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
Perquè amb un número només sabríem quantes places estan ocupades, però no qui les té. Si no tinguéssim la llista per comprovar qui té reserva, qualsevol assistent que no hagués reservat abans podria cancel·lar una plaça que no és seva i desquadrar tot.