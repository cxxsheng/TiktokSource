package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateRuleSection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PublicGroupCreateRuleSection implements Parcelable {
    public static final Parcelable.Creator<PublicGroupCreateRuleSection> CREATOR = new Parcelable.Creator<PublicGroupCreateRuleSection>() { // from class: X.0zxs
        @Override // android.os.Parcelable.Creator
        public final PublicGroupCreateRuleSection[] newArray(int i) {
            return new PublicGroupCreateRuleSection[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublicGroupCreateRuleSection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublicGroupCreateRuleSection();
        }
    };

    @SerializedName("cur_stage")
    public final int a = -1;

    @SerializedName("rule_list")
    public final List<PublicGroupCreateRule> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final int LIZ() {
        return this.a;
    }

    public final List<PublicGroupCreateRule> LIZIZ() {
        return this.b;
    }
}
