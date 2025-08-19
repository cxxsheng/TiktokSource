package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.Cover;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Cover implements Parcelable, Serializable {
    public static final Parcelable.Creator<Cover> CREATOR = new Parcelable.Creator<Cover>() { // from class: X.0LDJ
        @Override // android.os.Parcelable.Creator
        public final Cover[] newArray(int i) {
            return new Cover[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Cover createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Cover(parcel.readString());
        }
    };

    @SerializedName("cover_path")
    public String coverPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverPath);
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public Cover() {
        this(null);
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public Cover(String str) {
        this.coverPath = str;
    }
}
