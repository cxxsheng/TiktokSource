package com.bytedance.unisus.proto.network;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class NetworkRequestOptions implements Proto {
    public boolean isCustomizeCookie;
    public boolean needCommonParams;
    public boolean needDefaultUserAgent;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needCommonParams), Boolean.valueOf(this.isCustomizeCookie), Boolean.valueOf(this.needDefaultUserAgent)};
    }

    public final boolean component1() {
        return this.needCommonParams;
    }

    public final boolean component2() {
        return this.isCustomizeCookie;
    }

    public final boolean component3() {
        return this.needDefaultUserAgent;
    }

    public final NetworkRequestOptions copy(boolean z, boolean z2, boolean z3) {
        return new NetworkRequestOptions(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetworkRequestOptions) {
            return CheckNpe.checkEqual(((NetworkRequestOptions) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NetworkRequestOptions:%s,%s,%s", getObjects());
    }

    public NetworkRequestOptions() {
        this(false, false, false);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        byte b2;
        byte b3;
        boolean z = this.needCommonParams;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 8);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        boolean z2 = this.isCustomizeCookie;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 16);
        ByteBuffer buffer2 = serializer.getBuffer();
        if (z2) {
            b2 = (byte) 1;
        } else {
            b2 = (byte) 0;
        }
        buffer2.put(b2);
        boolean z3 = this.needDefaultUserAgent;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 24);
        ByteBuffer buffer3 = serializer.getBuffer();
        if (z3) {
            b3 = (byte) 1;
        } else {
            b3 = (byte) 0;
        }
        buffer3.put(b3);
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        boolean z = false;
        if (i != 8) {
            if (i != 16) {
                if (i == 24) {
                    if (byteBuffer.get() == ((byte) 1)) {
                        z = true;
                    }
                    this.needDefaultUserAgent = z;
                    return;
                }
                return;
            }
            if (byteBuffer.get() == ((byte) 1)) {
                z = true;
            }
            this.isCustomizeCookie = z;
            return;
        }
        if (byteBuffer.get() == ((byte) 1)) {
            z = true;
        }
        this.needCommonParams = z;
    }

    public NetworkRequestOptions(boolean z, boolean z2, boolean z3) {
        this.needCommonParams = z;
        this.isCustomizeCookie = z2;
        this.needDefaultUserAgent = z3;
    }
}
