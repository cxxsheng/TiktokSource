package com.bytedance.unisus.proto.demo;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class Header implements Proto {
    public String name;
    public String value;

    private Object[] getObjects() {
        return new Object[]{this.name, this.value};
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.value;
    }

    public final Header copy(String str, String str2) {
        return new Header(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Header) {
            return CheckNpe.checkEqual(((Header) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Header:%s,%s", getObjects());
    }

    public Header() {
        this("", "");
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.name);
        serializer.invoke(2, this.value);
    }

    public Header(String str, String str2) {
        this.name = str;
        this.value = str2;
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 10) {
            if (i == 18) {
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.value = new String(bArr, Charsets.UTF_8);
                return;
            }
            return;
        }
        int iLimit2 = byteBuffer.limit();
        byte[] bArr2 = new byte[iLimit2];
        byteBuffer.get(bArr2, 0, iLimit2);
        this.name = new String(bArr2, Charsets.UTF_8);
    }
}
