package com.ss.android.ugc.aweme.setting.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WebShareMode {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    @SerializedName("mode")
    public final int mode;

    @SerializedName("platform_id")
    public final String platformId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebShareMode)) {
            return false;
        }
        WebShareMode webShareMode = (WebShareMode) obj;
        return Intrinsics.areEqual(this.platformId, webShareMode.platformId) && Intrinsics.areEqual(this.awemeId, webShareMode.awemeId) && this.mode == webShareMode.mode && Intrinsics.areEqual(this.extra, webShareMode.extra);
    }

    public final int hashCode() {
        int iHashCode = this.platformId.hashCode() * 31;
        String str = this.awemeId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.mode) * 31;
        Map<String, Object> map = this.extra;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebShareMode(platformId=");
        sb.append(this.platformId);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", mode=");
        sb.append(this.mode);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.awemeId;
    }

    public final Map<String, Object> LIZIZ() {
        return this.extra;
    }

    public final int LIZJ() {
        return this.mode;
    }

    public final String LIZLLL() {
        return this.platformId;
    }

    public WebShareMode(String platformId, String str, int i, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(platformId, "platformId");
        this.platformId = platformId;
        this.awemeId = str;
        this.mode = i;
        this.extra = map;
    }
}
