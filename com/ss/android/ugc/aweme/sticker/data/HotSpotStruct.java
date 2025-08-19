package com.ss.android.ugc.aweme.sticker.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.HotSpotStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class HotSpotStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<HotSpotStruct> CREATOR = new Parcelable.Creator<HotSpotStruct>() { // from class: X.0Rse
        @Override // android.os.Parcelable.Creator
        public final HotSpotStruct[] newArray(int i) {
            return new HotSpotStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HotSpotStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HotSpotStruct(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("hotspot_id")
    public String hotSpotId;

    @SerializedName("hotspot_text")
    public String hotSpotWord;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.hotSpotWord);
        dest.writeString(this.hotSpotId);
    }

    public final String getHotSpotId() {
        return this.hotSpotId;
    }

    public final String getHotSpotWord() {
        return this.hotSpotWord;
    }

    public HotSpotStruct() {
        this(null, null);
    }

    public final void setHotSpotId(String str) {
        this.hotSpotId = str;
    }

    public final void setHotSpotWord(String str) {
        this.hotSpotWord = str;
    }

    public HotSpotStruct(String str, String str2) {
        this.hotSpotWord = str;
        this.hotSpotId = str2;
    }
}
