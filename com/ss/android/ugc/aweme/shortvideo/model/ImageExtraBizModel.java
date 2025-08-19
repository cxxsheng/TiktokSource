package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageExtraBizModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageExtraBizModel> CREATOR = new Creator();

    @SerializedName("mention_user")
    public List<String> mentionUser;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.mentionUser);
    }

    public final List<String> getMentionUser() {
        return this.mentionUser;
    }

    public ImageExtraBizModel() {
        this(null);
    }

    public static final class Creator implements Parcelable.Creator<ImageExtraBizModel> {
        @Override // android.os.Parcelable.Creator
        public final ImageExtraBizModel[] newArray(int i) {
            return new ImageExtraBizModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageExtraBizModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageExtraBizModel(parcel.createStringArrayList());
        }
    }

    public final void setMentionUser(List<String> list) {
        this.mentionUser = list;
    }

    public ImageExtraBizModel(List<String> list) {
        this.mentionUser = list;
    }
}
