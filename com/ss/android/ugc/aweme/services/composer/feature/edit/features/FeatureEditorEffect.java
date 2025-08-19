package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorEffect implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorEffect> CREATOR = new Creator();

    @SerializedName("effect_extra_extractor_image")
    public String effectExtraExtractorImage;

    @SerializedName("effect_hook_duration")
    public Long effectHookDuration;

    @SerializedName("effect_hook_fps")
    public Integer effectHookFps;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_effect_anchor")
    public Boolean enableEffectAnchor;

    @SerializedName("enable_slide_ui")
    public Boolean enableSlideUI;

    public static final class Creator implements Parcelable.Creator<FeatureEditorEffect> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorEffect createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorEffect(enableModeValueOf, boolValueOf, boolValueOf2, parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorEffect[] newArray(int i) {
            return new FeatureEditorEffect[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        Boolean bool = this.enableSlideUI;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enableEffectAnchor;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Long l = this.effectHookDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.effectHookFps;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.effectExtraExtractorImage);
    }

    public final String getEffectExtraExtractorImage() {
        return this.effectExtraExtractorImage;
    }

    public final Long getEffectHookDuration() {
        return this.effectHookDuration;
    }

    public final Integer getEffectHookFps() {
        return this.effectHookFps;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getEnableEffectAnchor() {
        return this.enableEffectAnchor;
    }

    public final Boolean getEnableSlideUI() {
        return this.enableSlideUI;
    }

    public FeatureEditorEffect() {
        this(null, null, null, null, null, null);
    }

    public final void setEffectExtraExtractorImage(String str) {
        this.effectExtraExtractorImage = str;
    }

    public final void setEffectHookDuration(Long l) {
        this.effectHookDuration = l;
    }

    public final void setEffectHookFps(Integer num) {
        this.effectHookFps = num;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableEffectAnchor(Boolean bool) {
        this.enableEffectAnchor = bool;
    }

    public final void setEnableSlideUI(Boolean bool) {
        this.enableSlideUI = bool;
    }

    public FeatureEditorEffect(EnableMode enableMode, Boolean bool, Boolean bool2, Long l, Integer num, String str) {
        this.enable = enableMode;
        this.enableSlideUI = bool;
        this.enableEffectAnchor = bool2;
        this.effectHookDuration = l;
        this.effectHookFps = num;
        this.effectExtraExtractorImage = str;
    }
}
