package org.apache.commons.imaging.common;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class BinaryConstant {
    public final byte[] value;

    public int size() {
        return this.value.length;
    }

    public int hashCode() {
        return Arrays.hashCode(this.value);
    }

    public BinaryConstant clone() {
        return (BinaryConstant) super.clone();
    }

    public boolean equals(byte[] bArr) {
        return Arrays.equals(this.value, bArr);
    }

    public byte get(int i) {
        return this.value[i];
    }

    public BinaryConstant(byte[] bArr) {
        this.value = (byte[]) bArr.clone();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        for (byte b : this.value) {
            outputStream.write(b);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BinaryConstant)) {
            return false;
        }
        return equals(((BinaryConstant) obj).value);
    }
}
