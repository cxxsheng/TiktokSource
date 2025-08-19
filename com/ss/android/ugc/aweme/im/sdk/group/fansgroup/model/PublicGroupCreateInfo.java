package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupCreateInfo implements Parcelable {
    public static final Parcelable.Creator<PublicGroupCreateInfo> CREATOR = new Parcelable.Creator<PublicGroupCreateInfo>() { // from class: X.0xhk
        @Override // android.os.Parcelable.Creator
        public final PublicGroupCreateInfo[] newArray(int i) {
            return new PublicGroupCreateInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublicGroupCreateInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublicGroupCreateInfo();
        }
    };

    @SerializedName("section_list")
    public final List<PublicGroupCreateRuleSection> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<PublicGroupCreateRuleSection> LIZ() {
        return this.a;
    }
}
