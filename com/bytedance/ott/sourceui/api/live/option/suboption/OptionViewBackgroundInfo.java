package com.bytedance.ott.sourceui.api.live.option.suboption;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class OptionViewBackgroundInfo {
    public final String backgroundColor;
    public final String backgroundGradientColor;
    public final String backgroundImageUrl;

    private Object[] getObjects() {
        return new Object[]{this.backgroundColor, this.backgroundGradientColor, this.backgroundImageUrl};
    }

    public final OptionViewBackgroundInfo copy(String str, String str2, String str3) {
        return new OptionViewBackgroundInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionViewBackgroundInfo) {
            return CheckNpe.checkEqual(((OptionViewBackgroundInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionViewBackgroundInfo:%s,%s,%s", getObjects());
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public OptionViewBackgroundInfo() {
        this(null, null, null);
    }

    public OptionViewBackgroundInfo(String str, String str2, String str3) {
        this.backgroundColor = str;
        this.backgroundGradientColor = str2;
        this.backgroundImageUrl = str3;
    }
}
