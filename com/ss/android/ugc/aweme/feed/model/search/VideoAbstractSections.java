package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class VideoAbstractSections implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoAbstractSections> CREATOR = new C445510HSg(VideoAbstractSections.class);
    public static final Companion Companion = new Companion();

    @SerializedName("content_text")
    public String contentText;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("jump_time")
    public long jumpTime;

    @SerializedName("text_extra")
    public List<? extends TextExtraStruct> textExtra;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("section_type")
    public int type;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.contentText);
        parcel.writeTypedList(this.textExtra);
        parcel.writeLong(this.jumpTime);
        parcel.writeLong(this.endTime);
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getJumpTime() {
        return this.jumpTime;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public VideoAbstractSections() {
        this.jumpTime = -1L;
        this.endTime = -1L;
    }

    public final void setContentText(String str) {
        this.contentText = str;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setJumpTime(long j) {
        this.jumpTime = j;
    }

    public final void setTextExtra(List<? extends TextExtraStruct> list) {
        this.textExtra = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public VideoAbstractSections(Parcel parcel) {
        this.jumpTime = -1L;
        this.endTime = -1L;
        this.type = parcel.readInt();
        this.title = parcel.readString();
        this.contentText = parcel.readString();
        this.textExtra = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.jumpTime = parcel.readLong();
        this.endTime = parcel.readLong();
    }
}
