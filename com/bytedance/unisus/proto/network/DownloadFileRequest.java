package com.bytedance.unisus.proto.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Serializer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class DownloadFileRequest extends NetworkRequest {
    public String[] backupUrls;
    public String fileName;
    public String saveDir;

    public final String component1() {
        return this.saveDir;
    }

    public final String component2() {
        return this.fileName;
    }

    public final String[] component3() {
        return this.backupUrls;
    }

    public final DownloadFileRequest copy(String str, String str2, String[] strArr) {
        return new DownloadFileRequest(str, str2, strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadFileRequest)) {
            return false;
        }
        DownloadFileRequest downloadFileRequest = (DownloadFileRequest) obj;
        return Intrinsics.areEqual(this.saveDir, downloadFileRequest.saveDir) && Intrinsics.areEqual(this.fileName, downloadFileRequest.fileName) && Intrinsics.areEqual(this.backupUrls, downloadFileRequest.backupUrls);
    }

    public int hashCode() {
        String str = this.saveDir;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.fileName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String[] strArr = this.backupUrls;
        return iHashCode2 + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadFileRequest(saveDir=");
        sb.append(this.saveDir);
        sb.append(", fileName=");
        sb.append(this.fileName);
        sb.append(", backupUrls=");
        sb.append(Arrays.toString(this.backupUrls));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public DownloadFileRequest() {
        this("", "", new String[0]);
    }

    @Override // com.bytedance.unisus.proto.network.NetworkRequest, com.bytedance.unisus.proto.Serializable
    public void _serialize(Serializer serializer) {
        super._serialize(serializer);
        serializer.invoke(62, this.saveDir);
        serializer.invoke(63, this.fileName);
        for (String str : this.backupUrls) {
            serializer.invoke(64, str);
        }
    }

    @Override // com.bytedance.unisus.proto.network.NetworkRequest, com.bytedance.unisus.proto.Deserializable
    public void _parse(int i, ByteBuffer byteBuffer) {
        if (i != 498) {
            if (i != 506) {
                if (i != 514) {
                    super._parse(i, byteBuffer);
                    return;
                }
                String[] strArr = this.backupUrls;
                int iLimit = byteBuffer.limit();
                byte[] bArr = new byte[iLimit];
                byteBuffer.get(bArr, 0, iLimit);
                this.backupUrls = (String[]) ArraysKt___ArraysJvmKt.plus(strArr, new String(bArr, Charsets.UTF_8));
                return;
            }
            int iLimit2 = byteBuffer.limit();
            byte[] bArr2 = new byte[iLimit2];
            byteBuffer.get(bArr2, 0, iLimit2);
            this.fileName = new String(bArr2, Charsets.UTF_8);
            return;
        }
        int iLimit3 = byteBuffer.limit();
        byte[] bArr3 = new byte[iLimit3];
        byteBuffer.get(bArr3, 0, iLimit3);
        this.saveDir = new String(bArr3, Charsets.UTF_8);
    }

    public DownloadFileRequest(String str, String str2, String[] strArr) {
        this.saveDir = str;
        this.fileName = str2;
        this.backupUrls = strArr;
    }
}
