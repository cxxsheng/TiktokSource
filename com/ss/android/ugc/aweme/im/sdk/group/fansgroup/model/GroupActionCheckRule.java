package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckRule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupActionCheckRule implements Parcelable {
    public static final Parcelable.Creator<GroupActionCheckRule> CREATOR = new Parcelable.Creator<GroupActionCheckRule>() { // from class: X.0LmM
        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckRule[] newArray(int i) {
            return new GroupActionCheckRule[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckRule createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GroupActionCheckRule();
        }
    };

    @SerializedName("group_action_rule_check_type")
    public final Integer a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String b;

    @SerializedName("subtitle")
    public final String c;

    @SerializedName("is_match")
    public Boolean d;

    @SerializedName("icon_url")
    public String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Integer LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final Boolean LIZLLL() {
        return this.d;
    }
}
