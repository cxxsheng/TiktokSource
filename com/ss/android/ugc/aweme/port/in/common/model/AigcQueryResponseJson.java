package com.ss.android.ugc.aweme.port.in.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitSlotDetailStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.GenerationTaskStatusDetail;
import com.ss.android.ugc.aweme.port.in.common.model.AigcQueryResponseJson;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionAIIntentExtra;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcQueryResponseJson implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcQueryResponseJson> CREATOR = new Parcelable.Creator<AigcQueryResponseJson>() { // from class: X.0Fp3
        @Override // android.os.Parcelable.Creator
        public final AigcQueryResponseJson[] newArray(int i) {
            return new AigcQueryResponseJson[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcQueryResponseJson createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            UGCFusionAIIntentExtra uGCFusionAIIntentExtra = (UGCFusionAIIntentExtra) parcel.readParcelable(AigcQueryResponseJson.class.getClassLoader());
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            Boolean boolValueOf = null;
            boolean z = false;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            int i3 = parcel.readInt();
            GenerationTaskStatusDetail generationTaskStatusDetail = (GenerationTaskStatusDetail) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new AigcQueryResponseJson(string, string2, string3, uGCFusionAIIntentExtra, string4, string5, arrayList, i3, generationTaskStatusDetail, boolValueOf);
        }
    };

    @SerializedName("intent_extra")
    public UGCFusionAIIntentExtra aiIntentExtra;

    @SerializedName("effect_extra")
    public final String effectExtra;

    @SerializedName("model_id")
    public final String modelId;

    @SerializedName("need_multi_slot_template")
    public final Boolean needMultiSlotTemplate;

    @SerializedName("Output")
    public final String output;

    @SerializedName("post_process_id_list")
    public final String postProcessIdList;

    @SerializedName("req_id")
    public final String reqId;

    @SerializedName("slot_number")
    public final int slotCount;

    @SerializedName("slot_list")
    public final List<AiPortraitSlotDetailStruct> slotList;

    @SerializedName("status_detail")
    public final GenerationTaskStatusDetail statusDetail;

    public final AigcQueryResponseJson copy(String str, String str2, String str3, UGCFusionAIIntentExtra uGCFusionAIIntentExtra, String str4, String str5, List<AiPortraitSlotDetailStruct> list, int i, GenerationTaskStatusDetail generationTaskStatusDetail, Boolean bool) {
        return new AigcQueryResponseJson(str, str2, str3, uGCFusionAIIntentExtra, str4, str5, list, i, generationTaskStatusDetail, bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcQueryResponseJson)) {
            return false;
        }
        AigcQueryResponseJson aigcQueryResponseJson = (AigcQueryResponseJson) obj;
        return Intrinsics.areEqual(this.reqId, aigcQueryResponseJson.reqId) && Intrinsics.areEqual(this.effectExtra, aigcQueryResponseJson.effectExtra) && Intrinsics.areEqual(this.output, aigcQueryResponseJson.output) && Intrinsics.areEqual(this.aiIntentExtra, aigcQueryResponseJson.aiIntentExtra) && Intrinsics.areEqual(this.modelId, aigcQueryResponseJson.modelId) && Intrinsics.areEqual(this.postProcessIdList, aigcQueryResponseJson.postProcessIdList) && Intrinsics.areEqual(this.slotList, aigcQueryResponseJson.slotList) && this.slotCount == aigcQueryResponseJson.slotCount && Intrinsics.areEqual(this.statusDetail, aigcQueryResponseJson.statusDetail) && Intrinsics.areEqual(this.needMultiSlotTemplate, aigcQueryResponseJson.needMultiSlotTemplate);
    }

    public int hashCode() {
        String str = this.reqId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectExtra;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.output;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UGCFusionAIIntentExtra uGCFusionAIIntentExtra = this.aiIntentExtra;
        int iHashCode4 = (iHashCode3 + (uGCFusionAIIntentExtra == null ? 0 : uGCFusionAIIntentExtra.hashCode())) * 31;
        String str4 = this.modelId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.postProcessIdList;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<AiPortraitSlotDetailStruct> list = this.slotList;
        int iHashCode7 = (((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.slotCount) * 31;
        GenerationTaskStatusDetail generationTaskStatusDetail = this.statusDetail;
        int iHashCode8 = (iHashCode7 + (generationTaskStatusDetail == null ? 0 : generationTaskStatusDetail.hashCode())) * 31;
        Boolean bool = this.needMultiSlotTemplate;
        return iHashCode8 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcQueryResponseJson(reqId=");
        sb.append(this.reqId);
        sb.append(", effectExtra=");
        sb.append(this.effectExtra);
        sb.append(", output=");
        sb.append(this.output);
        sb.append(", aiIntentExtra=");
        sb.append(this.aiIntentExtra);
        sb.append(", modelId=");
        sb.append(this.modelId);
        sb.append(", postProcessIdList=");
        sb.append(this.postProcessIdList);
        sb.append(", slotList=");
        sb.append(this.slotList);
        sb.append(", slotCount=");
        sb.append(this.slotCount);
        sb.append(", statusDetail=");
        sb.append(this.statusDetail);
        sb.append(", needMultiSlotTemplate=");
        sb.append(this.needMultiSlotTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.reqId);
        dest.writeString(this.effectExtra);
        dest.writeString(this.output);
        dest.writeParcelable(this.aiIntentExtra, i);
        dest.writeString(this.modelId);
        dest.writeString(this.postProcessIdList);
        List<AiPortraitSlotDetailStruct> list = this.slotList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AiPortraitSlotDetailStruct> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        dest.writeInt(this.slotCount);
        dest.writeSerializable(this.statusDetail);
        Boolean bool = this.needMultiSlotTemplate;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final UGCFusionAIIntentExtra getAiIntentExtra() {
        return this.aiIntentExtra;
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final Boolean getNeedMultiSlotTemplate() {
        return this.needMultiSlotTemplate;
    }

    public final String getOutput() {
        return this.output;
    }

    public final String getPostProcessIdList() {
        return this.postProcessIdList;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final int getSlotCount() {
        return this.slotCount;
    }

    public final List<AiPortraitSlotDetailStruct> getSlotList() {
        return this.slotList;
    }

    public final GenerationTaskStatusDetail getStatusDetail() {
        return this.statusDetail;
    }

    public AigcQueryResponseJson() {
        this(null, null, null, null, null, null, null, 0, null, null);
    }

    public final void setAiIntentExtra(UGCFusionAIIntentExtra uGCFusionAIIntentExtra) {
        this.aiIntentExtra = uGCFusionAIIntentExtra;
    }

    public AigcQueryResponseJson(String str, String str2, String str3, UGCFusionAIIntentExtra uGCFusionAIIntentExtra, String str4, String str5, List<AiPortraitSlotDetailStruct> list, int i, GenerationTaskStatusDetail generationTaskStatusDetail, Boolean bool) {
        this.reqId = str;
        this.effectExtra = str2;
        this.output = str3;
        this.aiIntentExtra = uGCFusionAIIntentExtra;
        this.modelId = str4;
        this.postProcessIdList = str5;
        this.slotList = list;
        this.slotCount = i;
        this.statusDetail = generationTaskStatusDetail;
        this.needMultiSlotTemplate = bool;
    }
}
