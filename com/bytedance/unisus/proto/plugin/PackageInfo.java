package com.bytedance.unisus.proto.plugin;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Proto;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public final class PackageInfo implements Proto {
    public String checksum;
    public String id;
    public Type type;
    public String[] urls;
    public String version;

    public final String component1() {
        return this.id;
    }

    public final Type component2() {
        return this.type;
    }

    public final String component3() {
        return this.version;
    }

    public final String[] component4() {
        return this.urls;
    }

    public final String component5() {
        return this.checksum;
    }

    public final PackageInfo copy(String str, Type type, String str2, String[] strArr, String str3) {
        return new PackageInfo(str, type, str2, strArr, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackageInfo)) {
            return false;
        }
        PackageInfo packageInfo = (PackageInfo) obj;
        return Intrinsics.areEqual(this.id, packageInfo.id) && Intrinsics.areEqual(this.type, packageInfo.type) && Intrinsics.areEqual(this.version, packageInfo.version) && Intrinsics.areEqual(this.urls, packageInfo.urls) && Intrinsics.areEqual(this.checksum, packageInfo.checksum);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type != null ? type.hashCode() : 0)) * 31;
        String str2 = this.version;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String[] strArr = this.urls;
        int iHashCode4 = (iHashCode3 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String str3 = this.checksum;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PackageInfo(id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", urls=");
        sb.append(Arrays.toString(this.urls));
        sb.append(", checksum=");
        sb.append(this.checksum);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public PackageInfo() {
        this("", Type.Debug, "", new String[0], null);
    }

    @Override // com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        serializer.invoke(1, this.id);
        byte b = this.type.id;
        serializer.ensureCapacity(3);
        serializer.getBuffer().put((byte) 16);
        serializer.getBuffer().put(b);
        serializer.invoke(3, this.version);
        for (String str : this.urls) {
            serializer.invoke(4, str);
        }
        String str2 = this.checksum;
        if (str2 != null) {
            serializer.invoke(5, str2);
        }
    }

    @Override // com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = AFLambdaS364S0000000_11.get$arr$(62);
        if (i != 10) {
            if (i != 16) {
                if (i != 26) {
                    if (i != 34) {
                        if (i == 42) {
                            int iLimit = byteBuffer.limit();
                            byte[] bArr = new byte[iLimit];
                            byteBuffer.get(bArr, 0, iLimit);
                            this.checksum = new String(bArr, Charsets.UTF_8);
                            return;
                        }
                        return;
                    }
                    String[] strArr = this.urls;
                    int iLimit2 = byteBuffer.limit();
                    byte[] bArr2 = new byte[iLimit2];
                    byteBuffer.get(bArr2, 0, iLimit2);
                    this.urls = (String[]) ArraysKt___ArraysJvmKt.plus(strArr, new String(bArr2, Charsets.UTF_8));
                    return;
                }
                int iLimit3 = byteBuffer.limit();
                byte[] bArr3 = new byte[iLimit3];
                byteBuffer.get(bArr3, 0, iLimit3);
                this.version = new String(bArr3, Charsets.UTF_8);
                return;
            }
            this.type = aFLambdaS364S0000000_11.invoke$1(byteBuffer);
            return;
        }
        int iLimit4 = byteBuffer.limit();
        byte[] bArr4 = new byte[iLimit4];
        byteBuffer.get(bArr4, 0, iLimit4);
        this.id = new String(bArr4, Charsets.UTF_8);
    }

    public enum Type {
        Debug((byte) 0),
        Embed((byte) 1),
        Cloud((byte) 2),
        Meta((byte) 3),
        Preview((byte) 4),
        Odr((byte) 5);

        public final byte id;

        Type(byte b) {
            this.id = b;
        }
    }

    public PackageInfo(String str, Type type, String str2, String[] strArr, String str3) {
        this.id = str;
        this.type = type;
        this.version = str2;
        this.urls = strArr;
        this.checksum = str3;
    }
}
