package com.bytedance.unisus.proto.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class DownloadDataRequest extends NetworkRequest {
    public String[] backupUrls;

    public final String[] component1() {
        return this.backupUrls;
    }

    public final DownloadDataRequest copy(String[] strArr) {
        return new DownloadDataRequest(strArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof DownloadDataRequest) && Intrinsics.areEqual(this.backupUrls, ((DownloadDataRequest) obj).backupUrls);
        }
        return true;
    }

    public int hashCode() {
        String[] strArr = this.backupUrls;
        if (strArr != null) {
            return Arrays.hashCode(strArr);
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadDataRequest(backupUrls=");
        sb.append(Arrays.toString(this.backupUrls));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public DownloadDataRequest() {
        this(new String[0]);
    }

    public DownloadDataRequest(String[] strArr) {
        this.backupUrls = strArr;
    }

    @Override // com.bytedance.unisus.proto.network.NetworkRequest, com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        super._serialize(serializer);
        for (String str : this.backupUrls) {
            serializer.invoke(64, str);
        }
    }

    @Override // com.bytedance.unisus.proto.network.NetworkRequest, com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 514) {
            super._parse(i, byteBuffer);
            return;
        }
        String[] strArr = this.backupUrls;
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        this.backupUrls = (String[]) ArraysKt___ArraysJvmKt.plus(strArr, new String(bArr, Charsets.UTF_8));
    }
}
