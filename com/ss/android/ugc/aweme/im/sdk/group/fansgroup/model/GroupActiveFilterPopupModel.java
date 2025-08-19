package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C03U3;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActiveFilterPopupModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupActiveFilterPopupModel implements Parcelable {
    public static final Parcelable.Creator<GroupActiveFilterPopupModel> CREATOR = new Parcelable.Creator<GroupActiveFilterPopupModel>() { // from class: X.0xhi
        @Override // android.os.Parcelable.Creator
        public final GroupActiveFilterPopupModel[] newArray(int i) {
            return new GroupActiveFilterPopupModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupActiveFilterPopupModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GroupActiveFilterPopupModel();
        }
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("subtitle")
    public String b;

    @SerializedName("exempt_count")
    public Integer c;

    @SerializedName("group_active_rules")
    public List<C03U3> d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<C03U3> LIZ() {
        return this.d;
    }

    public final Integer LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String LIZLLL() {
        return this.a;
    }
}
