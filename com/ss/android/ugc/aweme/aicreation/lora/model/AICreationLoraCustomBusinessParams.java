package com.ss.android.ugc.aweme.aicreation.lora.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraCustomBusinessParams implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraCustomBusinessParams> CREATOR = new Parcelable.Creator<AICreationLoraCustomBusinessParams>() { // from class: X.0GLg
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraCustomBusinessParams[] newArray(int i) {
            return new AICreationLoraCustomBusinessParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraCustomBusinessParams createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AiProfileModelResponse aiProfileModelResponse = (AiProfileModelResponse) parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader());
            LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader());
            MultiLoraTemplateList multiLoraTemplateListCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Effect effect = (Effect) parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader());
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams = (AICreationLoraCustomBusinessReEnterOriginalParams) parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader());
            AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader());
            if (parcel.readInt() != 0) {
                multiLoraTemplateListCreateFromParcel = MultiLoraTemplateList.CREATOR.createFromParcel(parcel);
            }
            return new AICreationLoraCustomBusinessParams(aiProfileModelResponse, loraUgcPrompt, arrayList, z, z2, effect, string, z3, aICreationLoraCustomBusinessReEnterOriginalParams, aiPortraitModelListResponse, multiLoraTemplateListCreateFromParcel, (AICreationRetryContext) parcel.readParcelable(AICreationLoraCustomBusinessParams.class.getClassLoader()), parcel.readString());
        }
    };
    public final AiProfileModelResponse a;
    public final LoraUgcPrompt b;
    public final List<AigcRefImageResource> c;
    public final boolean d;
    public final boolean e;
    public final Effect f;
    public final String g;
    public final boolean h;
    public final AICreationLoraCustomBusinessReEnterOriginalParams i;
    public final AiPortraitModelListResponse j;
    public final MultiLoraTemplateList k;
    public final AICreationRetryContext l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8550m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraCustomBusinessParams)) {
            return false;
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = (AICreationLoraCustomBusinessParams) obj;
        return Intrinsics.areEqual(this.a, aICreationLoraCustomBusinessParams.a) && Intrinsics.areEqual(this.b, aICreationLoraCustomBusinessParams.b) && Intrinsics.areEqual(this.c, aICreationLoraCustomBusinessParams.c) && this.d == aICreationLoraCustomBusinessParams.d && this.e == aICreationLoraCustomBusinessParams.e && Intrinsics.areEqual(this.f, aICreationLoraCustomBusinessParams.f) && Intrinsics.areEqual(this.g, aICreationLoraCustomBusinessParams.g) && this.h == aICreationLoraCustomBusinessParams.h && Intrinsics.areEqual(this.i, aICreationLoraCustomBusinessParams.i) && Intrinsics.areEqual(this.j, aICreationLoraCustomBusinessParams.j) && Intrinsics.areEqual(this.k, aICreationLoraCustomBusinessParams.k) && Intrinsics.areEqual(this.l, aICreationLoraCustomBusinessParams.l) && Intrinsics.areEqual(this.f8550m, aICreationLoraCustomBusinessParams.f8550m);
    }

    public final int hashCode() {
        AiProfileModelResponse aiProfileModelResponse = this.a;
        int iHashCode = (aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode()) * 31;
        LoraUgcPrompt loraUgcPrompt = this.b;
        int iHashCode2 = (iHashCode + (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode())) * 31;
        List<AigcRefImageResource> list = this.c;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.d ? 1231 : 1237)) * 31) + (this.e ? 1231 : 1237)) * 31;
        Effect effect = this.f;
        int iHashCode4 = (iHashCode3 + (effect == null ? 0 : effect.hashCode())) * 31;
        String str = this.g;
        int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + (this.h ? 1231 : 1237)) * 31;
        AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams = this.i;
        int iHashCode6 = (iHashCode5 + (aICreationLoraCustomBusinessReEnterOriginalParams == null ? 0 : aICreationLoraCustomBusinessReEnterOriginalParams.hashCode())) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.j;
        int iHashCode7 = (iHashCode6 + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        MultiLoraTemplateList multiLoraTemplateList = this.k;
        int iHashCode8 = (iHashCode7 + (multiLoraTemplateList == null ? 0 : multiLoraTemplateList.hashCode())) * 31;
        AICreationRetryContext aICreationRetryContext = this.l;
        int iHashCode9 = (iHashCode8 + (aICreationRetryContext == null ? 0 : aICreationRetryContext.hashCode())) * 31;
        String str2 = this.f8550m;
        return iHashCode9 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AICreationLoraCustomBusinessParams(aiLoraModel=" + this.a + ", presetKeywords=" + this.b + ", presetRefImage=" + this.c + ", needGenerateSticker=" + this.d + ", needCustomKeywords=" + this.e + ", effect=" + this.f + ", lokiParamStr=" + this.g + ", reEnter=" + this.h + ", originalParamsWhenReEnter=" + this.i + ", aiLoraModelList=" + this.j + ", loraMultiPersonTemplateInfo=" + this.k + ", loraRetryContext=" + this.l + ", loraGenerateResourceType=" + this.f8550m + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeParcelable(this.b, i);
        List<AigcRefImageResource> list = this.c;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AigcRefImageResource> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeInt(this.d ? 1 : 0);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeParcelable(this.f, i);
        dest.writeString(this.g);
        dest.writeInt(this.h ? 1 : 0);
        dest.writeParcelable(this.i, i);
        dest.writeParcelable(this.j, i);
        MultiLoraTemplateList multiLoraTemplateList = this.k;
        if (multiLoraTemplateList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            multiLoraTemplateList.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.l, i);
        dest.writeString(this.f8550m);
    }

    public AICreationLoraCustomBusinessParams(AiProfileModelResponse aiProfileModelResponse, LoraUgcPrompt loraUgcPrompt, List<AigcRefImageResource> list, boolean z, boolean z2, Effect effect, String str, boolean z3, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, AiPortraitModelListResponse aiPortraitModelListResponse, MultiLoraTemplateList multiLoraTemplateList, AICreationRetryContext aICreationRetryContext, String str2) {
        this.a = aiProfileModelResponse;
        this.b = loraUgcPrompt;
        this.c = list;
        this.d = z;
        this.e = z2;
        this.f = effect;
        this.g = str;
        this.h = z3;
        this.i = aICreationLoraCustomBusinessReEnterOriginalParams;
        this.j = aiPortraitModelListResponse;
        this.k = multiLoraTemplateList;
        this.l = aICreationRetryContext;
        this.f8550m = str2;
    }

    public /* synthetic */ AICreationLoraCustomBusinessParams(AiProfileModelResponse aiProfileModelResponse, LoraUgcPrompt loraUgcPrompt, List list, boolean z, boolean z2, Effect effect, String str, boolean z3, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, AiPortraitModelListResponse aiPortraitModelListResponse, MultiLoraTemplateList multiLoraTemplateList, AICreationRetryContext aICreationRetryContext, String str2, int i) {
        this(aiProfileModelResponse, loraUgcPrompt, (i & 4) != 0 ? null : list, z, z2, effect, (i & 64) != 0 ? null : str, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? null : aICreationLoraCustomBusinessReEnterOriginalParams, (i & 512) != 0 ? null : aiPortraitModelListResponse, (i & 1024) != 0 ? null : multiLoraTemplateList, (i & 2048) != 0 ? null : aICreationRetryContext, (i & 4096) == 0 ? str2 : null);
    }
}
