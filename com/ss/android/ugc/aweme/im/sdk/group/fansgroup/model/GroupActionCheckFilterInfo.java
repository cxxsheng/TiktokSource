package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckFilterInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupActionCheckFilterInfo implements Parcelable {
    public static final Parcelable.Creator<GroupActionCheckFilterInfo> CREATOR = new Parcelable.Creator<GroupActionCheckFilterInfo>() { // from class: X.0LmI
        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckFilterInfo[] newArray(int i) {
            return new GroupActionCheckFilterInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckFilterInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GroupActionCheckFilterInfo();
        }
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String a;

    @SerializedName("subtitle")
    public final String b;

    @SerializedName("title_icon_dark")
    public String c;

    @SerializedName("title_icon_light")
    public String d;

    @SerializedName("action_desc")
    public String e;

    @SerializedName("action_rule_list")
    public List<GroupActionCheckRule> f;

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
        return this.e;
    }

    public final List<GroupActionCheckRule> LIZIZ() {
        return this.f;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.c;
    }

    public final String LJFF() {
        return this.d;
    }
}
