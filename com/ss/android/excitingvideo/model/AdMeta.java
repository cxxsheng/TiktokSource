package com.ss.android.excitingvideo.model;

import X.C101T;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ad.lynx.api.model.ComponentInfo;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class AdMeta {
    public static final C101T Companion = new C101T();

    @SerializedName("components")
    public final Map<String, ComponentInfo> components;

    @SerializedName("style")
    public final StyleInfo styleInfo;

    @JvmStatic
    public static final AdMeta fromJson(String str) {
        Companion.getClass();
        return C101T.LIZ(str);
    }

    public final AdMeta copy(StyleInfo styleInfo, Map<String, ComponentInfo> map) {
        return new AdMeta(styleInfo, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdMeta)) {
            return false;
        }
        AdMeta adMeta = (AdMeta) obj;
        return Intrinsics.areEqual(this.styleInfo, adMeta.styleInfo) && Intrinsics.areEqual(this.components, adMeta.components);
    }

    public int hashCode() {
        StyleInfo styleInfo = this.styleInfo;
        int iHashCode = (styleInfo == null ? 0 : styleInfo.hashCode()) * 31;
        Map<String, ComponentInfo> map = this.components;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdMeta(styleInfo=");
        sb.append(this.styleInfo);
        sb.append(", components=");
        sb.append(this.components);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, ComponentInfo> getComponents() {
        return this.components;
    }

    public final StyleInfo getStyleInfo() {
        return this.styleInfo;
    }

    public AdMeta() {
        this(null, null);
    }

    @JvmStatic
    public static final AdMeta fromJson(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C101T c101t = Companion;
        if (jSONObject != null) {
            c101t.getClass();
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        c101t.getClass();
        return C101T.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public AdMeta(StyleInfo styleInfo, Map<String, ComponentInfo> map) {
        this.styleInfo = styleInfo;
        this.components = map;
    }
}
