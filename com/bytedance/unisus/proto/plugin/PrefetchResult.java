package com.bytedance.unisus.proto.plugin;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class PrefetchResult implements Proto {
    public int durationMs;
    public String errMsg;
    public boolean hasPkg;
    public String id;

    private Object[] getObjects() {
        return new Object[]{this.id, Boolean.valueOf(this.hasPkg), Integer.valueOf(this.durationMs), this.errMsg};
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.hasPkg;
    }

    public final int component3() {
        return this.durationMs;
    }

    public final String component4() {
        return this.errMsg;
    }

    public final PrefetchResult copy(String str, boolean z, int i, String str2) {
        return new PrefetchResult(str, z, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrefetchResult) {
            return CheckNpe.checkEqual(((PrefetchResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrefetchResult:%s,%s,%s,%s", getObjects());
    }

    public PrefetchResult() {
        this("", false, 0, null);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        byte b;
        serializer.invoke(1, this.id);
        boolean z = this.hasPkg;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 16);
        ByteBuffer buffer = serializer.getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
        int i = this.durationMs;
        serializer.ensureCapacity(6);
        serializer.getBuffer().put((byte) 29);
        serializer.getBuffer().putInt(i);
        String str = this.errMsg;
        if (str != null) {
            serializer.invoke(4, str);
        }
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        boolean z = false;
        if (i != 10) {
            if (i != 16) {
                if (i != 29) {
                    if (i == 34) {
                        int iLimit = byteBuffer.limit();
                        byte[] bArr = new byte[iLimit];
                        byteBuffer.get(bArr, 0, iLimit);
                        this.errMsg = new String(bArr, Charsets.UTF_8);
                        return;
                    }
                    return;
                }
                this.durationMs = byteBuffer.getInt();
                return;
            }
            if (byteBuffer.get() == ((byte) 1)) {
                z = true;
            }
            this.hasPkg = z;
            return;
        }
        int iLimit2 = byteBuffer.limit();
        byte[] bArr2 = new byte[iLimit2];
        byteBuffer.get(bArr2, 0, iLimit2);
        this.id = new String(bArr2, Charsets.UTF_8);
    }

    public PrefetchResult(String str, boolean z, int i, String str2) {
        this.id = str;
        this.hasPkg = z;
        this.durationMs = i;
        this.errMsg = str2;
    }
}
