package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* loaded from: classes6.dex */
public final class InterestTagDetailFeedParam extends DetailFeedParam {
    public int labelOrder;
    public Integer tagId;
    public String tagName;

    public final int getLabelOrder() {
        return this.labelOrder;
    }

    public final Integer getTagId() {
        return this.tagId;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final void setLabelOrder(int i) {
        this.labelOrder = i;
    }

    public final void setTagId(Integer num) {
        this.tagId = num;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }
}
