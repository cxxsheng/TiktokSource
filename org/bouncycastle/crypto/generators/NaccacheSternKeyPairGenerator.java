package org.bouncycastle.crypto.generators;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Vector;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.NaccacheSternKeyGenerationParameters;
import org.bouncycastle.crypto.params.NaccacheSternKeyParameters;
import org.bouncycastle.crypto.params.NaccacheSternPrivateKeyParameters;
import org.bouncycastle.util.BigIntegers;

/* loaded from: classes41.dex */
public class NaccacheSternKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    public NaccacheSternKeyGenerationParameters param;
    public static int[] smallPrimes = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, NitaOptAB.OPEN_ALL, 131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 239, 241, 251, 257, 263, 269, 271, 277, 281, 283, 293, 307, 311, 313, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, 401, 409, 419, 421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 557};
    public static final BigInteger ONE = BigInteger.valueOf(1);

    public static Vector findFirstPrimes(int i) {
        Vector vector = new Vector(i);
        for (int i2 = 0; i2 != i; i2++) {
            vector.addElement(BigInteger.valueOf(smallPrimes[i2]));
        }
        return vector;
    }

    public static BigInteger generatePrime(int i, int i2, SecureRandom secureRandom) {
        BigInteger bigIntegerCreateRandomPrime;
        do {
            bigIntegerCreateRandomPrime = BigIntegers.createRandomPrime(i, i2, secureRandom);
        } while (bigIntegerCreateRandomPrime.bitLength() != i);
        return bigIntegerCreateRandomPrime;
    }

    public static int getInt(SecureRandom secureRandom, int i) {
        int iNextInt;
        int i2;
        if (((-i) & i) == i) {
            return (int) ((i * (secureRandom.nextInt() & UserPublishActiveness.INVALID_VALUE)) >> 31);
        }
        do {
            iNextInt = secureRandom.nextInt() & UserPublishActiveness.INVALID_VALUE;
            i2 = iNextInt % i;
        } while ((iNextInt - i2) + (i - 1) < 0);
        return i2;
    }

    public static Vector permuteList(Vector vector, SecureRandom secureRandom) {
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        for (int i = 0; i < vector.size(); i++) {
            vector3.addElement(vector.elementAt(i));
        }
        vector2.addElement(vector3.elementAt(0));
        while (true) {
            vector3.removeElementAt(0);
            if (vector3.size() == 0) {
                return vector2;
            }
            vector2.insertElementAt(vector3.elementAt(0), getInt(secureRandom, vector2.size() + 1));
        }
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        BigInteger bigIntegerGeneratePrime;
        BigInteger bigIntegerAdd;
        BigInteger bigIntegerGeneratePrime2;
        BigInteger bigInteger;
        BigInteger bigIntegerAdd2;
        BigInteger bigIntegerMod;
        PrintStream printStream;
        StringBuilder sb;
        String str;
        BigInteger bigIntegerCreateRandomPrime;
        int strength = this.param.getStrength();
        SecureRandom random = this.param.getRandom();
        int certainty = this.param.getCertainty();
        boolean zIsDebug = this.param.isDebug();
        if (zIsDebug) {
            PrintStream printStream2 = System.out;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Fetching first ");
            sb2.append(this.param.getCntSmallPrimes());
            sb2.append(" primes.");
            printStream2.println(StringBuilderCache.release(sb2));
        }
        Vector vectorPermuteList = permuteList(findFirstPrimes(this.param.getCntSmallPrimes()), random);
        BigInteger bigIntegerMultiply = ONE;
        BigInteger bigIntegerMultiply2 = bigIntegerMultiply;
        for (int i = 0; i < vectorPermuteList.size() / 2; i++) {
            bigIntegerMultiply2 = bigIntegerMultiply2.multiply((BigInteger) vectorPermuteList.elementAt(i));
        }
        for (int size = vectorPermuteList.size() / 2; size < vectorPermuteList.size(); size++) {
            bigIntegerMultiply = bigIntegerMultiply.multiply((BigInteger) vectorPermuteList.elementAt(size));
        }
        BigInteger bigIntegerMultiply3 = bigIntegerMultiply2.multiply(bigIntegerMultiply);
        int iBitLength = (((strength - bigIntegerMultiply3.bitLength()) - 48) / 2) + 1;
        BigInteger bigIntegerGeneratePrime3 = generatePrime(iBitLength, certainty, random);
        BigInteger bigIntegerGeneratePrime4 = generatePrime(iBitLength, certainty, random);
        if (zIsDebug) {
            System.out.println("generating p and q");
        }
        BigInteger bigIntegerShiftLeft = bigIntegerGeneratePrime3.multiply(bigIntegerMultiply2).shiftLeft(1);
        BigInteger bigIntegerShiftLeft2 = bigIntegerGeneratePrime4.multiply(bigIntegerMultiply).shiftLeft(1);
        long j = 0;
        while (true) {
            j++;
            bigIntegerGeneratePrime = generatePrime(24, certainty, random);
            bigIntegerAdd = bigIntegerGeneratePrime.multiply(bigIntegerShiftLeft).add(ONE);
            if (bigIntegerAdd.isProbablePrime(certainty)) {
                do {
                    do {
                        bigIntegerGeneratePrime2 = generatePrime(24, certainty, random);
                    } while (bigIntegerGeneratePrime.equals(bigIntegerGeneratePrime2));
                    BigInteger bigIntegerMultiply4 = bigIntegerGeneratePrime2.multiply(bigIntegerShiftLeft2);
                    bigInteger = ONE;
                    bigIntegerAdd2 = bigIntegerMultiply4.add(bigInteger);
                } while (!bigIntegerAdd2.isProbablePrime(certainty));
                if (!bigIntegerMultiply3.gcd(bigIntegerGeneratePrime.multiply(bigIntegerGeneratePrime2)).equals(bigInteger)) {
                    continue;
                } else {
                    if (bigIntegerAdd.multiply(bigIntegerAdd2).bitLength() >= strength) {
                        break;
                    }
                    if (zIsDebug) {
                        PrintStream printStream3 = System.out;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("key size too small. Should be ");
                        sb3.append(strength);
                        sb3.append(" but is actually ");
                        sb3.append(bigIntegerAdd.multiply(bigIntegerAdd2).bitLength());
                        printStream3.println(StringBuilderCache.release(sb3));
                    }
                }
            }
        }
        if (zIsDebug) {
            PrintStream printStream4 = System.out;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("needed ");
            sb4.append(j);
            sb4.append(" tries to generate p and q.");
            printStream4.println(StringBuilderCache.release(sb4));
        }
        BigInteger bigIntegerMultiply5 = bigIntegerAdd.multiply(bigIntegerAdd2);
        BigInteger bigIntegerMultiply6 = bigIntegerAdd.subtract(bigInteger).multiply(bigIntegerAdd2.subtract(bigInteger));
        if (zIsDebug) {
            System.out.println("generating g");
        }
        long j2 = 0;
        while (true) {
            Vector vector = new Vector();
            for (int i2 = 0; i2 != vectorPermuteList.size(); i2++) {
                BigInteger bigIntegerDivide = bigIntegerMultiply6.divide((BigInteger) vectorPermuteList.elementAt(i2));
                do {
                    j2++;
                    bigIntegerCreateRandomPrime = BigIntegers.createRandomPrime(strength, certainty, random);
                } while (bigIntegerCreateRandomPrime.modPow(bigIntegerDivide, bigIntegerMultiply5).equals(ONE));
                vector.addElement(bigIntegerCreateRandomPrime);
            }
            bigIntegerMod = ONE;
            for (int i3 = 0; i3 < vectorPermuteList.size(); i3++) {
                bigIntegerMod = bigIntegerMod.multiply(((BigInteger) vector.elementAt(i3)).modPow(bigIntegerMultiply3.divide((BigInteger) vectorPermuteList.elementAt(i3)), bigIntegerMultiply5)).mod(bigIntegerMultiply5);
            }
            int i4 = 0;
            while (true) {
                if (i4 >= vectorPermuteList.size()) {
                    BigInteger bigIntegerModPow = bigIntegerMod.modPow(bigIntegerMultiply6.divide(BigInteger.valueOf(4L)), bigIntegerMultiply5);
                    BigInteger bigInteger2 = ONE;
                    if (!bigIntegerModPow.equals(bigInteger2)) {
                        if (!bigIntegerMod.modPow(bigIntegerMultiply6.divide(bigIntegerGeneratePrime), bigIntegerMultiply5).equals(bigInteger2)) {
                            if (!bigIntegerMod.modPow(bigIntegerMultiply6.divide(bigIntegerGeneratePrime2), bigIntegerMultiply5).equals(bigInteger2)) {
                                if (!bigIntegerMod.modPow(bigIntegerMultiply6.divide(bigIntegerGeneratePrime3), bigIntegerMultiply5).equals(bigInteger2)) {
                                    if (!bigIntegerMod.modPow(bigIntegerMultiply6.divide(bigIntegerGeneratePrime4), bigIntegerMultiply5).equals(bigInteger2)) {
                                        break;
                                    }
                                    if (zIsDebug) {
                                        PrintStream printStream5 = System.out;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("g has order phi(n)/b\n g: ");
                                        sb5.append(bigIntegerMod);
                                        printStream5.println(StringBuilderCache.release(sb5));
                                    }
                                } else if (zIsDebug) {
                                    PrintStream printStream6 = System.out;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("g has order phi(n)/a\n g: ");
                                    sb6.append(bigIntegerMod);
                                    printStream6.println(StringBuilderCache.release(sb6));
                                }
                            } else if (zIsDebug) {
                                printStream = System.out;
                                sb = StringBuilderCache.get();
                                str = "g has order phi(n)/q'\n g: ";
                                sb.append(str);
                                sb.append(bigIntegerMod);
                                printStream.println(StringBuilderCache.release(sb));
                            }
                        } else if (zIsDebug) {
                            printStream = System.out;
                            sb = StringBuilderCache.get();
                            str = "g has order phi(n)/p'\n g: ";
                            sb.append(str);
                            sb.append(bigIntegerMod);
                            printStream.println(StringBuilderCache.release(sb));
                        }
                    } else if (zIsDebug) {
                        printStream = System.out;
                        sb = StringBuilderCache.get();
                        str = "g has order phi(n)/4\n g:";
                        sb.append(str);
                        sb.append(bigIntegerMod);
                        printStream.println(StringBuilderCache.release(sb));
                    }
                } else if (!bigIntegerMod.modPow(bigIntegerMultiply6.divide((BigInteger) vectorPermuteList.elementAt(i4)), bigIntegerMultiply5).equals(ONE)) {
                    i4++;
                } else if (zIsDebug) {
                    PrintStream printStream7 = System.out;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("g has order phi(n)/");
                    sb7.append(vectorPermuteList.elementAt(i4));
                    sb7.append("\n g: ");
                    sb7.append(bigIntegerMod);
                    printStream7.println(StringBuilderCache.release(sb7));
                }
            }
        }
        if (zIsDebug) {
            PrintStream printStream8 = System.out;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("needed ");
            sb8.append(j2);
            sb8.append(" tries to generate g");
            printStream8.println(StringBuilderCache.release(sb8));
            System.out.println();
            System.out.println("found new NaccacheStern cipher variables:");
            PrintStream printStream9 = System.out;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("smallPrimes: ");
            sb9.append(vectorPermuteList);
            printStream9.println(StringBuilderCache.release(sb9));
            PrintStream printStream10 = System.out;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("sigma:...... ");
            sb10.append(bigIntegerMultiply3);
            sb10.append(" (");
            sb10.append(bigIntegerMultiply3.bitLength());
            sb10.append(" bits)");
            printStream10.println(StringBuilderCache.release(sb10));
            PrintStream printStream11 = System.out;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("a:.......... ");
            sb11.append(bigIntegerGeneratePrime3);
            printStream11.println(StringBuilderCache.release(sb11));
            PrintStream printStream12 = System.out;
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("b:.......... ");
            sb12.append(bigIntegerGeneratePrime4);
            printStream12.println(StringBuilderCache.release(sb12));
            PrintStream printStream13 = System.out;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("p':......... ");
            sb13.append(bigIntegerGeneratePrime);
            printStream13.println(StringBuilderCache.release(sb13));
            PrintStream printStream14 = System.out;
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("q':......... ");
            sb14.append(bigIntegerGeneratePrime2);
            printStream14.println(StringBuilderCache.release(sb14));
            PrintStream printStream15 = System.out;
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("p:.......... ");
            sb15.append(bigIntegerAdd);
            printStream15.println(StringBuilderCache.release(sb15));
            PrintStream printStream16 = System.out;
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("q:.......... ");
            sb16.append(bigIntegerAdd2);
            printStream16.println(StringBuilderCache.release(sb16));
            PrintStream printStream17 = System.out;
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("n:.......... ");
            sb17.append(bigIntegerMultiply5);
            printStream17.println(StringBuilderCache.release(sb17));
            PrintStream printStream18 = System.out;
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append("phi(n):..... ");
            sb18.append(bigIntegerMultiply6);
            printStream18.println(StringBuilderCache.release(sb18));
            PrintStream printStream19 = System.out;
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append("g:.......... ");
            sb19.append(bigIntegerMod);
            printStream19.println(StringBuilderCache.release(sb19));
            System.out.println();
        }
        return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) new NaccacheSternKeyParameters(false, bigIntegerMod, bigIntegerMultiply5, bigIntegerMultiply3.bitLength()), (AsymmetricKeyParameter) new NaccacheSternPrivateKeyParameters(bigIntegerMod, bigIntegerMultiply5, bigIntegerMultiply3.bitLength(), vectorPermuteList, bigIntegerMultiply6));
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        this.param = (NaccacheSternKeyGenerationParameters) keyGenerationParameters;
    }
}
