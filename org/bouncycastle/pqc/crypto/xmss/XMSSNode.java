package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;

/* loaded from: classes41.dex */
public final class XMSSNode implements Serializable {
    public static final long serialVersionUID = 1;
    public final int height;
    public final byte[] value;

    public XMSSNode(int i, byte[] bArr) {
        this.height = i;
        this.value = bArr;
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getValue() {
        return XMSSUtil.cloneArray(this.value);
    }
}
