package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;

/* loaded from: classes41.dex */
public class RC4Engine implements StreamCipher {
    public byte[] engineState;
    public byte[] workingKey;
    public int x;
    public int y;

    private void setKey(byte[] bArr) {
        this.workingKey = bArr;
        int i = 0;
        this.x = 0;
        this.y = 0;
        if (this.engineState == null) {
            this.engineState = new byte[256];
        }
        int i2 = 0;
        do {
            this.engineState[i2] = (byte) i2;
            i2++;
        } while (i2 < 256);
        int length = 0;
        int i3 = 0;
        do {
            int i4 = bArr[length] & 255;
            byte[] bArr2 = this.engineState;
            byte b = bArr2[i];
            i3 = (i4 + b + i3) & 255;
            bArr2[i] = bArr2[i3];
            bArr2[i3] = b;
            length = (length + 1) % bArr.length;
            i++;
        } while (i < 256);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "RC4";
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            this.workingKey = key;
            setKey(key);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid parameter passed to RC4 init - ");
            sb.append(cipherParameters.getClass().getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (this.x + 1) & 255;
            this.x = i5;
            byte[] bArr3 = this.engineState;
            byte b = bArr3[i5];
            int i6 = (this.y + b) & 255;
            this.y = i6;
            bArr3[i5] = bArr3[i6];
            bArr3[i6] = b;
            bArr2[i4 + i3] = (byte) (bArr3[(bArr3[i5] + b) & 255] ^ bArr[i4 + i]);
        }
        return i2;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        setKey(this.workingKey);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
        int i = (this.x + 1) & 255;
        this.x = i;
        byte[] bArr = this.engineState;
        byte b2 = bArr[i];
        int i2 = (this.y + b2) & 255;
        this.y = i2;
        bArr[i] = bArr[i2];
        bArr[i2] = b2;
        return (byte) (b ^ bArr[(bArr[i] + b2) & 255]);
    }
}
