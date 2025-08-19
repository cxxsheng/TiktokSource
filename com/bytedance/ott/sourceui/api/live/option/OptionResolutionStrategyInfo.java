package com.bytedance.ott.sourceui.api.live.option;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class OptionResolutionStrategyInfo {
    public final String otherSubtitle;
    public final String recommendSubtitle;
    public final int resolutionLimit;
    public final boolean resolutionStrategyEnabled;
    public final String xsgGuideResolutionLabelText;
    public final String xsgOnlyResolutionLabelText;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.resolutionStrategyEnabled), Integer.valueOf(this.resolutionLimit), this.xsgOnlyResolutionLabelText, this.xsgGuideResolutionLabelText, this.recommendSubtitle, this.otherSubtitle};
    }

    public final OptionResolutionStrategyInfo copy(boolean z, int i, String str, String str2, String str3, String str4) {
        return new OptionResolutionStrategyInfo(z, i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionResolutionStrategyInfo) {
            return CheckNpe.checkEqual(((OptionResolutionStrategyInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionResolutionStrategyInfo:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getOtherSubtitle() {
        return this.otherSubtitle;
    }

    public final String getRecommendSubtitle() {
        return this.recommendSubtitle;
    }

    public final int getResolutionLimit() {
        return this.resolutionLimit;
    }

    public final boolean getResolutionStrategyEnabled() {
        return this.resolutionStrategyEnabled;
    }

    public final String getXsgGuideResolutionLabelText() {
        return this.xsgGuideResolutionLabelText;
    }

    public final String getXsgOnlyResolutionLabelText() {
        return this.xsgOnlyResolutionLabelText;
    }

    public OptionResolutionStrategyInfo(boolean z, int i, String str, String str2, String str3, String str4) {
        this.resolutionStrategyEnabled = z;
        this.resolutionLimit = i;
        this.xsgOnlyResolutionLabelText = str;
        this.xsgGuideResolutionLabelText = str2;
        this.recommendSubtitle = str3;
        this.otherSubtitle = str4;
    }
}
