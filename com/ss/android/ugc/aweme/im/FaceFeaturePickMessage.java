package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FaceFeaturePickMessage implements Serializable {

    @SerializedName("data")
    public final FaceFeatureData data;

    @SerializedName("interface")
    public final String interfaceName;

    @SerializedName("stickerName")
    public final String stickerName;

    public final FaceFeaturePickMessage copy(String str, String str2, FaceFeatureData faceFeatureData) {
        return new FaceFeaturePickMessage(str, str2, faceFeatureData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceFeaturePickMessage)) {
            return false;
        }
        FaceFeaturePickMessage faceFeaturePickMessage = (FaceFeaturePickMessage) obj;
        return Intrinsics.areEqual(this.interfaceName, faceFeaturePickMessage.interfaceName) && Intrinsics.areEqual(this.stickerName, faceFeaturePickMessage.stickerName) && Intrinsics.areEqual(this.data, faceFeaturePickMessage.data);
    }

    public int hashCode() {
        String str = this.interfaceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stickerName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FaceFeatureData faceFeatureData = this.data;
        return iHashCode2 + (faceFeatureData != null ? faceFeatureData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FaceFeaturePickMessage(interfaceName=");
        sb.append(this.interfaceName);
        sb.append(", stickerName=");
        sb.append(this.stickerName);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FaceFeatureData getData() {
        return this.data;
    }

    public final String getInterfaceName() {
        return this.interfaceName;
    }

    public final String getStickerName() {
        return this.stickerName;
    }

    public FaceFeaturePickMessage() {
        this("", "", null);
    }

    public FaceFeaturePickMessage(String str, String str2, FaceFeatureData faceFeatureData) {
        this.interfaceName = str;
        this.stickerName = str2;
        this.data = faceFeatureData;
    }
}
