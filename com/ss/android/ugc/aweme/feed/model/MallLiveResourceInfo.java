package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class MallLiveResourceInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<MallLiveResourceInfo> CREATOR = new C445510HSg(MallLiveResourceInfo.class);

    @SerializedName("background_image")
    public UrlModel backgroundImage;

    @SerializedName("insert_position")
    public int insertPosition;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_image")
    public UrlModel titleImage;

    @SerializedName("track_params")
    public String trackParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.jumpSchema);
        parcel.writeString(this.trackParams);
        parcel.writeParcelable(this.backgroundImage, i);
        parcel.writeInt(this.insertPosition);
        parcel.writeParcelable(this.titleImage, i);
    }

    public final UrlModel getBackgroundImage() {
        return this.backgroundImage;
    }

    public final int getInsertPosition() {
        return this.insertPosition;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UrlModel getTitleImage() {
        return this.titleImage;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public MallLiveResourceInfo() {
        this.insertPosition = 1;
    }

    public final void setBackgroundImage(UrlModel urlModel) {
        this.backgroundImage = urlModel;
    }

    public final void setInsertPosition(int i) {
        this.insertPosition = i;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleImage(UrlModel urlModel) {
        this.titleImage = urlModel;
    }

    public final void setTrackParams(String str) {
        this.trackParams = str;
    }

    public MallLiveResourceInfo(Parcel parcel) {
        this.insertPosition = 1;
        this.title = parcel.readString();
        this.jumpSchema = parcel.readString();
        this.trackParams = parcel.readString();
        this.backgroundImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.insertPosition = parcel.readInt();
        this.titleImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
