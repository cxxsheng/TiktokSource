package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CanvasInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class CanvasInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<CanvasInfo> CREATOR = new Parcelable.Creator<CanvasInfo>() { // from class: X.0zy8
        @Override // android.os.Parcelable.Creator
        public final CanvasInfo[] newArray(int i) {
            return new CanvasInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CanvasInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CanvasInfo(parcel.readString());
        }
    };

    @SerializedName("edit_canvas_config_name")
    public String editCanvasConfigName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.editCanvasConfigName);
    }

    public final String getEditCanvasConfigName() {
        return this.editCanvasConfigName;
    }

    public CanvasInfo() {
        this(null);
    }

    public final void setEditCanvasConfigName(String str) {
        this.editCanvasConfigName = str;
    }

    public CanvasInfo(String str) {
        this.editCanvasConfigName = str;
    }
}
