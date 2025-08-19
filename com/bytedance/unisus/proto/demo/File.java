package com.bytedance.unisus.proto.demo;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class File implements Proto {
    public String path;
    public long size;

    private Object[] getObjects() {
        return new Object[]{this.path, Long.valueOf(this.size)};
    }

    public final String component1() {
        return this.path;
    }

    public final long component2() {
        return this.size;
    }

    public final File copy(String str, long j) {
        return new File(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof File) {
            return CheckNpe.checkEqual(((File) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("File:%s,%s", getObjects());
    }

    public File() {
        this("", 0L);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.path);
        long j = this.size;
        serializer.ensureCapacity(10);
        serializer.getBuffer().put((byte) 17);
        serializer.getBuffer().putLong(j);
    }

    public File(String str, long j) {
        this.path = str;
        this.size = j;
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 10) {
            if (i == 17) {
                this.size = byteBuffer.getLong();
            }
        } else {
            int iLimit = byteBuffer.limit();
            byte[] bArr = new byte[iLimit];
            byteBuffer.get(bArr, 0, iLimit);
            this.path = new String(bArr, Charsets.UTF_8);
        }
    }
}
