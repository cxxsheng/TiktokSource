package com.bytedance.unisus.proto.basebundle;

import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.nio.ByteBuffer;
import java.util.Objects;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class BasicBaseBundleInfo implements Proto {
    public String bizName;
    public String dir;

    private Object[] getObjects() {
        return new Object[]{this.bizName, this.dir};
    }

    public final String component1() {
        return this.bizName;
    }

    public final String component2() {
        return this.dir;
    }

    public final BasicBaseBundleInfo copy(String str, String str2) {
        return new BasicBaseBundleInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BasicBaseBundleInfo) {
            return CheckNpe.checkEqual(((BasicBaseBundleInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BasicBaseBundleInfo:%s,%s", getObjects());
    }

    public BasicBaseBundleInfo() {
        this("", "");
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.bizName);
        serializer.invoke(2, this.dir);
    }

    public BasicBaseBundleInfo(String str, String str2) {
        this.bizName = str;
        this.dir = str2;
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 10) {
            if (i == 18) {
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.dir = new String(bArr, Charsets.UTF_8);
                return;
            }
            return;
        }
        int iLimit2 = byteBuffer.limit();
        byte[] bArr2 = new byte[iLimit2];
        byteBuffer.get(bArr2, 0, iLimit2);
        this.bizName = new String(bArr2, Charsets.UTF_8);
    }
}
