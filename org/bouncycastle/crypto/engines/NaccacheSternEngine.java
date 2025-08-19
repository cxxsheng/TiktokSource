package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.Vector;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.NaccacheSternKeyParameters;
import org.bouncycastle.crypto.params.NaccacheSternPrivateKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public class NaccacheSternEngine implements AsymmetricBlockCipher {
    public boolean debug;
    public boolean forEncryption;
    public NaccacheSternKeyParameters key;
    public Vector[] lookup;
    public static BigInteger ZERO = BigInteger.valueOf(0);
    public static BigInteger ONE = BigInteger.valueOf(1);

    public static BigInteger chineseRemainder(Vector vector, Vector vector2) {
        BigInteger bigIntegerAdd = ZERO;
        BigInteger bigIntegerMultiply = ONE;
        for (int i = 0; i < vector2.size(); i++) {
            bigIntegerMultiply = bigIntegerMultiply.multiply((BigInteger) vector2.elementAt(i));
        }
        for (int i2 = 0; i2 < vector2.size(); i2++) {
            BigInteger bigInteger = (BigInteger) vector2.elementAt(i2);
            BigInteger bigIntegerDivide = bigIntegerMultiply.divide(bigInteger);
            bigIntegerAdd = bigIntegerAdd.add(bigIntegerDivide.multiply(bigIntegerDivide.modInverse(bigInteger)).multiply((BigInteger) vector.elementAt(i2)));
        }
        return bigIntegerAdd.mod(bigIntegerMultiply);
    }

    public byte[] addCryptedBlocks(byte[] bArr, byte[] bArr2) throws InvalidCipherTextException {
        if (this.forEncryption) {
            if (bArr.length > getOutputBlockSize() || bArr2.length > getOutputBlockSize()) {
                throw new InvalidCipherTextException("BlockLength too large for simple addition.\n");
            }
        } else if (bArr.length > getInputBlockSize() || bArr2.length > getInputBlockSize()) {
            throw new InvalidCipherTextException("BlockLength too large for simple addition.\n");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        BigInteger bigInteger2 = new BigInteger(1, bArr2);
        BigInteger bigIntegerMod = bigInteger.multiply(bigInteger2).mod(this.key.getModulus());
        if (this.debug) {
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c(m1) as BigInteger:....... ");
            sb.append(bigInteger);
            printStream.println(StringBuilderCache.release(sb));
            PrintStream printStream2 = System.out;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("c(m2) as BigInteger:....... ");
            sb2.append(bigInteger2);
            printStream2.println(StringBuilderCache.release(sb2));
            PrintStream printStream3 = System.out;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("c(m1)*c(m2)%n = c(m1+m2)%n: ");
            sb3.append(bigIntegerMod);
            printStream3.println(StringBuilderCache.release(sb3));
        }
        byte[] byteArray = this.key.getModulus().toByteArray();
        Arrays.fill(byteArray, (byte) 0);
        System.arraycopy(bigIntegerMod.toByteArray(), 0, byteArray, byteArray.length - bigIntegerMod.toByteArray().length, bigIntegerMod.toByteArray().length);
        return byteArray;
    }

    public byte[] encrypt(BigInteger bigInteger) {
        byte[] byteArray = this.key.getModulus().toByteArray();
        Arrays.fill(byteArray, (byte) 0);
        byte[] byteArray2 = this.key.getG().modPow(bigInteger, this.key.getModulus()).toByteArray();
        System.arraycopy(byteArray2, 0, byteArray, byteArray.length - byteArray2.length, byteArray2.length);
        if (this.debug) {
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Encrypted value is:  ");
            sb.append(new BigInteger(byteArray));
            printStream.println(StringBuilderCache.release(sb));
        }
        return byteArray;
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        return this.forEncryption ? ((this.key.getLowerSigmaBound() + 7) / 8) - 1 : this.key.getModulus().toByteArray().length;
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        return this.forEncryption ? this.key.getModulus().toByteArray().length : ((this.key.getLowerSigmaBound() + 7) / 8) - 1;
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        this.forEncryption = z;
        if (cipherParameters instanceof ParametersWithRandom) {
            cipherParameters = ((ParametersWithRandom) cipherParameters).getParameters();
        }
        this.key = (NaccacheSternKeyParameters) cipherParameters;
        if (this.forEncryption) {
            return;
        }
        if (this.debug) {
            System.out.println("Constructing lookup Array");
        }
        NaccacheSternPrivateKeyParameters naccacheSternPrivateKeyParameters = (NaccacheSternPrivateKeyParameters) this.key;
        Vector smallPrimes = naccacheSternPrivateKeyParameters.getSmallPrimes();
        this.lookup = new Vector[smallPrimes.size()];
        for (int i = 0; i < smallPrimes.size(); i++) {
            BigInteger bigInteger = (BigInteger) smallPrimes.elementAt(i);
            int iIntValue = bigInteger.intValue();
            this.lookup[i] = new Vector();
            this.lookup[i].addElement(ONE);
            if (this.debug) {
                PrintStream printStream = System.out;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Constructing lookup ArrayList for ");
                sb.append(iIntValue);
                printStream.println(StringBuilderCache.release(sb));
            }
            BigInteger bigIntegerAdd = ZERO;
            for (int i2 = 1; i2 < iIntValue; i2++) {
                bigIntegerAdd = bigIntegerAdd.add(naccacheSternPrivateKeyParameters.getPhi_n());
                this.lookup[i].addElement(naccacheSternPrivateKeyParameters.getG().modPow(bigIntegerAdd.divide(bigInteger), naccacheSternPrivateKeyParameters.getModulus()));
            }
        }
    }

    @Override // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        if (this.key == null) {
            throw new IllegalStateException("NaccacheStern engine not initialised");
        }
        if (i2 > getInputBlockSize() + 1) {
            throw new DataLengthException("input too large for Naccache-Stern cipher.\n");
        }
        if (!this.forEncryption && i2 < getInputBlockSize()) {
            throw new InvalidCipherTextException("BlockLength does not match modulus for Naccache-Stern cipher.\n");
        }
        if (i != 0 || i2 != bArr.length) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            bArr = bArr2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (this.debug) {
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input as BigInteger: ");
            sb.append(bigInteger);
            printStream.println(StringBuilderCache.release(sb));
        }
        if (this.forEncryption) {
            return encrypt(bigInteger);
        }
        Vector vector = new Vector();
        NaccacheSternPrivateKeyParameters naccacheSternPrivateKeyParameters = (NaccacheSternPrivateKeyParameters) this.key;
        Vector smallPrimes = naccacheSternPrivateKeyParameters.getSmallPrimes();
        for (int i3 = 0; i3 < smallPrimes.size(); i3++) {
            BigInteger bigIntegerModPow = bigInteger.modPow(naccacheSternPrivateKeyParameters.getPhi_n().divide((BigInteger) smallPrimes.elementAt(i3)), naccacheSternPrivateKeyParameters.getModulus());
            Vector vector2 = this.lookup[i3];
            if (vector2.size() != ((BigInteger) smallPrimes.elementAt(i3)).intValue()) {
                if (this.debug) {
                    PrintStream printStream2 = System.out;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Prime is ");
                    sb2.append(smallPrimes.elementAt(i3));
                    sb2.append(", lookup table has size ");
                    sb2.append(vector2.size());
                    printStream2.println(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error in lookup Array for ");
                sb3.append(((BigInteger) smallPrimes.elementAt(i3)).intValue());
                sb3.append(": Size mismatch. Expected ArrayList with length ");
                sb3.append(((BigInteger) smallPrimes.elementAt(i3)).intValue());
                sb3.append(" but found ArrayList of length ");
                sb3.append(this.lookup[i3].size());
                throw new InvalidCipherTextException(StringBuilderCache.release(sb3));
            }
            int iIndexOf = vector2.indexOf(bigIntegerModPow);
            if (iIndexOf == -1) {
                if (this.debug) {
                    PrintStream printStream3 = System.out;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Actual prime is ");
                    sb4.append(smallPrimes.elementAt(i3));
                    printStream3.println(StringBuilderCache.release(sb4));
                    PrintStream printStream4 = System.out;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Decrypted value is ");
                    sb5.append(bigIntegerModPow);
                    printStream4.println(StringBuilderCache.release(sb5));
                    PrintStream printStream5 = System.out;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("LookupList for ");
                    sb6.append(smallPrimes.elementAt(i3));
                    sb6.append(" with size ");
                    sb6.append(this.lookup[i3].size());
                    sb6.append(" is: ");
                    printStream5.println(StringBuilderCache.release(sb6));
                    for (int i4 = 0; i4 < this.lookup[i3].size(); i4++) {
                        System.out.println(this.lookup[i3].elementAt(i4));
                    }
                }
                throw new InvalidCipherTextException("Lookup failed");
            }
            vector.addElement(BigInteger.valueOf(iIndexOf));
        }
        return chineseRemainder(vector, smallPrimes).toByteArray();
    }

    public byte[] processData(byte[] bArr) throws InvalidCipherTextException {
        byte[] bArrProcessBlock;
        if (this.debug) {
            System.out.println();
        }
        if (bArr.length <= getInputBlockSize()) {
            if (this.debug) {
                System.out.println("data size is less then input block size, processing directly");
            }
            return processBlock(bArr, 0, bArr.length);
        }
        int inputBlockSize = getInputBlockSize();
        int outputBlockSize = getOutputBlockSize();
        if (this.debug) {
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Input blocksize is:  ");
            sb.append(inputBlockSize);
            sb.append(" bytes");
            printStream.println(StringBuilderCache.release(sb));
            PrintStream printStream2 = System.out;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Output blocksize is: ");
            sb2.append(outputBlockSize);
            sb2.append(" bytes");
            printStream2.println(StringBuilderCache.release(sb2));
            PrintStream printStream3 = System.out;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Data has length:.... ");
            sb3.append(bArr.length);
            sb3.append(" bytes");
            printStream3.println(StringBuilderCache.release(sb3));
        }
        byte[] bArr2 = new byte[((bArr.length / inputBlockSize) + 1) * outputBlockSize];
        int length = 0;
        int length2 = 0;
        while (length < bArr.length) {
            int i = length + inputBlockSize;
            if (i < bArr.length) {
                bArrProcessBlock = processBlock(bArr, length, inputBlockSize);
                length = i;
            } else {
                bArrProcessBlock = processBlock(bArr, length, bArr.length - length);
                length += bArr.length - length;
            }
            if (this.debug) {
                PrintStream printStream4 = System.out;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("new datapos is ");
                sb4.append(length);
                printStream4.println(StringBuilderCache.release(sb4));
            }
            if (bArrProcessBlock == null) {
                if (this.debug) {
                    System.out.println("cipher returned null");
                }
                throw new InvalidCipherTextException("cipher returned null");
            }
            System.arraycopy(bArrProcessBlock, 0, bArr2, length2, bArrProcessBlock.length);
            length2 += bArrProcessBlock.length;
        }
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length2);
        if (this.debug) {
            PrintStream printStream5 = System.out;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("returning ");
            sb5.append(length2);
            sb5.append(" bytes");
            printStream5.println(StringBuilderCache.release(sb5));
        }
        return bArr3;
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }
}
