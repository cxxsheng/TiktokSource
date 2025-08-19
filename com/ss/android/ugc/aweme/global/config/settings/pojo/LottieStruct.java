package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LottieStruct {

    @SerializedName("lottie_file_md5")
    public final String lottieFileMd5;

    @SerializedName("lottie_file_zip")
    public final List<String> lottieFileZip;

    public final LottieStruct copy(String str, List<String> lottieFileZip) {
        Intrinsics.checkNotNullParameter(lottieFileZip, "lottieFileZip");
        return new LottieStruct(str, lottieFileZip);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieStruct)) {
            return false;
        }
        LottieStruct lottieStruct = (LottieStruct) obj;
        return Intrinsics.areEqual(this.lottieFileMd5, lottieStruct.lottieFileMd5) && Intrinsics.areEqual(this.lottieFileZip, lottieStruct.lottieFileZip);
    }

    public int hashCode() {
        String str = this.lottieFileMd5;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.lottieFileZip.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieStruct(lottieFileMd5=");
        sb.append(this.lottieFileMd5);
        sb.append(", lottieFileZip=");
        sb.append(this.lottieFileZip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLottieFileMd5() {
        return this.lottieFileMd5;
    }

    public final List<String> getLottieFileZip() {
        return this.lottieFileZip;
    }

    public LottieStruct() {
        this(null, new ArrayList());
    }

    public final boolean isValid() {
        String str = this.lottieFileMd5;
        if (str == null || str.length() == 0 || !(!this.lottieFileZip.isEmpty())) {
            return false;
        }
        return true;
    }

    public LottieStruct(String str, List<String> lottieFileZip) {
        Intrinsics.checkNotNullParameter(lottieFileZip, "lottieFileZip");
        this.lottieFileMd5 = str;
        this.lottieFileZip = lottieFileZip;
    }
}
