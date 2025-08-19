package com.ss.android.ugc.aweme.aicreation.lora.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.aicreation.lora.model.AILoraMultiPortraitMobParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AILoraMultiPortraitMobParams implements Parcelable {
    public static final Parcelable.Creator<AILoraMultiPortraitMobParams> CREATOR = new Parcelable.Creator<AILoraMultiPortraitMobParams>() { // from class: X.0AxL
        @Override // android.os.Parcelable.Creator
        public final AILoraMultiPortraitMobParams[] newArray(int i) {
            return new AILoraMultiPortraitMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AILoraMultiPortraitMobParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AILoraMultiPortraitMobParams(parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AILoraMultiPortraitMobParams) {
            return CheckNpe.checkEqual(((AILoraMultiPortraitMobParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AILoraMultiPortraitMobParams:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    public AILoraMultiPortraitMobParams(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.a = enterFrom;
        this.b = enterMethod;
    }
}
