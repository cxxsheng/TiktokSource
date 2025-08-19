package com.ss.android.excitingvideo.model;

import X.C1569380qph;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NativeSiteConfig {
    public static final C1569380qph Companion = new Object() { // from class: X.0qph
    };

    @SerializedName("animation_type")
    public final String animationType;

    @SerializedName("gecko_channel")
    public final List<String> geckoChannel;

    @SerializedName("is_support_native_animation")
    public final boolean isSupportNativeAnimation;

    @SerializedName("lynx_scheme")
    public final String lynxScheme;

    @SerializedName("render_type")
    public final String renderType;

    @SerializedName("siteType")
    public final String siteType;

    public final NativeSiteConfig copy(String str, boolean z, String str2, List<String> list, String str3, String str4) {
        return new NativeSiteConfig(str, z, str2, list, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeSiteConfig)) {
            return false;
        }
        NativeSiteConfig nativeSiteConfig = (NativeSiteConfig) obj;
        return Intrinsics.areEqual(this.renderType, nativeSiteConfig.renderType) && this.isSupportNativeAnimation == nativeSiteConfig.isSupportNativeAnimation && Intrinsics.areEqual(this.animationType, nativeSiteConfig.animationType) && Intrinsics.areEqual(this.geckoChannel, nativeSiteConfig.geckoChannel) && Intrinsics.areEqual(this.siteType, nativeSiteConfig.siteType) && Intrinsics.areEqual(this.lynxScheme, nativeSiteConfig.lynxScheme);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.renderType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.isSupportNativeAnimation;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str2 = this.animationType;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.geckoChannel;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.siteType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lynxScheme;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeSiteConfig(renderType=");
        sb.append(this.renderType);
        sb.append(", isSupportNativeAnimation=");
        sb.append(this.isSupportNativeAnimation);
        sb.append(", animationType=");
        sb.append(this.animationType);
        sb.append(", geckoChannel=");
        sb.append(this.geckoChannel);
        sb.append(", siteType=");
        sb.append(this.siteType);
        sb.append(", lynxScheme=");
        sb.append(this.lynxScheme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnimationType() {
        return this.animationType;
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

    public final String getSiteType() {
        return this.siteType;
    }

    public final boolean isSupportNativeAnimation() {
        return this.isSupportNativeAnimation;
    }

    public NativeSiteConfig() {
        this(null, false, null, null, null, null);
    }

    public final String toJson() {
        return GsonProtectorUtils.toJson(GsonUtil.INSTANCE.getGson(), this);
    }

    @JvmStatic
    public static final NativeSiteConfig fromJson(String str) {
        Companion.getClass();
        return (NativeSiteConfig) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, NativeSiteConfig.class);
    }

    public NativeSiteConfig(String str, boolean z, String str2, List<String> list, String str3, String str4) {
        this.renderType = str;
        this.isSupportNativeAnimation = z;
        this.animationType = str2;
        this.geckoChannel = list;
        this.siteType = str3;
        this.lynxScheme = str4;
    }
}
