package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class HotSpotCommentInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<HotSpotCommentInfo> CREATOR = new C445510HSg(HotSpotCommentInfo.class);

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("data_source")
    public String dataSource;

    @SerializedName("discussion_page_schema")
    public String discussionPageSchema;

    @SerializedName("is_gray")
    public String isGray;

    @SerializedName("sentence")
    public String sentence;

    @SerializedName("sentence_id")
    public String sentenceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.sentence);
        parcel.writeString(this.sentenceId);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeString(this.dataSource);
        parcel.writeString(this.isGray);
        parcel.writeString(this.discussionPageSchema);
    }

    public HotSpotCommentInfo() {
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDataSource() {
        return this.dataSource;
    }

    public final String getDiscussionPageSchema() {
        return this.discussionPageSchema;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String isGray() {
        return this.isGray;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setDataSource(String str) {
        this.dataSource = str;
    }

    public final void setDiscussionPageSchema(String str) {
        this.discussionPageSchema = str;
    }

    public final void setGray(String str) {
        this.isGray = str;
    }

    public final void setSentence(String str) {
        this.sentence = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public HotSpotCommentInfo(Parcel parcel) {
        this.sentence = parcel.readString();
        this.sentenceId = parcel.readString();
        this.title = parcel.readString();
        this.coverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dataSource = parcel.readString();
        this.isGray = parcel.readString();
        this.discussionPageSchema = parcel.readString();
    }
}
