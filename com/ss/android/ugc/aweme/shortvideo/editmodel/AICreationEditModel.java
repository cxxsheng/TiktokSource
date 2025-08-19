package com.ss.android.ugc.aweme.shortvideo.editmodel;

import X.C1289670jYY;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationMultipleStylesSlotModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCRetryFromTaskInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AISuiteSlotModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EffectMsgData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationEditModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationEditModel> CREATOR = new Parcelable.Creator<AICreationEditModel>() { // from class: X.0GIF
        @Override // android.os.Parcelable.Creator
        public final AICreationEditModel[] newArray(int i) {
            return new AICreationEditModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationEditModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            AICreationQueueInfo aICreationQueueInfoCreateFromParcel;
            LinkedHashMap linkedHashMap;
            Integer numValueOf3;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf4;
            AIGCUGCLORAData aIGCUGCLORADataCreateFromParcel;
            AIGCNewPipelineData aIGCNewPipelineDataCreateFromParcel;
            ArrayList arrayList2;
            Integer numValueOf5;
            ArrayList arrayList3;
            boolean z3;
            Boolean boolValueOf3;
            ArrayList arrayList4;
            ArrayList arrayList5;
            EffectMsgData effectMsgDataCreateFromParcel;
            AIGCRetryFromTaskInfo aIGCRetryFromTaskInfoCreateFromParcel;
            AIGCUgcFusionToolsData aIGCUgcFusionToolsDataCreateFromParcel;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AISuiteSlotModel.CREATOR.createFromParcel(parcel));
                }
            }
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
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                aICreationQueueInfoCreateFromParcel = null;
            } else {
                aICreationQueueInfoCreateFromParcel = AICreationQueueInfo.CREATOR.createFromParcel(parcel);
            }
            AICreationQueueInfo aICreationQueueInfo = aICreationQueueInfoCreateFromParcel;
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i3 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashMap.put(Integer.valueOf(parcel.readInt()), AICreationMultipleStylesSlotModel.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            int i5 = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            CreativeRecommendMobModel creativeRecommendMobModel = (CreativeRecommendMobModel) parcel.readParcelable(AICreationEditModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                aIGCUGCLORADataCreateFromParcel = null;
            } else {
                aIGCUGCLORADataCreateFromParcel = AIGCUGCLORAData.CREATOR.createFromParcel(parcel);
            }
            AIGCUGCLORAData aIGCUGCLORAData = aIGCUGCLORADataCreateFromParcel;
            if (parcel.readInt() == 0) {
                aIGCNewPipelineDataCreateFromParcel = null;
            } else {
                aIGCNewPipelineDataCreateFromParcel = AIGCNewPipelineData.CREATOR.createFromParcel(parcel);
            }
            AIGCNewPipelineData aIGCNewPipelineData = aIGCNewPipelineDataCreateFromParcel;
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList2 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList2.add(AigcMedia.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                numValueOf5 = null;
            } else {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i8 = parcel.readInt();
                arrayList3 = new ArrayList(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    arrayList3.add(LoraAigcResource.CREATOR.createFromParcel(parcel));
                }
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i10 = parcel.readInt();
                arrayList4 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList4.add(AigcMedia.CREATOR.createFromParcel(parcel));
                }
            }
            String string6 = parcel.readString();
            AVMusic aVMusic = (AVMusic) parcel.readSerializable();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            Effect effect = (Effect) parcel.readParcelable(AICreationEditModel.class.getClassLoader());
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i12 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                arrayList6.add(AICreationInfiniAvatar.CREATOR.createFromParcel(parcel));
            }
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList5 = null;
            } else {
                int i14 = parcel.readInt();
                arrayList5 = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    arrayList5.add(AIGenerationLivePhotoInfo.CREATOR.createFromParcel(parcel));
                }
            }
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                effectMsgDataCreateFromParcel = null;
            } else {
                effectMsgDataCreateFromParcel = EffectMsgData.CREATOR.createFromParcel(parcel);
            }
            EffectMsgData effectMsgData = effectMsgDataCreateFromParcel;
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            if (parcel.readInt() == 0) {
                aIGCRetryFromTaskInfoCreateFromParcel = null;
            } else {
                aIGCRetryFromTaskInfoCreateFromParcel = AIGCRetryFromTaskInfo.CREATOR.createFromParcel(parcel);
            }
            AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo = aIGCRetryFromTaskInfoCreateFromParcel;
            String string16 = parcel.readString();
            if (parcel.readInt() == 0) {
                aIGCUgcFusionToolsDataCreateFromParcel = null;
            } else {
                aIGCUgcFusionToolsDataCreateFromParcel = AIGCUgcFusionToolsData.CREATOR.createFromParcel(parcel);
            }
            AIGCUgcFusionToolsData aIGCUgcFusionToolsData = aIGCUgcFusionToolsDataCreateFromParcel;
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new AICreationEditModel(string, arrayList, boolValueOf, numValueOf, numValueOf2, aICreationQueueInfo, string2, arrayListCreateStringArrayList, linkedHashMap, numValueOf3, boolValueOf2, numValueOf4, i5, string3, string4, creativeRecommendMobModel, aIGCUGCLORAData, aIGCNewPipelineData, arrayList2, numValueOf5, arrayList3, string5, boolValueOf3, arrayList4, string6, aVMusic, arrayListCreateStringArrayList2, effect, string7, string8, arrayList6, string9, string10, string11, arrayList5, string12, string13, effectMsgData, string14, string15, aIGCRetryFromTaskInfo, string16, aIGCUgcFusionToolsData, z4);
        }
    };

    @SerializedName("ai_create_page")
    public final String aiCreatePage;

    @SerializedName("ai_creation_queue_info")
    public AICreationQueueInfo aiCreationQueueInfo;

    @SerializedName("aigc_from_group_id")
    public String aigcFromGroupId;

    @SerializedName("aigc_generate_live_photo_list")
    public List<AIGenerationLivePhotoInfo> aigcGenerateLivePhotoList;

    @SerializedName("aigc_generate_resource_type")
    public String aigcGenerateResourceType;

    @SerializedName("aigc_generated_mode")
    public String aigcGeneratedMode;

    @SerializedName("aigc_input_resource")
    public List<AigcMedia> aigcInputResource;

    @SerializedName("aigc_type")
    public int aigcType;

    @SerializedName("aip_output")
    public String aipOutput;

    @SerializedName("auto_opened_slide_slip")
    public boolean autoOpenedSlideSlip;

    @SerializedName("backup_effect")
    public Effect backupEffect;

    @SerializedName("bottom_icon_cover")
    public String bottomSlideIconCover;

    @SerializedName("cover_path")
    public String coverPath;

    @SerializedName("recommend_mob_model")
    public CreativeRecommendMobModel curRecommendMobModel;

    @SerializedName("effect_extra")
    public String effectExtra;

    @SerializedName("effect_mgs_data")
    public EffectMsgData effectMsgData;

    @SerializedName("effect_provider")
    public Integer effectProvider;

    @SerializedName("from_scenario")
    public String fromScenario;

    @SerializedName("fusion_tools_data")
    public final AIGCUgcFusionToolsData fusionToolsData;

    @SerializedName("infini_avatar_list")
    public final List<AICreationInfiniAvatar> infiniAvatarList;

    @SerializedName("insert_top_music")
    public AVMusic initInsertTopMusic;

    @SerializedName("is_ai_suite")
    public Boolean isAISuite;

    @SerializedName("is_new_multiple_styles")
    public Boolean isNewMultipleStyles;

    @SerializedName("is_same_effect_slot")
    public Boolean isSameEffectSlot;

    @SerializedName("last_selected_index")
    public Integer lastSelectedIndex;

    @SerializedName("lora_portrait_pic")
    public final List<LoraAigcResource> loraPortraitPic;

    @SerializedName("max_count")
    public Integer maxCount;

    @SerializedName("model_id_list")
    public final List<String> modelIdList;

    @SerializedName("multiple_styles_slot_models")
    public Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;

    @SerializedName("new_pipeline_model")
    public AIGCNewPipelineData newPipelineData;

    @SerializedName("post_first_frame")
    public String postFirstFramePath;

    @SerializedName("preload_count")
    public Integer preloadCount;

    @SerializedName("publish_model_path")
    public String publishModePicPath;

    @SerializedName("publish_model_id")
    public String publishModelId;

    @SerializedName("ai_creation_queue_raw_media_list")
    public List<String> rawMediaList;

    @SerializedName("retry_context")
    public AIGCRetryFromTaskInfo retryFromTaskInfo;

    @SerializedName("retry_scene")
    public String retryScene;

    @SerializedName("static_first_frame")
    public String staticFirstFramePath;

    @SerializedName("suite_effect_id")
    public String suiteEffectId;

    @SerializedName("suite_slot_models")
    public List<AISuiteSlotModel> suiteSlotModels;

    @SerializedName("generated_results")
    public List<AigcMedia> synGeneratedResult;

    @SerializedName("try_again_count")
    public Integer tryAgainCount;

    @SerializedName("ugc_lora_data")
    public AIGCUGCLORAData ugcLoraData;

    @SerializedName("unify_loading_cover")
    public final String unifyLoadingCover;

    public final AICreationEditModel copy(String str, List<AISuiteSlotModel> list, Boolean bool, Integer num, Integer num2, AICreationQueueInfo aICreationQueueInfo, String str2, List<String> list2, Map<Integer, AICreationMultipleStylesSlotModel> map, Integer num3, Boolean bool2, Integer num4, int i, String str3, String str4, CreativeRecommendMobModel creativeRecommendMobModel, AIGCUGCLORAData aIGCUGCLORAData, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num5, List<LoraAigcResource> list4, String str5, Boolean bool3, List<AigcMedia> list5, String str6, AVMusic aVMusic, List<String> list6, Effect effect, String str7, String str8, List<AICreationInfiniAvatar> infiniAvatarList, String str9, String str10, String str11, List<AIGenerationLivePhotoInfo> list7, String str12, String str13, EffectMsgData effectMsgData, String str14, String str15, AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo, String str16, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, boolean z) {
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
        return new AICreationEditModel(str, list, bool, num, num2, aICreationQueueInfo, str2, list2, map, num3, bool2, num4, i, str3, str4, creativeRecommendMobModel, aIGCUGCLORAData, aIGCNewPipelineData, list3, num5, list4, str5, bool3, list5, str6, aVMusic, list6, effect, str7, str8, infiniAvatarList, str9, str10, str11, list7, str12, str13, effectMsgData, str14, str15, aIGCRetryFromTaskInfo, str16, aIGCUgcFusionToolsData, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationEditModel)) {
            return false;
        }
        AICreationEditModel aICreationEditModel = (AICreationEditModel) obj;
        return Intrinsics.areEqual(this.suiteEffectId, aICreationEditModel.suiteEffectId) && Intrinsics.areEqual(this.suiteSlotModels, aICreationEditModel.suiteSlotModels) && Intrinsics.areEqual(this.isAISuite, aICreationEditModel.isAISuite) && Intrinsics.areEqual(this.maxCount, aICreationEditModel.maxCount) && Intrinsics.areEqual(this.preloadCount, aICreationEditModel.preloadCount) && Intrinsics.areEqual(this.aiCreationQueueInfo, aICreationEditModel.aiCreationQueueInfo) && Intrinsics.areEqual(this.coverPath, aICreationEditModel.coverPath) && Intrinsics.areEqual(this.rawMediaList, aICreationEditModel.rawMediaList) && Intrinsics.areEqual(this.multipleStylesSlotModels, aICreationEditModel.multipleStylesSlotModels) && Intrinsics.areEqual(this.lastSelectedIndex, aICreationEditModel.lastSelectedIndex) && Intrinsics.areEqual(this.isNewMultipleStyles, aICreationEditModel.isNewMultipleStyles) && Intrinsics.areEqual(this.tryAgainCount, aICreationEditModel.tryAgainCount) && this.aigcType == aICreationEditModel.aigcType && Intrinsics.areEqual(this.aigcFromGroupId, aICreationEditModel.aigcFromGroupId) && Intrinsics.areEqual(this.fromScenario, aICreationEditModel.fromScenario) && Intrinsics.areEqual(this.curRecommendMobModel, aICreationEditModel.curRecommendMobModel) && Intrinsics.areEqual(this.ugcLoraData, aICreationEditModel.ugcLoraData) && Intrinsics.areEqual(this.newPipelineData, aICreationEditModel.newPipelineData) && Intrinsics.areEqual(this.synGeneratedResult, aICreationEditModel.synGeneratedResult) && Intrinsics.areEqual(this.effectProvider, aICreationEditModel.effectProvider) && Intrinsics.areEqual(this.loraPortraitPic, aICreationEditModel.loraPortraitPic) && Intrinsics.areEqual(this.aigcGeneratedMode, aICreationEditModel.aigcGeneratedMode) && Intrinsics.areEqual(this.isSameEffectSlot, aICreationEditModel.isSameEffectSlot) && Intrinsics.areEqual(this.aigcInputResource, aICreationEditModel.aigcInputResource) && Intrinsics.areEqual(this.aiCreatePage, aICreationEditModel.aiCreatePage) && Intrinsics.areEqual(this.initInsertTopMusic, aICreationEditModel.initInsertTopMusic) && Intrinsics.areEqual(this.modelIdList, aICreationEditModel.modelIdList) && Intrinsics.areEqual(this.backupEffect, aICreationEditModel.backupEffect) && Intrinsics.areEqual(this.publishModelId, aICreationEditModel.publishModelId) && Intrinsics.areEqual(this.publishModePicPath, aICreationEditModel.publishModePicPath) && Intrinsics.areEqual(this.infiniAvatarList, aICreationEditModel.infiniAvatarList) && Intrinsics.areEqual(this.staticFirstFramePath, aICreationEditModel.staticFirstFramePath) && Intrinsics.areEqual(this.postFirstFramePath, aICreationEditModel.postFirstFramePath) && Intrinsics.areEqual(this.aigcGenerateResourceType, aICreationEditModel.aigcGenerateResourceType) && Intrinsics.areEqual(this.aigcGenerateLivePhotoList, aICreationEditModel.aigcGenerateLivePhotoList) && Intrinsics.areEqual(this.effectExtra, aICreationEditModel.effectExtra) && Intrinsics.areEqual(this.aipOutput, aICreationEditModel.aipOutput) && Intrinsics.areEqual(this.effectMsgData, aICreationEditModel.effectMsgData) && Intrinsics.areEqual(this.bottomSlideIconCover, aICreationEditModel.bottomSlideIconCover) && Intrinsics.areEqual(this.retryScene, aICreationEditModel.retryScene) && Intrinsics.areEqual(this.retryFromTaskInfo, aICreationEditModel.retryFromTaskInfo) && Intrinsics.areEqual(this.unifyLoadingCover, aICreationEditModel.unifyLoadingCover) && Intrinsics.areEqual(this.fusionToolsData, aICreationEditModel.fusionToolsData) && this.autoOpenedSlideSlip == aICreationEditModel.autoOpenedSlideSlip;
    }

    public int hashCode() {
        String str = this.suiteEffectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AISuiteSlotModel> list = this.suiteSlotModels;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.isAISuite;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.maxCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.preloadCount;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        AICreationQueueInfo aICreationQueueInfo = this.aiCreationQueueInfo;
        int iHashCode6 = (iHashCode5 + (aICreationQueueInfo == null ? 0 : aICreationQueueInfo.hashCode())) * 31;
        String str2 = this.coverPath;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.rawMediaList;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<Integer, AICreationMultipleStylesSlotModel> map = this.multipleStylesSlotModels;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num3 = this.lastSelectedIndex;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool2 = this.isNewMultipleStyles;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num4 = this.tryAgainCount;
        int iHashCode12 = (((iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31) + this.aigcType) * 31;
        String str3 = this.aigcFromGroupId;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fromScenario;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CreativeRecommendMobModel creativeRecommendMobModel = this.curRecommendMobModel;
        int iHashCode15 = (iHashCode14 + (creativeRecommendMobModel == null ? 0 : creativeRecommendMobModel.hashCode())) * 31;
        AIGCUGCLORAData aIGCUGCLORAData = this.ugcLoraData;
        int iHashCode16 = (iHashCode15 + (aIGCUGCLORAData == null ? 0 : aIGCUGCLORAData.hashCode())) * 31;
        AIGCNewPipelineData aIGCNewPipelineData = this.newPipelineData;
        int iHashCode17 = (iHashCode16 + (aIGCNewPipelineData == null ? 0 : aIGCNewPipelineData.hashCode())) * 31;
        List<AigcMedia> list3 = this.synGeneratedResult;
        int iHashCode18 = (iHashCode17 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num5 = this.effectProvider;
        int iHashCode19 = (iHashCode18 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<LoraAigcResource> list4 = this.loraPortraitPic;
        int iHashCode20 = (iHashCode19 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str5 = this.aigcGeneratedMode;
        int iHashCode21 = (iHashCode20 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool3 = this.isSameEffectSlot;
        int iHashCode22 = (iHashCode21 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<AigcMedia> list5 = this.aigcInputResource;
        int iHashCode23 = (iHashCode22 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str6 = this.aiCreatePage;
        int iHashCode24 = (iHashCode23 + (str6 == null ? 0 : str6.hashCode())) * 31;
        AVMusic aVMusic = this.initInsertTopMusic;
        int iHashCode25 = (iHashCode24 + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31;
        List<String> list6 = this.modelIdList;
        int iHashCode26 = (iHashCode25 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Effect effect = this.backupEffect;
        int iHashCode27 = (iHashCode26 + (effect == null ? 0 : effect.hashCode())) * 31;
        String str7 = this.publishModelId;
        int iHashCode28 = (iHashCode27 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.publishModePicPath;
        int iHashCode29 = (((iHashCode28 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.infiniAvatarList.hashCode()) * 31;
        String str9 = this.staticFirstFramePath;
        int iHashCode30 = (iHashCode29 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.postFirstFramePath;
        int iHashCode31 = (iHashCode30 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.aigcGenerateResourceType;
        int iHashCode32 = (iHashCode31 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<AIGenerationLivePhotoInfo> list7 = this.aigcGenerateLivePhotoList;
        int iHashCode33 = (iHashCode32 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str12 = this.effectExtra;
        int iHashCode34 = (iHashCode33 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.aipOutput;
        int iHashCode35 = (iHashCode34 + (str13 == null ? 0 : str13.hashCode())) * 31;
        EffectMsgData effectMsgData = this.effectMsgData;
        int iHashCode36 = (iHashCode35 + (effectMsgData == null ? 0 : effectMsgData.hashCode())) * 31;
        String str14 = this.bottomSlideIconCover;
        int iHashCode37 = (iHashCode36 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.retryScene;
        int iHashCode38 = (iHashCode37 + (str15 == null ? 0 : str15.hashCode())) * 31;
        AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo = this.retryFromTaskInfo;
        int iHashCode39 = (iHashCode38 + (aIGCRetryFromTaskInfo == null ? 0 : aIGCRetryFromTaskInfo.hashCode())) * 31;
        String str16 = this.unifyLoadingCover;
        int iHashCode40 = (iHashCode39 + (str16 == null ? 0 : str16.hashCode())) * 31;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.fusionToolsData;
        return ((iHashCode40 + (aIGCUgcFusionToolsData != null ? aIGCUgcFusionToolsData.hashCode() : 0)) * 31) + (this.autoOpenedSlideSlip ? 1231 : 1237);
    }

    public String toString() {
        return "AICreationEditModel(suiteEffectId=" + this.suiteEffectId + ", suiteSlotModels=" + this.suiteSlotModels + ", isAISuite=" + this.isAISuite + ", maxCount=" + this.maxCount + ", preloadCount=" + this.preloadCount + ", aiCreationQueueInfo=" + this.aiCreationQueueInfo + ", coverPath=" + this.coverPath + ", rawMediaList=" + this.rawMediaList + ", multipleStylesSlotModels=" + this.multipleStylesSlotModels + ", lastSelectedIndex=" + this.lastSelectedIndex + ", isNewMultipleStyles=" + this.isNewMultipleStyles + ", tryAgainCount=" + this.tryAgainCount + ", aigcType=" + this.aigcType + ", aigcFromGroupId=" + this.aigcFromGroupId + ", fromScenario=" + this.fromScenario + ", curRecommendMobModel=" + this.curRecommendMobModel + ", ugcLoraData=" + this.ugcLoraData + ", newPipelineData=" + this.newPipelineData + ", synGeneratedResult=" + this.synGeneratedResult + ", effectProvider=" + this.effectProvider + ", loraPortraitPic=" + this.loraPortraitPic + ", aigcGeneratedMode=" + this.aigcGeneratedMode + ", isSameEffectSlot=" + this.isSameEffectSlot + ", aigcInputResource=" + this.aigcInputResource + ", aiCreatePage=" + this.aiCreatePage + ", initInsertTopMusic=" + this.initInsertTopMusic + ", modelIdList=" + this.modelIdList + ", backupEffect=" + this.backupEffect + ", publishModelId=" + this.publishModelId + ", publishModePicPath=" + this.publishModePicPath + ", infiniAvatarList=" + this.infiniAvatarList + ", staticFirstFramePath=" + this.staticFirstFramePath + ", postFirstFramePath=" + this.postFirstFramePath + ", aigcGenerateResourceType=" + this.aigcGenerateResourceType + ", aigcGenerateLivePhotoList=" + this.aigcGenerateLivePhotoList + ", effectExtra=" + this.effectExtra + ", aipOutput=" + this.aipOutput + ", effectMsgData=" + this.effectMsgData + ", bottomSlideIconCover=" + this.bottomSlideIconCover + ", retryScene=" + this.retryScene + ", retryFromTaskInfo=" + this.retryFromTaskInfo + ", unifyLoadingCover=" + this.unifyLoadingCover + ", fusionToolsData=" + this.fusionToolsData + ", autoOpenedSlideSlip=" + this.autoOpenedSlideSlip + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.suiteEffectId);
        List<AISuiteSlotModel> list = this.suiteSlotModels;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AISuiteSlotModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        Boolean bool = this.isAISuite;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.maxCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.preloadCount;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        AICreationQueueInfo aICreationQueueInfo = this.aiCreationQueueInfo;
        if (aICreationQueueInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aICreationQueueInfo.writeToParcel(dest, i);
        }
        dest.writeString(this.coverPath);
        dest.writeStringList(this.rawMediaList);
        Map<Integer, AICreationMultipleStylesSlotModel> map = this.multipleStylesSlotModels;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<Integer, AICreationMultipleStylesSlotModel> entry : map.entrySet()) {
                dest.writeInt(entry.getKey().intValue());
                entry.getValue().writeToParcel(dest, i);
            }
        }
        Integer num3 = this.lastSelectedIndex;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Boolean bool2 = this.isNewMultipleStyles;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num4 = this.tryAgainCount;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeInt(this.aigcType);
        dest.writeString(this.aigcFromGroupId);
        dest.writeString(this.fromScenario);
        dest.writeParcelable(this.curRecommendMobModel, i);
        AIGCUGCLORAData aIGCUGCLORAData = this.ugcLoraData;
        if (aIGCUGCLORAData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCUGCLORAData.writeToParcel(dest, i);
        }
        AIGCNewPipelineData aIGCNewPipelineData = this.newPipelineData;
        if (aIGCNewPipelineData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCNewPipelineData.writeToParcel(dest, i);
        }
        List<AigcMedia> list2 = this.synGeneratedResult;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<AigcMedia> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        Integer num5 = this.effectProvider;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        List<LoraAigcResource> list3 = this.loraPortraitPic;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<LoraAigcResource> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.aigcGeneratedMode);
        Boolean bool3 = this.isSameEffectSlot;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        List<AigcMedia> list4 = this.aigcInputResource;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<AigcMedia> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.aiCreatePage);
        dest.writeSerializable(this.initInsertTopMusic);
        dest.writeStringList(this.modelIdList);
        dest.writeParcelable(this.backupEffect, i);
        dest.writeString(this.publishModelId);
        dest.writeString(this.publishModePicPath);
        List<AICreationInfiniAvatar> list5 = this.infiniAvatarList;
        dest.writeInt(list5.size());
        Iterator<AICreationInfiniAvatar> it5 = list5.iterator();
        while (it5.hasNext()) {
            it5.next().writeToParcel(dest, i);
        }
        dest.writeString(this.staticFirstFramePath);
        dest.writeString(this.postFirstFramePath);
        dest.writeString(this.aigcGenerateResourceType);
        List<AIGenerationLivePhotoInfo> list6 = this.aigcGenerateLivePhotoList;
        if (list6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list6.size());
            Iterator<AIGenerationLivePhotoInfo> it6 = list6.iterator();
            while (it6.hasNext()) {
                it6.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.effectExtra);
        dest.writeString(this.aipOutput);
        EffectMsgData effectMsgData = this.effectMsgData;
        if (effectMsgData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            effectMsgData.writeToParcel(dest, i);
        }
        dest.writeString(this.bottomSlideIconCover);
        dest.writeString(this.retryScene);
        AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo = this.retryFromTaskInfo;
        if (aIGCRetryFromTaskInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCRetryFromTaskInfo.writeToParcel(dest, i);
        }
        dest.writeString(this.unifyLoadingCover);
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.fusionToolsData;
        if (aIGCUgcFusionToolsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aIGCUgcFusionToolsData.writeToParcel(dest, i);
        }
        dest.writeInt(this.autoOpenedSlideSlip ? 1 : 0);
    }

    public final String getAiCreatePage() {
        return this.aiCreatePage;
    }

    public final AICreationQueueInfo getAiCreationQueueInfo() {
        return this.aiCreationQueueInfo;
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

    public final int getAigcType() {
        return this.aigcType;
    }

    public final String getAipOutput() {
        return this.aipOutput;
    }

    public final boolean getAutoOpenedSlideSlip() {
        return this.autoOpenedSlideSlip;
    }

    public final Effect getBackupEffect() {
        return this.backupEffect;
    }

    public final String getBottomSlideIconCover() {
        return this.bottomSlideIconCover;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final CreativeRecommendMobModel getCurRecommendMobModel() {
        return this.curRecommendMobModel;
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final EffectMsgData getEffectMsgData() {
        return this.effectMsgData;
    }

    public final Integer getEffectProvider() {
        return this.effectProvider;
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

    public final Integer getLastSelectedIndex() {
        return this.lastSelectedIndex;
    }

    public final List<LoraAigcResource> getLoraPortraitPic() {
        return this.loraPortraitPic;
    }

    public final Integer getMaxCount() {
        return this.maxCount;
    }

    public final List<String> getModelIdList() {
        return this.modelIdList;
    }

    public final Map<Integer, AICreationMultipleStylesSlotModel> getMultipleStylesSlotModels() {
        return this.multipleStylesSlotModels;
    }

    public final AIGCNewPipelineData getNewPipelineData() {
        return this.newPipelineData;
    }

    public final String getPostFirstFramePath() {
        return this.postFirstFramePath;
    }

    public final Integer getPreloadCount() {
        return this.preloadCount;
    }

    public final String getPublishModePicPath() {
        return this.publishModePicPath;
    }

    public final String getPublishModelId() {
        return this.publishModelId;
    }

    public final List<String> getRawMediaList() {
        return this.rawMediaList;
    }

    public final AIGCRetryFromTaskInfo getRetryFromTaskInfo() {
        return this.retryFromTaskInfo;
    }

    public final String getRetryScene() {
        return this.retryScene;
    }

    public final String getStaticFirstFramePath() {
        return this.staticFirstFramePath;
    }

    public final String getSuiteEffectId() {
        return this.suiteEffectId;
    }

    public final List<AISuiteSlotModel> getSuiteSlotModels() {
        return this.suiteSlotModels;
    }

    public final List<AigcMedia> getSynGeneratedResult() {
        return this.synGeneratedResult;
    }

    public final Integer getTryAgainCount() {
        return this.tryAgainCount;
    }

    public final AIGCUGCLORAData getUgcLoraData() {
        return this.ugcLoraData;
    }

    public final String getUnifyLoadingCover() {
        return this.unifyLoadingCover;
    }

    public final Boolean isAISuite() {
        return this.isAISuite;
    }

    public final Boolean isNewMultipleStyles() {
        return this.isNewMultipleStyles;
    }

    public final Boolean isSameEffectSlot() {
        return this.isSameEffectSlot;
    }

    public final boolean isCreateRole() {
        AIGCUGCLORAData aIGCUGCLORAData;
        Integer numIsCreateRole;
        if (this.loraPortraitPic != null || ((aIGCUGCLORAData = this.ugcLoraData) != null && (numIsCreateRole = aIGCUGCLORAData.isCreateRole()) != null && numIsCreateRole.intValue() == 1)) {
            return true;
        }
        return false;
    }

    public AICreationEditModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, -1, C1289670jYY.LIZIZ(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, AigcMediaEnum.Image.getValue(), null, null, null, null, null, null, null, null, null, false);
    }

    public final void setAISuite(Boolean bool) {
        this.isAISuite = bool;
    }

    public final void setAiCreationQueueInfo(AICreationQueueInfo aICreationQueueInfo) {
        this.aiCreationQueueInfo = aICreationQueueInfo;
    }

    public final void setAigcFromGroupId(String str) {
        this.aigcFromGroupId = str;
    }

    public final void setAigcGenerateLivePhotoList(List<AIGenerationLivePhotoInfo> list) {
        this.aigcGenerateLivePhotoList = list;
    }

    public final void setAigcGenerateResourceType(String str) {
        this.aigcGenerateResourceType = str;
    }

    public final void setAigcGeneratedMode(String str) {
        this.aigcGeneratedMode = str;
    }

    public final void setAigcInputResource(List<AigcMedia> list) {
        this.aigcInputResource = list;
    }

    public final void setAigcType(int i) {
        this.aigcType = i;
    }

    public final void setAipOutput(String str) {
        this.aipOutput = str;
    }

    public final void setAutoOpenedSlideSlip(boolean z) {
        this.autoOpenedSlideSlip = z;
    }

    public final void setBackupEffect(Effect effect) {
        this.backupEffect = effect;
    }

    public final void setBottomSlideIconCover(String str) {
        this.bottomSlideIconCover = str;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setCurRecommendMobModel(CreativeRecommendMobModel creativeRecommendMobModel) {
        this.curRecommendMobModel = creativeRecommendMobModel;
    }

    public final void setEffectExtra(String str) {
        this.effectExtra = str;
    }

    public final void setEffectMsgData(EffectMsgData effectMsgData) {
        this.effectMsgData = effectMsgData;
    }

    public final void setEffectProvider(Integer num) {
        this.effectProvider = num;
    }

    public final void setFromScenario(String str) {
        this.fromScenario = str;
    }

    public final void setInitInsertTopMusic(AVMusic aVMusic) {
        this.initInsertTopMusic = aVMusic;
    }

    public final void setLastSelectedIndex(Integer num) {
        this.lastSelectedIndex = num;
    }

    public final void setMaxCount(Integer num) {
        this.maxCount = num;
    }

    public final void setMultipleStylesSlotModels(Map<Integer, AICreationMultipleStylesSlotModel> map) {
        this.multipleStylesSlotModels = map;
    }

    public final void setNewMultipleStyles(Boolean bool) {
        this.isNewMultipleStyles = bool;
    }

    public final void setNewPipelineData(AIGCNewPipelineData aIGCNewPipelineData) {
        this.newPipelineData = aIGCNewPipelineData;
    }

    public final void setPostFirstFramePath(String str) {
        this.postFirstFramePath = str;
    }

    public final void setPreloadCount(Integer num) {
        this.preloadCount = num;
    }

    public final void setPublishModePicPath(String str) {
        this.publishModePicPath = str;
    }

    public final void setPublishModelId(String str) {
        this.publishModelId = str;
    }

    public final void setRawMediaList(List<String> list) {
        this.rawMediaList = list;
    }

    public final void setRetryFromTaskInfo(AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo) {
        this.retryFromTaskInfo = aIGCRetryFromTaskInfo;
    }

    public final void setRetryScene(String str) {
        this.retryScene = str;
    }

    public final void setSameEffectSlot(Boolean bool) {
        this.isSameEffectSlot = bool;
    }

    public final void setStaticFirstFramePath(String str) {
        this.staticFirstFramePath = str;
    }

    public final void setSuiteEffectId(String str) {
        this.suiteEffectId = str;
    }

    public final void setSuiteSlotModels(List<AISuiteSlotModel> list) {
        this.suiteSlotModels = list;
    }

    public final void setSynGeneratedResult(List<AigcMedia> list) {
        this.synGeneratedResult = list;
    }

    public final void setTryAgainCount(Integer num) {
        this.tryAgainCount = num;
    }

    public final void setUgcLoraData(AIGCUGCLORAData aIGCUGCLORAData) {
        this.ugcLoraData = aIGCUGCLORAData;
    }

    public AICreationEditModel(String str, List<AISuiteSlotModel> list, Boolean bool, Integer num, Integer num2, AICreationQueueInfo aICreationQueueInfo, String str2, List<String> list2, Map<Integer, AICreationMultipleStylesSlotModel> map, Integer num3, Boolean bool2, Integer num4, int i, String str3, String str4, CreativeRecommendMobModel creativeRecommendMobModel, AIGCUGCLORAData aIGCUGCLORAData, AIGCNewPipelineData aIGCNewPipelineData, List<AigcMedia> list3, Integer num5, List<LoraAigcResource> list4, String str5, Boolean bool3, List<AigcMedia> list5, String str6, AVMusic aVMusic, List<String> list6, Effect effect, String str7, String str8, List<AICreationInfiniAvatar> infiniAvatarList, String str9, String str10, String str11, List<AIGenerationLivePhotoInfo> list7, String str12, String str13, EffectMsgData effectMsgData, String str14, String str15, AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo, String str16, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, boolean z) {
        Intrinsics.checkNotNullParameter(infiniAvatarList, "infiniAvatarList");
        this.suiteEffectId = str;
        this.suiteSlotModels = list;
        this.isAISuite = bool;
        this.maxCount = num;
        this.preloadCount = num2;
        this.aiCreationQueueInfo = aICreationQueueInfo;
        this.coverPath = str2;
        this.rawMediaList = list2;
        this.multipleStylesSlotModels = map;
        this.lastSelectedIndex = num3;
        this.isNewMultipleStyles = bool2;
        this.tryAgainCount = num4;
        this.aigcType = i;
        this.aigcFromGroupId = str3;
        this.fromScenario = str4;
        this.curRecommendMobModel = creativeRecommendMobModel;
        this.ugcLoraData = aIGCUGCLORAData;
        this.newPipelineData = aIGCNewPipelineData;
        this.synGeneratedResult = list3;
        this.effectProvider = num5;
        this.loraPortraitPic = list4;
        this.aigcGeneratedMode = str5;
        this.isSameEffectSlot = bool3;
        this.aigcInputResource = list5;
        this.aiCreatePage = str6;
        this.initInsertTopMusic = aVMusic;
        this.modelIdList = list6;
        this.backupEffect = effect;
        this.publishModelId = str7;
        this.publishModePicPath = str8;
        this.infiniAvatarList = infiniAvatarList;
        this.staticFirstFramePath = str9;
        this.postFirstFramePath = str10;
        this.aigcGenerateResourceType = str11;
        this.aigcGenerateLivePhotoList = list7;
        this.effectExtra = str12;
        this.aipOutput = str13;
        this.effectMsgData = effectMsgData;
        this.bottomSlideIconCover = str14;
        this.retryScene = str15;
        this.retryFromTaskInfo = aIGCRetryFromTaskInfo;
        this.unifyLoadingCover = str16;
        this.fusionToolsData = aIGCUgcFusionToolsData;
        this.autoOpenedSlideSlip = z;
    }
}
