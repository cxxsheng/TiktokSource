package com.ss.android.excitingvideo.model;

import X.C101V;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ImageInfo {
    public static final C101V Companion = new C101V();

    @SerializedName("height")
    public final int height;

    @SerializedName("type")
    public final String type;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final String url;

    @SerializedName("width")
    public final int width;

    @JvmStatic
    public static final ImageInfo fromJson(String str) {
        Companion.getClass();
        return C101V.LIZ(str);
    }

    public final ImageInfo copy(String str, String str2, int i, int i2, String str3) {
        return new ImageInfo(str, str2, i, i2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        return Intrinsics.areEqual(this.url, imageInfo.url) && Intrinsics.areEqual(this.uri, imageInfo.uri) && this.width == imageInfo.width && this.height == imageInfo.height && Intrinsics.areEqual(this.type, imageInfo.type);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.uri;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.width) * 31) + this.height) * 31;
        String str3 = this.type;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageInfo(url=");
        sb.append(this.url);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public ImageInfo() {
        this(null, null, 0, 0, null);
    }

    @JvmStatic
    public static final ImageInfo fromJson(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C101V c101v = Companion;
        if (jSONObject != null) {
            c101v.getClass();
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        c101v.getClass();
        return C101V.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final boolean isValid(long j) {
        if (TextUtils.isEmpty(this.url)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(" image url is empty");
            RewardLogUtils.error(StringBuilderCache.release(sb));
            return false;
        }
        if (this.width > 0 && this.height > 0) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j);
        sb2.append(" image width or height less zero");
        RewardLogUtils.error(StringBuilderCache.release(sb2));
        return false;
    }

    public ImageInfo(String str, String str2, int i, int i2, String str3) {
        this.url = str;
        this.uri = str2;
        this.width = i;
        this.height = i2;
        this.type = str3;
    }
}
