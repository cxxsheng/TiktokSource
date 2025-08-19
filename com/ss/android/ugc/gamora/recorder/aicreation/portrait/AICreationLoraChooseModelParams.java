package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraChooseModelParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraChooseModelParams implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraChooseModelParams> CREATOR = new Parcelable.Creator<AICreationLoraChooseModelParams>() { // from class: X.0GSW
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraChooseModelParams[] newArray(int i) {
            return new AICreationLoraChooseModelParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraChooseModelParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AICreationLoraChooseModelParams(parcel.readString(), (IAIGCLoraService.ICreateModelCallback) parcel.readSerializable());
        }
    };
    public final String a;
    public final IAIGCLoraService.ICreateModelCallback b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraChooseModelParams)) {
            return false;
        }
        AICreationLoraChooseModelParams aICreationLoraChooseModelParams = (AICreationLoraChooseModelParams) obj;
        return Intrinsics.areEqual(this.a, aICreationLoraChooseModelParams.a) && Intrinsics.areEqual(this.b, aICreationLoraChooseModelParams.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IAIGCLoraService.ICreateModelCallback iCreateModelCallback = this.b;
        return iHashCode + (iCreateModelCallback != null ? iCreateModelCallback.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraChooseModelParams(finishBtn=");
        sb.append(this.a);
        sb.append(", callback=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeSerializable(this.b);
    }

    public AICreationLoraChooseModelParams() {
        this(null, null);
    }

    public AICreationLoraChooseModelParams(String str, IAIGCLoraService.ICreateModelCallback iCreateModelCallback) {
        this.a = str;
        this.b = iCreateModelCallback;
    }
}
