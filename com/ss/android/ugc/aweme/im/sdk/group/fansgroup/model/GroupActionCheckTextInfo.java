package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckTextInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupActionCheckTextInfo implements Parcelable {
    public static final Parcelable.Creator<GroupActionCheckTextInfo> CREATOR = new Parcelable.Creator<GroupActionCheckTextInfo>() { // from class: X.0xgY
        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckTextInfo[] newArray(int i) {
            return new GroupActionCheckTextInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckTextInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GroupActionCheckTextInfo();
        }
    };

    @SerializedName("tips")
    public String a = "";

    @SerializedName("button_text")
    public String b = "";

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
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }
}
