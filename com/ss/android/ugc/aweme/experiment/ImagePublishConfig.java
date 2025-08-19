package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ImagePublishConfig implements Serializable {

    @SerializedName("panel_publish_label_enable")
    public Integer commentPanelGuide = 0;

    @SerializedName("comment_entry")
    public Integer commentEntry = 0;

    @SerializedName("notice_entry")
    public Integer noticeEntry = 0;

    public final Integer getCommentEntry() {
        return this.commentEntry;
    }

    public final Integer getCommentPanelGuide() {
        return this.commentPanelGuide;
    }

    public final Integer getNoticeEntry() {
        return this.noticeEntry;
    }

    public final void setCommentEntry(Integer num) {
        this.commentEntry = num;
    }

    public final void setCommentPanelGuide(Integer num) {
        this.commentPanelGuide = num;
    }

    public final void setNoticeEntry(Integer num) {
        this.noticeEntry = num;
    }
}
