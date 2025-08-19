package com.ss.android.ugc.aweme.im.service.model;

import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareTaskInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterChatParamsV2 implements Serializable {
    public final Map<String, String> _mobExtra;
    public final BusinessExtra businessExtra;
    public String conversationId;
    public final String enterFromForMob;
    public final String enterMethodForMob;
    public String singleSecUid;
    public String singleUid;
    public final String spUid;
    public final ThreadInfo threadInfo;
    public int type;

    public EnterChatParamsV2() {
        throw null;
    }

    public static final class BusinessExtra implements Serializable {
        public int actionType;
        public String afterActionSchema;
        public float autoChangeBiasOnInput;
        public boolean autoFocus;
        public boolean autoFullModeOnInput;
        public boolean awemeIsPhoto;
        public boolean awemeIsSingleLayout;
        public BackFlowInfo backFlowInfo;
        public String btmSourceToken;
        public IMChatExt chatExt;
        public int checkAndJumpToCall;
        public int clearOtherChatMode;
        public int consultRole;
        public String enterChatCreateGroupType;
        public EnterChatReadStateParams enterChatReadStateParams;
        public int enterFromEnum;
        public String enterFromForEnterMob;
        public String enterMethodForEnterMob;
        public String ext;
        public Integer extStatus;
        public String extraJson;
        public Serializable fastReplyMobInfo;
        public Serializable fastReplyRefInfo;
        public String firstLabel;
        public IMFloatModeExt floatModeExt;
        public CheckMsgInfo groupCheckMsg;
        public String groupDescription;
        public Integer halfContainerType;
        public int halfScreenHeightPx;
        public float halfScreenHeightRate;
        public boolean hasAirborneMsg;
        public Integer hlgBusinessType;
        public IMAdLog imAdLog;
        public boolean isFakeUser;
        public boolean localGroupChatOnly;
        public PitayaTaskInfo mangoF2FTaskInfo;
        public MangoShareTaskInfo mangoTaskInfo;
        public String mobGroupType;
        public Boolean multiActivity;
        public boolean needHalfScreen;
        public boolean needShowAdReportBtn;
        public Boolean noEvent;
        public long oldReadIndex;
        public boolean openAchievePage;
        public boolean openSayHello;
        public String openSchema;
        public Integer petWidgetType;
        public Integer preloadMsgSerialId;
        public String previousChatConversationID;
        public String previousChatType;
        public String previousGroupCategory;
        public String previousPage;
        public RecommendQuestion recommendQuestion;
        public Integer relationTag;
        public boolean rightSlideIn;
        public int scene;
        public String schemaJumpConfig;
        public SearchAdQuestion searchAdQuestion;
        public String secondLabel;
        public String secondPreviousPage;
        public SelectMsgModel selectMsgModel;
        public String shareId;
        public String shareUserId;
        public Boolean shouldShowLiveFloat;
        public int showCount;
        public int showGroupInviteDialog;
        public boolean skipMultiActivityChecking;
        public Long targetMsgId;
        public long targetMsgOrderIndex;
        public String targetMsgUUid;
        public String taskInfo;
        public String taskType;
        public String tempTitle;
        public ShareFromThirdPartModel thirdPartModel;
        public boolean withFastEmoji;

        public final BusinessExtra copy(boolean z, int i, float f, boolean z2, long j, boolean z3, int i2, Integer num, int i3, boolean z4, int i4, Integer num2, int i5, int i6, boolean z5, boolean z6, String str, Integer num3, String openSchema, MangoShareTaskInfo mangoShareTaskInfo, PitayaTaskInfo pitayaTaskInfo, RecommendQuestion recommendQuestion, Serializable serializable, Serializable serializable2, String schemaJumpConfig, String str2, int i7, String str3, String taskType, CheckMsgInfo checkMsgInfo, IMFloatModeExt iMFloatModeExt, Boolean bool, EnterChatReadStateParams enterChatReadStateParams, long j2, String targetMsgUUid, ShareFromThirdPartModel shareFromThirdPartModel, String str4, Integer num4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool2, Integer num5, boolean z7, Long l, boolean z8, boolean z9, int i8, String str13, Boolean bool3, String str14, SelectMsgModel selectMsgModel, int i9, boolean z10, float f2, boolean z11, String enterFromForEnterMob, String enterMethodForEnterMob, String str15, String extraJson, String str16, boolean z12, IMChatExt iMChatExt, IMAdLog iMAdLog, SearchAdQuestion searchAdQuestion, boolean z13, BackFlowInfo backFlowInfo, Integer num6, boolean z14, String str17) {
            Intrinsics.checkNotNullParameter(openSchema, "openSchema");
            Intrinsics.checkNotNullParameter(schemaJumpConfig, "schemaJumpConfig");
            Intrinsics.checkNotNullParameter(taskType, "taskType");
            Intrinsics.checkNotNullParameter(targetMsgUUid, "targetMsgUUid");
            Intrinsics.checkNotNullParameter(enterFromForEnterMob, "enterFromForEnterMob");
            Intrinsics.checkNotNullParameter(enterMethodForEnterMob, "enterMethodForEnterMob");
            Intrinsics.checkNotNullParameter(extraJson, "extraJson");
            return new BusinessExtra(z, i, f, z2, j, z3, i2, num, i3, z4, i4, num2, i5, i6, z5, z6, str, num3, openSchema, mangoShareTaskInfo, pitayaTaskInfo, recommendQuestion, serializable, serializable2, schemaJumpConfig, str2, i7, str3, taskType, checkMsgInfo, iMFloatModeExt, bool, enterChatReadStateParams, j2, targetMsgUUid, shareFromThirdPartModel, str4, num4, str5, str6, str7, str8, str9, str10, str11, str12, bool2, num5, z7, l, z8, z9, i8, str13, bool3, str14, selectMsgModel, i9, z10, f2, z11, enterFromForEnterMob, enterMethodForEnterMob, str15, extraJson, str16, z12, iMChatExt, iMAdLog, searchAdQuestion, z13, backFlowInfo, num6, z14, str17);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BusinessExtra)) {
                return false;
            }
            BusinessExtra businessExtra = (BusinessExtra) obj;
            return this.needHalfScreen == businessExtra.needHalfScreen && this.halfScreenHeightPx == businessExtra.halfScreenHeightPx && Float.compare(this.halfScreenHeightRate, businessExtra.halfScreenHeightRate) == 0 && this.hasAirborneMsg == businessExtra.hasAirborneMsg && this.oldReadIndex == businessExtra.oldReadIndex && this.skipMultiActivityChecking == businessExtra.skipMultiActivityChecking && this.clearOtherChatMode == businessExtra.clearOtherChatMode && Intrinsics.areEqual(this.halfContainerType, businessExtra.halfContainerType) && this.consultRole == businessExtra.consultRole && this.localGroupChatOnly == businessExtra.localGroupChatOnly && this.enterFromEnum == businessExtra.enterFromEnum && Intrinsics.areEqual(this.preloadMsgSerialId, businessExtra.preloadMsgSerialId) && this.showCount == businessExtra.showCount && this.actionType == businessExtra.actionType && this.awemeIsPhoto == businessExtra.awemeIsPhoto && this.awemeIsSingleLayout == businessExtra.awemeIsSingleLayout && Intrinsics.areEqual(this.ext, businessExtra.ext) && Intrinsics.areEqual(this.hlgBusinessType, businessExtra.hlgBusinessType) && Intrinsics.areEqual(this.openSchema, businessExtra.openSchema) && Intrinsics.areEqual(this.mangoTaskInfo, businessExtra.mangoTaskInfo) && Intrinsics.areEqual(this.mangoF2FTaskInfo, businessExtra.mangoF2FTaskInfo) && Intrinsics.areEqual(this.recommendQuestion, businessExtra.recommendQuestion) && Intrinsics.areEqual(this.fastReplyRefInfo, businessExtra.fastReplyRefInfo) && Intrinsics.areEqual(this.fastReplyMobInfo, businessExtra.fastReplyMobInfo) && Intrinsics.areEqual(this.schemaJumpConfig, businessExtra.schemaJumpConfig) && Intrinsics.areEqual(this.shareId, businessExtra.shareId) && this.showGroupInviteDialog == businessExtra.showGroupInviteDialog && Intrinsics.areEqual(this.taskInfo, businessExtra.taskInfo) && Intrinsics.areEqual(this.taskType, businessExtra.taskType) && Intrinsics.areEqual(this.groupCheckMsg, businessExtra.groupCheckMsg) && Intrinsics.areEqual(this.floatModeExt, businessExtra.floatModeExt) && Intrinsics.areEqual(this.shouldShowLiveFloat, businessExtra.shouldShowLiveFloat) && Intrinsics.areEqual(this.enterChatReadStateParams, businessExtra.enterChatReadStateParams) && this.targetMsgOrderIndex == businessExtra.targetMsgOrderIndex && Intrinsics.areEqual(this.targetMsgUUid, businessExtra.targetMsgUUid) && Intrinsics.areEqual(this.thirdPartModel, businessExtra.thirdPartModel) && Intrinsics.areEqual(this.tempTitle, businessExtra.tempTitle) && Intrinsics.areEqual(this.relationTag, businessExtra.relationTag) && Intrinsics.areEqual(this.previousPage, businessExtra.previousPage) && Intrinsics.areEqual(this.secondPreviousPage, businessExtra.secondPreviousPage) && Intrinsics.areEqual(this.previousChatType, businessExtra.previousChatType) && Intrinsics.areEqual(this.previousChatConversationID, businessExtra.previousChatConversationID) && Intrinsics.areEqual(this.previousGroupCategory, businessExtra.previousGroupCategory) && Intrinsics.areEqual(this.firstLabel, businessExtra.firstLabel) && Intrinsics.areEqual(this.secondLabel, businessExtra.secondLabel) && Intrinsics.areEqual(this.shareUserId, businessExtra.shareUserId) && Intrinsics.areEqual(this.noEvent, businessExtra.noEvent) && Intrinsics.areEqual(this.extStatus, businessExtra.extStatus) && this.rightSlideIn == businessExtra.rightSlideIn && Intrinsics.areEqual(this.targetMsgId, businessExtra.targetMsgId) && this.autoFocus == businessExtra.autoFocus && this.withFastEmoji == businessExtra.withFastEmoji && this.checkAndJumpToCall == businessExtra.checkAndJumpToCall && Intrinsics.areEqual(this.mobGroupType, businessExtra.mobGroupType) && Intrinsics.areEqual(this.multiActivity, businessExtra.multiActivity) && Intrinsics.areEqual(this.groupDescription, businessExtra.groupDescription) && Intrinsics.areEqual(this.selectMsgModel, businessExtra.selectMsgModel) && this.scene == businessExtra.scene && this.autoFullModeOnInput == businessExtra.autoFullModeOnInput && Float.compare(this.autoChangeBiasOnInput, businessExtra.autoChangeBiasOnInput) == 0 && this.needShowAdReportBtn == businessExtra.needShowAdReportBtn && Intrinsics.areEqual(this.enterFromForEnterMob, businessExtra.enterFromForEnterMob) && Intrinsics.areEqual(this.enterMethodForEnterMob, businessExtra.enterMethodForEnterMob) && Intrinsics.areEqual(this.afterActionSchema, businessExtra.afterActionSchema) && Intrinsics.areEqual(this.extraJson, businessExtra.extraJson) && Intrinsics.areEqual(this.enterChatCreateGroupType, businessExtra.enterChatCreateGroupType) && this.isFakeUser == businessExtra.isFakeUser && Intrinsics.areEqual(this.chatExt, businessExtra.chatExt) && Intrinsics.areEqual(this.imAdLog, businessExtra.imAdLog) && Intrinsics.areEqual(this.searchAdQuestion, businessExtra.searchAdQuestion) && this.openSayHello == businessExtra.openSayHello && Intrinsics.areEqual(this.backFlowInfo, businessExtra.backFlowInfo) && Intrinsics.areEqual(this.petWidgetType, businessExtra.petWidgetType) && this.openAchievePage == businessExtra.openAchievePage && Intrinsics.areEqual(this.btmSourceToken, businessExtra.btmSourceToken);
        }

        public int hashCode() {
            int iFloatToIntBits = (((((this.needHalfScreen ? 1231 : 1237) * 31) + this.halfScreenHeightPx) * 31) + Float.floatToIntBits(this.halfScreenHeightRate)) * 31;
            int i = this.hasAirborneMsg ? 1231 : 1237;
            long j = this.oldReadIndex;
            int i2 = (((((((iFloatToIntBits + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.skipMultiActivityChecking ? 1231 : 1237)) * 31) + this.clearOtherChatMode) * 31;
            Integer num = this.halfContainerType;
            int iHashCode = (((((((i2 + (num == null ? 0 : num.hashCode())) * 31) + this.consultRole) * 31) + (this.localGroupChatOnly ? 1231 : 1237)) * 31) + this.enterFromEnum) * 31;
            Integer num2 = this.preloadMsgSerialId;
            int iHashCode2 = (((((((((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.showCount) * 31) + this.actionType) * 31) + (this.awemeIsPhoto ? 1231 : 1237)) * 31) + (this.awemeIsSingleLayout ? 1231 : 1237)) * 31;
            String str = this.ext;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num3 = this.hlgBusinessType;
            int iHashCode4 = (((iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.openSchema.hashCode()) * 31;
            MangoShareTaskInfo mangoShareTaskInfo = this.mangoTaskInfo;
            int iHashCode5 = (iHashCode4 + (mangoShareTaskInfo == null ? 0 : mangoShareTaskInfo.hashCode())) * 31;
            PitayaTaskInfo pitayaTaskInfo = this.mangoF2FTaskInfo;
            int iHashCode6 = (iHashCode5 + (pitayaTaskInfo == null ? 0 : pitayaTaskInfo.hashCode())) * 31;
            RecommendQuestion recommendQuestion = this.recommendQuestion;
            int iHashCode7 = (iHashCode6 + (recommendQuestion == null ? 0 : recommendQuestion.hashCode())) * 31;
            Serializable serializable = this.fastReplyRefInfo;
            int iHashCode8 = (iHashCode7 + (serializable == null ? 0 : serializable.hashCode())) * 31;
            Serializable serializable2 = this.fastReplyMobInfo;
            int iHashCode9 = (((iHashCode8 + (serializable2 == null ? 0 : serializable2.hashCode())) * 31) + this.schemaJumpConfig.hashCode()) * 31;
            String str2 = this.shareId;
            int iHashCode10 = (((iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.showGroupInviteDialog) * 31;
            String str3 = this.taskInfo;
            int iHashCode11 = (((iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.taskType.hashCode()) * 31;
            CheckMsgInfo checkMsgInfo = this.groupCheckMsg;
            int iHashCode12 = (iHashCode11 + (checkMsgInfo == null ? 0 : checkMsgInfo.hashCode())) * 31;
            IMFloatModeExt iMFloatModeExt = this.floatModeExt;
            int iHashCode13 = (iHashCode12 + (iMFloatModeExt == null ? 0 : iMFloatModeExt.hashCode())) * 31;
            Boolean bool = this.shouldShowLiveFloat;
            int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
            EnterChatReadStateParams enterChatReadStateParams = this.enterChatReadStateParams;
            int iHashCode15 = enterChatReadStateParams == null ? 0 : enterChatReadStateParams.hashCode();
            long j2 = this.targetMsgOrderIndex;
            int iHashCode16 = (((((iHashCode14 + iHashCode15) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.targetMsgUUid.hashCode()) * 31;
            ShareFromThirdPartModel shareFromThirdPartModel = this.thirdPartModel;
            int iHashCode17 = (iHashCode16 + (shareFromThirdPartModel == null ? 0 : shareFromThirdPartModel.hashCode())) * 31;
            String str4 = this.tempTitle;
            int iHashCode18 = (iHashCode17 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num4 = this.relationTag;
            int iHashCode19 = (iHashCode18 + (num4 == null ? 0 : num4.hashCode())) * 31;
            String str5 = this.previousPage;
            int iHashCode20 = (iHashCode19 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.secondPreviousPage;
            int iHashCode21 = (iHashCode20 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.previousChatType;
            int iHashCode22 = (iHashCode21 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.previousChatConversationID;
            int iHashCode23 = (iHashCode22 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.previousGroupCategory;
            int iHashCode24 = (iHashCode23 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.firstLabel;
            int iHashCode25 = (iHashCode24 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.secondLabel;
            int iHashCode26 = (iHashCode25 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.shareUserId;
            int iHashCode27 = (iHashCode26 + (str12 == null ? 0 : str12.hashCode())) * 31;
            Boolean bool2 = this.noEvent;
            int iHashCode28 = (iHashCode27 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Integer num5 = this.extStatus;
            int iHashCode29 = (((iHashCode28 + (num5 == null ? 0 : num5.hashCode())) * 31) + (this.rightSlideIn ? 1231 : 1237)) * 31;
            Long l = this.targetMsgId;
            int iHashCode30 = (((((((iHashCode29 + (l == null ? 0 : l.hashCode())) * 31) + (this.autoFocus ? 1231 : 1237)) * 31) + (this.withFastEmoji ? 1231 : 1237)) * 31) + this.checkAndJumpToCall) * 31;
            String str13 = this.mobGroupType;
            int iHashCode31 = (iHashCode30 + (str13 == null ? 0 : str13.hashCode())) * 31;
            Boolean bool3 = this.multiActivity;
            int iHashCode32 = (iHashCode31 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str14 = this.groupDescription;
            int iHashCode33 = (iHashCode32 + (str14 == null ? 0 : str14.hashCode())) * 31;
            SelectMsgModel selectMsgModel = this.selectMsgModel;
            int iHashCode34 = (((((((((((((iHashCode33 + (selectMsgModel == null ? 0 : selectMsgModel.hashCode())) * 31) + this.scene) * 31) + (this.autoFullModeOnInput ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.autoChangeBiasOnInput)) * 31) + (this.needShowAdReportBtn ? 1231 : 1237)) * 31) + this.enterFromForEnterMob.hashCode()) * 31) + this.enterMethodForEnterMob.hashCode()) * 31;
            String str15 = this.afterActionSchema;
            int iHashCode35 = (((iHashCode34 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.extraJson.hashCode()) * 31;
            String str16 = this.enterChatCreateGroupType;
            int iHashCode36 = (((iHashCode35 + (str16 == null ? 0 : str16.hashCode())) * 31) + (this.isFakeUser ? 1231 : 1237)) * 31;
            IMChatExt iMChatExt = this.chatExt;
            int iHashCode37 = (iHashCode36 + (iMChatExt == null ? 0 : iMChatExt.hashCode())) * 31;
            IMAdLog iMAdLog = this.imAdLog;
            int iHashCode38 = (iHashCode37 + (iMAdLog == null ? 0 : iMAdLog.hashCode())) * 31;
            SearchAdQuestion searchAdQuestion = this.searchAdQuestion;
            int iHashCode39 = (((iHashCode38 + (searchAdQuestion == null ? 0 : searchAdQuestion.hashCode())) * 31) + (this.openSayHello ? 1231 : 1237)) * 31;
            BackFlowInfo backFlowInfo = this.backFlowInfo;
            int iHashCode40 = (iHashCode39 + (backFlowInfo == null ? 0 : backFlowInfo.hashCode())) * 31;
            Integer num6 = this.petWidgetType;
            int iHashCode41 = (((iHashCode40 + (num6 == null ? 0 : num6.hashCode())) * 31) + (this.openAchievePage ? 1231 : 1237)) * 31;
            String str17 = this.btmSourceToken;
            return iHashCode41 + (str17 != null ? str17.hashCode() : 0);
        }

        public String toString() {
            return "BusinessExtra(needHalfScreen=" + this.needHalfScreen + ", halfScreenHeightPx=" + this.halfScreenHeightPx + ", halfScreenHeightRate=" + this.halfScreenHeightRate + ", hasAirborneMsg=" + this.hasAirborneMsg + ", oldReadIndex=" + this.oldReadIndex + ", skipMultiActivityChecking=" + this.skipMultiActivityChecking + ", clearOtherChatMode=" + this.clearOtherChatMode + ", halfContainerType=" + this.halfContainerType + ", consultRole=" + this.consultRole + ", localGroupChatOnly=" + this.localGroupChatOnly + ", enterFromEnum=" + this.enterFromEnum + ", preloadMsgSerialId=" + this.preloadMsgSerialId + ", showCount=" + this.showCount + ", actionType=" + this.actionType + ", awemeIsPhoto=" + this.awemeIsPhoto + ", awemeIsSingleLayout=" + this.awemeIsSingleLayout + ", ext=" + this.ext + ", hlgBusinessType=" + this.hlgBusinessType + ", openSchema=" + this.openSchema + ", mangoTaskInfo=" + this.mangoTaskInfo + ", mangoF2FTaskInfo=" + this.mangoF2FTaskInfo + ", recommendQuestion=" + this.recommendQuestion + ", fastReplyRefInfo=" + this.fastReplyRefInfo + ", fastReplyMobInfo=" + this.fastReplyMobInfo + ", schemaJumpConfig=" + this.schemaJumpConfig + ", shareId=" + this.shareId + ", showGroupInviteDialog=" + this.showGroupInviteDialog + ", taskInfo=" + this.taskInfo + ", taskType=" + this.taskType + ", groupCheckMsg=" + this.groupCheckMsg + ", floatModeExt=" + this.floatModeExt + ", shouldShowLiveFloat=" + this.shouldShowLiveFloat + ", enterChatReadStateParams=" + this.enterChatReadStateParams + ", targetMsgOrderIndex=" + this.targetMsgOrderIndex + ", targetMsgUUid=" + this.targetMsgUUid + ", thirdPartModel=" + this.thirdPartModel + ", tempTitle=" + this.tempTitle + ", relationTag=" + this.relationTag + ", previousPage=" + this.previousPage + ", secondPreviousPage=" + this.secondPreviousPage + ", previousChatType=" + this.previousChatType + ", previousChatConversationID=" + this.previousChatConversationID + ", previousGroupCategory=" + this.previousGroupCategory + ", firstLabel=" + this.firstLabel + ", secondLabel=" + this.secondLabel + ", shareUserId=" + this.shareUserId + ", noEvent=" + this.noEvent + ", extStatus=" + this.extStatus + ", rightSlideIn=" + this.rightSlideIn + ", targetMsgId=" + this.targetMsgId + ", autoFocus=" + this.autoFocus + ", withFastEmoji=" + this.withFastEmoji + ", checkAndJumpToCall=" + this.checkAndJumpToCall + ", mobGroupType=" + this.mobGroupType + ", multiActivity=" + this.multiActivity + ", groupDescription=" + this.groupDescription + ", selectMsgModel=" + this.selectMsgModel + ", scene=" + this.scene + ", autoFullModeOnInput=" + this.autoFullModeOnInput + ", autoChangeBiasOnInput=" + this.autoChangeBiasOnInput + ", needShowAdReportBtn=" + this.needShowAdReportBtn + ", enterFromForEnterMob=" + this.enterFromForEnterMob + ", enterMethodForEnterMob=" + this.enterMethodForEnterMob + ", afterActionSchema=" + this.afterActionSchema + ", extraJson=" + this.extraJson + ", enterChatCreateGroupType=" + this.enterChatCreateGroupType + ", isFakeUser=" + this.isFakeUser + ", chatExt=" + this.chatExt + ", imAdLog=" + this.imAdLog + ", searchAdQuestion=" + this.searchAdQuestion + ", openSayHello=" + this.openSayHello + ", backFlowInfo=" + this.backFlowInfo + ", petWidgetType=" + this.petWidgetType + ", openAchievePage=" + this.openAchievePage + ", btmSourceToken=" + this.btmSourceToken + ')';
        }

        public final int getActionType() {
            return this.actionType;
        }

        public final String getAfterActionSchema() {
            return this.afterActionSchema;
        }

        public final float getAutoChangeBiasOnInput() {
            return this.autoChangeBiasOnInput;
        }

        public final boolean getAutoFocus() {
            return this.autoFocus;
        }

        public final boolean getAutoFullModeOnInput() {
            return this.autoFullModeOnInput;
        }

        public final boolean getAwemeIsPhoto() {
            return this.awemeIsPhoto;
        }

        public final boolean getAwemeIsSingleLayout() {
            return this.awemeIsSingleLayout;
        }

        public final BackFlowInfo getBackFlowInfo() {
            return this.backFlowInfo;
        }

        public final String getBtmSourceToken() {
            return this.btmSourceToken;
        }

        public final IMChatExt getChatExt() {
            return this.chatExt;
        }

        public final int getCheckAndJumpToCall() {
            return this.checkAndJumpToCall;
        }

        public final int getClearOtherChatMode() {
            return this.clearOtherChatMode;
        }

        public final int getConsultRole() {
            return this.consultRole;
        }

        public final String getEnterChatCreateGroupType() {
            return this.enterChatCreateGroupType;
        }

        public final EnterChatReadStateParams getEnterChatReadStateParams() {
            return this.enterChatReadStateParams;
        }

        public final int getEnterFromEnum() {
            return this.enterFromEnum;
        }

        public final String getEnterFromForEnterMob() {
            return this.enterFromForEnterMob;
        }

        public final String getEnterMethodForEnterMob() {
            return this.enterMethodForEnterMob;
        }

        public final String getExt() {
            return this.ext;
        }

        public final Integer getExtStatus() {
            return this.extStatus;
        }

        public final String getExtraJson() {
            return this.extraJson;
        }

        public final Serializable getFastReplyMobInfo() {
            return this.fastReplyMobInfo;
        }

        public final Serializable getFastReplyRefInfo() {
            return this.fastReplyRefInfo;
        }

        public final String getFirstLabel() {
            return this.firstLabel;
        }

        public final IMFloatModeExt getFloatModeExt() {
            return this.floatModeExt;
        }

        public final CheckMsgInfo getGroupCheckMsg() {
            return this.groupCheckMsg;
        }

        public final String getGroupDescription() {
            return this.groupDescription;
        }

        public final Integer getHalfContainerType() {
            return this.halfContainerType;
        }

        public final int getHalfScreenHeightPx() {
            return this.halfScreenHeightPx;
        }

        public final float getHalfScreenHeightRate() {
            return this.halfScreenHeightRate;
        }

        public final boolean getHasAirborneMsg() {
            return this.hasAirborneMsg;
        }

        public final Integer getHlgBusinessType() {
            return this.hlgBusinessType;
        }

        public final IMAdLog getImAdLog() {
            return this.imAdLog;
        }

        public final boolean getLocalGroupChatOnly() {
            return this.localGroupChatOnly;
        }

        public final PitayaTaskInfo getMangoF2FTaskInfo() {
            return this.mangoF2FTaskInfo;
        }

        public final MangoShareTaskInfo getMangoTaskInfo() {
            return this.mangoTaskInfo;
        }

        public final String getMobGroupType() {
            return this.mobGroupType;
        }

        public final Boolean getMultiActivity() {
            return this.multiActivity;
        }

        public final boolean getNeedHalfScreen() {
            return this.needHalfScreen;
        }

        public final boolean getNeedShowAdReportBtn() {
            return this.needShowAdReportBtn;
        }

        public final Boolean getNoEvent() {
            return this.noEvent;
        }

        public final long getOldReadIndex() {
            return this.oldReadIndex;
        }

        public final boolean getOpenAchievePage() {
            return this.openAchievePage;
        }

        public final boolean getOpenSayHello() {
            return this.openSayHello;
        }

        public final String getOpenSchema() {
            return this.openSchema;
        }

        public final Integer getPetWidgetType() {
            return this.petWidgetType;
        }

        public final Integer getPreloadMsgSerialId() {
            return this.preloadMsgSerialId;
        }

        public final String getPreviousChatConversationID() {
            return this.previousChatConversationID;
        }

        public final String getPreviousChatType() {
            return this.previousChatType;
        }

        public final String getPreviousGroupCategory() {
            return this.previousGroupCategory;
        }

        public final String getPreviousPage() {
            return this.previousPage;
        }

        public final RecommendQuestion getRecommendQuestion() {
            return this.recommendQuestion;
        }

        public final Integer getRelationTag() {
            return this.relationTag;
        }

        public final boolean getRightSlideIn() {
            return this.rightSlideIn;
        }

        public final int getScene() {
            return this.scene;
        }

        public final String getSchemaJumpConfig() {
            return this.schemaJumpConfig;
        }

        public final SearchAdQuestion getSearchAdQuestion() {
            return this.searchAdQuestion;
        }

        public final String getSecondLabel() {
            return this.secondLabel;
        }

        public final String getSecondPreviousPage() {
            return this.secondPreviousPage;
        }

        public final SelectMsgModel getSelectMsgModel() {
            return this.selectMsgModel;
        }

        public final String getShareId() {
            return this.shareId;
        }

        public final String getShareUserId() {
            return this.shareUserId;
        }

        public final Boolean getShouldShowLiveFloat() {
            return this.shouldShowLiveFloat;
        }

        public final int getShowCount() {
            return this.showCount;
        }

        public final int getShowGroupInviteDialog() {
            return this.showGroupInviteDialog;
        }

        public final boolean getSkipMultiActivityChecking() {
            return this.skipMultiActivityChecking;
        }

        public final Long getTargetMsgId() {
            return this.targetMsgId;
        }

        public final long getTargetMsgOrderIndex() {
            return this.targetMsgOrderIndex;
        }

        public final String getTargetMsgUUid() {
            return this.targetMsgUUid;
        }

        public final String getTaskInfo() {
            return this.taskInfo;
        }

        public final String getTaskType() {
            return this.taskType;
        }

        public final String getTempTitle() {
            return this.tempTitle;
        }

        public final ShareFromThirdPartModel getThirdPartModel() {
            return this.thirdPartModel;
        }

        public final boolean getWithFastEmoji() {
            return this.withFastEmoji;
        }

        public final boolean isFakeUser() {
            return this.isFakeUser;
        }

        public BusinessExtra(boolean z, int i, float f, boolean z2, long j, boolean z3, int i2, Integer num, int i3, boolean z4, int i4, Integer num2, int i5, int i6, boolean z5, boolean z6, String str, Integer num3, String openSchema, MangoShareTaskInfo mangoShareTaskInfo, PitayaTaskInfo pitayaTaskInfo, RecommendQuestion recommendQuestion, Serializable serializable, Serializable serializable2, String schemaJumpConfig, String str2, int i7, String str3, String taskType, CheckMsgInfo checkMsgInfo, IMFloatModeExt iMFloatModeExt, Boolean bool, EnterChatReadStateParams enterChatReadStateParams, long j2, String targetMsgUUid, ShareFromThirdPartModel shareFromThirdPartModel, String str4, Integer num4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool2, Integer num5, boolean z7, Long l, boolean z8, boolean z9, int i8, String str13, Boolean bool3, String str14, SelectMsgModel selectMsgModel, int i9, boolean z10, float f2, boolean z11, String enterFromForEnterMob, String enterMethodForEnterMob, String str15, String extraJson, String str16, boolean z12, IMChatExt iMChatExt, IMAdLog iMAdLog, SearchAdQuestion searchAdQuestion, boolean z13, BackFlowInfo backFlowInfo, Integer num6, boolean z14, String str17) {
            Intrinsics.checkNotNullParameter(openSchema, "openSchema");
            Intrinsics.checkNotNullParameter(schemaJumpConfig, "schemaJumpConfig");
            Intrinsics.checkNotNullParameter(taskType, "taskType");
            Intrinsics.checkNotNullParameter(targetMsgUUid, "targetMsgUUid");
            Intrinsics.checkNotNullParameter(enterFromForEnterMob, "enterFromForEnterMob");
            Intrinsics.checkNotNullParameter(enterMethodForEnterMob, "enterMethodForEnterMob");
            Intrinsics.checkNotNullParameter(extraJson, "extraJson");
            this.needHalfScreen = z;
            this.halfScreenHeightPx = i;
            this.halfScreenHeightRate = f;
            this.hasAirborneMsg = z2;
            this.oldReadIndex = j;
            this.skipMultiActivityChecking = z3;
            this.clearOtherChatMode = i2;
            this.halfContainerType = num;
            this.consultRole = i3;
            this.localGroupChatOnly = z4;
            this.enterFromEnum = i4;
            this.preloadMsgSerialId = num2;
            this.showCount = i5;
            this.actionType = i6;
            this.awemeIsPhoto = z5;
            this.awemeIsSingleLayout = z6;
            this.ext = str;
            this.hlgBusinessType = num3;
            this.openSchema = openSchema;
            this.mangoTaskInfo = mangoShareTaskInfo;
            this.mangoF2FTaskInfo = pitayaTaskInfo;
            this.recommendQuestion = recommendQuestion;
            this.fastReplyRefInfo = serializable;
            this.fastReplyMobInfo = serializable2;
            this.schemaJumpConfig = schemaJumpConfig;
            this.shareId = str2;
            this.showGroupInviteDialog = i7;
            this.taskInfo = str3;
            this.taskType = taskType;
            this.groupCheckMsg = checkMsgInfo;
            this.floatModeExt = iMFloatModeExt;
            this.shouldShowLiveFloat = bool;
            this.enterChatReadStateParams = enterChatReadStateParams;
            this.targetMsgOrderIndex = j2;
            this.targetMsgUUid = targetMsgUUid;
            this.thirdPartModel = shareFromThirdPartModel;
            this.tempTitle = str4;
            this.relationTag = num4;
            this.previousPage = str5;
            this.secondPreviousPage = str6;
            this.previousChatType = str7;
            this.previousChatConversationID = str8;
            this.previousGroupCategory = str9;
            this.firstLabel = str10;
            this.secondLabel = str11;
            this.shareUserId = str12;
            this.noEvent = bool2;
            this.extStatus = num5;
            this.rightSlideIn = z7;
            this.targetMsgId = l;
            this.autoFocus = z8;
            this.withFastEmoji = z9;
            this.checkAndJumpToCall = i8;
            this.mobGroupType = str13;
            this.multiActivity = bool3;
            this.groupDescription = str14;
            this.selectMsgModel = selectMsgModel;
            this.scene = i9;
            this.autoFullModeOnInput = z10;
            this.autoChangeBiasOnInput = f2;
            this.needShowAdReportBtn = z11;
            this.enterFromForEnterMob = enterFromForEnterMob;
            this.enterMethodForEnterMob = enterMethodForEnterMob;
            this.afterActionSchema = str15;
            this.extraJson = extraJson;
            this.enterChatCreateGroupType = str16;
            this.isFakeUser = z12;
            this.chatExt = iMChatExt;
            this.imAdLog = iMAdLog;
            this.searchAdQuestion = searchAdQuestion;
            this.openSayHello = z13;
            this.backFlowInfo = backFlowInfo;
            this.petWidgetType = num6;
            this.openAchievePage = z14;
            this.btmSourceToken = str17;
        }

        public BusinessExtra() {
            this(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        }

        public final void setActionType(int i) {
            this.actionType = i;
        }

        public final void setAfterActionSchema(String str) {
            this.afterActionSchema = str;
        }

        public final void setAutoChangeBiasOnInput(float f) {
            this.autoChangeBiasOnInput = f;
        }

        public final void setAutoFocus(boolean z) {
            this.autoFocus = z;
        }

        public final void setAutoFullModeOnInput(boolean z) {
            this.autoFullModeOnInput = z;
        }

        public final void setAwemeIsPhoto(boolean z) {
            this.awemeIsPhoto = z;
        }

        public final void setAwemeIsSingleLayout(boolean z) {
            this.awemeIsSingleLayout = z;
        }

        public final void setBackFlowInfo(BackFlowInfo backFlowInfo) {
            this.backFlowInfo = backFlowInfo;
        }

        public final void setBtmSourceToken(String str) {
            this.btmSourceToken = str;
        }

        public final void setChatExt(IMChatExt iMChatExt) {
            this.chatExt = iMChatExt;
        }

        public final void setCheckAndJumpToCall(int i) {
            this.checkAndJumpToCall = i;
        }

        public final void setClearOtherChatMode(int i) {
            this.clearOtherChatMode = i;
        }

        public final void setConsultRole(int i) {
            this.consultRole = i;
        }

        public final void setEnterChatCreateGroupType(String str) {
            this.enterChatCreateGroupType = str;
        }

        public final void setEnterChatReadStateParams(EnterChatReadStateParams enterChatReadStateParams) {
            this.enterChatReadStateParams = enterChatReadStateParams;
        }

        public final void setEnterFromEnum(int i) {
            this.enterFromEnum = i;
        }

        public final void setExt(String str) {
            this.ext = str;
        }

        public final void setExtStatus(Integer num) {
            this.extStatus = num;
        }

        public final void setFakeUser(boolean z) {
            this.isFakeUser = z;
        }

        public final void setFastReplyMobInfo(Serializable serializable) {
            this.fastReplyMobInfo = serializable;
        }

        public final void setFastReplyRefInfo(Serializable serializable) {
            this.fastReplyRefInfo = serializable;
        }

        public final void setFirstLabel(String str) {
            this.firstLabel = str;
        }

        public final void setFloatModeExt(IMFloatModeExt iMFloatModeExt) {
            this.floatModeExt = iMFloatModeExt;
        }

        public final void setGroupCheckMsg(CheckMsgInfo checkMsgInfo) {
            this.groupCheckMsg = checkMsgInfo;
        }

        public final void setGroupDescription(String str) {
            this.groupDescription = str;
        }

        public final void setHalfContainerType(Integer num) {
            this.halfContainerType = num;
        }

        public final void setHalfScreenHeightPx(int i) {
            this.halfScreenHeightPx = i;
        }

        public final void setHalfScreenHeightRate(float f) {
            this.halfScreenHeightRate = f;
        }

        public final void setHasAirborneMsg(boolean z) {
            this.hasAirborneMsg = z;
        }

        public final void setHlgBusinessType(Integer num) {
            this.hlgBusinessType = num;
        }

        public final void setImAdLog(IMAdLog iMAdLog) {
            this.imAdLog = iMAdLog;
        }

        public final void setLocalGroupChatOnly(boolean z) {
            this.localGroupChatOnly = z;
        }

        public final void setMangoF2FTaskInfo(PitayaTaskInfo pitayaTaskInfo) {
            this.mangoF2FTaskInfo = pitayaTaskInfo;
        }

        public final void setMangoTaskInfo(MangoShareTaskInfo mangoShareTaskInfo) {
            this.mangoTaskInfo = mangoShareTaskInfo;
        }

        public final void setMobGroupType(String str) {
            this.mobGroupType = str;
        }

        public final void setMultiActivity(Boolean bool) {
            this.multiActivity = bool;
        }

        public final void setNeedHalfScreen(boolean z) {
            this.needHalfScreen = z;
        }

        public final void setNeedShowAdReportBtn(boolean z) {
            this.needShowAdReportBtn = z;
        }

        public final void setNoEvent(Boolean bool) {
            this.noEvent = bool;
        }

        public final void setOldReadIndex(long j) {
            this.oldReadIndex = j;
        }

        public final void setOpenAchievePage(boolean z) {
            this.openAchievePage = z;
        }

        public final void setOpenSayHello(boolean z) {
            this.openSayHello = z;
        }

        public final void setPetWidgetType(Integer num) {
            this.petWidgetType = num;
        }

        public final void setPreloadMsgSerialId(Integer num) {
            this.preloadMsgSerialId = num;
        }

        public final void setPreviousChatConversationID(String str) {
            this.previousChatConversationID = str;
        }

        public final void setPreviousChatType(String str) {
            this.previousChatType = str;
        }

        public final void setPreviousGroupCategory(String str) {
            this.previousGroupCategory = str;
        }

        public final void setPreviousPage(String str) {
            this.previousPage = str;
        }

        public final void setRecommendQuestion(RecommendQuestion recommendQuestion) {
            this.recommendQuestion = recommendQuestion;
        }

        public final void setRelationTag(Integer num) {
            this.relationTag = num;
        }

        public final void setRightSlideIn(boolean z) {
            this.rightSlideIn = z;
        }

        public final void setScene(int i) {
            this.scene = i;
        }

        public final void setSearchAdQuestion(SearchAdQuestion searchAdQuestion) {
            this.searchAdQuestion = searchAdQuestion;
        }

        public final void setSecondLabel(String str) {
            this.secondLabel = str;
        }

        public final void setSecondPreviousPage(String str) {
            this.secondPreviousPage = str;
        }

        public final void setSelectMsgModel(SelectMsgModel selectMsgModel) {
            this.selectMsgModel = selectMsgModel;
        }

        public final void setShareId(String str) {
            this.shareId = str;
        }

        public final void setShareUserId(String str) {
            this.shareUserId = str;
        }

        public final void setShouldShowLiveFloat(Boolean bool) {
            this.shouldShowLiveFloat = bool;
        }

        public final void setShowCount(int i) {
            this.showCount = i;
        }

        public final void setShowGroupInviteDialog(int i) {
            this.showGroupInviteDialog = i;
        }

        public final void setSkipMultiActivityChecking(boolean z) {
            this.skipMultiActivityChecking = z;
        }

        public final void setTargetMsgId(Long l) {
            this.targetMsgId = l;
        }

        public final void setTargetMsgOrderIndex(long j) {
            this.targetMsgOrderIndex = j;
        }

        public final void setTaskInfo(String str) {
            this.taskInfo = str;
        }

        public final void setTempTitle(String str) {
            this.tempTitle = str;
        }

        public final void setThirdPartModel(ShareFromThirdPartModel shareFromThirdPartModel) {
            this.thirdPartModel = shareFromThirdPartModel;
        }

        public final void setWithFastEmoji(boolean z) {
            this.withFastEmoji = z;
        }

        public final void setEnterFromForEnterMob(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterFromForEnterMob = str;
        }

        public final void setEnterMethodForEnterMob(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterMethodForEnterMob = str;
        }

        public final void setExtraJson(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.extraJson = str;
        }

        public final void setOpenSchema(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.openSchema = str;
        }

        public final void setSchemaJumpConfig(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.schemaJumpConfig = str;
        }

        public final void setTargetMsgUUid(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.targetMsgUUid = str;
        }

        public final void setTaskType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.taskType = str;
        }
    }

    public final BusinessExtra getBusinessExtra() {
        return this.businessExtra;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getEnterFromForMob() {
        return this.enterFromForMob;
    }

    public final String getEnterMethodForMob() {
        return this.enterMethodForMob;
    }

    public final Map<String, String> getMobExtra() {
        return this._mobExtra;
    }

    public final String getSingleSecUid() {
        return this.singleSecUid;
    }

    public final String getSingleUid() {
        return this.singleUid;
    }

    public final String getSpUid() {
        return this.spUid;
    }

    public final ThreadInfo getThreadInfo() {
        return this.threadInfo;
    }

    public final int getType() {
        return this.type;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setSingleSecUid(String str) {
        this.singleSecUid = str;
    }

    public final void setSingleUid(String str) {
        this.singleUid = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public EnterChatParamsV2(int i, String str, String str2, String str3, String str4, ThreadInfo threadInfo, String str5, String str6, BusinessExtra businessExtra, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this.type = i;
        this.singleUid = str;
        this.singleSecUid = str2;
        this.conversationId = str3;
        this.spUid = str4;
        this.threadInfo = threadInfo;
        this.enterFromForMob = str5;
        this.enterMethodForMob = str6;
        this.businessExtra = businessExtra;
        HashMap map2 = new HashMap(map.size());
        this._mobExtra = map2;
        map2.putAll(map);
    }
}
