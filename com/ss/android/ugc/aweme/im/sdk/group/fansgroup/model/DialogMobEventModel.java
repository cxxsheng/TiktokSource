package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DialogMobEventModel implements Parcelable {
    public static final Parcelable.Creator<DialogMobEventModel> CREATOR = new Parcelable.Creator<DialogMobEventModel>() { // from class: X.0xhJ
        @Override // android.os.Parcelable.Creator
        public final DialogMobEventModel[] newArray(int i) {
            return new DialogMobEventModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DialogMobEventModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DialogMobEventModel();
        }
    };

    @SerializedName("event_name")
    public String a;

    @SerializedName("event_param")
    public Map<String, String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String LIZ() {
        return this.a;
    }

    public final Map<String, String> LIZIZ() {
        return this.b;
    }
}
