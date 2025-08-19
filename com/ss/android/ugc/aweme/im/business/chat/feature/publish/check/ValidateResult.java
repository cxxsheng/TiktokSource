package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateResult;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateRuleAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ValidateResult implements Parcelable {
    public static final Parcelable.Creator<ValidateResult> CREATOR = new Parcelable.Creator<ValidateResult>() { // from class: X.0xdn
        @Override // android.os.Parcelable.Creator
        public final ValidateResult[] newArray(int i) {
            return new ValidateResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ValidateResult createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ValidateRuleAction validateRuleActionCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                validateRuleActionCreateFromParcel = ValidateRuleAction.CREATOR.createFromParcel(parcel);
            }
            return new ValidateResult(boolValueOf, string, validateRuleActionCreateFromParcel, parcel.readString());
        }
    };

    @SerializedName("pass")
    public final Boolean a;

    @SerializedName("rule_name")
    public final String b;

    @SerializedName("action")
    public final ValidateRuleAction c;

    @SerializedName("rule_desc")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.a;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.b);
        ValidateRuleAction validateRuleAction = this.c;
        if (validateRuleAction == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            validateRuleAction.writeToParcel(dest, i);
        }
        dest.writeString(this.d);
    }

    public final ValidateRuleAction LIZ() {
        return this.c;
    }

    public final Boolean LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public ValidateResult() {
        this(Boolean.FALSE, null, null, null);
    }

    public ValidateResult(Boolean bool, String str, ValidateRuleAction validateRuleAction, String str2) {
        this.a = bool;
        this.b = str;
        this.c = validateRuleAction;
        this.d = str2;
    }
}
