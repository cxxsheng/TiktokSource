package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import X.C1374800llr;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EnhanceBasicCommonConfig {
    public static final C1374800llr Companion = new Object() { // from class: X.0llr
    };

    @SerializedName("default_strength")
    public final int defaultStrength;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("style")
    public final String style;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.style, Integer.valueOf(this.defaultStrength)};
    }

    public final EnhanceBasicCommonConfig copy(boolean z, String style, int i) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new EnhanceBasicCommonConfig(z, style, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnhanceBasicCommonConfig) {
            return CheckNpe.checkEqual(((EnhanceBasicCommonConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EnhanceBasicCommonConfig:%s,%s,%s", getObjects());
    }

    public final int getDefaultStrength() {
        return this.defaultStrength;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getStyle() {
        return this.style;
    }

    public EnhanceBasicCommonConfig() {
        this(false, "quick_switch", 50);
    }

    public EnhanceBasicCommonConfig(boolean z, String style, int i) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.enable = z;
        this.style = style;
        this.defaultStrength = i;
    }
}
