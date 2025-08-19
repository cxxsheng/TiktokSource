package com.ss.android.ugc.aweme.matrix;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MatrixSoInfo {

    @SerializedName("configUrl")
    public final String configUrl;

    @SerializedName("resMd5")
    public final String resMd5;

    @SerializedName("resUrl")
    public final String resUrl;

    public final MatrixSoInfo copy(String str, String str2, String str3) {
        return new MatrixSoInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatrixSoInfo)) {
            return false;
        }
        MatrixSoInfo matrixSoInfo = (MatrixSoInfo) obj;
        return Intrinsics.areEqual(this.resUrl, matrixSoInfo.resUrl) && Intrinsics.areEqual(this.resMd5, matrixSoInfo.resMd5) && Intrinsics.areEqual(this.configUrl, matrixSoInfo.configUrl);
    }

    public int hashCode() {
        String str = this.resUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resMd5;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.configUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatrixSoInfo(resUrl=");
        sb.append(this.resUrl);
        sb.append(", resMd5=");
        sb.append(this.resMd5);
        sb.append(", configUrl=");
        sb.append(this.configUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConfigUrl() {
        return this.configUrl;
    }

    public final String getResMd5() {
        return this.resMd5;
    }

    public final String getResUrl() {
        return this.resUrl;
    }

    public MatrixSoInfo() {
        this("", "", "");
    }

    public MatrixSoInfo(String str, String str2, String str3) {
        this.resUrl = str;
        this.resMd5 = str2;
        this.configUrl = str3;
    }
}
