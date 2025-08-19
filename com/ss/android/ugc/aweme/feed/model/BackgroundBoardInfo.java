package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes28.dex */
public final class BackgroundBoardInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackgroundBoardInfo> CREATOR = new C445510HSg(BackgroundBoardInfo.class);
    public static final Companion Companion = new Companion();

    @SerializedName("board_image_url")
    public final String boardImageUrl;

    @SerializedName("board_type")
    public final int boardType;

    @SerializedName("phrase")
    public final TitlePhrase titlePhrase;

    @SerializedName("tags")
    public final List<TitlePhrase> titleTag;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.boardType);
        parcel.writeString(this.boardImageUrl);
        parcel.writeParcelable(this.titlePhrase, i);
        parcel.writeTypedList(this.titleTag);
    }

    public final String getBoardImageUrl() {
        return this.boardImageUrl;
    }

    public final int getBoardType() {
        return this.boardType;
    }

    public final TitlePhrase getTitlePhrase() {
        return this.titlePhrase;
    }

    public final List<TitlePhrase> getTitleTag() {
        return this.titleTag;
    }

    public BackgroundBoardInfo() {
        this(0, null);
    }

    public BackgroundBoardInfo(Parcel parcel) {
        this(0, null);
        this.boardType = parcel.readInt();
        this.boardImageUrl = parcel.readString();
        this.titlePhrase = (TitlePhrase) parcel.readParcelable(TitlePhrase.class.getClassLoader());
        this.titleTag = parcel.createTypedArrayList(TitlePhrase.CREATOR);
    }

    public BackgroundBoardInfo(int i, String str) {
        this.boardType = i;
        this.boardImageUrl = str;
    }
}
