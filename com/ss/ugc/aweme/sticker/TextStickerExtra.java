package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.sticker.TextStickerExtra;
import com.ss.ugc.aweme.sticker.TextStickerExtraType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class TextStickerExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextStickerExtra> CREATOR = new Parcelable.Creator<TextStickerExtra>() { // from class: X.0LEC
        @Override // android.os.Parcelable.Creator
        public final TextStickerExtra[] newArray(int i) {
            return new TextStickerExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerExtra createFromParcel(Parcel parcel) {
            TextStickerExtraType textStickerExtraTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                textStickerExtraTypeValueOf = null;
            } else {
                textStickerExtraTypeValueOf = TextStickerExtraType.valueOf(parcel.readString());
            }
            return new TextStickerExtra(textStickerExtraTypeValueOf, parcel.readInt(), parcel.readInt(), (User) parcel.readParcelable(TextStickerExtra.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName("end")
    public int end;

    @SerializedName("hashtag")
    public String hashtag;

    @SerializedName("start")
    public int start;

    @SerializedName("type")
    public TextStickerExtraType type;

    @SerializedName("user")
    public User user;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        TextStickerExtraType textStickerExtraType = this.type;
        if (textStickerExtraType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(textStickerExtraType.name());
        }
        dest.writeInt(this.start);
        dest.writeInt(this.end);
        dest.writeParcelable(this.user, i);
        dest.writeString(this.hashtag);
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

    public final TextStickerExtraType getType() {
        return this.type;
    }

    public final User getUser() {
        return this.user;
    }

    public TextStickerExtra() {
        this(TextStickerExtraType.HashTag, 0, 0, null, null);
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

    public final void setType(TextStickerExtraType textStickerExtraType) {
        this.type = textStickerExtraType;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public TextStickerExtra(TextStickerExtraType textStickerExtraType, int i, int i2, User user, String str) {
        this.type = textStickerExtraType;
        this.start = i;
        this.end = i2;
        this.user = user;
        this.hashtag = str;
    }
}
