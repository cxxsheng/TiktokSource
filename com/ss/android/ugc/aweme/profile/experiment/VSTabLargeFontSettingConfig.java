package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class VSTabLargeFontSettingConfig {

    @SerializedName("enable_entertainment_show_tab_large_font")
    public final int entertainmentShowTabLargeFontEnable;

    @SerializedName("enable_entertainment_tab_large_font")
    public final int entertainmentTabLargeFontEnable;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.entertainmentShowTabLargeFontEnable), Integer.valueOf(this.entertainmentTabLargeFontEnable)};
    }

    public final VSTabLargeFontSettingConfig copy(int i, int i2) {
        return new VSTabLargeFontSettingConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VSTabLargeFontSettingConfig) {
            return CheckNpe.checkEqual(((VSTabLargeFontSettingConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VSTabLargeFontSettingConfig:%s,%s", getObjects());
    }

    public final int getEntertainmentShowTabLargeFontEnable() {
        return this.entertainmentShowTabLargeFontEnable;
    }

    public final int getEntertainmentTabLargeFontEnable() {
        return this.entertainmentTabLargeFontEnable;
    }

    public VSTabLargeFontSettingConfig() {
        this(1, 1);
    }

    public VSTabLargeFontSettingConfig(int i, int i2) {
        this.entertainmentShowTabLargeFontEnable = i;
        this.entertainmentTabLargeFontEnable = i2;
    }
}
