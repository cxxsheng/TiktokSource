package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class ComponentInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ComponentInfo> CREATOR = new C445510HSg(ComponentInfo.class);

    @SerializedName("desc_lines_limit")
    public int descLinesLimit;

    @SerializedName("hide_marquee")
    public boolean hideMarquee;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.descLinesLimit);
        parcel.writeByte(this.hideMarquee ? (byte) 1 : (byte) 0);
    }

    public ComponentInfo() {
    }

    public ComponentInfo(Parcel parcel) {
        boolean z;
        this.descLinesLimit = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideMarquee = z;
    }
}
