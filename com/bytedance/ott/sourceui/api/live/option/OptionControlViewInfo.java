package com.bytedance.ott.sourceui.api.live.option;

import com.bytedance.ott.sourceui.api.live.option.suboption.OptionControlViewBackgroundInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class OptionControlViewInfo {
    public final String feedbackUrl;
    public final OptionControlViewBackgroundInfo fullBackgroundInfo;
    public final Boolean isShowFeedback;
    public final OptionControlViewBackgroundInfo landscapeBackgroundInfo;
    public final OptionControlViewBackgroundInfo portraitBackgroundInfo;

    private Object[] getObjects() {
        return new Object[]{this.portraitBackgroundInfo, this.landscapeBackgroundInfo, this.fullBackgroundInfo, this.feedbackUrl, this.isShowFeedback};
    }

    public final OptionControlViewInfo copy(OptionControlViewBackgroundInfo optionControlViewBackgroundInfo, OptionControlViewBackgroundInfo optionControlViewBackgroundInfo2, OptionControlViewBackgroundInfo optionControlViewBackgroundInfo3, String str, Boolean bool) {
        return new OptionControlViewInfo(optionControlViewBackgroundInfo, optionControlViewBackgroundInfo2, optionControlViewBackgroundInfo3, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionControlViewInfo) {
            return CheckNpe.checkEqual(((OptionControlViewInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionControlViewInfo:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getFeedbackUrl() {
        return this.feedbackUrl;
    }

    public final OptionControlViewBackgroundInfo getFullBackgroundInfo() {
        return this.fullBackgroundInfo;
    }

    public final OptionControlViewBackgroundInfo getLandscapeBackgroundInfo() {
        return this.landscapeBackgroundInfo;
    }

    public final OptionControlViewBackgroundInfo getPortraitBackgroundInfo() {
        return this.portraitBackgroundInfo;
    }

    public final Boolean isShowFeedback() {
        return this.isShowFeedback;
    }

    public OptionControlViewInfo() {
        this(null, null, null, null, null);
    }

    public OptionControlViewInfo(OptionControlViewBackgroundInfo optionControlViewBackgroundInfo, OptionControlViewBackgroundInfo optionControlViewBackgroundInfo2, OptionControlViewBackgroundInfo optionControlViewBackgroundInfo3, String str, Boolean bool) {
        this.portraitBackgroundInfo = optionControlViewBackgroundInfo;
        this.landscapeBackgroundInfo = optionControlViewBackgroundInfo2;
        this.fullBackgroundInfo = optionControlViewBackgroundInfo3;
        this.feedbackUrl = str;
        this.isShowFeedback = bool;
    }
}
