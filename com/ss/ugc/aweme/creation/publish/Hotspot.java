package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.Hotspot;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Hotspot implements Parcelable, Serializable {
    public static final Parcelable.Creator<Hotspot> CREATOR = new Parcelable.Creator<Hotspot>() { // from class: X.0L66
        @Override // android.os.Parcelable.Creator
        public final Hotspot[] newArray(int i) {
            return new Hotspot[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Hotspot createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Hotspot(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("hotspot_id")
    public String hotspotId;

    @SerializedName("keyword")
    public String keyword;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.keyword);
        dest.writeString(this.hotspotId);
    }

    public final String getHotspotId() {
        return this.hotspotId;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public Hotspot() {
        this(null, null);
    }

    public final void setHotspotId(String str) {
        this.hotspotId = str;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public Hotspot(String str, String str2) {
        this.keyword = str;
        this.hotspotId = str2;
    }
}
