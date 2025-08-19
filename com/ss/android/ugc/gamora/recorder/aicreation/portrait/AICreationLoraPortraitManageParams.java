package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraPortraitManageParams implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraPortraitManageParams> CREATOR = new Parcelable.Creator<AICreationLoraPortraitManageParams>() { // from class: X.0GO6
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraPortraitManageParams[] newArray(int i) {
            return new AICreationLoraPortraitManageParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraPortraitManageParams createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AiProfileModelResponse aiProfileModelResponse = (AiProfileModelResponse) parcel.readParcelable(AICreationLoraPortraitManageParams.class.getClassLoader());
            AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) parcel.readParcelable(AICreationLoraPortraitManageParams.class.getClassLoader());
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
            return new AICreationLoraPortraitManageParams(aiProfileModelResponse, aiPortraitModelListResponse, boolValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final AiProfileModelResponse a;
    public final AiPortraitModelListResponse b;
    public final Boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraPortraitManageParams)) {
            return false;
        }
        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParams = (AICreationLoraPortraitManageParams) obj;
        return Intrinsics.areEqual(this.a, aICreationLoraPortraitManageParams.a) && Intrinsics.areEqual(this.b, aICreationLoraPortraitManageParams.b) && Intrinsics.areEqual(this.c, aICreationLoraPortraitManageParams.c) && Intrinsics.areEqual(this.d, aICreationLoraPortraitManageParams.d) && Intrinsics.areEqual(this.e, aICreationLoraPortraitManageParams.e) && Intrinsics.areEqual(this.f, aICreationLoraPortraitManageParams.f) && Intrinsics.areEqual(this.g, aICreationLoraPortraitManageParams.g);
    }

    public final int hashCode() {
        AiProfileModelResponse aiProfileModelResponse = this.a;
        int iHashCode = (aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode()) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.b;
        int iHashCode2 = (iHashCode + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        String str = this.f;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraPortraitManageParams(data=");
        sb.append(this.a);
        sb.append(", multiPortraitList=");
        sb.append(this.b);
        sb.append(", showDeleteView=");
        sb.append(this.c);
        sb.append(", enterFrom=");
        sb.append(this.d);
        sb.append(", shootWay=");
        sb.append(this.e);
        sb.append(", aiEntrance=");
        sb.append(this.f);
        sb.append(", aigcType=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeParcelable(this.b, i);
        Boolean bool = this.c;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
    }

    public AICreationLoraPortraitManageParams(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, Boolean bool, String enterFrom, String shootWay, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.a = aiProfileModelResponse;
        this.b = aiPortraitModelListResponse;
        this.c = bool;
        this.d = enterFrom;
        this.e = shootWay;
        this.f = str;
        this.g = str2;
    }
}
