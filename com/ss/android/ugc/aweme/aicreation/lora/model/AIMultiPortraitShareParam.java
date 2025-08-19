package com.ss.android.ugc.aweme.aicreation.lora.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIMultiPortraitShareParam implements Parcelable {
    public static final Parcelable.Creator<AIMultiPortraitShareParam> CREATOR = new Parcelable.Creator<AIMultiPortraitShareParam>() { // from class: X.0GPS
        @Override // android.os.Parcelable.Creator
        public final AIMultiPortraitShareParam[] newArray(int i) {
            return new AIMultiPortraitShareParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIMultiPortraitShareParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIMultiPortraitShareParam(parcel.readString(), parcel.readString(), parcel.readString(), (IAIGCLoraService.MultiPortraitMobParam) parcel.readParcelable(AIMultiPortraitShareParam.class.getClassLoader()));
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final IAIGCLoraService.MultiPortraitMobParam d;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AIMultiPortraitShareParam) {
            return CheckNpe.checkEqual(((AIMultiPortraitShareParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIMultiPortraitShareParam:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeParcelable(this.d, i);
    }

    public AIMultiPortraitShareParam(String modelId, String effectId, String effectName, IAIGCLoraService.MultiPortraitMobParam mob) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.a = modelId;
        this.b = effectId;
        this.c = effectName;
        this.d = mob;
    }
}
