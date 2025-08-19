package com.ss.android.ugc.aweme.hotspot.hotflow.data.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class HotFlowCardInfoStruct implements Serializable {

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("aweme_list")
    public ArrayList<Aweme> awemeList;

    @SerializedName("comment_info")
    public Comment comment;

    @SerializedName("comment_list")
    public ArrayList<Comment> commentList;

    @SerializedName("desc")
    public String desc;

    @SerializedName("extend_discussion")
    public ArrayList<ExtendCommentStruct> extendCommentStruct;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("interaction_desc")
    public String interactDesc;

    @SerializedName("interaction_timestamp")
    public Long interactTime;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("comment_infos")
    public ArrayList<Comment> replyCommentList;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text_extra")
    public ArrayList<TextExtraStruct> textExtra;

    @SerializedName("uniq_id")
    public String uniqId;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final ArrayList<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final Comment getComment() {
        return this.comment;
    }

    public final ArrayList<Comment> getCommentList() {
        return this.commentList;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final ArrayList<ExtendCommentStruct> getExtendCommentStruct() {
        return this.extendCommentStruct;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getInteractDesc() {
        return this.interactDesc;
    }

    public final Long getInteractTime() {
        return this.interactTime;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final ArrayList<Comment> getReplyCommentList() {
        return this.replyCommentList;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final ArrayList<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public final String getUniqId() {
        return this.uniqId;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeList(ArrayList<Aweme> arrayList) {
        this.awemeList = arrayList;
    }

    public final void setComment(Comment comment) {
        this.comment = comment;
    }

    public final void setCommentList(ArrayList<Comment> arrayList) {
        this.commentList = arrayList;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExtendCommentStruct(ArrayList<ExtendCommentStruct> arrayList) {
        this.extendCommentStruct = arrayList;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setInteractDesc(String str) {
        this.interactDesc = str;
    }

    public final void setInteractTime(Long l) {
        this.interactTime = l;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setReplyCommentList(ArrayList<Comment> arrayList) {
        this.replyCommentList = arrayList;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTextExtra(ArrayList<TextExtraStruct> arrayList) {
        this.textExtra = arrayList;
    }

    public final void setUniqId(String str) {
        this.uniqId = str;
    }
}
