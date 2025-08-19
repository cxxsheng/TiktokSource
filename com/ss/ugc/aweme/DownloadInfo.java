package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.DownloadInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DownloadInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<DownloadInfo> CREATOR = new Parcelable.Creator<DownloadInfo>() { // from class: X.0Kgy
        @Override // android.os.Parcelable.Creator
        public final DownloadInfo[] newArray(int i) {
            return new DownloadInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DownloadInfo createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new DownloadInfo(string, string2, boolValueOf);
        }
    };

    @SerializedName("is_local")
    public Boolean isLocal;

    @SerializedName("uri_id")
    public String uriId;

    @SerializedName("url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.url);
        dest.writeString(this.uriId);
        Boolean bool = this.isLocal;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final String getUriId() {
        return this.uriId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean isLocal() {
        return this.isLocal;
    }

    public DownloadInfo() {
        this(null, null, null);
    }

    public final void setLocal(Boolean bool) {
        this.isLocal = bool;
    }

    public final void setUriId(String str) {
        this.uriId = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public DownloadInfo(String str, String str2, Boolean bool) {
        this.url = str;
        this.uriId = str2;
        this.isLocal = bool;
    }
}
