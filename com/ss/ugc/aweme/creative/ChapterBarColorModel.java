package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ChapterBarColorModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChapterBarColorModel> CREATOR = new Parcelable.Creator<ChapterBarColorModel>() { // from class: X.0TrI
        @Override // android.os.Parcelable.Creator
        public final ChapterBarColorModel[] newArray(int i) {
            return new ChapterBarColorModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterBarColorModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChapterBarColorModel(parcel.readLong(), parcel.readString());
        }
    };

    @SerializedName("color")
    public String color;

    @SerializedName("timestamp")
    public long timestamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.timestamp);
        dest.writeString(this.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public ChapterBarColorModel() {
        this(0L, "");
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.color = str;
    }

    public ChapterBarColorModel(long j, String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.timestamp = j;
        this.color = color;
    }
}
