package org.bouncycastle.pqc.crypto.lms;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.io.Streams;

/* loaded from: classes41.dex */
public class LMSSignature implements Encodable {
    public final LMOtsSignature otsSignature;
    public final LMSigParameters parameter;
    public final int q;
    public final byte[][] y;

    public LMSSignature(int i, LMOtsSignature lMOtsSignature, LMSigParameters lMSigParameters, byte[][] bArr) {
        this.q = i;
        this.otsSignature = lMOtsSignature;
        this.parameter = lMSigParameters;
        this.y = bArr;
    }

    public static LMSSignature getInstance(Object obj) throws IOException {
        if (obj instanceof LMSSignature) {
            return (LMSSignature) obj;
        }
        if (!(obj instanceof DataInputStream)) {
            if (obj instanceof byte[]) {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    return getInstance(dataInputStream);
                } finally {
                    dataInputStream.close();
                }
            }
            if (obj instanceof InputStream) {
                return getInstance(Streams.readAll((InputStream) obj));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot parse ");
            sb.append(obj);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        DataInputStream dataInputStream2 = (DataInputStream) obj;
        int i = dataInputStream2.readInt();
        LMOtsSignature lMOtsSignature = LMOtsSignature.getInstance(obj);
        LMSigParameters parametersForType = LMSigParameters.getParametersForType(dataInputStream2.readInt());
        int h = parametersForType.getH();
        byte[][] bArr = new byte[h][];
        for (int i2 = 0; i2 < h; i2++) {
            byte[] bArr2 = new byte[parametersForType.getM()];
            bArr[i2] = bArr2;
            dataInputStream2.readFully(bArr2);
        }
        return new LMSSignature(i, lMOtsSignature, parametersForType, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LMSSignature lMSSignature = (LMSSignature) obj;
        if (this.q != lMSSignature.q) {
            return false;
        }
        LMOtsSignature lMOtsSignature = this.otsSignature;
        if (lMOtsSignature != null) {
            if (!lMOtsSignature.equals(lMSSignature.otsSignature)) {
                return false;
            }
        } else if (lMSSignature.otsSignature != null) {
            return false;
        }
        LMSigParameters lMSigParameters = this.parameter;
        if (lMSigParameters != null) {
            if (!lMSigParameters.equals(lMSSignature.parameter)) {
                return false;
            }
        } else if (lMSSignature.parameter != null) {
            return false;
        }
        return Arrays.deepEquals(this.y, lMSSignature.y);
    }

    @Override // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
        Composer composerCompose = Composer.compose();
        composerCompose.u32str(this.q);
        composerCompose.bytes(this.otsSignature.getEncoded());
        composerCompose.u32str(this.parameter.getType());
        composerCompose.bytes(this.y);
        return composerCompose.build();
    }

    public LMOtsSignature getOtsSignature() {
        return this.otsSignature;
    }

    public LMSigParameters getParameter() {
        return this.parameter;
    }

    public int getQ() {
        return this.q;
    }

    public byte[][] getY() {
        return this.y;
    }

    public int hashCode() {
        int i = this.q * 31;
        LMOtsSignature lMOtsSignature = this.otsSignature;
        int iHashCode = (i + (lMOtsSignature != null ? lMOtsSignature.hashCode() : 0)) * 31;
        LMSigParameters lMSigParameters = this.parameter;
        return ((iHashCode + (lMSigParameters != null ? lMSigParameters.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.y);
    }
}
