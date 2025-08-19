package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InfiniTranscodingData implements Serializable {

    @SerializedName("origin_file_uri")
    public final String originFileUri;

    @SerializedName("trans_coding_output_path")
    public final String transCodingOutputPath;

    public final InfiniTranscodingData copy(String str, String str2) {
        return new InfiniTranscodingData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniTranscodingData)) {
            return false;
        }
        InfiniTranscodingData infiniTranscodingData = (InfiniTranscodingData) obj;
        return Intrinsics.areEqual(this.originFileUri, infiniTranscodingData.originFileUri) && Intrinsics.areEqual(this.transCodingOutputPath, infiniTranscodingData.transCodingOutputPath);
    }

    public int hashCode() {
        String str = this.originFileUri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.transCodingOutputPath;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniTranscodingData(originFileUri=");
        sb.append(this.originFileUri);
        sb.append(", transCodingOutputPath=");
        sb.append(this.transCodingOutputPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOriginFileUri() {
        return this.originFileUri;
    }

    public final String getTransCodingOutputPath() {
        return this.transCodingOutputPath;
    }

    public InfiniTranscodingData() {
        this("", "");
    }

    public InfiniTranscodingData(String str, String str2) {
        this.originFileUri = str;
        this.transCodingOutputPath = str2;
    }
}
