package com.ss.android.ugc.aweme.im.service.service;

import X.InterfaceC420260GTd;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.STShootResult;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface IExternalSTService {

    public static final class AIGroupPhotoInviteParams implements Serializable {
        public final String aiModelId;
        public final AIPhotoEffectModel effectModel;
        public final String enterFrom;
        public final String enterMethod;
        public final Integer playProgressDenominator;
        public final String taskId;

        public final AIGroupPhotoInviteParams copy(String enterFrom, String enterMethod, String str, Integer num, AIPhotoEffectModel aIPhotoEffectModel, String str2) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            return new AIGroupPhotoInviteParams(enterFrom, enterMethod, str, num, aIPhotoEffectModel, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AIGroupPhotoInviteParams)) {
                return false;
            }
            AIGroupPhotoInviteParams aIGroupPhotoInviteParams = (AIGroupPhotoInviteParams) obj;
            return Intrinsics.areEqual(this.enterFrom, aIGroupPhotoInviteParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, aIGroupPhotoInviteParams.enterMethod) && Intrinsics.areEqual(this.taskId, aIGroupPhotoInviteParams.taskId) && Intrinsics.areEqual(this.playProgressDenominator, aIGroupPhotoInviteParams.playProgressDenominator) && Intrinsics.areEqual(this.effectModel, aIGroupPhotoInviteParams.effectModel) && Intrinsics.areEqual(this.aiModelId, aIGroupPhotoInviteParams.aiModelId);
        }

        public int hashCode() {
            int iHashCode = ((this.enterFrom.hashCode() * 31) + this.enterMethod.hashCode()) * 31;
            String str = this.taskId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.playProgressDenominator;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            AIPhotoEffectModel aIPhotoEffectModel = this.effectModel;
            int iHashCode4 = (iHashCode3 + (aIPhotoEffectModel == null ? 0 : aIPhotoEffectModel.hashCode())) * 31;
            String str2 = this.aiModelId;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String getAiModelId() {
            return this.aiModelId;
        }

        public final AIPhotoEffectModel getEffectModel() {
            return this.effectModel;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public final Integer getPlayProgressDenominator() {
            return this.playProgressDenominator;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFrom = ");
            sb.append(this.enterFrom);
            sb.append(", enterMethod = ");
            sb.append(this.enterMethod);
            sb.append(", aiModelId = ");
            sb.append(this.aiModelId);
            sb.append(", taskId = ");
            sb.append(this.taskId);
            sb.append(", effectModel = ");
            sb.append(this.effectModel);
            return StringBuilderCache.release(sb);
        }

        public AIGroupPhotoInviteParams(String enterFrom, String enterMethod, String str, Integer num, AIPhotoEffectModel aIPhotoEffectModel, String str2) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            this.enterFrom = enterFrom;
            this.enterMethod = enterMethod;
            this.taskId = str;
            this.playProgressDenominator = num;
            this.effectModel = aIPhotoEffectModel;
            this.aiModelId = str2;
        }
    }

    public static final class AIGroupPhotoStartParams implements Serializable {
        public final String aiModelId;
        public final String conversationId;
        public final AIPhotoEffectModel effectModel;
        public final String enterFrom;
        public final String enterMethod;
        public final STShootResult shootResult;
        public final ShareSource source;

        public final AIGroupPhotoStartParams copy(String enterFrom, String enterMethod, ShareSource source, String str, AIPhotoEffectModel aIPhotoEffectModel, String str2, STShootResult sTShootResult) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(source, "source");
            return new AIGroupPhotoStartParams(enterFrom, enterMethod, source, str, aIPhotoEffectModel, str2, sTShootResult);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AIGroupPhotoStartParams)) {
                return false;
            }
            AIGroupPhotoStartParams aIGroupPhotoStartParams = (AIGroupPhotoStartParams) obj;
            return Intrinsics.areEqual(this.enterFrom, aIGroupPhotoStartParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, aIGroupPhotoStartParams.enterMethod) && this.source == aIGroupPhotoStartParams.source && Intrinsics.areEqual(this.conversationId, aIGroupPhotoStartParams.conversationId) && Intrinsics.areEqual(this.effectModel, aIGroupPhotoStartParams.effectModel) && Intrinsics.areEqual(this.aiModelId, aIGroupPhotoStartParams.aiModelId) && Intrinsics.areEqual(this.shootResult, aIGroupPhotoStartParams.shootResult);
        }

        public int hashCode() {
            int iHashCode = ((((this.enterFrom.hashCode() * 31) + this.enterMethod.hashCode()) * 31) + this.source.hashCode()) * 31;
            String str = this.conversationId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            AIPhotoEffectModel aIPhotoEffectModel = this.effectModel;
            int iHashCode3 = (iHashCode2 + (aIPhotoEffectModel == null ? 0 : aIPhotoEffectModel.hashCode())) * 31;
            String str2 = this.aiModelId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            STShootResult sTShootResult = this.shootResult;
            return iHashCode4 + (sTShootResult != null ? sTShootResult.hashCode() : 0);
        }

        public final String getAiModelId() {
            return this.aiModelId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final AIPhotoEffectModel getEffectModel() {
            return this.effectModel;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public final STShootResult getShootResult() {
            return this.shootResult;
        }

        public final ShareSource getSource() {
            return this.source;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFrom = ");
            sb.append(this.enterFrom);
            sb.append(", enterMethod = ");
            sb.append(this.enterMethod);
            sb.append(", conversationId = ");
            sb.append(this.conversationId);
            sb.append(", aiModelId = ");
            sb.append(this.aiModelId);
            sb.append(", shootResult = ");
            sb.append(this.shootResult);
            sb.append(", effectModel = ");
            sb.append(this.effectModel);
            return StringBuilderCache.release(sb);
        }

        public AIGroupPhotoStartParams(String enterFrom, String enterMethod, ShareSource source, String str, AIPhotoEffectModel aIPhotoEffectModel, String str2, STShootResult sTShootResult) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(source, "source");
            this.enterFrom = enterFrom;
            this.enterMethod = enterMethod;
            this.source = source;
            this.conversationId = str;
            this.effectModel = aIPhotoEffectModel;
            this.aiModelId = str2;
            this.shootResult = sTShootResult;
        }
    }

    public static final class AIPhotoDetailParticipateParams extends InnerAIPhotoDetailParticipateParams {
        public Function1<? super Function0<Unit>, Unit> btnClickAction;
        public Function0<Unit> dismissAction;
        public InterfaceC420260GTd onStatusUpdate;
        public final Function1<Function0<Unit>, Unit> participateAction;
        public Function0<Unit> shareAction;

        public final Function1<Function0<Unit>, Unit> getBtnClickAction() {
            return this.btnClickAction;
        }

        public final Function0<Unit> getDismissAction() {
            return this.dismissAction;
        }

        public final InterfaceC420260GTd getOnStatusUpdate() {
            return this.onStatusUpdate;
        }

        public final Function1<Function0<Unit>, Unit> getParticipateAction() {
            return this.participateAction;
        }

        public final Function0<Unit> getShareAction() {
            return this.shareAction;
        }

        public final void setDismissAction(Function0<Unit> function0) {
            this.dismissAction = function0;
        }

        public final void setOnStatusUpdate(InterfaceC420260GTd interfaceC420260GTd) {
            this.onStatusUpdate = interfaceC420260GTd;
        }

        public final void setShareAction(Function0<Unit> function0) {
            this.shareAction = function0;
        }

        public final void setBtnClickAction(Function1<? super Function0<Unit>, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.btnClickAction = function1;
        }

        public final void updateByStatusChanged(AIPhotoDetailParticipateParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            setTaskStatus(params.getTaskStatus());
            setShowAiPortrait(params.getShowAiPortrait());
            setBtnContent(params.getBtnContent());
            setBtnPositive(params.isBtnPositive());
            this.btnClickAction = params.btnClickAction;
            setSupportShare(params.getSupportShare());
            this.shareAction = params.shareAction;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AIPhotoDetailParticipateParams(String enterFrom, String enterMethod, String title, AIPhotoEffectModel effectModel, List<AIPhotoUserInfoModel> participants, AIPhotoTaskStatus taskStatus, Function0<Unit> function0, boolean z, boolean z2, String btnContent, boolean z3, Function1<? super Function0<Unit>, Unit> btnClickAction, Function1<? super Function0<Unit>, Unit> function1, Function0<Unit> function02, InterfaceC420260GTd interfaceC420260GTd) {
            super(enterFrom, enterMethod, title, effectModel, participants, taskStatus, z, z2, btnContent, z3);
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(effectModel, "effectModel");
            Intrinsics.checkNotNullParameter(participants, "participants");
            Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
            Intrinsics.checkNotNullParameter(btnContent, "btnContent");
            Intrinsics.checkNotNullParameter(btnClickAction, "btnClickAction");
            this.shareAction = function0;
            this.btnClickAction = btnClickAction;
            this.participateAction = function1;
            this.dismissAction = function02;
            this.onStatusUpdate = interfaceC420260GTd;
        }
    }

    public static final class AIPhotoEffectModel implements Serializable {
        public final String coverUrl;
        public final String effectId;
        public final String effectName;
        public final Map<String, String> extra;
        public final int slotNum;
        public final int type;

        public final AIPhotoEffectModel copy(String effectId, String effectName, int i, String coverUrl, int i2, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(effectName, "effectName");
            Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
            return new AIPhotoEffectModel(effectId, effectName, i, coverUrl, i2, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AIPhotoEffectModel)) {
                return false;
            }
            AIPhotoEffectModel aIPhotoEffectModel = (AIPhotoEffectModel) obj;
            return Intrinsics.areEqual(this.effectId, aIPhotoEffectModel.effectId) && Intrinsics.areEqual(this.effectName, aIPhotoEffectModel.effectName) && this.slotNum == aIPhotoEffectModel.slotNum && Intrinsics.areEqual(this.coverUrl, aIPhotoEffectModel.coverUrl) && this.type == aIPhotoEffectModel.type && Intrinsics.areEqual(this.extra, aIPhotoEffectModel.extra);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.effectId.hashCode() * 31) + this.effectName.hashCode()) * 31) + this.slotNum) * 31) + this.coverUrl.hashCode()) * 31) + this.type) * 31;
            Map<String, String> map = this.extra;
            return iHashCode + (map == null ? 0 : map.hashCode());
        }

        public final String getCoverUrl() {
            return this.coverUrl;
        }

        public final String getEffectId() {
            return this.effectId;
        }

        public final String getEffectName() {
            return this.effectName;
        }

        public final Map<String, String> getExtra() {
            return this.extra;
        }

        public final int getSlotNum() {
            return this.slotNum;
        }

        public final int getType() {
            return this.type;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effectId = ");
            sb.append(this.effectId);
            sb.append(", effectName: ");
            sb.append(this.effectName);
            sb.append(", slotNum = ");
            sb.append(this.slotNum);
            sb.append(", type = ");
            sb.append(this.type);
            sb.append(", coverUrl = ");
            sb.append(this.coverUrl);
            return StringBuilderCache.release(sb);
        }

        public AIPhotoEffectModel(String effectId, String effectName, int i, String coverUrl, int i2, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(effectName, "effectName");
            Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
            this.effectId = effectId;
            this.effectName = effectName;
            this.slotNum = i;
            this.coverUrl = coverUrl;
            this.type = i2;
            this.extra = map;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class AIPhotoTaskStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AIPhotoTaskStatus[] $VALUES;
        public static final AIPhotoTaskStatus EXPIRE;
        public static final AIPhotoTaskStatus FAILED;
        public static final AIPhotoTaskStatus INPROGRESS;
        public static final AIPhotoTaskStatus REFLOW;
        public static final AIPhotoTaskStatus SUCCESS;
        public static final AIPhotoTaskStatus UNMIXED;
        public int status;

        public static EnumEntries<AIPhotoTaskStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static AIPhotoTaskStatus[] values() {
            return (AIPhotoTaskStatus[]) $VALUES.clone();
        }

        static {
            AIPhotoTaskStatus aIPhotoTaskStatus = new AIPhotoTaskStatus("UNMIXED", 0, 0);
            UNMIXED = aIPhotoTaskStatus;
            AIPhotoTaskStatus aIPhotoTaskStatus2 = new AIPhotoTaskStatus("INPROGRESS", 1, 1);
            INPROGRESS = aIPhotoTaskStatus2;
            AIPhotoTaskStatus aIPhotoTaskStatus3 = new AIPhotoTaskStatus("FAILED", 2, 2);
            FAILED = aIPhotoTaskStatus3;
            AIPhotoTaskStatus aIPhotoTaskStatus4 = new AIPhotoTaskStatus("SUCCESS", 3, 3);
            SUCCESS = aIPhotoTaskStatus4;
            AIPhotoTaskStatus aIPhotoTaskStatus5 = new AIPhotoTaskStatus("EXPIRE", 4, 4);
            EXPIRE = aIPhotoTaskStatus5;
            AIPhotoTaskStatus aIPhotoTaskStatus6 = new AIPhotoTaskStatus("REFLOW", 5, 100);
            REFLOW = aIPhotoTaskStatus6;
            AIPhotoTaskStatus[] aIPhotoTaskStatusArr = {aIPhotoTaskStatus, aIPhotoTaskStatus2, aIPhotoTaskStatus3, aIPhotoTaskStatus4, aIPhotoTaskStatus5, aIPhotoTaskStatus6};
            $VALUES = aIPhotoTaskStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aIPhotoTaskStatusArr);
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        public static AIPhotoTaskStatus valueOf(String str) {
            return (AIPhotoTaskStatus) Enum.valueOf(AIPhotoTaskStatus.class, str);
        }

        public AIPhotoTaskStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class AIPhotoUserInfoModel implements Serializable {
        public boolean isSponsor;
        public String modelId;
        public Long uid;
        public UrlModel url;

        public final String getModelId() {
            return this.modelId;
        }

        public final Long getUid() {
            return this.uid;
        }

        public final UrlModel getUrl() {
            return this.url;
        }

        public final boolean isSponsor() {
            return this.isSponsor;
        }

        public final AIPhotoUserInfoModel clone() {
            AIPhotoUserInfoModel aIPhotoUserInfoModel = new AIPhotoUserInfoModel();
            aIPhotoUserInfoModel.uid = this.uid;
            aIPhotoUserInfoModel.modelId = this.modelId;
            aIPhotoUserInfoModel.url = this.url;
            aIPhotoUserInfoModel.isSponsor = this.isSponsor;
            return aIPhotoUserInfoModel;
        }

        public final void setModelId(String str) {
            this.modelId = str;
        }

        public final void setSponsor(boolean z) {
            this.isSponsor = z;
        }

        public final void setUid(Long l) {
            this.uid = l;
        }

        public final void setUrl(UrlModel urlModel) {
            this.url = urlModel;
        }
    }

    public static class InnerAIPhotoDetailParticipateParams implements Serializable {
        public String btnContent;
        public Long conShortId;
        public String description;
        public final AIPhotoEffectModel effectModel;
        public final String enterFrom;
        public final String enterMethod;
        public final boolean forceDark;
        public Boolean hideEffectTitle;
        public boolean isBtnPositive;
        public Boolean isSponsor;
        public Object loraTaskDetail;
        public String loraTaskId;
        public Long msgId;
        public final List<AIPhotoUserInfoModel> participants;
        public boolean showAiPortrait;
        public boolean supportShare;
        public AIPhotoTaskStatus taskStatus;
        public final String title;
        public Long updateTime;

        public final String getBtnContent() {
            return this.btnContent;
        }

        public final Long getConShortId() {
            return this.conShortId;
        }

        public final String getDescription() {
            return this.description;
        }

        public final AIPhotoEffectModel getEffectModel() {
            return this.effectModel;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public final boolean getForceDark() {
            return this.forceDark;
        }

        public final Boolean getHideEffectTitle() {
            return this.hideEffectTitle;
        }

        public final Object getLoraTaskDetail() {
            return this.loraTaskDetail;
        }

        public final String getLoraTaskId() {
            return this.loraTaskId;
        }

        public final Long getMsgId() {
            return this.msgId;
        }

        public final List<AIPhotoUserInfoModel> getParticipants() {
            return this.participants;
        }

        public final boolean getShowAiPortrait() {
            return this.showAiPortrait;
        }

        public final boolean getSupportShare() {
            return this.supportShare;
        }

        public final AIPhotoTaskStatus getTaskStatus() {
            return this.taskStatus;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Long getUpdateTime() {
            return this.updateTime;
        }

        public final boolean isBtnPositive() {
            return this.isBtnPositive;
        }

        public final Boolean isSponsor() {
            return this.isSponsor;
        }

        public String toString() {
            return "enterFrom =" + this.enterFrom + ", enterMethod =" + this.enterMethod + ", title =" + this.title + ", effectModel =" + this.effectModel + ", taskStatus =" + this.taskStatus + ", showAiPortrait =" + this.showAiPortrait + ", btnContent =" + this.btnContent + ", description =" + this.description + ",supportShare =" + this.supportShare + ",conShortId =" + this.conShortId + ",loraTaskId =" + this.loraTaskId + ",msgId =" + this.msgId + ", isSponsor=" + this.isSponsor;
        }

        public final void setBtnPositive(boolean z) {
            this.isBtnPositive = z;
        }

        public final void setConShortId(Long l) {
            this.conShortId = l;
        }

        public final void setDescription(String str) {
            this.description = str;
        }

        public final void setHideEffectTitle(Boolean bool) {
            this.hideEffectTitle = bool;
        }

        public final void setLoraTaskDetail(Object obj) {
            this.loraTaskDetail = obj;
        }

        public final void setLoraTaskId(String str) {
            this.loraTaskId = str;
        }

        public final void setMsgId(Long l) {
            this.msgId = l;
        }

        public final void setShowAiPortrait(boolean z) {
            this.showAiPortrait = z;
        }

        public final void setSponsor(Boolean bool) {
            this.isSponsor = bool;
        }

        public final void setSupportShare(boolean z) {
            this.supportShare = z;
        }

        public final void setUpdateTime(Long l) {
            this.updateTime = l;
        }

        public final void setBtnContent(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.btnContent = str;
        }

        public final void setTaskStatus(AIPhotoTaskStatus aIPhotoTaskStatus) {
            Intrinsics.checkNotNullParameter(aIPhotoTaskStatus, "<set-?>");
            this.taskStatus = aIPhotoTaskStatus;
        }

        public InnerAIPhotoDetailParticipateParams(String enterFrom, String enterMethod, String title, AIPhotoEffectModel effectModel, List<AIPhotoUserInfoModel> participants, AIPhotoTaskStatus taskStatus, boolean z, boolean z2, String btnContent, boolean z3) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(effectModel, "effectModel");
            Intrinsics.checkNotNullParameter(participants, "participants");
            Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
            Intrinsics.checkNotNullParameter(btnContent, "btnContent");
            this.enterFrom = enterFrom;
            this.enterMethod = enterMethod;
            this.title = title;
            this.effectModel = effectModel;
            this.participants = participants;
            this.taskStatus = taskStatus;
            this.forceDark = z;
            this.showAiPortrait = z2;
            this.btnContent = btnContent;
            this.isBtnPositive = z3;
            this.isSponsor = Boolean.FALSE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class ShareSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareSource[] $VALUES;
        public static final ShareSource CAMERA;
        public static final ShareSource SOCIAL_PANEL;

        public static EnumEntries<ShareSource> getEntries() {
            return $ENTRIES;
        }

        public static ShareSource[] values() {
            return (ShareSource[]) $VALUES.clone();
        }

        static {
            ShareSource shareSource = new ShareSource("CAMERA", 0);
            CAMERA = shareSource;
            ShareSource shareSource2 = new ShareSource("SOCIAL_PANEL", 1);
            SOCIAL_PANEL = shareSource2;
            ShareSource[] shareSourceArr = {shareSource, shareSource2};
            $VALUES = shareSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareSourceArr);
        }

        public static ShareSource valueOf(String str) {
            return (ShareSource) Enum.valueOf(ShareSource.class, str);
        }

        public ShareSource(String str, int i) {
        }
    }
}
