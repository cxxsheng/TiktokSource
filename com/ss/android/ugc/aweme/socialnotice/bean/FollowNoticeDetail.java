package com.ss.android.ugc.aweme.socialnotice.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FollowNoticeDetail implements Serializable {

    @SerializedName("template_text")
    public String templateText;

    @SerializedName("template_value")
    public List<FollowNoticeDetailTemplateValue> templateValue;

    public final FollowNoticeDetail copy(String str, List<FollowNoticeDetailTemplateValue> list) {
        return new FollowNoticeDetail(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowNoticeDetail)) {
            return false;
        }
        FollowNoticeDetail followNoticeDetail = (FollowNoticeDetail) obj;
        return Intrinsics.areEqual(this.templateText, followNoticeDetail.templateText) && Intrinsics.areEqual(this.templateValue, followNoticeDetail.templateValue);
    }

    public int hashCode() {
        String str = this.templateText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<FollowNoticeDetailTemplateValue> list = this.templateValue;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowNoticeDetail(templateText=");
        sb.append(this.templateText);
        sb.append(", templateValue=");
        sb.append(this.templateValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTemplateText() {
        return this.templateText;
    }

    public final List<FollowNoticeDetailTemplateValue> getTemplateValue() {
        return this.templateValue;
    }

    public FollowNoticeDetail() {
        this(null, null);
    }

    public final void setTemplateText(String str) {
        this.templateText = str;
    }

    public final void setTemplateValue(List<FollowNoticeDetailTemplateValue> list) {
        this.templateValue = list;
    }

    public FollowNoticeDetail(String str, List<FollowNoticeDetailTemplateValue> list) {
        this.templateText = str;
        this.templateValue = list;
    }
}
