package com.ss.android.ugc.aweme.live_ad.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveNativeSiteConfig implements Serializable {

    @SerializedName("gecko_channel")
    public final List<String> geckoChannel;

    @SerializedName("lynx_scheme")
    public final String lynxScheme;

    @SerializedName("render_type")
    public final String renderType;

    public final LiveNativeSiteConfig copy(String str, List<String> list, String str2) {
        return new LiveNativeSiteConfig(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveNativeSiteConfig)) {
            return false;
        }
        LiveNativeSiteConfig liveNativeSiteConfig = (LiveNativeSiteConfig) obj;
        return Intrinsics.areEqual(this.renderType, liveNativeSiteConfig.renderType) && Intrinsics.areEqual(this.geckoChannel, liveNativeSiteConfig.geckoChannel) && Intrinsics.areEqual(this.lynxScheme, liveNativeSiteConfig.lynxScheme);
    }

    public int hashCode() {
        String str = this.renderType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.geckoChannel;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.lynxScheme;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveNativeSiteConfig(renderType=");
        sb.append(this.renderType);
        sb.append(", geckoChannel=");
        sb.append(this.geckoChannel);
        sb.append(", lynxScheme=");
        sb.append(this.lynxScheme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getGeckoChannel() {
        return this.geckoChannel;
    }

    public final String getLynxScheme() {
        return this.lynxScheme;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public LiveNativeSiteConfig() {
        this(null, null, null);
    }

    public LiveNativeSiteConfig(String str, List<String> list, String str2) {
        this.renderType = str;
        this.geckoChannel = list;
        this.lynxScheme = str2;
    }
}
