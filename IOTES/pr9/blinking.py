import time
import RPi.GPIO as GPIO 

myled=[20, 21, 22, 23, 24, 25, 26, 27]

GPIO.setmode(GPIO.BCM)
for pin in myled:
	GPIO.setup(pin, GPIO.OUT)
	GPIO.output(pin, GPIO.HIGH)

try:			
	while True:
		for pin in myled:
			GPIO.output(pin, GPIO.HIGH)
			time.sleep(0.5)
			GPIO.output(pin, GPIO.LOW)
			time.sleep(0.5)
					
except KeyboardInterrupt:
    print("Program Closed")

finally:
    GPIO.cleanup()