package com.ss.android.ugc.aweme.material.videocut;

import X.C19815712Ye;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoCutDetailFeedParamNew extends DetailFeedParam {
    public transient C19815712Ye b;
    public String channelName = "jianying_douyin_bar_android";
    public String itemId = "";
    public long templateId;
    public TemplateInfo templateInfo;

    public final String getChannelName() {
        return this.channelName;
    }

    public final C19815712Ye getComplianceInfo() {
        return this.b;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final TemplateInfo getTemplateInfo() {
        return this.templateInfo;
    }

    public final void setComplianceInfo(C19815712Ye c19815712Ye) {
        this.b = c19815712Ye;
    }

    public final void setTemplateId(long j) {
        this.templateId = j;
    }

    public final void setTemplateInfo(TemplateInfo templateInfo) {
        this.templateInfo = templateInfo;
    }

    public final void setChannelName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelName = str;
    }

    public final void setItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemId = str;
    }
}
