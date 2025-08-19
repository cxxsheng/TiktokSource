package com.ss.android.ugc.aweme.miniluna.idl.listenlater;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AppendLaterListenDisplayInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AppendLaterListenDisplayInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AppendLaterListenDisplayInfo> CREATOR = new Parcelable.Creator<AppendLaterListenDisplayInfo>() { // from class: X.14Ew
        @Override // android.os.Parcelable.Creator
        public final AppendLaterListenDisplayInfo[] newArray(int i) {
            return new AppendLaterListenDisplayInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AppendLaterListenDisplayInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AppendLaterListenDisplayInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("snackbar_fallback_text")
    public String defaultText;

    @SerializedName("popview_fallback_text")
    public String popviewDefaultText;

    @SerializedName("popview_text")
    public String popviewTotalText;

    @SerializedName("snackbar_text")
    public String totalText;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.totalText);
        dest.writeString(this.defaultText);
        dest.writeString(this.popviewTotalText);
        dest.writeString(this.popviewDefaultText);
    }

    public final String getDefaultText() {
        return this.defaultText;
    }

    public final String getPopviewDefaultText() {
        return this.popviewDefaultText;
    }

    public final String getPopviewTotalText() {
        return this.popviewTotalText;
    }

    public final String getTotalText() {
        return this.totalText;
    }

    public AppendLaterListenDisplayInfo() {
        this(null, null, null, null);
    }

    public final void setDefaultText(String str) {
        this.defaultText = str;
    }

    public final void setPopviewDefaultText(String str) {
        this.popviewDefaultText = str;
    }

    public final void setPopviewTotalText(String str) {
        this.popviewTotalText = str;
    }

    public final void setTotalText(String str) {
        this.totalText = str;
    }

    public AppendLaterListenDisplayInfo(String str, String str2, String str3, String str4) {
        this.totalText = str;
        this.defaultText = str2;
        this.popviewTotalText = str3;
        this.popviewDefaultText = str4;
    }
}
