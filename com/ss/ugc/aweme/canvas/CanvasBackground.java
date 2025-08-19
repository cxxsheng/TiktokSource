package com.ss.ugc.aweme.canvas;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CanvasBackground implements Parcelable, Serializable {
    public static final Parcelable.Creator<CanvasBackground> CREATOR = new Parcelable.Creator<CanvasBackground>() { // from class: X.0L7k
        @Override // android.os.Parcelable.Creator
        public final CanvasBackground[] newArray(int i) {
            return new CanvasBackground[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CanvasBackground createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CanvasBackground(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("bottom_color")
    public String bottomColor;

    @SerializedName("file_path")
    public String filePath;

    @SerializedName("top_color")
    public String topColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.filePath);
        dest.writeString(this.topColor);
        dest.writeString(this.bottomColor);
    }

    public final String getBottomColor() {
        return this.bottomColor;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getTopColor() {
        return this.topColor;
    }

    public CanvasBackground() {
        this(null, null, null);
    }

    public final void setBottomColor(String str) {
        this.bottomColor = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setTopColor(String str) {
        this.topColor = str;
    }

    public CanvasBackground(String str, String str2, String str3) {
        this.filePath = str;
        this.topColor = str2;
        this.bottomColor = str3;
    }
}
