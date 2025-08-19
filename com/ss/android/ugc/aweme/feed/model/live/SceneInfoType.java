package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class SceneInfoType implements Serializable, Parcelable {
    public static final Parcelable.Creator<SceneInfoType> CREATOR = new C445510HSg(SceneInfoType.class);

    @SerializedName("is_life")
    public boolean isLife;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isLife ? (byte) 1 : (byte) 0);
    }

    public SceneInfoType() {
    }

    public SceneInfoType(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLife = z;
    }
}
