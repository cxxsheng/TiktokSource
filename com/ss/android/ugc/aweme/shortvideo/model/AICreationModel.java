package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCRetryFromTaskInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationModel> CREATOR = new Creator();

    @SerializedName("aigc_enter_from")
    public final String aiCreationEnterFrom;

    @SerializedName("ai_creation_queue_info")
    public AICreationQueueInfo aiCreationQueueInfo;

    @SerializedName("ai_entrance")
    public String aiEntrance;

    @SerializedName("ai_type")
    public final String aiType;

    @SerializedName("aigc_create_way")
    public final String aigcCreateWay;

    @SerializedName("aigc_from_group_id")
    public final String aigcFromGroupId;

    @SerializedName("aigc_generate_live_photo_list")
    public List<AIGenerationLivePhotoInfo> aigcGenerateLivePhotoList;

    @SerializedName("aigc_generate_resource_type")
    public final String aigcGenerateResourceType;

    @SerializedName("aigc_generated_mode")
    public String aigcGeneratedMode;

    @SerializedName("aigc_input_resource")
    public List<AigcMedia> aigcInputResource;

    @SerializedName("aigc_mob_data")
    public final AIGCMobData aigcMobData;

    @SerializedName("aigc_record_params")
    public final AigcRecordParams aigcRecordParams;

    @SerializedName("backup_effect")
    public Effect backupEffect;

    @SerializedName("cover_path")
    public String coverPath;

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("effect_list")
    public String effectList;

    @SerializedName("effect_string")
    public final String effectString;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("force_duration_ms")
    public final Integer forceDurationMS;

    @SerializedName("from_prop_id")
    public final String fromPropId;

    @SerializedName("from_scenario")
    public String fromScenario;

    @SerializedName("fusion_tools_data")
    public AIGCUgcFusionToolsData fusionToolsData;

    @SerializedName("infini_avatar_list")
    public final List<AICreationInfiniAvatar> infiniAvatarList;

    @SerializedName("insert_top_music")
    public AVMusic initInsertTopMusic;

    @SerializedName("is_aigc_prop")
    public boolean isAICreationProp;

    @SerializedName("key_word")
    public List<String> keyword;

    @SerializedName("lora_model")
    public AiProfileModelResponse loraModel;

    @SerializedName("lora_portrait_pic")
    public final List<LoraAigcResource> loraPortraitPic;

    @SerializedName("retry_context")
    public AICreationRetryContext loraRetryContext;

    @SerializedName("model_id_list")
    public List<String> modelIdList;

    @SerializedName("multi_portrait_model")
    public final AiPortraitModelListResponse multiPortraitModel;

    @SerializedName("new_pipeline_data")
    public AIGCNewPipelineData newPipelineData;

    @SerializedName("preset_music")
    public final String presetMusic;

    @SerializedName("publish_model_id")
    public final String publishModelId;

    @SerializedName("publish_model_pic_path")
    public final String publishModelPicPath;

    @SerializedName("ai_creation_queue_raw_media_list")
    public List<String> rawMediaList;

    @SerializedName("reference_image_info_string")
    public String referenceImageInfoString;

    @SerializedName("retry_scene")
    public String retryScene;

    @SerializedName("suite_effect_id")
    public final String suiteEffectId;

    @SerializedName("ugc_lora_data")
    public AIGCUGCLORAData ugcLoraData;

    @SerializedName("unify_loading_cover")
    public final String unifyLoadingCover;

    public final AICreationModel copy(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16, String str17, AICreationRetryContext aICreationRetryContext, List<AIGenerationLivePhotoInfo> list5, String str18, AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
        return new AICreationModel(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, str16, str17, aICreationRetryContext, list5, str18, aIGCUgcFusionToolsData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationModel)) {
            return false;
        }
        AICreationModel aICreationModel = (AICreationModel) obj;
        return this.isAICreationProp == aICreationModel.isAICreationProp && Intrinsics.areEqual(this.effect, aICreationModel.effect) && Intrinsics.areEqual(this.effectList, aICreationModel.effectList) && Intrinsics.areEqual(this.keyword, aICreationModel.keyword) && Intrinsics.areEqual(this.effectString, aICreationModel.effectString) && Intrinsics.areEqual(this.aigcCreateWay, aICreationModel.aigcCreateWay) && Intrinsics.areEqual(this.fromPropId, aICreationModel.fromPropId) && Intrinsics.areEqual(this.aiCreationEnterFrom, aICreationModel.aiCreationEnterFrom) && Intrinsics.areEqual(this.presetMusic, aICreationModel.presetMusic) && Intrinsics.areEqual(this.suiteEffectId, aICreationModel.suiteEffectId) && Intrinsics.areEqual(this.aigcMobData, aICreationModel.aigcMobData) && Intrinsics.areEqual(this.aiType, aICreationModel.aiType) && Intrinsics.areEqual(this.rawMediaList, aICreationModel.rawMediaList) && Intrinsics.areEqual(this.coverPath, aICreationModel.coverPath) && Intrinsics.areEqual(this.extra, aICreationModel.extra) && Intrinsics.areEqual(this.aigcFromGroupId, aICreationModel.aigcFromGroupId) && Intrinsics.areEqual(this.fromScenario, aICreationModel.fromScenario) && Intrinsics.areEqual(this.ugcLoraData, aICreationModel.ugcLoraData) && Intrinsics.areEqual(this.aiEntrance, aICreationModel.aiEntrance) && Intrinsics.areEqual(this.loraModel, aICreationModel.loraModel) && Intrinsics.areEqual(this.multiPortraitModel, aICreationModel.multiPortraitModel) && Intrinsics.areEqual(this.aigcRecordParams, aICreationModel.aigcRecordParams) && Intrinsics.areEqual(this.loraPortraitPic, aICreationModel.loraPortraitPic) && Intrinsics.areEqual(this.aiCreationQueueInfo, aICreationModel.aiCreationQueueInfo) && Intrinsics.areEqual(this.newPipelineData, aICreationModel.newPipelineData) && Intrinsics.areEqual(this.aigcInputResource, aICreationModel.aigcInputResource) && Intrinsics.areEqual(this.forceDurationMS, aICreationModel.forceDurationMS) && Intrinsics.areEqual(this.referenceImageInfoString, aICreationModel.referenceImageInfoString) && Intrinsics.areEqual(this.initInsertTopMusic, aICreationModel.initInsertTopMusic) && Intrinsics.areEqual(this.modelIdList, aICreationModel.modelIdList) && Intrinsics.areEqual(this.backupEffect, aICreationModel.backupEffect) && Intrinsics.areEqual(this.aigcGeneratedMode, aICreationModel.aigcGeneratedMode) && Intrinsics.areEqual(this.publishModelId, aICreationModel.publishModelId) && Intrinsics.areEqual(this.publishModelPicPath, aICreationModel.publishModelPicPath) && Intrinsics.areEqual(this.infiniAvatarList, aICreationModel.infiniAvatarList) && Intrinsics.areEqual(this.aigcGenerateResourceType, aICreationModel.aigcGenerateResourceType) && Intrinsics.areEqual(this.retryScene, aICreationModel.retryScene) && Intrinsics.areEqual(this.loraRetryContext, aICreationModel.loraRetryContext) && Intrinsics.areEqual(this.aigcGenerateLivePhotoList, aICreationModel.aigcGenerateLivePhotoList) && Intrinsics.areEqual(this.unifyLoadingCover, aICreationModel.unifyLoadingCover) && Intrinsics.areEqual(this.fusionToolsData, aICreationModel.fusionToolsData);
    }

    public int hashCode() {
        int i = (this.isAICreationProp ? 1231 : 1237) * 31;
        Effect effect = this.effect;
        int iHashCode = (((((i + (effect == null ? 0 : effect.hashCode())) * 31) + this.effectList.hashCode()) * 31) + this.keyword.hashCode()) * 31;
        String str = this.effectString;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.aigcCreateWay;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fromPropId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.aiCreationEnterFrom;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.presetMusic;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.suiteEffectId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        AIGCMobData aIGCMobData = this.aigcMobData;
        int iHashCode8 = (iHashCode7 + (aIGCMobData == null ? 0 : aIGCMobData.hashCode())) * 31;
        String str7 = this.aiType;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list = this.rawMediaList;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str8 = this.coverPath;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.extra;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        String str9 = this.aigcFromGroupId;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.fromScenario;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        AIGCUGCLORAData aIGCUGCLORAData = this.ugcLoraData;
        int iHashCode15 = (iHashCode14 + (aIGCUGCLORAData == null ? 0 : aIGCUGCLORAData.hashCode())) * 31;
        String str11 = this.aiEntrance;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        AiProfileModelResponse aiProfileModelResponse = this.loraModel;
        int iHashCode17 = (iHashCode16 + (aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode())) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.multiPortraitModel;
        int iHashCode18 = (iHashCode17 + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        AigcRecordParams aigcRecordParams = this.aigcRecordParams;
        int iHashCode19 = (iHashCode18 + (aigcRecordParams == null ? 0 : aigcRecordParams.hashCode())) * 31;
        List<LoraAigcResource> list2 = this.loraPortraitPic;
        int iHashCode20 = (iHashCode19 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AICreationQueueInfo aICreationQueueInfo = this.aiCreationQueueInfo;
        int iHashCode21 = (iHashCode20 + (aICreationQueueInfo == null ? 0 : aICreationQueueInfo.hashCode())) * 31;
        AIGCNewPipelineData aIGCNewPipelineData = this.newPipelineData;
        int iHashCode22 = (iHashCode21 + (aIGCNewPipelineData == null ? 0 : aIGCNewPipelineData.hashCode())) * 31;
        List<AigcMedia> list3 = this.aigcInputResource;
        int iHashCode23 = (iHashCode22 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.forceDurationMS;
        int iHashCode24 = (iHashCode23 + (num == null ? 0 : num.hashCode())) * 31;
        String str12 = this.referenceImageInfoString;
        int iHashCode25 = (iHashCode24 + (str12 == null ? 0 : str12.hashCode())) * 31;
        AVMusic aVMusic = this.initInsertTopMusic;
        int iHashCode26 = (iHashCode25 + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31;
        List<String> list4 = this.modelIdList;
        int iHashCode27 = (iHashCode26 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Effect effect2 = this.backupEffect;
        int iHashCode28 = (iHashCode27 + (effect2 == null ? 0 : effect2.hashCode())) * 31;
        String str13 = this.aigcGeneratedMode;
        int iHashCode29 = (iHashCode28 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.publishModelId;
        int iHashCode30 = (iHashCode29 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.publishModelPicPath;
        int iHashCode31 = (((iHashCode30 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.infiniAvatarList.hashCode()) * 31;
        String str16 = this.aigcGenerateResourceType;
        int iHashCode32 = (iHashCode31 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.retryScene;
        int iHashCode33 = (iHashCode32 + (str17 == null ? 0 : str17.hashCode())) * 31;
        AICreationRetryContext aICreationRetryContext = this.loraRetryContext;
        int iHashCode34 = (iHashCode33 + (aICreationRetryContext == null ? 0 : aICreationRetryContext.hashCode())) * 31;
        List<AIGenerationLivePhotoInfo> list5 = this.aigcGenerateLivePhotoList;
        int iHashCode35 = (iHashCode34 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str18 = this.unifyLoadingCover;
        int iHashCode36 = (iHashCode35 + (str18 == null ? 0 : str18.hashCode())) * 31;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.fusionToolsData;
        return iHashCode36 + (aIGCUgcFusionToolsData != null ? aIGCUgcFusionToolsData.hashCode() : 0);
    }

    public String toString() {
        return "AICreationModel(isAICreationProp=" + this.isAICreationProp + ", effect=" + this.effect + ", effectList=" + this.effectList + ", keyword=" + this.keyword + ", effectString=" + this.effectString + ", aigcCreateWay=" + this.aigcCreateWay + ", fromPropId=" + this.fromPropId + ", aiCreationEnterFrom=" + this.aiCreationEnterFrom + ", presetMusic=" + this.presetMusic + ", suiteEffectId=" + this.suiteEffectId + ", aigcMobData=" + this.aigcMobData + ", aiType=" + this.aiType + ", rawMediaList=" + this.rawMediaList + ", coverPath=" + this.coverPath + ", extra=" + this.extra + ", aigcFromGroupId=" + this.aigcFromGroupId + ", fromScenario=" + this.fromScenario + ", ugcLoraData=" + this.ugcLoraData + ", aiEntrance=" + this.aiEntrance + ", loraModel=" + this.loraModel + ", multiPortraitModel=" + this.multiPortraitModel + ", aigcRecordParams=" + this.aigcRecordParams + ", loraPortraitPic=" + this.loraPortraitPic + ", aiCreationQueueInfo=" + this.aiCreationQueueInfo + ", newPipelineData=" + this.newPipelineData + ", aigcInputResource=" + this.aigcInputResource + ", forceDurationMS=" + this.forceDurationMS + ", referenceImageInfoString=" + this.referenceImageInfoString + ", initInsertTopMusic=" + this.initInsertTopMusic + ", modelIdList=" + this.modelIdList + ", backupEffect=" + this.backupEffect + ", aigcGeneratedMode=" + this.aigcGeneratedMode + ", publishModelId=" + this.publishModelId + ", publishModelPicPath=" + this.publishModelPicPath + ", infiniAvatarList=" + this.infiniAvatarList + ", aigcGenerateResourceType=" + this.aigcGenerateResourceType + ", retryScene=" + this.retryScene + ", loraRetryContext=" + this.loraRetryContext + ", aigcGenerateLivePhotoList=" + this.aigcGenerateLivePhotoList + ", unifyLoadingCover=" + this.unifyLoadingCover + ", fusionToolsData=" + this.fusionToolsData + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isAICreationProp ? 1 : 0);
        dest.writeParcelable(this.effect, i);
        dest.writeString(this.effectList);
        dest.writeStringList(this.keyword);
        dest.writeString(this.effectString);
        dest.writeString(this.aigcCreateWay);
        dest.writeString(this.fromPropId);
        dest.writeString(this.aiCreationEnterFrom);
        dest.writeString(this.presetMusic);
        dest.writeString(this.suiteEffectId);
        dest.writeParcelable(this.aigcMobData, i);
        dest.writeString(this.aiType);
        dest.writeStringList(this.rawMediaList);
        dest.writeString(this.coverPath);
        Map<String, String> map = this.extra;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeString(this.aigcFromGroupId);
        dest.writeString(this.fromScenario);
        dest.writeParcelable(this.ugcLoraData, i);
        dest.writeString(this.aiEntrance);
        dest.writeParcelable(this.loraModel, i);
        dest.writeParcelable(this.multiPortraitModel, i);
        dest.writeParcelable(this.aigcRecordParams, i);
        List<LoraAigcResource> list = this.loraPortraitPic;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<LoraAigcResource> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeParcelable(this.aiCreationQueueInfo, i);
        dest.writeParcelable(this.newPipelineData, i);
        List<AigcMedia> list2 = this.aigcInputResource;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<AigcMedia> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), i);
            }
        }
        Integer num = this.forceDurationMS;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.referenceImageInfoString);
        dest.writeSerializable(this.initInsertTopMusic);
        dest.writeStringList(this.modelIdList);
        dest.writeParcelable(this.backupEffect, i);
        dest.writeString(this.aigcGeneratedMode);
        dest.writeString(this.publishModelId);
        dest.writeString(this.publishModelPicPath);
        List<AICreationInfiniAvatar> list3 = this.infiniAvatarList;
        dest.writeInt(list3.size());
        Iterator<AICreationInfiniAvatar> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable(it3.next(), i);
        }
        dest.writeString(this.aigcGenerateResourceType);
        dest.writeString(this.retryScene);
        AICreationRetryContext aICreationRetryContext = this.loraRetryContext;
        if (aICreationRetryContext == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationRetryContext.writeToParcel(dest, i);
        }
        List<AIGenerationLivePhotoInfo> list4 = this.aigcGenerateLivePhotoList;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<AIGenerationLivePhotoInfo> it4 = list4.iterator();
            while (it4.hasNext()) {
                dest.writeParcelable(it4.next(), i);
            }
        }
        dest.writeString(this.unifyLoadingCover);
        dest.writeParcelable(this.fusionToolsData, i);
    }

    public final String getAiCreationEnterFrom() {
        return this.aiCreationEnterFrom;
    }

    public final AICreationQueueInfo getAiCreationQueueInfo() {
        return this.aiCreationQueueInfo;
    }

    public final String getAiEntrance() {
        return this.aiEntrance;
    }

    public final String getAiType() {
        return this.aiType;
    }

    public final String getAigcCreateWay() {
        return this.aigcCreateWay;
    }

    public final String getAigcFromGroupId() {
        return this.aigcFromGroupId;
    }

    public final List<AIGenerationLivePhotoInfo> getAigcGenerateLivePhotoList() {
        return this.aigcGenerateLivePhotoList;
    }

    public final String getAigcGenerateResourceType() {
        return this.aigcGenerateResourceType;
    }

    public final String getAigcGeneratedMode() {
        return this.aigcGeneratedMode;
    }

    public final List<AigcMedia> getAigcInputResource() {
        return this.aigcInputResource;
    }

    public final AIGCMobData getAigcMobData() {
        return this.aigcMobData;
    }

    public final AigcRecordParams getAigcRecordParams() {
        return this.aigcRecordParams;
    }

    public final Effect getBackupEffect() {
        return this.backupEffect;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getEffectList() {
        return this.effectList;
    }

    public final String getEffectString() {
        return this.effectString;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Integer getForceDurationMS() {
        return this.forceDurationMS;
    }

    public final String getFromPropId() {
        return this.fromPropId;
    }

    public final String getFromScenario() {
        return this.fromScenario;
    }

    public final AIGCUgcFusionToolsData getFusionToolsData() {
        return this.fusionToolsData;
    }

    public final List<AICreationInfiniAvatar> getInfiniAvatarList() {
        return this.infiniAvatarList;
    }

    public final AVMusic getInitInsertTopMusic() {
        return this.initInsertTopMusic;
    }

    public final List<String> getKeyword() {
        return this.keyword;
    }

    public final AiProfileModelResponse getLoraModel() {
        return this.loraModel;
    }

    public final List<LoraAigcResource> getLoraPortraitPic() {
        return this.loraPortraitPic;
    }

    public final AICreationRetryContext getLoraRetryContext() {
        return this.loraRetryContext;
    }

    public final List<String> getModelIdList() {
        return this.modelIdList;
    }

    public final AiPortraitModelListResponse getMultiPortraitModel() {
        return this.multiPortraitModel;
    }

    public final AIGCNewPipelineData getNewPipelineData() {
        return this.newPipelineData;
    }

    public final String getPresetMusic() {
        return this.presetMusic;
    }

    public final String getPublishModelId() {
        return this.publishModelId;
    }

    public final String getPublishModelPicPath() {
        return this.publishModelPicPath;
    }

    public final List<String> getRawMediaList() {
        return this.rawMediaList;
    }

    public final String getReferenceImageInfoString() {
        return this.referenceImageInfoString;
    }

    public final String getRetryScene() {
        return this.retryScene;
    }

    public final String getSuiteEffectId() {
        return this.suiteEffectId;
    }

    public final AIGCUGCLORAData getUgcLoraData() {
        return this.ugcLoraData;
    }

    public final String getUnifyLoadingCover() {
        return this.unifyLoadingCover;
    }

    public final boolean isAICreationProp() {
        return this.isAICreationProp;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16, String str17) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, str16, str17, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword) {
        this(z, effect, effectList, keyword, effect != null ? GsonUtil.toJson(effect) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str) {
        this(z, effect, effectList, keyword, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2) {
        this(z, effect, effectList, keyword, str, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3) {
        this(z, effect, effectList, keyword, str, str2, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    public final AIGCMobParams buildMobParams() {
        IAICreationService iAICreationServiceAiCreationService;
        String effectId;
        String name;
        AigcSourceMobEnum aigcSourceForPerfMonitor;
        AigcTypeMobEnum aigcTypeForPerfMonitor;
        AigcSceneMobEnum aigcSceneForPerfMonitor;
        int size;
        boolean z;
        int size2;
        List<AigcRefImageResource> refImageResources;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        String lokiBizParam = null;
        if (orNull != null) {
            iAICreationServiceAiCreationService = orNull.aiCreationService();
        } else {
            iAICreationServiceAiCreationService = null;
        }
        Effect effect = this.effect;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = this.effectList;
        }
        Effect effect2 = this.effect;
        if (effect2 == null || (name = effect2.getName()) == null) {
            name = "";
        }
        Effect effect3 = this.effect;
        if (effect3 != null && iAICreationServiceAiCreationService != null) {
            aigcSourceForPerfMonitor = iAICreationServiceAiCreationService.getAigcSourceForPerfMonitor(effect3);
        } else {
            aigcSourceForPerfMonitor = null;
        }
        Effect effect4 = this.effect;
        if (effect4 != null && iAICreationServiceAiCreationService != null) {
            aigcTypeForPerfMonitor = iAICreationServiceAiCreationService.getAigcTypeForPerfMonitor(effect4);
        } else {
            aigcTypeForPerfMonitor = null;
        }
        Effect effect5 = this.effect;
        if (effect5 != null && iAICreationServiceAiCreationService != null) {
            aigcSceneForPerfMonitor = iAICreationServiceAiCreationService.getAigcSceneForPerfMonitor(effect5);
        } else {
            aigcSceneForPerfMonitor = null;
        }
        Effect effect6 = this.effect;
        if (effect6 != null && iAICreationServiceAiCreationService != null) {
            lokiBizParam = iAICreationServiceAiCreationService.getLokiBizParam(effect6);
        }
        AIGCCoreMobParams aIGCCoreMobParams = new AIGCCoreMobParams(effectId, name, aigcSourceForPerfMonitor, aigcTypeForPerfMonitor, aigcSceneForPerfMonitor, lokiBizParam, null, null);
        AIGCUGCLORAData aIGCUGCLORAData = this.ugcLoraData;
        if (aIGCUGCLORAData != null && (refImageResources = aIGCUGCLORAData.getRefImageResources()) != null) {
            size = refImageResources.size();
        } else {
            size = 0;
        }
        List<String> list = this.modelIdList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        List<String> list2 = this.modelIdList;
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        return new AIGCMobParams(aIGCCoreMobParams, new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, size, z2, size2, 0L));
    }

    public final EditPageSlideEffectMobModel toEditPageSlideEffectMobModel() {
        int iAigcType;
        String aiCreatePage;
        String str;
        String str2;
        String failedTaskId;
        boolean z = this.isAICreationProp;
        String str3 = this.effectList;
        Effect effect = this.effect;
        if (effect == null) {
            effect = (Effect) GsonProtectorUtils.fromJson(new Gson(), this.effectString, Effect.class);
        }
        List<String> list = this.keyword;
        String str4 = this.aigcCreateWay;
        String str5 = this.fromPropId;
        String str6 = this.aiEntrance;
        AICreationQueueInfo aICreationQueueInfo = this.aiCreationQueueInfo;
        String str7 = this.suiteEffectId;
        List<String> list2 = this.rawMediaList;
        String str8 = this.aigcFromGroupId;
        String str9 = this.fromScenario;
        AIGCUGCLORAData aIGCUGCLORAData = this.ugcLoraData;
        String str10 = this.aiType;
        if (str10 != null) {
            iAigcType = EditReportModelKt.aigcType(str10);
        } else {
            iAigcType = -1;
        }
        List<LoraAigcResource> list3 = this.loraPortraitPic;
        AIGCNewPipelineData aIGCNewPipelineData = this.newPipelineData;
        List<AigcMedia> list4 = this.aigcInputResource;
        AIGCMobData aIGCMobData = this.aigcMobData;
        String creationId = null;
        if (aIGCMobData != null) {
            aiCreatePage = aIGCMobData.getAiCreatePage();
        } else {
            aiCreatePage = null;
        }
        AVMusic aVMusic = this.initInsertTopMusic;
        List<String> list5 = this.modelIdList;
        Effect effect2 = this.backupEffect;
        String str11 = this.aigcGeneratedMode;
        String str12 = this.publishModelId;
        String str13 = this.publishModelPicPath;
        List<AICreationInfiniAvatar> list6 = this.infiniAvatarList;
        Map<String, String> map = this.extra;
        if (map != null) {
            str = map.get("effect_extra");
        } else {
            str = null;
        }
        String str14 = this.aigcGenerateResourceType;
        List<AIGenerationLivePhotoInfo> list7 = this.aigcGenerateLivePhotoList;
        Map<String, String> map2 = this.extra;
        if (map2 != null) {
            str2 = map2.get("aip_output");
        } else {
            str2 = null;
        }
        AICreationEditModel aICreationEditModel = new AICreationEditModel(str7, null, null, null, null, aICreationQueueInfo, null, list2, null, null, null, null, iAigcType, str8, str9, null, aIGCUGCLORAData, aIGCNewPipelineData, null, null, list3, str11, null, list4, aiCreatePage, aVMusic, list5, effect2, str12, str13, list6, null, null, str14, list7, str, str2, null, null, null, null, this.unifyLoadingCover, this.fusionToolsData, false);
        if (AIGCRetryConfig.LIZ()) {
            String str15 = this.retryScene;
            if (str15 != null) {
                aICreationEditModel.setRetryScene(str15);
            } else {
                AIGCUGCLORAData aIGCUGCLORAData2 = this.ugcLoraData;
                if (aIGCUGCLORAData2 != null && Intrinsics.areEqual(aIGCUGCLORAData2.getFromCustomKeywords(), Boolean.TRUE)) {
                    aICreationEditModel.setRetryScene("custom_ugc_lora");
                }
            }
            AICreationRetryContext aICreationRetryContext = this.loraRetryContext;
            if (aICreationRetryContext != null) {
                failedTaskId = aICreationRetryContext.getFailedTaskId();
            } else {
                failedTaskId = null;
            }
            AICreationRetryContext aICreationRetryContext2 = this.loraRetryContext;
            if (aICreationRetryContext2 != null) {
                creationId = aICreationRetryContext2.getCreationId();
            }
            aICreationEditModel.setRetryFromTaskInfo(new AIGCRetryFromTaskInfo(failedTaskId, creationId, false, false));
        }
        return new EditPageSlideEffectMobModel("", "", str3, "", "", "", effect, str6, z, null, list, null, null, null, null, str4, str5, false, null, false, aICreationEditModel, false, this.aigcMobData, this.aigcRecordParams);
    }

    public static final class Creator implements Parcelable.Creator<AICreationModel> {
        @Override // android.os.Parcelable.Creator
        public final AICreationModel[] newArray(int i) {
            return new AICreationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationModel createFromParcel(Parcel parcel) {
            boolean z;
            LinkedHashMap linkedHashMap;
            ArrayList arrayList;
            ArrayList arrayList2;
            Integer numValueOf;
            AICreationRetryContext aICreationRetryContextCreateFromParcel;
            ArrayList arrayList3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Effect effect = (Effect) parcel.readParcelable(AICreationModel.class.getClassLoader());
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            AIGCMobData aIGCMobData = (AIGCMobData) parcel.readParcelable(AICreationModel.class.getClassLoader());
            String string8 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            AIGCUGCLORAData aIGCUGCLORAData = (AIGCUGCLORAData) parcel.readParcelable(AICreationModel.class.getClassLoader());
            String string12 = parcel.readString();
            AiProfileModelResponse aiProfileModelResponse = (AiProfileModelResponse) parcel.readParcelable(AICreationModel.class.getClassLoader());
            AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) parcel.readParcelable(AICreationModel.class.getClassLoader());
            AigcRecordParams aigcRecordParams = (AigcRecordParams) parcel.readParcelable(AICreationModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(parcel.readParcelable(AICreationModel.class.getClassLoader()));
                }
            }
            AICreationQueueInfo aICreationQueueInfo = (AICreationQueueInfo) parcel.readParcelable(AICreationModel.class.getClassLoader());
            AIGCNewPipelineData aIGCNewPipelineData = (AIGCNewPipelineData) parcel.readParcelable(AICreationModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i5 = parcel.readInt();
                arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(parcel.readParcelable(AICreationModel.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string13 = parcel.readString();
            AVMusic aVMusic = (AVMusic) parcel.readSerializable();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            Effect effect2 = (Effect) parcel.readParcelable(AICreationModel.class.getClassLoader());
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            int i7 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList4.add(parcel.readParcelable(AICreationModel.class.getClassLoader()));
            }
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            if (parcel.readInt() == 0) {
                aICreationRetryContextCreateFromParcel = null;
            } else {
                aICreationRetryContextCreateFromParcel = AICreationRetryContext.CREATOR.createFromParcel(parcel);
            }
            AICreationRetryContext aICreationRetryContext = aICreationRetryContextCreateFromParcel;
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i9 = parcel.readInt();
                arrayList3 = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList3.add(parcel.readParcelable(AICreationModel.class.getClassLoader()));
                }
            }
            return new AICreationModel(z, effect, string, arrayListCreateStringArrayList, string2, string3, string4, string5, string6, string7, aIGCMobData, string8, arrayListCreateStringArrayList2, string9, linkedHashMap, string10, string11, aIGCUGCLORAData, string12, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, arrayList, aICreationQueueInfo, aIGCNewPipelineData, arrayList2, numValueOf, string13, aVMusic, arrayListCreateStringArrayList3, effect2, string14, string15, string16, arrayList4, string17, string18, aICreationRetryContext, arrayList3, parcel.readString(), (AIGCUgcFusionToolsData) parcel.readParcelable(AICreationModel.class.getClassLoader()));
        }
    }

    public final void setAICreationProp(boolean z) {
        this.isAICreationProp = z;
    }

    public final void setAiCreationQueueInfo(AICreationQueueInfo aICreationQueueInfo) {
        this.aiCreationQueueInfo = aICreationQueueInfo;
    }

    public final void setAiEntrance(String str) {
        this.aiEntrance = str;
    }

    public final void setAigcGenerateLivePhotoList(List<AIGenerationLivePhotoInfo> list) {
        this.aigcGenerateLivePhotoList = list;
    }

    public final void setAigcGeneratedMode(String str) {
        this.aigcGeneratedMode = str;
    }

    public final void setAigcInputResource(List<AigcMedia> list) {
        this.aigcInputResource = list;
    }

    public final void setBackupEffect(Effect effect) {
        this.backupEffect = effect;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setFromScenario(String str) {
        this.fromScenario = str;
    }

    public final void setFusionToolsData(AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        this.fusionToolsData = aIGCUgcFusionToolsData;
    }

    public final void setInitInsertTopMusic(AVMusic aVMusic) {
        this.initInsertTopMusic = aVMusic;
    }

    public final void setLoraModel(AiProfileModelResponse aiProfileModelResponse) {
        this.loraModel = aiProfileModelResponse;
    }

    public final void setLoraRetryContext(AICreationRetryContext aICreationRetryContext) {
        this.loraRetryContext = aICreationRetryContext;
    }

    public final void setModelIdList(List<String> list) {
        this.modelIdList = list;
    }

    public final void setNewPipelineData(AIGCNewPipelineData aIGCNewPipelineData) {
        this.newPipelineData = aIGCNewPipelineData;
    }

    public final void setRawMediaList(List<String> list) {
        this.rawMediaList = list;
    }

    public final void setReferenceImageInfoString(String str) {
        this.referenceImageInfoString = str;
    }

    public final void setRetryScene(String str) {
        this.retryScene = str;
    }

    public final void setUgcLoraData(AIGCUGCLORAData aIGCUGCLORAData) {
        this.ugcLoraData = aIGCUGCLORAData;
    }

    public final void setEffectList(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectList = str;
    }

    public final void setKeyword(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.keyword = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, str16, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16, String str17, AICreationRetryContext aICreationRetryContext) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, str16, str17, aICreationRetryContext, null, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16, String str17, AICreationRetryContext aICreationRetryContext, List<AIGenerationLivePhotoInfo> list5) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, str16, str17, aICreationRetryContext, list5, null, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16, String str17, AICreationRetryContext aICreationRetryContext, List<AIGenerationLivePhotoInfo> list5, String str18) {
        this(z, effect, effectList, keyword, str, str2, str3, str4, str5, str6, aIGCMobData, str7, list, str8, map, str9, str10, aIGCUGCLORAData, str11, aiProfileModelResponse, aiPortraitModelListResponse, aigcRecordParams, list2, aICreationQueueInfo, aIGCNewPipelineData, list3, num, str12, aVMusic, list4, effect2, str13, str14, str15, infiniAvatarList, str16, str17, aICreationRetryContext, list5, str18, null);
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
    }

    public AICreationModel(boolean z, Effect effect, String effectList, List<String> keyword, String str, String str2, String str3, String str4, String str5, String str6, AIGCMobData aIGCMobData, String str7, List<String> list, String str8, Map<String, String> map, String str9, String str10, AIGCUGCLORAData aIGCUGCLORAData, String str11, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AigcRecordParams aigcRecordParams, List<LoraAigcResource> list2, AICreationQueueInfo aICreationQueueInfo, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num, String str12, AVMusic aVMusic, List<String> list4, Effect effect2, String str13, String str14, String str15, List<AICreationInfiniAvatar> infiniAvatarList, String str16, String str17, AICreationRetryContext aICreationRetryContext, List<AIGenerationLivePhotoInfo> list5, String str18, AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
        this.isAICreationProp = z;
        this.effect = effect;
        this.effectList = effectList;
        this.keyword = keyword;
        this.effectString = str;
        this.aigcCreateWay = str2;
        this.fromPropId = str3;
        this.aiCreationEnterFrom = str4;
        this.presetMusic = str5;
        this.suiteEffectId = str6;
        this.aigcMobData = aIGCMobData;
        this.aiType = str7;
        this.rawMediaList = list;
        this.coverPath = str8;
        this.extra = map;
        this.aigcFromGroupId = str9;
        this.fromScenario = str10;
        this.ugcLoraData = aIGCUGCLORAData;
        this.aiEntrance = str11;
        this.loraModel = aiProfileModelResponse;
        this.multiPortraitModel = aiPortraitModelListResponse;
        this.aigcRecordParams = aigcRecordParams;
        this.loraPortraitPic = list2;
        this.aiCreationQueueInfo = aICreationQueueInfo;
        this.newPipelineData = aIGCNewPipelineData;
        this.aigcInputResource = list3;
        this.forceDurationMS = num;
        this.referenceImageInfoString = str12;
        this.initInsertTopMusic = aVMusic;
        this.modelIdList = list4;
        this.backupEffect = effect2;
        this.aigcGeneratedMode = str13;
        this.publishModelId = str14;
        this.publishModelPicPath = str15;
        this.infiniAvatarList = infiniAvatarList;
        this.aigcGenerateResourceType = str16;
        this.retryScene = str17;
        this.loraRetryContext = aICreationRetryContext;
        this.aigcGenerateLivePhotoList = list5;
        this.unifyLoadingCover = str18;
        this.fusionToolsData = aIGCUgcFusionToolsData;
    }
}
