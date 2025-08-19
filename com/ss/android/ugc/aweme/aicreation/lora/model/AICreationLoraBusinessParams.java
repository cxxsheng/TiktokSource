package com.ss.android.ugc.aweme.aicreation.lora.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AIMultiPortraitShareParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraBusinessParams implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraBusinessParams> CREATOR = new Parcelable.Creator<AICreationLoraBusinessParams>() { // from class: X.0GPQ
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraBusinessParams[] newArray(int i) {
            return new AICreationLoraBusinessParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraBusinessParams createFromParcel(Parcel parcel) {
            AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnlyCreateFromParcel;
            AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(AICreationLoraBusinessParams.class.getClassLoader());
            ShortVideoContext shortVideoContext = (ShortVideoContext) parcel.readParcelable(AICreationLoraBusinessParams.class.getClassLoader());
            AIMultiPortraitShareParam aIMultiPortraitShareParamCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aICreationLoraCreatePortraitOnlyCreateFromParcel = null;
            } else {
                aICreationLoraCreatePortraitOnlyCreateFromParcel = AICreationLoraCreatePortraitOnly.CREATOR.createFromParcel(parcel);
            }
            AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = aICreationLoraCreatePortraitOnlyCreateFromParcel;
            if (parcel.readInt() == 0) {
                aICreationLoraCustomBusinessParamsCreateFromParcel = null;
            } else {
                aICreationLoraCustomBusinessParamsCreateFromParcel = AICreationLoraCustomBusinessParams.CREATOR.createFromParcel(parcel);
            }
            AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = aICreationLoraCustomBusinessParamsCreateFromParcel;
            if (parcel.readInt() != 0) {
                aIMultiPortraitShareParamCreateFromParcel = AIMultiPortraitShareParam.CREATOR.createFromParcel(parcel);
            }
            return new AICreationLoraBusinessParams(string, string2, effect, shortVideoContext, aICreationLoraCreatePortraitOnly, aICreationLoraCustomBusinessParams, aIMultiPortraitShareParamCreateFromParcel);
        }
    };
    public final String a;
    public final String b;
    public final Effect c;
    public final ShortVideoContext d;
    public final AICreationLoraCreatePortraitOnly e;
    public final AICreationLoraCustomBusinessParams f;
    public final AIMultiPortraitShareParam g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraBusinessParams)) {
            return false;
        }
        AICreationLoraBusinessParams aICreationLoraBusinessParams = (AICreationLoraBusinessParams) obj;
        return Intrinsics.areEqual(this.a, aICreationLoraBusinessParams.a) && Intrinsics.areEqual(this.b, aICreationLoraBusinessParams.b) && Intrinsics.areEqual(this.c, aICreationLoraBusinessParams.c) && Intrinsics.areEqual(this.d, aICreationLoraBusinessParams.d) && Intrinsics.areEqual(this.e, aICreationLoraBusinessParams.e) && Intrinsics.areEqual(this.f, aICreationLoraBusinessParams.f) && Intrinsics.areEqual(this.g, aICreationLoraBusinessParams.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Effect effect = this.c;
        int iHashCode3 = (iHashCode2 + (effect == null ? 0 : effect.hashCode())) * 31;
        ShortVideoContext shortVideoContext = this.d;
        int iHashCode4 = (iHashCode3 + (shortVideoContext == null ? 0 : shortVideoContext.hashCode())) * 31;
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = this.e;
        int iHashCode5 = (iHashCode4 + (aICreationLoraCreatePortraitOnly == null ? 0 : aICreationLoraCreatePortraitOnly.hashCode())) * 31;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.f;
        int iHashCode6 = (iHashCode5 + (aICreationLoraCustomBusinessParams == null ? 0 : aICreationLoraCustomBusinessParams.hashCode())) * 31;
        AIMultiPortraitShareParam aIMultiPortraitShareParam = this.g;
        return iHashCode6 + (aIMultiPortraitShareParam != null ? aIMultiPortraitShareParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraBusinessParams(stickerId=");
        sb.append(this.a);
        sb.append(", styleId=");
        sb.append(this.b);
        sb.append(", effect=");
        sb.append(this.c);
        sb.append(", shortVideoContext=");
        sb.append(this.d);
        sb.append(", createPortraitOnlyData=");
        sb.append(this.e);
        sb.append(", aiLoraCustomPrams=");
        sb.append(this.f);
        sb.append(", multiPortraitShareParam=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeParcelable(this.c, i);
        dest.writeParcelable(this.d, i);
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = this.e;
        if (aICreationLoraCreatePortraitOnly == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationLoraCreatePortraitOnly.writeToParcel(dest, i);
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.f;
        if (aICreationLoraCustomBusinessParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationLoraCustomBusinessParams.writeToParcel(dest, i);
        }
        AIMultiPortraitShareParam aIMultiPortraitShareParam = this.g;
        if (aIMultiPortraitShareParam == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIMultiPortraitShareParam.writeToParcel(dest, i);
        }
    }

    public /* synthetic */ AICreationLoraBusinessParams(String str, String str2, Effect effect, ShortVideoContext shortVideoContext, AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly, AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams) {
        this(str, str2, effect, shortVideoContext, aICreationLoraCreatePortraitOnly, aICreationLoraCustomBusinessParams, null);
    }

    public AICreationLoraBusinessParams(String str, String str2, Effect effect, ShortVideoContext shortVideoContext, AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly, AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams, AIMultiPortraitShareParam aIMultiPortraitShareParam) {
        this.a = str;
        this.b = str2;
        this.c = effect;
        this.d = shortVideoContext;
        this.e = aICreationLoraCreatePortraitOnly;
        this.f = aICreationLoraCustomBusinessParams;
        this.g = aIMultiPortraitShareParam;
    }
}
