package com.ss.android.ugc.aweme.profile.ui.commercialize;

import X.C1918780zvF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AvatarDecorationAtmosphere implements Serializable {
    public static final C1918780zvF Companion = new Object() { // from class: X.0zvF
    };

    @SerializedName("native_btn_bg")
    public final String buttonBackground;

    @SerializedName("native_btn_color")
    public final String buttonTextColor;

    public final AvatarDecorationAtmosphere copy(String str, String str2) {
        return new AvatarDecorationAtmosphere(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvatarDecorationAtmosphere)) {
            return false;
        }
        AvatarDecorationAtmosphere avatarDecorationAtmosphere = (AvatarDecorationAtmosphere) obj;
        return Intrinsics.areEqual(this.buttonBackground, avatarDecorationAtmosphere.buttonBackground) && Intrinsics.areEqual(this.buttonTextColor, avatarDecorationAtmosphere.buttonTextColor);
    }

    public int hashCode() {
        String str = this.buttonBackground;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonTextColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarDecorationAtmosphere(buttonBackground=");
        sb.append(this.buttonBackground);
        sb.append(", buttonTextColor=");
        sb.append(this.buttonTextColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButtonBackground() {
        return this.buttonBackground;
    }

    public final String getButtonTextColor() {
        return this.buttonTextColor;
    }

    public AvatarDecorationAtmosphere() {
        this(null, null);
    }

    public AvatarDecorationAtmosphere(String str, String str2) {
        this.buttonBackground = str;
        this.buttonTextColor = str2;
    }
}
