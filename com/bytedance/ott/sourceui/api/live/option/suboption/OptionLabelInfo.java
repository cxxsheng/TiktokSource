package com.bytedance.ott.sourceui.api.live.option.suboption;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class OptionLabelInfo {
    public final String backgroundGradientColor;
    public final String backgroundPureColor;
    public final Integer defaultBackgroundRes;
    public final String labelText;
    public final String labelTextColor;

    private Object[] getObjects() {
        return new Object[]{this.labelText, this.labelTextColor, this.backgroundGradientColor, this.backgroundPureColor, this.defaultBackgroundRes};
    }

    public final OptionLabelInfo copy(String str, String str2, String str3, String str4, Integer num) {
        return new OptionLabelInfo(str, str2, str3, str4, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionLabelInfo) {
            return CheckNpe.checkEqual(((OptionLabelInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionLabelInfo:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final String getBackgroundPureColor() {
        return this.backgroundPureColor;
    }

    public final Integer getDefaultBackgroundRes() {
        return this.defaultBackgroundRes;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final String getLabelTextColor() {
        return this.labelTextColor;
    }

    public OptionLabelInfo() {
        this(null, null, null, null, null);
    }

    public OptionLabelInfo(String str, String str2, String str3, String str4, Integer num) {
        this.labelText = str;
        this.labelTextColor = str2;
        this.backgroundGradientColor = str3;
        this.backgroundPureColor = str4;
        this.defaultBackgroundRes = num;
    }
}
