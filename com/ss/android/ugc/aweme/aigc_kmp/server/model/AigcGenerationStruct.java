package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C416970GGm;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcGenerationStruct implements Serializable {

    @SerializedName("ai_type")
    public final String aiType;

    @SerializedName("code_info")
    public final AigcTaskCodeInfo codeInfo;

    @SerializedName("create_time")
    public final Long createTime;

    @SerializedName("effect_cover")
    public final UrlStruct effectCover;

    @SerializedName("effect_extra")
    public final String effectExtra;

    @SerializedName("is_multi_portrait")
    public final boolean isMultiPortrait;

    @SerializedName("model_id")
    public final String modelId;

    @SerializedName("schema")
    public final String publishSchema;

    @SerializedName("record_status")
    public final Integer recordStatus;

    @SerializedName("regenerate_last_task_id")
    public final String regenerateLastTaskId;

    @SerializedName("multi_portrait_req_source")
    public final Integer reqSource;

    @SerializedName("resource_map")
    public final Map<String, List<AigcResource>> resourceMap;

    @SerializedName("retry_detail")
    public final AigcRetryDetail retryDetail;

    @SerializedName("retry_info")
    public final AigcRetryInfo retryInfo;

    @SerializedName("role_type")
    public final Integer roleType;

    @SerializedName("slot_number")
    public final int slotCount;

    @SerializedName("slot_list")
    public final List<AiPortraitSlotDetailStruct> slotList;

    @SerializedName("status_detail")
    public final GenerationTaskStatusDetail statusDetail;

    @SerializedName("sticker_id")
    public final String stickerId;

    @SerializedName("sticker_name")
    public final String stickerName;

    @SerializedName("style_id")
    public final String styleId;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_status")
    public final Integer taskStatus;

    @SerializedName("task_type")
    public final String taskType;

    @SerializedName("ugc_sticker_id")
    public final String ugcStickerId;

    @SerializedName("ugc_sticker_name")
    public final String ugcStickerName;

    @SerializedName("update_time")
    public final Long updateTime;

    @SerializedName("user_id")
    public final Long userId;

    @SerializedName("waiting_minutes")
    public final Integer waitMinutes;

    @SerializedName("wait_time_tip")
    public final String waitTimeTip;

    public final AigcGenerationStruct copy(String str, String str2, Long l, Map<String, ? extends List<AigcResource>> map, UrlStruct urlStruct, String str3, String str4, String str5, String str6, Integer num, Integer num2, Long l2, String str7, String str8, List<AiPortraitSlotDetailStruct> list, int i, Integer num3, boolean z, Integer num4, Long l3, Integer num5, String str9, String str10, String str11, GenerationTaskStatusDetail generationTaskStatusDetail, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, String str12, String str13) {
        return new AigcGenerationStruct(str, str2, l, map, urlStruct, str3, str4, str5, str6, num, num2, l2, str7, str8, list, i, num3, z, num4, l3, num5, str9, str10, str11, generationTaskStatusDetail, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo, str12, str13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcGenerationStruct)) {
            return false;
        }
        AigcGenerationStruct aigcGenerationStruct = (AigcGenerationStruct) obj;
        return Intrinsics.areEqual(this.taskId, aigcGenerationStruct.taskId) && Intrinsics.areEqual(this.modelId, aigcGenerationStruct.modelId) && Intrinsics.areEqual(this.userId, aigcGenerationStruct.userId) && Intrinsics.areEqual(this.resourceMap, aigcGenerationStruct.resourceMap) && Intrinsics.areEqual(this.effectCover, aigcGenerationStruct.effectCover) && Intrinsics.areEqual(this.stickerId, aigcGenerationStruct.stickerId) && Intrinsics.areEqual(this.stickerName, aigcGenerationStruct.stickerName) && Intrinsics.areEqual(this.ugcStickerId, aigcGenerationStruct.ugcStickerId) && Intrinsics.areEqual(this.ugcStickerName, aigcGenerationStruct.ugcStickerName) && Intrinsics.areEqual(this.taskStatus, aigcGenerationStruct.taskStatus) && Intrinsics.areEqual(this.recordStatus, aigcGenerationStruct.recordStatus) && Intrinsics.areEqual(this.createTime, aigcGenerationStruct.createTime) && Intrinsics.areEqual(this.aiType, aigcGenerationStruct.aiType) && Intrinsics.areEqual(this.effectExtra, aigcGenerationStruct.effectExtra) && Intrinsics.areEqual(this.slotList, aigcGenerationStruct.slotList) && this.slotCount == aigcGenerationStruct.slotCount && Intrinsics.areEqual(this.roleType, aigcGenerationStruct.roleType) && this.isMultiPortrait == aigcGenerationStruct.isMultiPortrait && Intrinsics.areEqual(this.reqSource, aigcGenerationStruct.reqSource) && Intrinsics.areEqual(this.updateTime, aigcGenerationStruct.updateTime) && Intrinsics.areEqual(this.waitMinutes, aigcGenerationStruct.waitMinutes) && Intrinsics.areEqual(this.waitTimeTip, aigcGenerationStruct.waitTimeTip) && Intrinsics.areEqual(this.publishSchema, aigcGenerationStruct.publishSchema) && Intrinsics.areEqual(this.styleId, aigcGenerationStruct.styleId) && Intrinsics.areEqual(this.statusDetail, aigcGenerationStruct.statusDetail) && Intrinsics.areEqual(this.retryDetail, aigcGenerationStruct.retryDetail) && Intrinsics.areEqual(this.retryInfo, aigcGenerationStruct.retryInfo) && Intrinsics.areEqual(this.codeInfo, aigcGenerationStruct.codeInfo) && Intrinsics.areEqual(this.regenerateLastTaskId, aigcGenerationStruct.regenerateLastTaskId) && Intrinsics.areEqual(this.taskType, aigcGenerationStruct.taskType);
    }

    public final Boolean getInProgress() {
        return null;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modelId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.userId;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Map<String, List<AigcResource>> map = this.resourceMap;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        UrlStruct urlStruct = this.effectCover;
        int iHashCode5 = (iHashCode4 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str3 = this.stickerId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stickerName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ugcStickerId;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ugcStickerName;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.taskStatus;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.recordStatus;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.createTime;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str7 = this.aiType;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.effectExtra;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<AiPortraitSlotDetailStruct> list = this.slotList;
        int iHashCode15 = (((iHashCode14 + (list == null ? 0 : list.hashCode())) * 31) + this.slotCount) * 31;
        Integer num3 = this.roleType;
        int iHashCode16 = (((iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.isMultiPortrait ? 1231 : 1237)) * 31;
        Integer num4 = this.reqSource;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l3 = this.updateTime;
        int iHashCode18 = (iHashCode17 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num5 = this.waitMinutes;
        int iHashCode19 = (iHashCode18 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str9 = this.waitTimeTip;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.publishSchema;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.styleId;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        GenerationTaskStatusDetail generationTaskStatusDetail = this.statusDetail;
        int iHashCode23 = (iHashCode22 + (generationTaskStatusDetail == null ? 0 : generationTaskStatusDetail.hashCode())) * 31;
        AigcRetryDetail aigcRetryDetail = this.retryDetail;
        int iHashCode24 = (iHashCode23 + (aigcRetryDetail == null ? 0 : aigcRetryDetail.hashCode())) * 31;
        AigcRetryInfo aigcRetryInfo = this.retryInfo;
        int iHashCode25 = (iHashCode24 + (aigcRetryInfo == null ? 0 : aigcRetryInfo.hashCode())) * 31;
        AigcTaskCodeInfo aigcTaskCodeInfo = this.codeInfo;
        int iHashCode26 = (iHashCode25 + (aigcTaskCodeInfo == null ? 0 : aigcTaskCodeInfo.hashCode())) * 31;
        String str12 = this.regenerateLastTaskId;
        int iHashCode27 = (iHashCode26 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.taskType;
        return iHashCode27 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "AigcGenerationStruct(taskId=" + this.taskId + ", modelId=" + this.modelId + ", userId=" + this.userId + ", resourceMap=" + this.resourceMap + ", effectCover=" + this.effectCover + ", stickerId=" + this.stickerId + ", stickerName=" + this.stickerName + ", ugcStickerId=" + this.ugcStickerId + ", ugcStickerName=" + this.ugcStickerName + ", taskStatus=" + this.taskStatus + ", recordStatus=" + this.recordStatus + ", createTime=" + this.createTime + ", aiType=" + this.aiType + ", effectExtra=" + this.effectExtra + ", slotList=" + this.slotList + ", slotCount=" + this.slotCount + ", roleType=" + this.roleType + ", isMultiPortrait=" + this.isMultiPortrait + ", reqSource=" + this.reqSource + ", updateTime=" + this.updateTime + ", waitMinutes=" + this.waitMinutes + ", waitTimeTip=" + this.waitTimeTip + ", publishSchema=" + this.publishSchema + ", styleId=" + this.styleId + ", statusDetail=" + this.statusDetail + ", retryDetail=" + this.retryDetail + ", retryInfo=" + this.retryInfo + ", codeInfo=" + this.codeInfo + ", regenerateLastTaskId=" + this.regenerateLastTaskId + ", taskType=" + this.taskType + ')';
    }

    public final String getAiType() {
        return this.aiType;
    }

    public final String getAiTypeImpl() {
        return this.aiType;
    }

    public final AigcTaskCodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public final AigcTaskCodeInfo getCodeInfoImpl() {
        return this.codeInfo;
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Long getCreateTimeImpl() {
        return this.createTime;
    }

    public final UrlStruct getEffectCoverImpl() {
        return this.effectCover;
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getEffectExtraImpl() {
        return this.effectExtra;
    }

    public final boolean getIsMultiPortraitImpl() {
        return this.isMultiPortrait;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelIdImpl() {
        return this.modelId;
    }

    public final Integer getMultiPortraitReqSource() {
        return this.reqSource;
    }

    public final Integer getMultiPortraitReqSourceImpl() {
        return this.reqSource;
    }

    public final Integer getRecordStatus() {
        return this.recordStatus;
    }

    public final Integer getRecordStatusImpl() {
        return this.recordStatus;
    }

    public final String getRegenerateLastTaskId() {
        return this.regenerateLastTaskId;
    }

    public final Map<String, List<AigcResource>> getResourceMap() {
        return this.resourceMap;
    }

    public final Map<String, List<AigcResource>> getResourceMapImpl() {
        return this.resourceMap;
    }

    public final AigcRetryDetail getRetryDetail() {
        return this.retryDetail;
    }

    public final AigcRetryInfo getRetryDetailImpl() {
        return this.retryInfo;
    }

    public final AigcRetryInfo getRetryInfo() {
        return this.retryInfo;
    }

    public final Integer getRoleType() {
        return this.roleType;
    }

    public final Integer getRoleTypeImpl() {
        return this.roleType;
    }

    public final String getSchema() {
        return this.publishSchema;
    }

    public final String getSchemaImpl() {
        return this.publishSchema;
    }

    public final List<AiPortraitSlotDetailStruct> getSlotList() {
        return this.slotList;
    }

    public final List<AiPortraitSlotDetailStruct> getSlotListImpl() {
        return this.slotList;
    }

    public final int getSlotNumberImpl() {
        return this.slotCount;
    }

    public final GenerationTaskStatusDetail getStatusDetail() {
        return this.statusDetail;
    }

    public final GenerationTaskStatusDetail getStatusDetailImpl() {
        return this.statusDetail;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerIdImpl() {
        return this.stickerId;
    }

    public final String getStickerName() {
        return this.stickerName;
    }

    public final String getStickerNamempl() {
        return this.stickerName;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public final String getStyleIdImpl() {
        return this.styleId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    /* renamed from: getTaskIdImpl, reason: collision with other method in class */
    public final String m807getTaskIdImpl() {
        return this.taskId;
    }

    public final Integer getTaskStatus() {
        return this.taskStatus;
    }

    public final Integer getTaskStatusImpl() {
        return this.taskStatus;
    }

    public final String getTaskType() {
        return this.taskType;
    }

    public final String getUgcStickerId() {
        return this.ugcStickerId;
    }

    public final String getUgcStickerIdImpl() {
        return this.ugcStickerId;
    }

    public final String getUgcStickerName() {
        return this.ugcStickerName;
    }

    public final String getUgcStickerNameImpl() {
        return this.ugcStickerName;
    }

    public final Long getUpdateTime() {
        return this.updateTime;
    }

    public final Long getUpdateTimeImpl() {
        return this.updateTime;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final Long getUserIdImpl() {
        return this.userId;
    }

    public final String getWaitTimeTip() {
        return this.waitTimeTip;
    }

    public final String getWaitTimeTipImpl() {
        return this.waitTimeTip;
    }

    public final Integer getWaitingMinutes() {
        return this.waitMinutes;
    }

    public final Integer getWaitingMinutesImpl() {
        return this.waitMinutes;
    }

    public final Boolean getIsMultiPortrait() {
        return Boolean.valueOf(this.isMultiPortrait);
    }

    public final Integer getSlotNumber() {
        return Integer.valueOf(this.slotCount);
    }

    public final AigcRetryDetail getTaskIdImpl() {
        return this.retryDetail;
    }

    public final UrlModel getEffectCover() {
        UrlStruct urlStruct = this.effectCover;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public AigcGenerationStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1, false, -1, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AigcGenerationStruct(String str, String str2, Long l, Map<String, ? extends List<AigcResource>> map, UrlStruct urlStruct, String str3, String str4, String str5, String str6, Integer num, Integer num2, Long l2, String str7, String str8, List<AiPortraitSlotDetailStruct> list, int i, Integer num3, boolean z, Integer num4, Long l3, Integer num5, String str9, String str10, String str11, GenerationTaskStatusDetail generationTaskStatusDetail, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, String str12, String str13) {
        this.taskId = str;
        this.modelId = str2;
        this.userId = l;
        this.resourceMap = map;
        this.effectCover = urlStruct;
        this.stickerId = str3;
        this.stickerName = str4;
        this.ugcStickerId = str5;
        this.ugcStickerName = str6;
        this.taskStatus = num;
        this.recordStatus = num2;
        this.createTime = l2;
        this.aiType = str7;
        this.effectExtra = str8;
        this.slotList = list;
        this.slotCount = i;
        this.roleType = num3;
        this.isMultiPortrait = z;
        this.reqSource = num4;
        this.updateTime = l3;
        this.waitMinutes = num5;
        this.waitTimeTip = str9;
        this.publishSchema = str10;
        this.styleId = str11;
        this.statusDetail = generationTaskStatusDetail;
        this.retryDetail = aigcRetryDetail;
        this.retryInfo = aigcRetryInfo;
        this.codeInfo = aigcTaskCodeInfo;
        this.regenerateLastTaskId = str12;
        this.taskType = str13;
    }
}
