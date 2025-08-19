package com.ss.ugc.aweme.creation.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.base.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class TextExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextExtra> CREATOR = new Parcelable.Creator<TextExtra>() { // from class: X.0L4V
        @Override // android.os.Parcelable.Creator
        public final TextExtra[] newArray(int i) {
            return new TextExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextExtra(parcel.readInt(), parcel.readInt(), TextExtraType.valueOf(parcel.readString()), (User) parcel.readParcelable(TextExtra.class.getClassLoader()), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("awemeId")
    public String awemeid;

    @SerializedName("end")
    public int end;

    @SerializedName("hashtag")
    public String hashtag;

    @SerializedName("start")
    public int start;

    @SerializedName("type")
    public TextExtraType type;

    @SerializedName("user")
    public User user;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.start);
        dest.writeInt(this.end);
        dest.writeString(this.type.name());
        dest.writeParcelable(this.user, i);
        dest.writeString(this.hashtag);
        dest.writeString(this.awemeid);
    }

    public final String getAwemeid() {
        return this.awemeid;
    }

    public final int getEnd() {
        return this.end;
    }

    public final String getHashtag() {
        return this.hashtag;
    }

    public final int getStart() {
        return this.start;
    }

    public final TextExtraType getType() {
        return this.type;
    }

    public final User getUser() {
        return this.user;
    }

    public TextExtra() {
        this(0, 0, TextExtraType.TextExtraTypeUser, null, null, null);
    }

    public final void setAwemeid(String str) {
        this.awemeid = str;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setHashtag(String str) {
        this.hashtag = str;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final void setType(TextExtraType textExtraType) {
        Intrinsics.checkNotNullParameter(textExtraType, "<set-?>");
        this.type = textExtraType;
    }

    public TextExtra(int i, int i2, TextExtraType type, User user, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.start = i;
        this.end = i2;
        this.type = type;
        this.user = user;
        this.hashtag = str;
        this.awemeid = str2;
    }
}
