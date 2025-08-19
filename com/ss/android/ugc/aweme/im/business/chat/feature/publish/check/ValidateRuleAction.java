package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateRuleAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ValidateRuleAction implements Parcelable {
    public static final Parcelable.Creator<ValidateRuleAction> CREATOR = new Parcelable.Creator<ValidateRuleAction>() { // from class: X.0xdo
        @Override // android.os.Parcelable.Creator
        public final ValidateRuleAction[] newArray(int i) {
            return new ValidateRuleAction[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ValidateRuleAction createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ValidateRuleAction(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("desc")
    public final String a;

    @SerializedName("schema")
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public ValidateRuleAction() {
        this("", "");
    }

    public ValidateRuleAction(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
