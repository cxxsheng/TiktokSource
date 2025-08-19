package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPG;
import X.C1740710vI2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes6.dex */
public class CommentContent extends BaseContent {

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String comment;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("media_type")
    public int mediaType;

    public String getAwemeId() {
        return this.awemeId;
    }

    public String getComment() {
        return this.comment;
    }

    public String getCommentId() {
        return this.commentId;
    }

    public UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            String str = this.comment;
            if (str != null && !str.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144bd));
                sb.append(" ");
                sb.append(this.comment);
                return StringBuilderCache.release(sb);
            }
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144bd);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144bd);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144bc);
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setCommentId(String str) {
        this.commentId = str;
    }

    public void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public void setMediaType(int i) {
        this.mediaType = i;
    }

    public static CommentContent obtain(C0MPG c0mpg) {
        CommentContent commentContent = new CommentContent();
        commentContent.setAwemeId(c0mpg.LIZJ);
        commentContent.setMediaType(c0mpg.LJFF);
        commentContent.setComment(c0mpg.LJI);
        commentContent.setCommentId(c0mpg.LIZIZ);
        commentContent.setType(CameraPositionSearchWaitTime.DEFAULT);
        commentContent.setCoverUrl(c0mpg.LIZ);
        return commentContent;
    }
}
