package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public abstract class XMSSAddress {
    public final int keyAndMask;
    public final int layerAddress;
    public final long treeAddress;
    public final int type;

    public static abstract class Builder<T extends Builder> {
        public int keyAndMask;
        public int layerAddress;
        public long treeAddress;
        public final int type;

        public Builder(int i) {
            this.type = i;
        }

        public abstract XMSSAddress build();

        public abstract T getThis();

        public T withKeyAndMask(int i) {
            this.keyAndMask = i;
            getThis();
            return this;
        }

        public T withLayerAddress(int i) {
            this.layerAddress = i;
            getThis();
            return this;
        }

        public T withTreeAddress(long j) {
            this.treeAddress = j;
            getThis();
            return this;
        }
    }

    public XMSSAddress(Builder builder) {
        this.layerAddress = builder.layerAddress;
        this.treeAddress = builder.treeAddress;
        this.type = builder.type;
        this.keyAndMask = builder.keyAndMask;
    }

    public final int getKeyAndMask() {
        return this.keyAndMask;
    }

    public final int getLayerAddress() {
        return this.layerAddress;
    }

    public final long getTreeAddress() {
        return this.treeAddress;
    }

    public final int getType() {
        return this.type;
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[32];
        Pack.intToBigEndian(this.layerAddress, bArr, 0);
        Pack.longToBigEndian(this.treeAddress, bArr, 4);
        Pack.intToBigEndian(this.type, bArr, 12);
        Pack.intToBigEndian(this.keyAndMask, bArr, 28);
        return bArr;
    }
}
