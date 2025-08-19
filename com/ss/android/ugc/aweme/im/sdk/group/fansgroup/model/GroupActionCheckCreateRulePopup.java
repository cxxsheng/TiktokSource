package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckCreateRulePopup;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupActionCheckCreateRulePopup implements Parcelable {
    public static final Parcelable.Creator<GroupActionCheckCreateRulePopup> CREATOR = new Parcelable.Creator<GroupActionCheckCreateRulePopup>() { // from class: X.0xhK
        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckCreateRulePopup[] newArray(int i) {
            return new GroupActionCheckCreateRulePopup[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GroupActionCheckCreateRulePopup createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GroupActionCheckCreateRulePopup();
        }
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a = "";

    @SerializedName("desc")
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
