package com.bytedance.ies.logic.model.api.data;

import X.C2187291AcG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class ProfileNaviFeatureColorModel implements Serializable {
    public static final C2187291AcG Companion = new Object() { // from class: X.1AcG
    };

    @SerializedName("key")
    public String key;

    @SerializedName("metal")
    public Boolean metal;

    @SerializedName("pass_slider")
    public Boolean passSlider;

    @SerializedName("slider_color")
    public String sliderColor;

    @SerializedName("slider_progress")
    public Float sliderProgress;

    public final ProfileNaviFeatureColorModel copy(String str, Float f, String str2, Boolean bool, Boolean bool2) {
        return new ProfileNaviFeatureColorModel(str, f, str2, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviFeatureColorModel)) {
            return false;
        }
        ProfileNaviFeatureColorModel profileNaviFeatureColorModel = (ProfileNaviFeatureColorModel) obj;
        return Intrinsics.areEqual(this.key, profileNaviFeatureColorModel.key) && Intrinsics.areEqual((Object) this.sliderProgress, (Object) profileNaviFeatureColorModel.sliderProgress) && Intrinsics.areEqual(this.sliderColor, profileNaviFeatureColorModel.sliderColor) && Intrinsics.areEqual(this.metal, profileNaviFeatureColorModel.metal) && Intrinsics.areEqual(this.passSlider, profileNaviFeatureColorModel.passSlider);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.sliderProgress;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.sliderColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.metal;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.passSlider;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviFeatureColorModel(key=");
        sb.append(this.key);
        sb.append(", sliderProgress=");
        sb.append(this.sliderProgress);
        sb.append(", sliderColor=");
        sb.append(this.sliderColor);
        sb.append(", metal=");
        sb.append(this.metal);
        sb.append(", passSlider=");
        sb.append(this.passSlider);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public final Boolean getMetal() {
        return this.metal;
    }

    public final Boolean getPassSlider() {
        return this.passSlider;
    }

    public final String getSliderColor() {
        return this.sliderColor;
    }

    public final Float getSliderProgress() {
        return this.sliderProgress;
    }

    public ProfileNaviFeatureColorModel() {
        this(null, null, null, null, null);
    }

    public final boolean isIllegal() {
        Float f;
        String str;
        String str2 = this.key;
        if (str2 == null || str2.length() == 0 || (f = this.sliderProgress) == null || f.floatValue() < 0.0f || f.floatValue() > 100.0f || (str = this.sliderColor) == null || str.length() == 0) {
            return true;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(this.sliderColor);
            this.sliderColor = StringBuilderCache.release(sb);
        }
        if (this.metal != null && this.passSlider != null) {
            return false;
        }
        return true;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setMetal(Boolean bool) {
        this.metal = bool;
    }

    public final void setPassSlider(Boolean bool) {
        this.passSlider = bool;
    }

    public final void setSliderColor(String str) {
        this.sliderColor = str;
    }

    public final void setSliderProgress(Float f) {
        this.sliderProgress = f;
    }

    public final String toEffectMsg(String str) {
        StringBuilder sb;
        String str2;
        if (str != null && str.length() != 0) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
        } else {
            sb = new StringBuilder();
        }
        Boolean bool = this.passSlider;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            sb.append(this.key);
            sb.append("_");
            sb.append(this.sliderProgress);
        } else {
            sb.append(this.sliderColor);
            sb.append("_");
            if (Intrinsics.areEqual(this.metal, bool2)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public ProfileNaviFeatureColorModel(String str, Float f, String str2, Boolean bool, Boolean bool2) {
        this.key = str;
        this.sliderProgress = f;
        this.sliderColor = str2;
        this.metal = bool;
        this.passSlider = bool2;
    }
}
