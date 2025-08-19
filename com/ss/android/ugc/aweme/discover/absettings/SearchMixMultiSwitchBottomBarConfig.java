package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class SearchMixMultiSwitchBottomBarConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("button_reshow_time")
    public final float buttonReshowTime;

    @SerializedName("double_column_enable")
    public final int doubleColumnEnable;

    @SerializedName("double_column_record_clicked")
    public final int doubleColumnRecordClicked;

    @SerializedName("double_column_style")
    public final int doubleColumnStyle;

    @SerializedName("strict_verify_double_column_style")
    public final int strictVerifyDoubleColumnStyle;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.doubleColumnEnable), Integer.valueOf(this.strictVerifyDoubleColumnStyle), Integer.valueOf(this.doubleColumnRecordClicked), Integer.valueOf(this.doubleColumnStyle), Float.valueOf(this.buttonReshowTime)};
    }

    public final SearchMixMultiSwitchBottomBarConfig copy(int i, int i2, int i3, int i4, float f) {
        return new SearchMixMultiSwitchBottomBarConfig(i, i2, i3, i4, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchMixMultiSwitchBottomBarConfig) {
            return CheckNpe.checkEqual(((SearchMixMultiSwitchBottomBarConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchMixMultiSwitchBottomBarConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final float getButtonReshowTime() {
        return this.buttonReshowTime;
    }

    public final int getDoubleColumnEnable() {
        return this.doubleColumnEnable;
    }

    public final int getDoubleColumnRecordClicked() {
        return this.doubleColumnRecordClicked;
    }

    public final int getDoubleColumnStyle() {
        return this.doubleColumnStyle;
    }

    public final int getStrictVerifyDoubleColumnStyle() {
        return this.strictVerifyDoubleColumnStyle;
    }

    public final boolean enable() {
        if (this.doubleColumnEnable == 1) {
            return true;
        }
        return false;
    }

    public final boolean needRecordClick() {
        if (this.doubleColumnRecordClicked == 1) {
            return true;
        }
        return false;
    }

    public final boolean needVerifyServerType() {
        if (this.strictVerifyDoubleColumnStyle == 1) {
            return true;
        }
        return false;
    }

    public SearchMixMultiSwitchBottomBarConfig() {
        this(0, 0, 0, 0, 0.5f);
    }

    public SearchMixMultiSwitchBottomBarConfig(int i, int i2, int i3, int i4, float f) {
        this.doubleColumnEnable = i;
        this.strictVerifyDoubleColumnStyle = i2;
        this.doubleColumnRecordClicked = i3;
        this.doubleColumnStyle = i4;
        this.buttonReshowTime = f;
    }
}
