package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AILivePhotoLocalRequestParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUnifyLocalRequestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCUnifyLocalRequestParams> CREATOR = new Parcelable.Creator<AIGCUnifyLocalRequestParams>() { // from class: X.0GHt
        @Override // android.os.Parcelable.Creator
        public final AIGCUnifyLocalRequestParams[] newArray(int i) {
            return new AIGCUnifyLocalRequestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCUnifyLocalRequestParams createFromParcel(Parcel parcel) {
            boolean z;
            AILivePhotoLocalRequestParams aILivePhotoLocalRequestParamsCreateFromParcel;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(AIGCUnifyLocalRequestParams.class.getClassLoader());
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) parcel.readParcelable(AIGCUnifyLocalRequestParams.class.getClassLoader());
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string4 = parcel.readString();
            AIGCUgcFusionToolsData aIGCUgcFusionToolsDataCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aILivePhotoLocalRequestParamsCreateFromParcel = null;
            } else {
                aILivePhotoLocalRequestParamsCreateFromParcel = AILivePhotoLocalRequestParams.CREATOR.createFromParcel(parcel);
            }
            AILivePhotoLocalRequestParams aILivePhotoLocalRequestParams = aILivePhotoLocalRequestParamsCreateFromParcel;
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                aIGCUgcFusionToolsDataCreateFromParcel = AIGCUgcFusionToolsData.CREATOR.createFromParcel(parcel);
            }
            return new AIGCUnifyLocalRequestParams(string, effect, string2, arrayListCreateStringArrayList, z, loraUgcPrompt, string3, arrayListCreateStringArrayList2, string4, aILivePhotoLocalRequestParams, z2, aIGCUgcFusionToolsDataCreateFromParcel);
        }
    };
    public final AILivePhotoLocalRequestParams aiLivePhotoLocalRequestParams;
    public final String aigcGenerateResourceType;
    public final String aigcType;
    public final List<String> customizedKeywords;
    public final Effect effect;
    public final String effectId;
    public final boolean isLoraUGC;
    public final boolean isUGCFusion;
    public final String lokiParamStr;
    public final List<String> modelIdList;
    public final AIGCUgcFusionToolsData ugcFusionData;
    public final LoraUgcPrompt ugcPrompts;

    public final AIGCUnifyLocalRequestParams copy(String str, Effect effect, String str2, List<String> list, boolean z, LoraUgcPrompt loraUgcPrompt, String str3, List<String> list2, String str4, AILivePhotoLocalRequestParams aILivePhotoLocalRequestParams, boolean z2, AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        return new AIGCUnifyLocalRequestParams(str, effect, str2, list, z, loraUgcPrompt, str3, list2, str4, aILivePhotoLocalRequestParams, z2, aIGCUgcFusionToolsData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCUnifyLocalRequestParams)) {
            return false;
        }
        AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams = (AIGCUnifyLocalRequestParams) obj;
        return Intrinsics.areEqual(this.effectId, aIGCUnifyLocalRequestParams.effectId) && Intrinsics.areEqual(this.effect, aIGCUnifyLocalRequestParams.effect) && Intrinsics.areEqual(this.aigcType, aIGCUnifyLocalRequestParams.aigcType) && Intrinsics.areEqual(this.customizedKeywords, aIGCUnifyLocalRequestParams.customizedKeywords) && this.isLoraUGC == aIGCUnifyLocalRequestParams.isLoraUGC && Intrinsics.areEqual(this.ugcPrompts, aIGCUnifyLocalRequestParams.ugcPrompts) && Intrinsics.areEqual(this.lokiParamStr, aIGCUnifyLocalRequestParams.lokiParamStr) && Intrinsics.areEqual(this.modelIdList, aIGCUnifyLocalRequestParams.modelIdList) && Intrinsics.areEqual(this.aigcGenerateResourceType, aIGCUnifyLocalRequestParams.aigcGenerateResourceType) && Intrinsics.areEqual(this.aiLivePhotoLocalRequestParams, aIGCUnifyLocalRequestParams.aiLivePhotoLocalRequestParams) && this.isUGCFusion == aIGCUnifyLocalRequestParams.isUGCFusion && Intrinsics.areEqual(this.ugcFusionData, aIGCUnifyLocalRequestParams.ugcFusionData);
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Effect effect = this.effect;
        int iHashCode2 = (iHashCode + (effect == null ? 0 : effect.hashCode())) * 31;
        String str2 = this.aigcType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.customizedKeywords;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + (this.isLoraUGC ? 1231 : 1237)) * 31;
        LoraUgcPrompt loraUgcPrompt = this.ugcPrompts;
        int iHashCode5 = (iHashCode4 + (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode())) * 31;
        String str3 = this.lokiParamStr;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.modelIdList;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.aigcGenerateResourceType;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AILivePhotoLocalRequestParams aILivePhotoLocalRequestParams = this.aiLivePhotoLocalRequestParams;
        int iHashCode9 = (((iHashCode8 + (aILivePhotoLocalRequestParams == null ? 0 : aILivePhotoLocalRequestParams.hashCode())) * 31) + (this.isUGCFusion ? 1231 : 1237)) * 31;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.ugcFusionData;
        return iHashCode9 + (aIGCUgcFusionToolsData != null ? aIGCUgcFusionToolsData.hashCode() : 0);
    }

    public String toString() {
        return "AIGCUnifyLocalRequestParams(effectId=" + this.effectId + ", effect=" + this.effect + ", aigcType=" + this.aigcType + ", customizedKeywords=" + this.customizedKeywords + ", isLoraUGC=" + this.isLoraUGC + ", ugcPrompts=" + this.ugcPrompts + ", lokiParamStr=" + this.lokiParamStr + ", modelIdList=" + this.modelIdList + ", aigcGenerateResourceType=" + this.aigcGenerateResourceType + ", aiLivePhotoLocalRequestParams=" + this.aiLivePhotoLocalRequestParams + ", isUGCFusion=" + this.isUGCFusion + ", ugcFusionData=" + this.ugcFusionData + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeParcelable(this.effect, i);
        dest.writeString(this.aigcType);
        dest.writeStringList(this.customizedKeywords);
        dest.writeInt(this.isLoraUGC ? 1 : 0);
        dest.writeParcelable(this.ugcPrompts, i);
        dest.writeString(this.lokiParamStr);
        dest.writeStringList(this.modelIdList);
        dest.writeString(this.aigcGenerateResourceType);
        AILivePhotoLocalRequestParams aILivePhotoLocalRequestParams = this.aiLivePhotoLocalRequestParams;
        if (aILivePhotoLocalRequestParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aILivePhotoLocalRequestParams.writeToParcel(dest, i);
        }
        dest.writeInt(this.isUGCFusion ? 1 : 0);
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.ugcFusionData;
        if (aIGCUgcFusionToolsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCUgcFusionToolsData.writeToParcel(dest, i);
        }
    }

    public final AILivePhotoLocalRequestParams getAiLivePhotoLocalRequestParams() {
        return this.aiLivePhotoLocalRequestParams;
    }

    public final String getAigcGenerateResourceType() {
        return this.aigcGenerateResourceType;
    }

    public final String getAigcType() {
        return this.aigcType;
    }

    public final List<String> getCustomizedKeywords() {
        return this.customizedKeywords;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getLokiParamStr() {
        return this.lokiParamStr;
    }

    public final List<String> getModelIdList() {
        return this.modelIdList;
    }

    public final AIGCUgcFusionToolsData getUgcFusionData() {
        return this.ugcFusionData;
    }

    public final LoraUgcPrompt getUgcPrompts() {
        return this.ugcPrompts;
    }

    public final boolean isLoraUGC() {
        return this.isLoraUGC;
    }

    public final boolean isUGCFusion() {
        return this.isUGCFusion;
    }

    public AIGCUnifyLocalRequestParams(String str, Effect effect, String str2, List<String> list, boolean z, LoraUgcPrompt loraUgcPrompt, String str3, List<String> list2, String str4, AILivePhotoLocalRequestParams aILivePhotoLocalRequestParams, boolean z2, AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        this.effectId = str;
        this.effect = effect;
        this.aigcType = str2;
        this.customizedKeywords = list;
        this.isLoraUGC = z;
        this.ugcPrompts = loraUgcPrompt;
        this.lokiParamStr = str3;
        this.modelIdList = list2;
        this.aigcGenerateResourceType = str4;
        this.aiLivePhotoLocalRequestParams = aILivePhotoLocalRequestParams;
        this.isUGCFusion = z2;
        this.ugcFusionData = aIGCUgcFusionToolsData;
    }
}
