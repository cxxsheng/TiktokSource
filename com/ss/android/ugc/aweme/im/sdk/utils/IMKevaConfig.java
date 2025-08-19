package com.ss.android.ugc.aweme.im.sdk.utils;

import O.O;
import X.C08AQ;
import X.C08AR;
import X.C0W5I;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1855690yHU;
import X.C2115208Ah;
import X.C2115308Ai;
import X.C397001Zl;
import X.C400120Ffj;
import X.C409440Ful;
import X.C483001nd;
import X.C483101ne;
import X.C527780Kg9;
import X.C556930Lm4;
import X.C559630LqQ;
import X.C568800MCl;
import X.C959900ayf;
import android.os.Parcel;
import android.os.Parcelable;
import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.monitor.CrashInfo;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.group.tag.LocalGroupMemberTagInfo;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class IMKevaConfig {
    public static final C1750190vXK Companion = new C1750190vXK();
    public static volatile IMKevaConfig sInstance;
    public static volatile long uid;
    public final Keva didKeva;
    public final String groupImprovedContinuesChatShowCount;
    public final Gson gson;
    public final String hasCloseExchangePlayingBanner;
    public final String hasShowExchangeEndBanner;
    public final String improvedContinuesChatClickCount;
    public final String improvedContinuesChatExposureCount;
    public final String improvedContinuesChatLastShowTime;
    public final String improvedContinuesChatShowPosition;
    public final String keyColdLaunchFetchGroupListVersion;
    public final String myLastReceiveMessageTime;
    public final String myLastSendMessageTime;
    public final String singleImprovedContinuesChatShowCount;
    public final Keva uidKeva;

    @JvmStatic
    public static final IMKevaConfig get() {
        Companion.getClass();
        return C1750190vXK.LIZ();
    }

    public final int getAiChatAuth() {
        return this.uidKeva.getInt("aiChatAuth", 0);
    }

    public final long getAutoEmojiHotWordFetchTime() {
        return this.uidKeva.getLong("autoEmojiHotWordFetchTime", 0L);
    }

    public final AutoEmojiIntervene getAutoEmojiIntervene() {
        try {
            return (AutoEmojiIntervene) this.gson.fromJson(this.didKeva.getString("autoEmojiIntervene", ""), AutoEmojiIntervene.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final long getAutoEmojiInterveneFetchTime() {
        return this.didKeva.getLong("autoEmojiInterveneFetchTime", 0L);
    }

    public final long getAutoEmojiTrimDbTime() {
        return this.uidKeva.getLong("autoEmojiTrimDbTime", 0L);
    }

    public final long getAutoEmojiWarmupFinishTime() {
        return this.uidKeva.getLong("autoEmojiWarmupFinishTime", 0L);
    }

    public final Map<String, Long> getBizSessionDeleteStatus() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("bizSessionDeleteStatus", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, Long> getBizSessionHideStatus() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("bizSessionHideStatus", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final long getBizSessionStateInterval() {
        return this.uidKeva.getLong("bizSessionStateInterval", 0L);
    }

    public final Map<String, Integer> getBizSessionStickTopStatus() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("bizSessionStickTopStatus", ""), new C483101ne().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final int getChatRoomTextLineHeight() {
        return this.didKeva.getInt("chatRoomTextLineHeight", 0);
    }

    public final int getChatThemeConfirmDialogCount() {
        return this.uidKeva.getInt("chatThemeConfirmDialogCount", 0);
    }

    public final String getCloseFriendFrequency() {
        return this.uidKeva.getString("closeFriendFrequency", "");
    }

    public final long getConfigGlobalInterval() {
        return this.uidKeva.getLong("configGlobalInterval", 0L);
    }

    public final int getDbSchemaCheckAndRepairConfigVersion() {
        return this.uidKeva.getInt("dbSchemaCheckAndRepairConfigVersion", 0);
    }

    public final int getDbSchemaRepairCount() {
        return this.uidKeva.getInt("dbSchemaRepairCount", 0);
    }

    public final long getDiskCleanDialogClickTime() {
        return this.didKeva.getLong("diskCleanDialogClickTime", 0L);
    }

    public final int getDiskCleanDialogShowCount() {
        return this.didKeva.getInt("diskCleanDialogShowCount", 0);
    }

    public final long getDiskCleanDialogShowTime() {
        return this.didKeva.getLong("diskCleanDialogShowTime", 0L);
    }

    public final String getDownloadedResourceStr() {
        return this.didKeva.getString("downloadedResourceStr", "");
    }

    public final long getDressUpBtnLastShowTime() {
        return this.uidKeva.getLong("dressUpBtnLastShowTime", 0L);
    }

    public final int getDressUpBtnShowCount() {
        return this.uidKeva.getInt("dressUpBtnShowCount", 0);
    }

    public final long getDuoshanNoticePushGuideBannerLastClosedTime() {
        return this.didKeva.getLong("duoshanNoticePushGuideBannerLastClosedTime", 0L);
    }

    public final long getDuoshanNoticePushGuideDialogLastShownTime() {
        return this.didKeva.getLong("duoshanNoticePushGuideDialogLastShownTime", 0L);
    }

    public final String getDyliteIncentiveDetail() {
        return this.uidKeva.getString("dyliteIncentiveDetail", "");
    }

    public final int getEditRedDotShowTime() {
        return this.didKeva.getInt("editRedDotShowTime", 0);
    }

    public final int getEmotionAiChatAuth() {
        return this.uidKeva.getInt("emotionAiChatAuth", 0);
    }

    public final int getFeedRecommendShareSwitch() {
        return this.uidKeva.getInt("feedRecommendShareSwitch", 0);
    }

    public final int getFetchedRoleIdTimes() {
        return this.uidKeva.getInt("fetchedRoleIdTimes", 0);
    }

    public final long getFirstConvTimeMillsForReadSendTips() {
        return this.didKeva.getLong("firstConvTimeMillsForReadSendTips", 0L);
    }

    public final long getFirstDayUserUseDay() {
        return this.didKeva.getLong("firstDayUserUseDay", 0L);
    }

    public final boolean getGroupAIAssistantGuideDialogShownFlag() {
        return this.uidKeva.getBoolean("groupAIAssistantGuideDialogShownFlag", false);
    }

    public final long getGroupFeedShareGuideBarFreqTimeS() {
        return this.uidKeva.getLong("groupFeedShareGuideBarFreqTimeS", 0L);
    }

    public final boolean getHasCreateContactDbIndex() {
        return this.uidKeva.getBoolean("hasCreateContactDbIndex", false);
    }

    public final boolean getHasImCheckerDialogShow() {
        return this.didKeva.getBoolean("hasImCheckerDialogShow", false);
    }

    public final boolean getHasImCheckerStackReportOpen() {
        return this.didKeva.getBoolean("hasImCheckerStackReportOpen", false);
    }

    public final boolean getHasMobCSbBoxSceneEnter() {
        return this.uidKeva.getBoolean("hasMobCSbBoxSceneEnter", false);
    }

    public final boolean getHasMobCSbBoxSceneList() {
        return this.uidKeva.getBoolean("hasMobCSbBoxSceneList", false);
    }

    public final boolean getHasRequestGuideMayaColdService() {
        return this.didKeva.getBoolean("hasRequestGuideMayaColdService", false);
    }

    public final String getImBanInfoSp() {
        return this.uidKeva.getString("imBanInfoSp", "");
    }

    public final List<Long> getImDismissBanId() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("imDismissBanId", ""), new C08AR().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final boolean getImPlaneHomepageEntranceGuideAleadyShow() {
        return this.didKeva.getBoolean("imPlaneHomepageEntranceGuideAleadyShow", false);
    }

    public final long getImPlaneTopKAvatarShowTs() {
        return this.uidKeva.getLong("imPlaneTopKAvatarShowTs", 0L);
    }

    public final String getImPlaneTopKAvatarSp() {
        return this.uidKeva.getString("imPlaneTopKAvatarSp", "");
    }

    public final String getImPlaneTopKUid() {
        return this.uidKeva.getString("imPlaneTopKUid", "");
    }

    public final int getImPlaneUnreadTipsBubbleShowTimes() {
        return this.uidKeva.getInt("imPlaneUnreadTipsBubbleShowTimes", 0);
    }

    public final long getImPlaneUnreadTipsBubbleShowTs() {
        return this.uidKeva.getLong("imPlaneUnreadTipsBubbleShowTs", 0L);
    }

    public final int getIncentiveChatCellEnableDisplay() {
        return this.uidKeva.getInt("incentiveChatCellEnableDisplay", 0);
    }

    public final long getIncentiveChatCellExitStartTime() {
        return this.uidKeva.getLong("incentiveChatCellExitStartTime", 0L);
    }

    public final int getIncentiveChatCellExitTimes() {
        return this.uidKeva.getInt("incentiveChatCellExitTimes", 0);
    }

    public final long getIncentiveChatCellTime() {
        return this.uidKeva.getLong("incentiveChatCellTime", 0L);
    }

    public final long getIncentiveChatCellUpdateTime() {
        return this.uidKeva.getLong("incentiveChatCellUpdateTime", 0L);
    }

    public final ConcurrentHashSet<String> getIncentiveChatCircleGroupSet() {
        try {
            return (ConcurrentHashSet) this.gson.fromJson(this.uidKeva.getString("incentiveChatCircleGroupSet", ""), new TypeToken<ConcurrentHashSet<String>>() { // from class: X.0Uy6
            }.getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, C1855690yHU> getIncentiveChatGroupIndicatorShowDataMap() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("incentiveChatGroupIndicatorShowDataMap", ""), new TypeToken<Map<String, C1855690yHU>>() { // from class: X.0vXL
            }.getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final List<String> getIncentiveChatGroupOnFlagList() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("incentiveChatGroupOnFlagList", ""), new C08AQ().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final long getIncentiveChatLocalCircleGroupTimestamp() {
        return this.uidKeva.getLong("incentiveChatLocalCircleGroupTimestamp", 0L);
    }

    public final long getIncentiveChatNetCircleGroupTimestamp() {
        return this.uidKeva.getLong("incentiveChatNetCircleGroupTimestamp", 0L);
    }

    public final long getIncentiveChatUploadCircleGroupTimestamp() {
        return this.uidKeva.getLong("incentiveChatUploadCircleGroupTimestamp", 0L);
    }

    public final long getIncentivePushGuideClickTime() {
        return this.uidKeva.getLong("incentivePushGuideClickTime", 0L);
    }

    public final int getIncentivePushGuideShowCount() {
        return this.uidKeva.getInt("incentivePushGuideShowCount", 0);
    }

    public final int getInvalidConvSwitcherStatus() {
        return this.uidKeva.getInt("invalidConvSwitcherStatus", 0);
    }

    public final String getInvalidConvSwitcherStatusSchema() {
        return this.uidKeva.getString("invalidConvSwitcherStatusSchema", "");
    }

    public final int getKeyBoardHeight() {
        return this.didKeva.getInt("keyBoardHeight", 0);
    }

    public final long getLastBirthdayTime() {
        return this.uidKeva.getLong("lastBirthdayTime", 0L);
    }

    public final List<Long> getLastBirthdayUserList() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("lastBirthdayUserList", ""), new C08AR().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final long getLastCheckAndFixDbSchemaTimestamp() {
        return this.uidKeva.getLong("lastCheckAndFixDbSchemaTimestamp", 0L);
    }

    public final long getLastClearCSBBoxUnreadTime() {
        return this.uidKeva.getLong("lastClearCSBBoxUnreadTime", 0L);
    }

    public final int getLastDanmuEmojiVersion() {
        return this.didKeva.getInt("lastDanmuEmojiVersion", 0);
    }

    public final long getLastFetchBizSessionStateTs() {
        return this.uidKeva.getLong("lastFetchBizSessionStateTs", 0L);
    }

    public final long getLastFetchServiceContainerConfigTs() {
        return this.uidKeva.getLong("lastFetchServiceContainerConfigTs", 0L);
    }

    public final long getLastImprovedContinuesChatResetTimeS() {
        return this.uidKeva.getLong("lastImprovedContinuesChatResetTimeS", 0L);
    }

    public final long getLastMonitorDbInfoTimestamp() {
        return this.uidKeva.getLong("lastMonitorDbInfoTimestamp", 0L);
    }

    public final int getLastPetGlobalVersion() {
        return this.uidKeva.getInt("lastPetGlobalVersion", 0);
    }

    public final String getLastShowRainBubbleKey() {
        return this.uidKeva.getString("lastShowRainBubbleKey", "");
    }

    public final String getMangoEffectListCache() {
        return this.uidKeva.getString("mangoEffectListCache", "");
    }

    public final Map<String, Integer> getMaxAdaptEllipsizeEndWidthMap() {
        try {
            return (Map) this.gson.fromJson(this.didKeva.getString("maxAdaptEllipsizeEndWidthMap", ""), new C483101ne().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, Long> getMessageCellExposedTimestamp() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("messageCellExposedTimestamp", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, Long> getMessageTabInteractiveShowMap() {
        try {
            return (Map) this.gson.fromJson(this.didKeva.getString("messageTabInteractiveShowMap", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final boolean getMsgTabInfoListContainsRubbishTab() {
        return this.uidKeva.getBoolean("msgTabInfoListContainsRubbishTab", false);
    }

    public final String getMsgTabInfoListGsonStr() {
        return this.uidKeva.getString("msgTabInfoListGsonStr", "");
    }

    public final int getMsgTabUnreadOnShow() {
        return this.uidKeva.getInt("msgTabUnreadOnShow", 0);
    }

    public final int getNewLikeEmojiLocUsed() {
        return this.uidKeva.getInt("newLikeEmojiLocUsed", 0);
    }

    public final Map<String, Integer> getNoticeHideUnreadCountMap() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("noticeHideUnreadCountMap", ""), new C483101ne().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final boolean getNoticeInteractiveShowed() {
        return this.didKeva.getBoolean("noticeInteractiveShowed", false);
    }

    public final List<Integer> getNotificationTabDowngradeList() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("notificationTabDowngradeList", ""), new C2115208Ah().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final List<Integer> getNotificationTabIMGroupList() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("notificationTabIMGroupList", ""), new C2115208Ah().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Integer getNotificationTabUnreadCount() {
        try {
            return (Integer) this.gson.fromJson(this.uidKeva.getString("notificationTabUnreadCount", ""), Integer.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<Integer, Integer> getNotificationTabUnreadCountMap() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("notificationTabUnreadCountMap", ""), new TypeToken<Map<Integer, Integer>>() { // from class: X.08AT
            }.getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Set<String> getPassiveReduceRecommendGroupList() {
        try {
            return (Set) this.gson.fromJson(this.uidKeva.getString("passiveReduceRecommendGroupList", ""), new C2115308Ai().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Set<String> getPassiveReduceRecommendUserList() {
        try {
            return (Set) this.gson.fromJson(this.uidKeva.getString("passiveReduceRecommendUserList", ""), new C2115308Ai().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, Long> getPigeonGuideTopBarClickTime() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("pigeonGuideTopBarClickTime", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, Long> getPigeonGuideTopBarCloseTime() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("pigeonGuideTopBarCloseTime", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Map<String, List<Long>> getPigeonGuideTopBarShowTime() {
        try {
            return (Map) this.gson.fromJson(this.uidKeva.getString("pigeonGuideTopBarShowTime", ""), new TypeToken<Map<String, List<Long>>>() { // from class: X.01TO
            }.getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final long getPreColdLaunchTs() {
        return this.didKeva.getLong("preColdLaunchTs", 0L);
    }

    public final long getPushGuideLogTime() {
        return this.uidKeva.getLong("pushGuideLogTime", 0L);
    }

    public final int getReadSendTipsShowed() {
        return this.didKeva.getInt("readSendTipsShowed", 0);
    }

    public final boolean getReadSwitchReopenTipDialogShowed() {
        return this.uidKeva.getBoolean("readSwitchReopenTipDialogShowed", false);
    }

    public final List<String> getRecentShareGroupConvIdList() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("recentShareGroupConvIdList", ""), new C08AQ().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final int getRecoveryDataFromDepositTimes() {
        return this.uidKeva.getInt("recoveryDataFromDepositTimes", 0);
    }

    public final long getReplyFriendsChatOpenPushGuideExitCount() {
        return this.didKeva.getLong("replyFriendsChatOpenPushGuideExitCount", 0L);
    }

    public final long getReplyFriendsChatOpenPushGuideShowTime() {
        return this.didKeva.getLong("replyFriendsChatOpenPushGuideShowTime", 0L);
    }

    public final Map<String, Long> getReportWarmingBlockEventTime() {
        try {
            return (Map) this.gson.fromJson(this.didKeva.getString("reportWarmingBlockEventTime", ""), new C483001nd().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final List<C409440Ful> getSearchKeywordHistory() {
        try {
            return (List) this.gson.fromJson(this.uidKeva.getString("searchKeywordHistory", ""), new TypeToken<List<C409440Ful>>() { // from class: X.0Fur
            }.getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Boolean getSeeOnceProxyExp() {
        try {
            return (Boolean) this.gson.fromJson(this.uidKeva.getString("seeOnceProxyExp", ""), Boolean.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Long getSeeOnceProxyRequestTime() {
        try {
            return (Long) this.gson.fromJson(this.uidKeva.getString("seeOnceProxyRequestTime", ""), Long.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final long getSelfDressUpBtnLastShowTime() {
        return this.uidKeva.getLong("selfDressUpBtnLastShowTime", 0L);
    }

    public final int getSelfDressUpBtnShowCount() {
        return this.uidKeva.getInt("selfDressUpBtnShowCount", 0);
    }

    public final String getServiceContainerBPopWindowConfig() {
        return this.uidKeva.getString("serviceContainerBPopWindowConfig", "");
    }

    public final String getServiceContainerMsgStyleConfig() {
        return this.uidKeva.getString("serviceContainerMsgStyleConfig", "");
    }

    public final String getServiceContainerTopLeftPlusMenuConfig() {
        return this.uidKeva.getString("serviceContainerTopLeftPlusMenuConfig", "");
    }

    public final boolean getSetReadStateExpRecord() {
        return this.uidKeva.getBoolean("setReadStateExpRecord", false);
    }

    public final Set<Integer> getSharePanelRemovedBusTypeList() {
        try {
            return (Set) this.gson.fromJson(this.uidKeva.getString("sharePanelRemovedBusTypeList", ""), new TypeToken<Set<Integer>>() { // from class: X.08AS
            }.getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Set<String> getSharePanelRemovedConvIdList() {
        try {
            return (Set) this.gson.fromJson(this.uidKeva.getString("sharePanelRemovedConvIdList", ""), new C2115308Ai().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final Set<String> getSharePanelRemovedUserIdList() {
        try {
            return (Set) this.gson.fromJson(this.uidKeva.getString("sharePanelRemovedUserIdList", ""), new C2115308Ai().getType());
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final boolean getShouldRecoveryDataFromDeposit() {
        return this.uidKeva.getBoolean("shouldRecoveryDataFromDeposit", false);
    }

    public final int getShowInvitePetSpaceNoticeCount() {
        return this.uidKeva.getInt("showInvitePetSpaceNoticeCount", 0);
    }

    public final boolean getSmartAssistantGuideShown() {
        return this.didKeva.getBoolean("smartAssistantGuideShown", false);
    }

    public final String getStreakPetWidgetUidMap() {
        return this.uidKeva.getString("streakPetWidgetUidMap", "");
    }

    public final long getStreakRemindPushExpireTime() {
        return this.uidKeva.getLong("streakRemindPushExpireTime", 0L);
    }

    public final int getStreakRemindPushLastRequsetDay() {
        return this.uidKeva.getInt("streakRemindPushLastRequsetDay", 0);
    }

    public final int getSupportSnapBoostProfile() {
        return this.didKeva.getInt("supportSnapBoostProfile", 0);
    }

    public final long getTabPushGuideShowLastTime() {
        return this.uidKeva.getLong("tabPushGuideShowLastTime", 0L);
    }

    public final boolean getTickleAllUpgraded() {
        return this.uidKeva.getBoolean("tickleAllUpgraded", false);
    }

    public final boolean getTickleColdLaunchGuideShow() {
        return this.uidKeva.getBoolean("tickleColdLaunchGuideShow", false);
    }

    public final long getTickleGuideLastShowTimeStamp() {
        return this.uidKeva.getLong("tickleGuideLastShowTimeStamp", 0L);
    }

    public final int getTickleGuideShowCount() {
        return this.uidKeva.getInt("tickleGuideShowCount", 0);
    }

    public final C959900ayf getTickleSetting() {
        try {
            return (C959900ayf) this.gson.fromJson(this.uidKeva.getString("tickleSetting", ""), C959900ayf.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final int getTopOnlineHasBirthday() {
        return this.uidKeva.getInt("topOnlineHasBirthday", 0);
    }

    public final int getTopWindowLastShowBirthdayDay() {
        return this.uidKeva.getInt("topWindowLastShowBirthdayDay", 0);
    }

    public final boolean getUcMigrateForceBuildFtsFlag() {
        return this.uidKeva.getBoolean("ucMigrateForceBuildFtsFlag", false);
    }

    public final boolean getUcMigrateForcePullRelationFlag() {
        return this.uidKeva.getBoolean("ucMigrateForcePullRelationFlag", false);
    }

    public final String getUserCircleData() {
        return this.uidKeva.getString("userCircleData", "");
    }

    public final long getUserCircleLastUpdateTs() {
        return this.uidKeva.getLong("userCircleLastUpdateTs", 0L);
    }

    public final void setAiChatAuth(int i) {
        this.uidKeva.storeInt("aiChatAuth", i);
    }

    public final void setAutoEmojiHotWordFetchTime(long j) {
        this.uidKeva.storeLong("autoEmojiHotWordFetchTime", j);
    }

    public final void setAutoEmojiIntervene(AutoEmojiIntervene autoEmojiIntervene) {
        try {
            this.didKeva.storeString("autoEmojiIntervene", this.gson.toJson(autoEmojiIntervene));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setAutoEmojiInterveneFetchTime(long j) {
        this.didKeva.storeLong("autoEmojiInterveneFetchTime", j);
    }

    public final void setAutoEmojiTrimDbTime(long j) {
        this.uidKeva.storeLong("autoEmojiTrimDbTime", j);
    }

    public final void setAutoEmojiWarmupFinishTime(long j) {
        this.uidKeva.storeLong("autoEmojiWarmupFinishTime", j);
    }

    public final void setBizSessionDeleteStatus(Map<String, Long> map) {
        try {
            this.uidKeva.storeString("bizSessionDeleteStatus", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setBizSessionHideStatus(Map<String, Long> map) {
        try {
            this.uidKeva.storeString("bizSessionHideStatus", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setBizSessionStateInterval(long j) {
        this.uidKeva.storeLong("bizSessionStateInterval", j);
    }

    public final void setBizSessionStickTopStatus(Map<String, Integer> map) {
        try {
            this.uidKeva.storeString("bizSessionStickTopStatus", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setChatRoomTextLineHeight(int i) {
        this.didKeva.storeInt("chatRoomTextLineHeight", i);
    }

    public final void setChatThemeConfirmDialogCount(int i) {
        this.uidKeva.storeInt("chatThemeConfirmDialogCount", i);
    }

    public final void setCloseFriendFrequency(String str) {
        this.uidKeva.storeString("closeFriendFrequency", str);
    }

    public final void setConfigGlobalInterval(long j) {
        this.uidKeva.storeLong("configGlobalInterval", j);
    }

    public final void setDbSchemaCheckAndRepairConfigVersion(int i) {
        this.uidKeva.storeInt("dbSchemaCheckAndRepairConfigVersion", i);
    }

    public final void setDbSchemaRepairCount(int i) {
        this.uidKeva.storeInt("dbSchemaRepairCount", i);
    }

    public final void setDiskCleanDialogClickTime(long j) {
        this.didKeva.storeLong("diskCleanDialogClickTime", j);
    }

    public final void setDiskCleanDialogShowCount(int i) {
        this.didKeva.storeInt("diskCleanDialogShowCount", i);
    }

    public final void setDiskCleanDialogShowTime(long j) {
        this.didKeva.storeLong("diskCleanDialogShowTime", j);
    }

    public final void setDownloadedResourceStr(String str) {
        this.didKeva.storeString("downloadedResourceStr", str);
    }

    public final void setDressUpBtnLastShowTime(long j) {
        this.uidKeva.storeLong("dressUpBtnLastShowTime", j);
    }

    public final void setDressUpBtnShowCount(int i) {
        this.uidKeva.storeInt("dressUpBtnShowCount", i);
    }

    public final void setDuoshanNoticePushGuideBannerLastClosedTime(long j) {
        this.didKeva.storeLong("duoshanNoticePushGuideBannerLastClosedTime", j);
    }

    public final void setDuoshanNoticePushGuideDialogLastShownTime(long j) {
        this.didKeva.storeLong("duoshanNoticePushGuideDialogLastShownTime", j);
    }

    public final void setDyliteIncentiveDetail(String str) {
        this.uidKeva.storeString("dyliteIncentiveDetail", str);
    }

    public final void setEditRedDotShowTime(int i) {
        this.didKeva.storeInt("editRedDotShowTime", i);
    }

    public final void setEmotionAiChatAuth(int i) {
        this.uidKeva.storeInt("emotionAiChatAuth", i);
    }

    public final void setFeedRecommendShareSwitch(int i) {
        this.uidKeva.storeInt("feedRecommendShareSwitch", i);
    }

    public final void setFetchedRoleIdTimes(int i) {
        this.uidKeva.storeInt("fetchedRoleIdTimes", i);
    }

    public final void setFirstConvTimeMillsForReadSendTips(long j) {
        this.didKeva.storeLong("firstConvTimeMillsForReadSendTips", j);
    }

    public final void setFirstDayUserUseDay(long j) {
        this.didKeva.storeLong("firstDayUserUseDay", j);
    }

    public final void setGroupAIAssistantGuideDialogShownFlag(boolean z) {
        this.uidKeva.storeBoolean("groupAIAssistantGuideDialogShownFlag", z);
    }

    public final void setGroupFeedShareGuideBarFreqTimeS(long j) {
        this.uidKeva.storeLong("groupFeedShareGuideBarFreqTimeS", j);
    }

    public final void setHasCreateContactDbIndex(boolean z) {
        this.uidKeva.storeBoolean("hasCreateContactDbIndex", z);
    }

    public final void setHasImCheckerDialogShow(boolean z) {
        this.didKeva.storeBoolean("hasImCheckerDialogShow", z);
    }

    public final void setHasImCheckerStackReportOpen(boolean z) {
        this.didKeva.storeBoolean("hasImCheckerStackReportOpen", z);
    }

    public final void setHasMobCSbBoxSceneEnter(boolean z) {
        this.uidKeva.storeBoolean("hasMobCSbBoxSceneEnter", z);
    }

    public final void setHasMobCSbBoxSceneList(boolean z) {
        this.uidKeva.storeBoolean("hasMobCSbBoxSceneList", z);
    }

    public final void setHasRequestGuideMayaColdService(boolean z) {
        this.didKeva.storeBoolean("hasRequestGuideMayaColdService", z);
    }

    public final void setImBanInfoSp(String str) {
        this.uidKeva.storeString("imBanInfoSp", str);
    }

    public final void setImDismissBanId(List<Long> list) {
        try {
            this.uidKeva.storeString("imDismissBanId", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setImPlaneHomepageEntranceGuideAleadyShow(boolean z) {
        this.didKeva.storeBoolean("imPlaneHomepageEntranceGuideAleadyShow", z);
    }

    public final void setImPlaneTopKAvatarShowTs(long j) {
        this.uidKeva.storeLong("imPlaneTopKAvatarShowTs", j);
    }

    public final void setImPlaneTopKAvatarSp(String str) {
        this.uidKeva.storeString("imPlaneTopKAvatarSp", str);
    }

    public final void setImPlaneTopKUid(String str) {
        this.uidKeva.storeString("imPlaneTopKUid", str);
    }

    public final void setImPlaneUnreadTipsBubbleShowTimes(int i) {
        this.uidKeva.storeInt("imPlaneUnreadTipsBubbleShowTimes", i);
    }

    public final void setImPlaneUnreadTipsBubbleShowTs(long j) {
        this.uidKeva.storeLong("imPlaneUnreadTipsBubbleShowTs", j);
    }

    public final void setIncentiveChatCellEnableDisplay(int i) {
        this.uidKeva.storeInt("incentiveChatCellEnableDisplay", i);
    }

    public final void setIncentiveChatCellExitStartTime(long j) {
        this.uidKeva.storeLong("incentiveChatCellExitStartTime", j);
    }

    public final void setIncentiveChatCellExitTimes(int i) {
        this.uidKeva.storeInt("incentiveChatCellExitTimes", i);
    }

    public final void setIncentiveChatCellTime(long j) {
        this.uidKeva.storeLong("incentiveChatCellTime", j);
    }

    public final void setIncentiveChatCellUpdateTime(long j) {
        this.uidKeva.storeLong("incentiveChatCellUpdateTime", j);
    }

    public final void setIncentiveChatCircleGroupSet(ConcurrentHashSet<String> concurrentHashSet) {
        try {
            this.uidKeva.storeString("incentiveChatCircleGroupSet", this.gson.toJson(concurrentHashSet));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setIncentiveChatGroupIndicatorShowDataMap(Map<String, C1855690yHU> map) {
        try {
            this.uidKeva.storeString("incentiveChatGroupIndicatorShowDataMap", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setIncentiveChatGroupOnFlagList(List<String> list) {
        try {
            this.uidKeva.storeString("incentiveChatGroupOnFlagList", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setIncentiveChatLocalCircleGroupTimestamp(long j) {
        this.uidKeva.storeLong("incentiveChatLocalCircleGroupTimestamp", j);
    }

    public final void setIncentiveChatNetCircleGroupTimestamp(long j) {
        this.uidKeva.storeLong("incentiveChatNetCircleGroupTimestamp", j);
    }

    public final void setIncentiveChatUploadCircleGroupTimestamp(long j) {
        this.uidKeva.storeLong("incentiveChatUploadCircleGroupTimestamp", j);
    }

    public final void setIncentivePushGuideClickTime(long j) {
        this.uidKeva.storeLong("incentivePushGuideClickTime", j);
    }

    public final void setIncentivePushGuideShowCount(int i) {
        this.uidKeva.storeInt("incentivePushGuideShowCount", i);
    }

    public final void setInvalidConvSwitcherStatus(int i) {
        this.uidKeva.storeInt("invalidConvSwitcherStatus", i);
    }

    public final void setInvalidConvSwitcherStatusSchema(String str) {
        this.uidKeva.storeString("invalidConvSwitcherStatusSchema", str);
    }

    public final void setKeyBoardHeight(int i) {
        this.didKeva.storeInt("keyBoardHeight", i);
    }

    public final void setLastBirthdayTime(long j) {
        this.uidKeva.storeLong("lastBirthdayTime", j);
    }

    public final void setLastBirthdayUserList(List<Long> list) {
        try {
            this.uidKeva.storeString("lastBirthdayUserList", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setLastCheckAndFixDbSchemaTimestamp(long j) {
        this.uidKeva.storeLong("lastCheckAndFixDbSchemaTimestamp", j);
    }

    public final void setLastClearCSBBoxUnreadTime(long j) {
        this.uidKeva.storeLong("lastClearCSBBoxUnreadTime", j);
    }

    public final void setLastDanmuEmojiVersion(int i) {
        this.didKeva.storeInt("lastDanmuEmojiVersion", i);
    }

    public final void setLastFetchBizSessionStateTs(long j) {
        this.uidKeva.storeLong("lastFetchBizSessionStateTs", j);
    }

    public final void setLastFetchServiceContainerConfigTs(long j) {
        this.uidKeva.storeLong("lastFetchServiceContainerConfigTs", j);
    }

    public final void setLastImprovedContinuesChatResetTimeS(long j) {
        this.uidKeva.storeLong("lastImprovedContinuesChatResetTimeS", j);
    }

    public final void setLastMonitorDbInfoTimestamp(long j) {
        this.uidKeva.storeLong("lastMonitorDbInfoTimestamp", j);
    }

    public final void setLastPetGlobalVersion(int i) {
        this.uidKeva.storeInt("lastPetGlobalVersion", i);
    }

    public final void setLastShowRainBubbleKey(String str) {
        this.uidKeva.storeString("lastShowRainBubbleKey", str);
    }

    public final void setMangoEffectListCache(String str) {
        this.uidKeva.storeString("mangoEffectListCache", str);
    }

    public final void setMaxAdaptEllipsizeEndWidthMap(Map<String, Integer> map) {
        try {
            this.didKeva.storeString("maxAdaptEllipsizeEndWidthMap", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setMessageCellExposedTimestamp(Map<String, Long> map) {
        try {
            this.uidKeva.storeString("messageCellExposedTimestamp", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setMessageTabInteractiveShowMap(Map<String, Long> map) {
        try {
            this.didKeva.storeString("messageTabInteractiveShowMap", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setMsgTabInfoListContainsRubbishTab(boolean z) {
        this.uidKeva.storeBoolean("msgTabInfoListContainsRubbishTab", z);
    }

    public final void setMsgTabInfoListGsonStr(String str) {
        this.uidKeva.storeString("msgTabInfoListGsonStr", str);
    }

    public final void setMsgTabUnreadOnShow(int i) {
        this.uidKeva.storeInt("msgTabUnreadOnShow", i);
    }

    public final void setNewLikeEmojiLocUsed(int i) {
        this.uidKeva.storeInt("newLikeEmojiLocUsed", i);
    }

    public final void setNoticeHideUnreadCountMap(Map<String, Integer> map) {
        try {
            this.uidKeva.storeString("noticeHideUnreadCountMap", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setNoticeInteractiveShowed(boolean z) {
        this.didKeva.storeBoolean("noticeInteractiveShowed", z);
    }

    public final void setNotificationTabDowngradeList(List<Integer> list) {
        try {
            this.uidKeva.storeString("notificationTabDowngradeList", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setNotificationTabIMGroupList(List<Integer> list) {
        try {
            this.uidKeva.storeString("notificationTabIMGroupList", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setNotificationTabUnreadCount(Integer num) {
        try {
            this.uidKeva.storeString("notificationTabUnreadCount", this.gson.toJson(num));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setNotificationTabUnreadCountMap(Map<Integer, Integer> map) {
        try {
            this.uidKeva.storeString("notificationTabUnreadCountMap", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setPassiveReduceRecommendGroupList(Set<String> set) {
        try {
            this.uidKeva.storeString("passiveReduceRecommendGroupList", this.gson.toJson(set));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setPassiveReduceRecommendUserList(Set<String> set) {
        try {
            this.uidKeva.storeString("passiveReduceRecommendUserList", this.gson.toJson(set));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setPigeonGuideTopBarClickTime(Map<String, Long> map) {
        try {
            this.uidKeva.storeString("pigeonGuideTopBarClickTime", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setPigeonGuideTopBarCloseTime(Map<String, Long> map) {
        try {
            this.uidKeva.storeString("pigeonGuideTopBarCloseTime", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setPigeonGuideTopBarShowTime(Map<String, ? extends List<Long>> map) {
        try {
            this.uidKeva.storeString("pigeonGuideTopBarShowTime", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setPreColdLaunchTs(long j) {
        this.didKeva.storeLong("preColdLaunchTs", j);
    }

    public final void setPushGuideLogTime(long j) {
        this.uidKeva.storeLong("pushGuideLogTime", j);
    }

    public final void setReadSendTipsShowed(int i) {
        this.didKeva.storeInt("readSendTipsShowed", i);
    }

    public final void setReadSwitchReopenTipDialogShowed(boolean z) {
        this.uidKeva.storeBoolean("readSwitchReopenTipDialogShowed", z);
    }

    public final void setRecentShareGroupConvIdList(List<String> list) {
        try {
            this.uidKeva.storeString("recentShareGroupConvIdList", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setRecoveryDataFromDepositTimes(int i) {
        this.uidKeva.storeInt("recoveryDataFromDepositTimes", i);
    }

    public final void setReplyFriendsChatOpenPushGuideExitCount(long j) {
        this.didKeva.storeLong("replyFriendsChatOpenPushGuideExitCount", j);
    }

    public final void setReplyFriendsChatOpenPushGuideShowTime(long j) {
        this.didKeva.storeLong("replyFriendsChatOpenPushGuideShowTime", j);
    }

    public final void setReportWarmingBlockEventTime(Map<String, Long> map) {
        try {
            this.didKeva.storeString("reportWarmingBlockEventTime", this.gson.toJson(map));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSearchKeywordHistory(List<C409440Ful> list) {
        try {
            this.uidKeva.storeString("searchKeywordHistory", this.gson.toJson(list));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSeeOnceProxyExp(Boolean bool) {
        try {
            this.uidKeva.storeString("seeOnceProxyExp", this.gson.toJson(bool));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSeeOnceProxyRequestTime(Long l) {
        try {
            this.uidKeva.storeString("seeOnceProxyRequestTime", this.gson.toJson(l));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSelfDressUpBtnLastShowTime(long j) {
        this.uidKeva.storeLong("selfDressUpBtnLastShowTime", j);
    }

    public final void setSelfDressUpBtnShowCount(int i) {
        this.uidKeva.storeInt("selfDressUpBtnShowCount", i);
    }

    public final void setServiceContainerBPopWindowConfig(String str) {
        this.uidKeva.storeString("serviceContainerBPopWindowConfig", str);
    }

    public final void setServiceContainerMsgStyleConfig(String str) {
        this.uidKeva.storeString("serviceContainerMsgStyleConfig", str);
    }

    public final void setServiceContainerTopLeftPlusMenuConfig(String str) {
        this.uidKeva.storeString("serviceContainerTopLeftPlusMenuConfig", str);
    }

    public final void setSetReadStateExpRecord(boolean z) {
        this.uidKeva.storeBoolean("setReadStateExpRecord", z);
    }

    public final void setSharePanelRemovedBusTypeList(Set<Integer> set) {
        try {
            this.uidKeva.storeString("sharePanelRemovedBusTypeList", this.gson.toJson(set));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSharePanelRemovedConvIdList(Set<String> set) {
        try {
            this.uidKeva.storeString("sharePanelRemovedConvIdList", this.gson.toJson(set));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSharePanelRemovedUserIdList(Set<String> set) {
        try {
            this.uidKeva.storeString("sharePanelRemovedUserIdList", this.gson.toJson(set));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setShouldRecoveryDataFromDeposit(boolean z) {
        this.uidKeva.storeBoolean("shouldRecoveryDataFromDeposit", z);
    }

    public final void setShowInvitePetSpaceNoticeCount(int i) {
        this.uidKeva.storeInt("showInvitePetSpaceNoticeCount", i);
    }

    public final void setSmartAssistantGuideShown(boolean z) {
        this.didKeva.storeBoolean("smartAssistantGuideShown", z);
    }

    public final void setStreakPetWidgetUidMap(String str) {
        this.uidKeva.storeString("streakPetWidgetUidMap", str);
    }

    public final void setStreakRemindPushExpireTime(long j) {
        this.uidKeva.storeLong("streakRemindPushExpireTime", j);
    }

    public final void setStreakRemindPushLastRequsetDay(int i) {
        this.uidKeva.storeInt("streakRemindPushLastRequsetDay", i);
    }

    public final void setSupportSnapBoostProfile(int i) {
        this.didKeva.storeInt("supportSnapBoostProfile", i);
    }

    public final void setTabPushGuideShowLastTime(long j) {
        this.uidKeva.storeLong("tabPushGuideShowLastTime", j);
    }

    public final void setTickleAllUpgraded(boolean z) {
        this.uidKeva.storeBoolean("tickleAllUpgraded", z);
    }

    public final void setTickleColdLaunchGuideShow(boolean z) {
        this.uidKeva.storeBoolean("tickleColdLaunchGuideShow", z);
    }

    public final void setTickleGuideLastShowTimeStamp(long j) {
        this.uidKeva.storeLong("tickleGuideLastShowTimeStamp", j);
    }

    public final void setTickleGuideShowCount(int i) {
        this.uidKeva.storeInt("tickleGuideShowCount", i);
    }

    public final void setTickleSetting(C959900ayf c959900ayf) {
        try {
            this.uidKeva.storeString("tickleSetting", this.gson.toJson(c959900ayf));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setTopOnlineHasBirthday(int i) {
        this.uidKeva.storeInt("topOnlineHasBirthday", i);
    }

    public final void setTopWindowLastShowBirthdayDay(int i) {
        this.uidKeva.storeInt("topWindowLastShowBirthdayDay", i);
    }

    public final void setUcMigrateForceBuildFtsFlag(boolean z) {
        this.uidKeva.storeBoolean("ucMigrateForceBuildFtsFlag", z);
    }

    public final void setUcMigrateForcePullRelationFlag(boolean z) {
        this.uidKeva.storeBoolean("ucMigrateForcePullRelationFlag", z);
    }

    public final void setUserCircleData(String str) {
        this.uidKeva.storeString("userCircleData", str);
    }

    public final void setUserCircleLastUpdateTs(long j) {
        this.uidKeva.storeLong("userCircleLastUpdateTs", j);
    }

    public final Keva getDidKeva() {
        return this.didKeva;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final Keva getUidKeva() {
        return this.uidKeva;
    }

    public final void eraseImExceptionMonitorCrashInfo() {
        this.didKeva.erase("key_im_exception_monitor_crash_info");
    }

    public final String getAIPhotoTemplateData() {
        String string = this.uidKeva.getString("key_ai_photo_template_data", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getCreateGroupPanelGroupDesc() {
        return this.uidKeva.getString("create_group_input_desc_in_live_room", "");
    }

    public final String getCreateGroupPanelGroupName() {
        return this.uidKeva.getString("create_group_input_name_in_live_room", "");
    }

    public final Integer getDefaultAiPortraitGender() {
        return Integer.valueOf(this.uidKeva.getInt("default_ai_portrait_gender_res", 0));
    }

    public final String getDefaultAiPortraitImgUrl() {
        return this.uidKeva.getString("default_ai_portrait_img_url", "");
    }

    public final String getFloatingBarTemplate() {
        String string = this.uidKeva.getString("KEY_FLOATING_BAR_CONFIGS", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final int getGroupAIOptimizeSwitch() {
        return this.uidKeva.getInt("group_ai_optimize_switch", -1);
    }

    public final Set<String> getGroupImprovedContinuesChatShowCountSet() {
        return getStringSetNotNull(this.uidKeva, this.groupImprovedContinuesChatShowCount, SetsKt__SetsKt.emptySet());
    }

    public final boolean getIsBubbleUserDiff() {
        return this.uidKeva.getBoolean("is_bubble_user_diff", false);
    }

    public final long getLastBinbPhoneTime() {
        return this.uidKeva.getLong("key_last_bind_phone_time", 0L);
    }

    public final long getLastGetAIPhotoTemplateDataRequestInterval() {
        return this.uidKeva.getLong("key_last_get_ai_photo_template_data_interval", 0L);
    }

    public final long getLastGetAIPhotoTemplateDataTime() {
        return this.uidKeva.getLong("key_last_get_ai_photo_template_data_time_new", 0L);
    }

    public final int getLastGetAIPhotoTemplateDataVersion() {
        return this.uidKeva.getInt("key_last_get_ai_photo_template_data_version", 0);
    }

    public final long getLastGlobalPlaneTopWindowShowTime() {
        return this.uidKeva.getLong("key_global_plane_top_window_show_time", 0L);
    }

    public final long getLastShowUrgeReplyGuideTime() {
        return this.uidKeva.getLong("key_last_show_urge_reply_guide_time", 0L);
    }

    public final boolean getMayaHasRequestSystemPushPermission() {
        return this.didKeva.getBoolean("key_maya_has_request_system_push_permission", false);
    }

    public final boolean getReadSwitchDirty() {
        return this.uidKeva.getBoolean("readSwitchDirty", false);
    }

    public final boolean getSendMsgNlTipsHasShow() {
        return this.uidKeva.getBoolean("key_consecutive_chat_streak_switch", false);
    }

    public final Set<String> getSingleImprovedContinuesChatShowCountSet() {
        return getStringSetNotNull(this.uidKeva, this.singleImprovedContinuesChatShowCount, SetsKt__SetsKt.emptySet());
    }

    public final String getStorageConversationId() {
        String string = this.uidKeva.getString("debug_storage_conversation_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean getThreadEntranceGuide() {
        return this.uidKeva.getBoolean("thread_entrance_guide_show", false);
    }

    public final boolean isDebugAllMockContentItemShow() {
        if (this.didKeva.getInt("debug_all_mock_item_show", 0) <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isDebugSpecificMockContentItemShow() {
        if (this.didKeva.getInt("debug_specific_mock_item_show", 0) <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isGroupMsgGuideHasShown() {
        return this.uidKeva.getBoolean("msg_publish_guide_panel_shown", false);
    }

    public final boolean isMockContentForceShow() {
        if (this.didKeva.getInt("debug_specific_mock_item_force_show", 0) <= 0) {
            return false;
        }
        return true;
    }

    public final void markThreadEntranceGuideShown() {
        this.uidKeva.storeBoolean("thread_entrance_guide_show", true);
    }

    public final void resetGroupImprovedContinuesChatShowCountSet() {
        this.uidKeva.storeStringSet(this.groupImprovedContinuesChatShowCount, SetsKt__SetsKt.emptySet());
    }

    public final void resetSingleImprovedContinuesChatShowCountSet() {
        this.uidKeva.storeStringSet(this.singleImprovedContinuesChatShowCount, SetsKt__SetsKt.emptySet());
    }

    public final void setMayaHasRequestSystemPushPermission() {
        this.didKeva.storeBoolean("key_maya_has_request_system_push_permission", true);
    }

    public final int getFacialGuessStatus() {
        if (!SpringFacialSettings.LIZ().getKevaEnable()) {
            return 0;
        }
        return this.uidKeva.getInt("key_facial_guess_status", 0);
    }

    public final int getGroupImprovedContinuesChatShowCount() {
        return getStringSetNotNull(this.uidKeva, this.groupImprovedContinuesChatShowCount, SetsKt__SetsKt.emptySet()).size();
    }

    public final int getSingleImprovedContinuesChatShowCount() {
        return getStringSetNotNull(this.uidKeva, this.singleImprovedContinuesChatShowCount, SetsKt__SetsKt.emptySet()).size();
    }

    public final C400120Ffj getIMPushBusinessModel() {
        try {
            return (C400120Ffj) GsonUtil.LIZIZ(this.uidKeva.getString("key_im_push_business_model", null), new TypeToken<C400120Ffj>() { // from class: X.0vXR
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "gimpusbusmod", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getTopWindowCacheFriendList error:", e);
            return null;
        }
    }

    public final C0W5I getIMPushSetting() {
        try {
            return (C0W5I) GsonUtil.LIZIZ(this.uidKeva.getString("key_im_push_setting", null), new TypeToken<C0W5I>() { // from class: X.0vXS
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "gimpusset", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getTopWindowCacheFriendList error:", e);
            return null;
        }
    }

    public final CrashInfo getImExceptionMonitorCrashInfo() {
        try {
            return (CrashInfo) GsonUtil.LIZIZ(this.didKeva.getString("key_im_exception_monitor_crash_info", null), new TypeToken<CrashInfo>() { // from class: X.0vXT
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "getImExceptionMonitorCrashInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "getImExceptionMonitorCrashInfo error:", e);
            return null;
        }
    }

    public final HashMap<String, String> getSkylightFolderMap() {
        try {
            Type type = new TypeToken<HashMap<String, String>>() { // from class: X.08AP
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            HashMap<String, String> mapByParcel = readMapByParcel("key_skylight_folder_map", String.class, type, true, false);
            if (mapByParcel == null) {
                return new HashMap<>();
            }
            return mapByParcel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "gsky1fol2ma", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("getTopWindowCacheAll error:", th);
            return new HashMap<>();
        }
    }

    public final Boolean isXInstalled() {
        int i = this.didKeva.getInt("is_x_installed", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_x_installed get: ");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (i > 0) {
            return Boolean.TRUE;
        }
        if (i < 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    public IMKevaConfig() {
        GsonUtil.LIZ.getClass();
        this.gson = GsonUtil.LIZJ();
        Keva mUidSP = C1754050vdY.LJ().LIZ;
        Intrinsics.checkNotNullExpressionValue(mUidSP, "mUidSP");
        this.uidKeva = mUidSP;
        Keva mDidSP = C1754050vdY.LJ().LIZIZ;
        Intrinsics.checkNotNullExpressionValue(mDidSP, "mDidSP");
        this.didKeva = mDidSP;
        this.keyColdLaunchFetchGroupListVersion = "KEY_COLD_LAUNCH_FETCH_GROUP_VERSION";
        this.singleImprovedContinuesChatShowCount = "SINGEL_IMPROVED_CONTINUES_CHAT_SHOW_COUNT";
        this.groupImprovedContinuesChatShowCount = "GROUP_IMPROVED_CONTINUES_CHAT_SHOW_COUNT";
        this.improvedContinuesChatExposureCount = "IMPROVED_CONTINUES_CHAT_EXPOSURE_COUNT";
        this.improvedContinuesChatClickCount = "IMPROVED_CONTINUES_CHAT_CLICK_COUNT";
        this.improvedContinuesChatLastShowTime = "IMPROVED_CONTINUES_CHAT_LAST_SHOW_TIME";
        this.myLastSendMessageTime = "MY_LAST_SEND_MESSAGE_TIME";
        this.myLastReceiveMessageTime = "MY_LAST_RECEIVE_MESSAGE_TIME";
        this.improvedContinuesChatShowPosition = "SINGEL_IMPROVED_CONTINUES_CHAT_SHOW_POSITION";
        this.hasShowExchangeEndBanner = "HAS_SHOW_EXCHANGE_END_BANNER";
        this.hasCloseExchangePlayingBanner = "HAS_CLOSE_EXCHANGE_PLAYING_BANNER";
        uid = C568800MCl.LIZLLL();
    }

    public final int getPreloadTimes(String str) {
        return this.didKeva.getInt(str, 0);
    }

    public final void saveLastGlobalPlaneTopWindowShowTime(long j) {
        this.uidKeva.storeLong("key_global_plane_top_window_show_time", j);
    }

    public final void setCreateGroupPanelGroupDesc(String str) {
        this.uidKeva.storeString("create_group_input_desc_in_live_room", str);
    }

    public final void setCreateGroupPanelGroupName(String str) {
        this.uidKeva.storeString("create_group_input_name_in_live_room", str);
    }

    public final void setDebugAllMockContentItemShow(boolean z) {
        this.didKeva.storeInt("debug_all_mock_item_show", z ? 1 : 0);
    }

    public final void setDebugSpecificMockContentItemShow(boolean z) {
        this.didKeva.storeInt("debug_specific_mock_item_show", z ? 1 : 0);
    }

    public final void setForceShowMockContent(boolean z) {
        this.didKeva.storeInt("debug_specific_mock_item_force_show", z ? 1 : 0);
    }

    public final void setGroupAIOptimizeSwitch(int i) {
        this.uidKeva.storeInt("group_ai_optimize_switch", i);
    }

    public final void setGroupMsgGuideShowStatus(boolean z) {
        this.uidKeva.storeBoolean("msg_publish_guide_panel_shown", z);
    }

    public final void setIsBubbleUserDiff(boolean z) {
        this.uidKeva.storeBoolean("is_bubble_user_diff", z);
    }

    public final void setLastBinbPhoneTime(long j) {
        this.uidKeva.storeLong("key_last_bind_phone_time", j);
    }

    public final void setLastShowUrgeReplyGuideTime(long j) {
        this.uidKeva.storeLong("key_last_show_urge_reply_guide_time", j);
    }

    public final void setReadSwitchDirty(boolean z) {
        this.uidKeva.storeBoolean("readSwitchDirty", z);
    }

    public final void setSendMsgNlTipsHasShow(boolean z) {
        this.uidKeva.storeBoolean("key_consecutive_chat_streak_switch", z);
    }

    public final void storeDefaultAiPortraitGenderRes(int i) {
        this.uidKeva.storeInt("default_ai_portrait_gender_res", i);
    }

    public final void storeGetAIPhotoTemplateDataRequestInterval(long j) {
        this.uidKeva.storeLong("key_last_get_ai_photo_template_data_interval", j);
    }

    public final void storeGetAIPhotoTemplateDataTime(long j) {
        this.uidKeva.storeLong("key_last_get_ai_photo_template_data_time_new", j);
    }

    public final void storeGetAIPhotoTemplateDataVersion(int i) {
        this.uidKeva.storeInt("key_last_get_ai_photo_template_data_version", i);
    }

    public final int getMultiTypeInputPanelChannelBadgeExitCnt(String multiPanelChannelBadgeShowKey) {
        Intrinsics.checkNotNullParameter(multiPanelChannelBadgeShowKey, "multiPanelChannelBadgeShowKey");
        return this.uidKeva.getInt(multiPanelChannelBadgeShowKey, 0);
    }

    public final void saveFloatingBarTemplate(String listJson) {
        Intrinsics.checkNotNullParameter(listJson, "listJson");
        this.uidKeva.storeString("KEY_FLOATING_BAR_CONFIGS", listJson);
    }

    public final void setStorageConversationId(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.uidKeva.storeString("debug_storage_conversation_id", conversationId);
    }

    public final void storeAIPhotoTemplateData(String dataString) {
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        this.uidKeva.storeString("key_ai_photo_template_data", dataString);
    }

    public final void storeDefaultAiPortraitImgUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.uidKeva.storeString("default_ai_portrait_img_url", url);
    }

    public final void addGroupImprovedContinuesChatShowCountSet(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        HashSet hashSet = new HashSet(getGroupImprovedContinuesChatShowCountSet());
        hashSet.add(cid);
        this.uidKeva.storeStringSet(this.groupImprovedContinuesChatShowCount, hashSet);
    }

    public final void addSingleImprovedContinuesChatShowCountSet(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        HashSet hashSet = new HashSet(getSingleImprovedContinuesChatShowCountSet());
        hashSet.add(cid);
        this.uidKeva.storeStringSet(this.singleImprovedContinuesChatShowCount, hashSet);
    }

    public final void cleanGroupPFPBatchIdLastRequestTime(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_bid_");
            sb.append(str);
            keva.erase(StringBuilderCache.release(sb));
        }
    }

    public final void cleanGroupPFPBatchInfo(String str) {
        if (str != null && str.length() != 0) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_item_");
            sb.append(str);
            keva.erase(StringBuilderCache.release(sb));
        }
    }

    public final void eraseSharedAlbumMediaStruct(String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shared_album_media");
        sb.append(mediaId);
        keva.erase(StringBuilderCache.release(sb));
    }

    public final int getAutoSetThemeForInit(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.didKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoSetThemeForInit_");
        sb.append(conversationId);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long getBirthdayCellClickTime(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_birthday_cell_click_time");
        sb.append(cid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean getChatHasBgOrTheme(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_chat_has_set_theme_");
        sb.append(conversationId);
        return this.uidKeva.getBoolean(StringBuilderCache.release(sb), true);
    }

    public final int getColdLaunchFetchVersion(String uid2) {
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.keyColdLaunchFetchGroupListVersion);
        sb.append(uid2);
        return keva.getInt(StringBuilderCache.release(sb), -1);
    }

    public final boolean getConvLastShowMenu(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_last_show_menu");
        sb.append(conversationId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final long getGroupAnswerQuestionLastedClosedTeamId(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_answer_question_lasted_closed_team_id");
        sb.append(conversationId);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final int getGroupChainsVersion(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_group_chains_version");
        sb.append(convId);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long getGroupChatAiMessageIndex(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_chat_ai_message_index");
        sb.append(key);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean getHasCloseExchangePlayingBanner(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.hasCloseExchangePlayingBanner);
        sb.append(orderNo);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean getHasShowExchangeEndBanner(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.hasShowExchangeEndBanner);
        sb.append(orderNo);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean getHasUrgeReplySwitch(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_has_urge_reply_switch");
        sb.append(conversationId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final int getImprovedContinuesChatClickCount(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatClickCount);
        sb.append(cid);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final int getImprovedContinuesChatExposureCount(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatExposureCount);
        sb.append(cid);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final int getImprovedContinuesChatPosition(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatShowPosition);
        sb.append(cid);
        return keva.getInt(StringBuilderCache.release(sb), -1);
    }

    public final long getImprovedContinuesLastShowTimeS(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatLastShowTime);
        sb.append(cid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getLastBirthdayEmojiShowTime(long j) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_birthday_emoji_show_time");
        sb.append(j);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean getLastBirthdayVerifyResult(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_birthday_verify_result");
        sb.append(cid);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final long getLastBirthdayVerifyTime(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_birthday_verify_time");
        sb.append(cid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final String getLastGroupCategoryWhenGenerateQrCode(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_group_category_when_generate_qrcode_");
        sb.append(str);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final long getLastGroupQrCodeVersion(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("qrcode_expire_time_version_");
        sb.append(conversationId);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getLastShopNoticeShowTime(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shop_notice_show_time");
        sb.append(conversationId);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final int getLastTopOnlineBirthdayCount(long j) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_top_online_birthday_count");
        sb.append(j);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long getLastTopOnlineBirthdayTime(long j) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_top_online_birthday_time");
        sb.append(j);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getMayaStreakRelightNoticeLastInsertTimeS(String conversationID) {
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Keva keva = this.didKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_maya_streak_relight_notice_last_insert_time_s_");
        sb.append(conversationID);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getMedicalChatCardInsertTime(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_medical_chat_card_insert_time");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getMyLastReceiveMessageTimeS(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.myLastReceiveMessageTime);
        sb.append(cid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getMyLastSendMessageTimeS(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.myLastSendMessageTime);
        sb.append(cid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getPetELfConvShowWidgetDay(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_conv_show_widget_day");
        sb.append(conversationShortId);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final int getPetElfInviteCardGameVersion(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_invite_card_version");
        sb.append(conversationShortId);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final int getPubGroupAIGuideNoticeMsgCnt(String conId) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("public_group_ai_guide_notice_msg_cnt");
        sb.append(conId);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final boolean getRedPacketBestLuckShow(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("red_packet_best_luck_has_show:");
        sb.append(orderNo);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final int getShopPushConfig(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shop_push_time");
        sb.append(conversationId);
        return keva.getInt(StringBuilderCache.release(sb), -1);
    }

    public final int getShowInvitePetSpace(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_invite_pet_space_notice");
        sb.append(convId);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long getSingleChatFetchFollowBothInterval(String chatUid) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_chat_fbi");
        sb.append(chatUid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final long getSingleChatFetchFollowBothTime(String chatUid) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_chat_fbt");
        sb.append(chatUid);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final int getSocialGroupAIGuideNoticeMsgCnt(String conId) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_group_ai_guide_notice_msg_cnt");
        sb.append(conId);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final boolean getSparkToyGuide(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Keva keva = this.didKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_spark_toy_guide_");
        sb.append(source);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final String getStrangerTagInfo(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_stranger_big_card_tag");
        sb.append(conversationId);
        return keva.getString(StringBuilderCache.release(sb), "");
    }

    public final int getTransferCardWidth(String did) {
        Intrinsics.checkNotNullParameter(did, "did");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transfer_group_card_width");
        sb.append(did);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final long getUnfoldStrangerTopbarLastShowTime(String str) {
        if (str == null) {
            return 0L;
        }
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unfold_stranger_topbar_last_showtime");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final int getWechatWorkGuideShowCount(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_wechat_work_guide_show_count_b_");
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final boolean hasActionbar(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_has_actionbar");
        sb.append(conversationId);
        return keva.getBoolean(StringBuilderCache.release(sb), true);
    }

    public final boolean hasPrivateChatMenu(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_private_chat_menu");
        sb.append(conversationId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean hasRecordedConvMenuStatus(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_has_record_menu_status");
        sb.append(conversationId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean hasVirtualAccountNoticeShown(String uid2) {
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_VIRTUAL_ACCOUNT_NOTICE");
        sb.append(uid2);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean isPublicGroupAIGuideNoticeShown(String conId) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("public_group_ai_guide_notice_shown");
        sb.append(conId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean isSharedAlbumMediaDelete(String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shared_album_media_delete");
        sb.append(mediaId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean isSocialGroupAIGuideNoticeShown(String conId) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_group_ai_guide_notice_shown");
        sb.append(conId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final void recordConvMenuStatus(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_has_record_menu_status");
        sb.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void recordRedSpotEnterBadMemberSettingPageShown(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bad_member_entrance_red_dot_shown:");
        sb.append(str);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void recordRedSpotEnterWelcomeWOrdsSettingPageShown(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("welcome_words_entrance_red_dot_shown:");
        sb.append(str);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final boolean redSpotEnterBadMemberSettingPageShouldShow(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bad_member_entrance_red_dot_shown:");
        sb.append(str);
        return !keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean redSpotEnterWelcomeWordsSettingPageShouldShow(String str) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("welcome_words_entrance_red_dot_shown:");
        sb.append(str);
        return !keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final void setBirthdayCellClickTime(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_birthday_cell_click_time");
        sb.append(cid);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public final void setFacialGuessStatus(int i) {
        if (SpringFacialSettings.LIZ().getKevaEnable()) {
            this.uidKeva.storeInt("key_facial_guess_status", i);
        }
    }

    public final void setHasCloseExchangePlayingBanner(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.hasCloseExchangePlayingBanner);
        sb.append(orderNo);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void setHasShowExchangeEndBanner(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.hasShowExchangeEndBanner);
        sb.append(orderNo);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void setLastBirthdayEmojiShowTime(long j) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_birthday_emoji_show_time");
        sb.append(j);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public final void setLastBirthdayVerifyTime(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_birthday_verify_time");
        sb.append(cid);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public final void setLastTopOnlineBirthdayTime(long j) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_top_online_birthday_time");
        sb.append(j);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public final void setRedPacketBestLuckShow(String orderNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("red_packet_best_luck_has_show:");
        sb.append(orderNo);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void setSkylightFolderMap(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            saveByParcel("key_skylight_folder_map", map, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "sesky1fol2ma", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setTopWindowCacheFriendList error:", e);
        }
    }

    public final void setSparkToyGuide(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Keva keva = this.didKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_spark_toy_guide_");
        sb.append(source);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final void setXInstalled(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_x_installed set: ");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Keva keva = this.didKeva;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        keva.storeInt("is_x_installed", i);
    }

    private final boolean isVersionOk(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_version");
        String strRelease = StringBuilderCache.release(sb);
        long j = this.uidKeva.getLong(strRelease, -1L);
        if (j != C1740710vI2.LJI()) {
            if (j != -1) {
                this.uidKeva.erase(strRelease);
                return false;
            }
            return false;
        }
        return true;
    }

    public final String getCachedSwitchValue(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_consecutive_chat_streak_switch_");
        sb.append(conversationId);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getConversationWidgetPosition(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        try {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_pet_elf_widget_position");
            sb.append(conversationShortId);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "getConversationWidgetPosition", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return "";
        }
    }

    public final List<TagItem> getGroupMemberTagItems(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            return (List) GsonUtil.LIZIZ(this.uidKeva.getString(O.C("key_group_member_tag_items_", conversationId), ""), new TypeToken<List<? extends TagItem>>() { // from class: X.0kKv
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "getGroupMemberTagItems", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "getGroupMemberTagItems error:", e);
            return null;
        }
    }

    public final long getGroupPFPBatchIdLastRequestTime(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return 0L;
        }
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group_pfp_bid_");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final C527780Kg9 getGroupPFPBatchInfo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Gson gson = this.gson;
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_item_");
            sb.append(key);
            return (C527780Kg9) gson.fromJson(keva.getString(StringBuilderCache.release(sb), ""), C527780Kg9.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "ggrpfpbati", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, true, 4);
            return null;
        }
    }

    public final Set<String> getGroupPFPBatchSet(String str) {
        if (str != null && str.length() != 0) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_");
            sb.append(str);
            Set<String> stringSet = keva.getStringSet(StringBuilderCache.release(sb), new LinkedHashSet());
            Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
            return stringSet;
        }
        return new LinkedHashSet();
    }

    public final long getGroupPFPConversationGlobalVersion(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return 0L;
        }
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group_pfp_gv_");
        sb.append(str);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final GroupLinkInfo getImGroupLinkInfo(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            return (GroupLinkInfo) GsonUtil.LIZIZ(this.didKeva.getString(O.C("key_im_group_link_info", conversationId), null), new TypeToken<GroupLinkInfo>() { // from class: X.0vXU
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "getImGroupLinkInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "getImGroupLinkInfo error:", e);
            return null;
        }
    }

    public final LocalGroupMemberTagInfo getLocalGroupMemberTagInfo(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            return (LocalGroupMemberTagInfo) GsonUtil.LIZ(this.uidKeva.getString(O.C("key_local_group_member_tag_info_", conversationId), ""), LocalGroupMemberTagInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "getLocalGroupMemberTagInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "getGroupMemberTagInfo error:", e);
            return null;
        }
    }

    public final String getOwnerId4TagRefresh(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_owner_id_for_tag_refresh");
        sb.append(convId);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getPetELfConvLastPetInfo(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        try {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_pet_elf_conv_last_pet_info");
            sb.append(conversationShortId);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "gpetelfcon8laspeti", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return "";
        }
    }

    public final String getPetELfFlameData(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        try {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_pet_elg_flame_card");
            sb.append(conversationShortId);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "gpetelffla2d", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return "";
        }
    }

    public final String getPetElfFlameWaterLine(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        try {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_pet_elf_flame_water_line");
            sb.append(conversationShortId);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "gpetelffla2wat1lin1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return "";
        }
    }

    public final String getPetElfInviteData(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_invite_card");
        sb.append(conversationShortId);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getPetElfInviteWaterLine(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        try {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_pet_elf_invite_water_line");
            sb.append(conversationShortId);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "gpetelfinv3wat1lin1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return "";
        }
    }

    public final C556930Lm4 getSharedAlbumMediaStruct(String mediaId) {
        boolean z;
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        String string = this.uidKeva.getString(O.C("key_shared_album_media", mediaId), "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (C556930Lm4) GsonUtil.LIZ(string, C556930Lm4.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "gsha1albmedstr5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String getSingleChatBothFollowUids(String chatUid) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_chat_fbu");
        sb.append(chatUid);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final boolean getVideoRedPacketDue(String redPacketNo) {
        Intrinsics.checkNotNullParameter(redPacketNo, "redPacketNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_video_red_packet_show");
        sb.append(redPacketNo);
        sb.append(uid);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final void saveShowInvitePetSpace(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_invite_pet_space_notice");
        sb.append(convId);
        keva.storeInt(StringBuilderCache.release(sb), getShowInvitePetSpace(convId) + 1);
    }

    public final void setIMPushBusinessModel(C400120Ffj setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        try {
            this.uidKeva.storeString("key_im_push_business_model", GsonUtil.LJIIJJI(setting));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "seimpusbusmod", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setTopWindowCacheFriendList error:", e);
        }
    }

    public final void setIMPushSetting(C0W5I setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        try {
            this.uidKeva.storeString("key_im_push_setting", GsonUtil.LJIIJJI(setting));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "seimpusset", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setTopWindowCacheFriendList error:", e);
        }
    }

    public final void setImExceptionMonitorCrashInfo(CrashInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            this.didKeva.storeString("key_im_exception_monitor_crash_info", GsonUtil.LJIIJJI(info));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "setImExceptionMonitorCrashInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "setIMPushBusinessModel error:", e);
        }
    }

    public final boolean canEnterpriseStatisticGuideBubbleShow(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterprise_statistic_guide_bubble_show_interval_");
        sb.append(key);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        if (j <= 0) {
            return true;
        }
        if (j == Long.MAX_VALUE) {
            return false;
        }
        Keva keva2 = this.uidKeva;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enterprise_statistic_guide_bubble_previous_show_time_");
        sb2.append(key);
        if (keva2.getLong(StringBuilderCache.release(sb2), 0L) + (j * 86400000) < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public final void savePreloadTimes(String str, int i) {
        this.didKeva.storeInt(str, i);
    }

    public final void setMultiTypeInputPanelChannelBadgeExitCnt(String multiPanelChannelBadgeShowKey, int i) {
        Intrinsics.checkNotNullParameter(multiPanelChannelBadgeShowKey, "multiPanelChannelBadgeShowKey");
        this.uidKeva.storeInt(multiPanelChannelBadgeShowKey, i);
    }

    public final void markSharedAlbumMediaDelete(String mediaId, boolean z) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shared_album_media_delete");
        sb.append(mediaId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void saveGroupChainsVersion(String convId, int i) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_group_chains_version");
        sb.append(convId);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void saveLastShopNoticeShowTime(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shop_notice_show_time");
        sb.append(conversationId);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void saveOwnerId4TagRefresh(String convId, String ownerId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_owner_id_for_tag_refresh");
        sb.append(convId);
        keva.storeString(StringBuilderCache.release(sb), ownerId);
    }

    public final void saveSingleChatBothFollowUids(String chatUid, String uidsJsonString) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        Intrinsics.checkNotNullParameter(uidsJsonString, "uidsJsonString");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_chat_fbu");
        sb.append(chatUid);
        keva.storeString(StringBuilderCache.release(sb), uidsJsonString);
    }

    public final void saveSingleChatFetchFollowBothInterval(String chatUid, long j) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_chat_fbi");
        sb.append(chatUid);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void saveSingleChatFetchFollowBothTime(String chatUid, long j) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_chat_fbt");
        sb.append(chatUid);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setAutoSetThemeForInit(String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.didKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoSetThemeForInit_");
        sb.append(conversationId);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setChatHasBgOrTheme(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_chat_has_set_theme_");
        sb.append(conversationId);
        this.uidKeva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setColdLaunchFetchVersion(String uid2, int i) {
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.keyColdLaunchFetchGroupListVersion);
        sb.append(uid2);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setConvLastShowMenu(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_last_show_menu");
        sb.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setConversationWidgetPosition(String conversationShortId, String position) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(position, "position");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_widget_position");
        sb.append(conversationShortId);
        keva.storeString(StringBuilderCache.release(sb), position);
    }

    public final void setGroupChatAiMessageIndex(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_chat_ai_message_index");
        sb.append(key);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setGroupPFPBatchIdLastRequestTime(String str, long j) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_bid_");
            sb.append(str);
            keva.storeLong(StringBuilderCache.release(sb), j);
        }
    }

    public final void setGroupPFPConversationGlobalVersion(String str, long j) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_gv_");
            sb.append(str);
            keva.storeLong(StringBuilderCache.release(sb), j);
        }
    }

    public final void setHasActionbar(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_has_actionbar");
        sb.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setHasPrivateChatMenu(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_private_chat_menu");
        sb.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setHasUrgeReplySwitch(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_has_urge_reply_switch");
        sb.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setImprovedContinuesChatClickCount(String cid, int i) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatClickCount);
        sb.append(cid);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setImprovedContinuesChatExposureCount(String cid, int i) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatExposureCount);
        sb.append(cid);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setImprovedContinuesChatPosition(String cid, int i) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatShowPosition);
        sb.append(cid);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setImprovedContinuesLastShowTimeS(String cid, long j) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.improvedContinuesChatLastShowTime);
        sb.append(cid);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setLastBirthdayVerifyResult(String cid, boolean z) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_birthday_verify_result");
        sb.append(cid);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setLastTopOnlineBirthdayCount(long j, int i) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_top_online_birthday_count");
        sb.append(j);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setMayaStreakRelightNoticeLastInsertTimeS(String conversationID, long j) {
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Keva keva = this.didKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_maya_streak_relight_notice_last_insert_time_s_");
        sb.append(conversationID);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setMedicalChatCardInsertTime(String str, long j) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_medical_chat_card_insert_time");
        sb.append(str);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setMyLastReceiveMessageTimeS(String cid, long j) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.myLastReceiveMessageTime);
        sb.append(cid);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setMyLastSendMessageTimeS(String cid, long j) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.myLastSendMessageTime);
        sb.append(cid);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setPetELfConvLastPetInfo(String conversationShortId, String info) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(info, "info");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_conv_last_pet_info");
        sb.append(conversationShortId);
        keva.storeString(StringBuilderCache.release(sb), info);
    }

    public final void setPetELfConvShowWidgetDay(String conversationShortId, long j) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_conv_show_widget_day");
        sb.append(conversationShortId);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setPetELfFlameData(String conversationShortId, String falmeCardInfo) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(falmeCardInfo, "falmeCardInfo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elg_flame_card");
        sb.append(conversationShortId);
        keva.storeString(StringBuilderCache.release(sb), falmeCardInfo);
    }

    public final void setPetELfFlameWaterLine(String conversationShortId, String waterLine) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(waterLine, "waterLine");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_flame_water_line");
        sb.append(conversationShortId);
        keva.storeString(StringBuilderCache.release(sb), waterLine);
    }

    public final void setPetELfInviteCardGameVersion(String conversationShortId, int i) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_invite_card_version");
        sb.append(conversationShortId);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setPetELfInviteData(String conversationShortId, String inviteCardInfo) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(inviteCardInfo, "inviteCardInfo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_invite_card");
        sb.append(conversationShortId);
        keva.storeString(StringBuilderCache.release(sb), inviteCardInfo);
    }

    public final void setPetELfInviteWaterLine(String conversationShortId, String waterLine) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(waterLine, "waterLine");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pet_elf_invite_water_line");
        sb.append(conversationShortId);
        keva.storeString(StringBuilderCache.release(sb), waterLine);
    }

    public final void setPubGroupAIGuideNoticeMsgCnt(String conId, int i) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("public_group_ai_guide_notice_msg_cnt");
        sb.append(conId);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setPublicGroupAIGuideNoticeShown(String conId, boolean z) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("public_group_ai_guide_notice_shown");
        sb.append(conId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setShopPushConfig(String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shop_push_time");
        sb.append(conversationId);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setSocialGroupAIGuideNoticeMsgCnt(String conId, int i) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_group_ai_guide_notice_msg_cnt");
        sb.append(conId);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setSocialGroupAIGuideNoticeShown(String conId, boolean z) {
        Intrinsics.checkNotNullParameter(conId, "conId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_group_ai_guide_notice_shown");
        sb.append(conId);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setStrangerTagInfo(String conversationId, String value) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(value, "value");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_stranger_big_card_tag");
        sb.append(conversationId);
        keva.storeString(StringBuilderCache.release(sb), value);
    }

    public final void setTransferCardWidth(String did, int i) {
        Intrinsics.checkNotNullParameter(did, "did");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transfer_group_card_width");
        sb.append(did);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void setUnfoldStrangerTopbarLastShowTime(String uid2, long j) {
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unfold_stranger_topbar_last_showtime");
        sb.append(uid2);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void setVideoRedPacketDue(String redPacketNo, boolean z) {
        Intrinsics.checkNotNullParameter(redPacketNo, "redPacketNo");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_video_red_packet_show");
        sb.append(redPacketNo);
        sb.append(uid);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setVirtualAccountNoticeShown(String uid2, boolean z) {
        Intrinsics.checkNotNullParameter(uid2, "uid");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_VIRTUAL_ACCOUNT_NOTICE");
        sb.append(uid2);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final void setWechatWorkGuideShowCount(String str, int i) {
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_wechat_work_guide_show_count_b_");
        sb.append(str);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public final void storeLastGroupCategoryWhenGenerateQrCode(String conversationId, String category) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(category, "category");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_group_category_when_generate_qrcode_");
        sb.append(conversationId);
        keva.storeString(StringBuilderCache.release(sb), category);
    }

    public final void storeLastGroupQrCodeVersion(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("qrcode_expire_time_version_");
        sb.append(conversationId);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final void updateGroupAnswerQuestionLastedClosedTeamId(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_answer_question_lasted_closed_team_id");
        sb.append(conversationId);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    public final long getGroupMemberTagExpireNoticeTime(String conversationId, String tagKey) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tagKey, "tagKey");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_member_tag_expire_notice_time_");
        sb.append(conversationId);
        sb.append('_');
        sb.append(tagKey);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final boolean hasOpMoveMessage(String conversationId, Integer num) {
        String strRelease;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (num == null) {
            return false;
        }
        if (num.intValue() == 2) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(num);
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        }
        Keva keva = this.uidKeva;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("has_op_move_message");
        sb2.append(strRelease);
        sb2.append(conversationId);
        return keva.getBoolean(StringBuilderCache.release(sb2), false);
    }

    public final void saveSharedAlbumMediaStruct(String mediaId, C556930Lm4 media) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(media, "media");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shared_album_media");
        sb.append(mediaId);
        keva.storeString(StringBuilderCache.release(sb), C397001Zl.LIZ(media));
    }

    public final void setGroupMemberTagItems(String conversationId, List<TagItem> items) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(items, "items");
        try {
            this.uidKeva.storeString(O.C("key_group_member_tag_items_", conversationId), GsonUtil.LJIIJJI(items));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "setGroupMemberTagItems", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "setGroupMemberTagItems error:", e);
        }
    }

    public final void setGroupPFPBatchInfo(String key, C527780Kg9 groupPFPMsgInfo) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(groupPFPMsgInfo, "groupPFPMsgInfo");
        try {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_item_");
            sb.append(key);
            keva.storeString(StringBuilderCache.release(sb), this.gson.toJson(groupPFPMsgInfo));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "segrpfpbati", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, true, 4);
        }
    }

    public final void setGroupPFPBatchSet(String str, Set<String> set) {
        if (str != null && str.length() != 0 && set != null && !set.isEmpty()) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group_pfp_");
            sb.append(str);
            keva.storeStringSet(StringBuilderCache.release(sb), set);
        }
    }

    public final void setHasOpMoveMessage(String conversationId, Integer num) {
        String strRelease;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (num == null) {
            return;
        }
        if (num.intValue() == 2) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(num);
            sb.append('_');
            strRelease = StringBuilderCache.release(sb);
        }
        Keva keva = this.uidKeva;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("has_op_move_message");
        sb2.append(strRelease);
        sb2.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb2), true);
    }

    public final void setImGroupLinkInfo(String conversationId, GroupLinkInfo info) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            this.didKeva.storeString(O.C("key_im_group_link_info", conversationId), GsonUtil.LJIIJJI(info));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "setImGroupLinkInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "setImGroupLinkInfo error:", e);
        }
    }

    public final void setLocalGroupMemberTagInfo(String conversationId, LocalGroupMemberTagInfo tagInfo) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        try {
            this.uidKeva.storeString(O.C("key_local_group_member_tag_info_", conversationId), GsonUtil.LJIIJJI(tagInfo));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imk", "setLocalGroupMemberTagInfo", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.ERROR, "setGroupMemberTagInfo error:", e);
        }
    }

    public final void updateSwitchValue(String conversationId, String value) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(getCachedSwitchValue(conversationId), value)) {
            Keva keva = this.uidKeva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_consecutive_chat_streak_switch_");
            sb.append(conversationId);
            keva.storeString(StringBuilderCache.release(sb), value);
        }
    }

    private final <T> T readByParcelInner(String str, Class<T> cls) {
        boolean z;
        T t2 = null;
        if (!isVersionOk(str)) {
            return null;
        }
        new StringBuilder();
        String strC = O.C(str, "_parcel");
        byte[] bytes = this.uidKeva.getBytes(strC, null);
        if (bytes != null) {
            if (bytes.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    t2 = (T) AutoParcelManager.getInstance().unparcel(bytes, cls);
                    return t2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imk", "reabpar3inn", "java/lang/Throwable", ProfileManager.VERSION);
                    this.uidKeva.erase(strC);
                    C559630LqQ.LIZLLL(th, true);
                }
            }
        }
        return t2;
    }

    private final <T> List<T> readListByParcelInner(String str, Class<T> cls) throws IllegalAccessException, IllegalArgumentException {
        if (!isVersionOk(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_parcel");
        byte[] bytes = this.uidKeva.getBytes(StringBuilderCache.release(sb), null);
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(bytes, 0, bytes.length);
        parcelObtain.setDataPosition(0);
        Object obj = cls.getField("CREATOR").get(null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable.Creator<T of com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.readListByParcelInner>");
        ArrayList<T> arrayListCreateTypedArrayList = parcelObtain.createTypedArrayList((Parcelable.Creator) obj);
        parcelObtain.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void setEnterpriseStatisticGuideBubbleShown(String key, Integer num) {
        long jIntValue;
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterprise_statistic_guide_bubble_previous_show_time_");
        sb.append(key);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        if (num != null) {
            jIntValue = num.intValue() * 86400000;
        } else {
            jIntValue = Long.MAX_VALUE;
        }
        Keva keva2 = this.uidKeva;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enterprise_statistic_guide_bubble_show_interval_");
        sb2.append(key);
        keva2.storeLong(StringBuilderCache.release(sb2), jIntValue);
    }

    public final Set<String> getStringSetNotNull(Keva keva, String key, Set<String> defValues) {
        Intrinsics.checkNotNullParameter(keva, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValues, "defValues");
        Set<String> stringSet = keva.getStringSet(key, defValues);
        if (stringSet == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return stringSet;
    }

    public final <T> T readByParcel(String key, Class<T> cls, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cls, "cls");
        System.currentTimeMillis();
        DefaultFlavorService.LIZIZ().LJJLIIIIJ();
        if (!z) {
            return null;
        }
        return (T) GsonUtil.LIZ(this.uidKeva.getString(String.valueOf(key), null), cls);
    }

    public final <T> void saveByParcel(String key, T t2, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 == null) {
            return;
        }
        System.currentTimeMillis();
        if (z) {
            this.uidKeva.storeString(String.valueOf(key), GsonUtil.LJIIJJI(t2));
        }
        DefaultFlavorService.LIZIZ().LJJLIIIIJ();
    }

    public final void setGroupMemberTagExpireNoticeTime(String conversationId, String tagKey, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tagKey, "tagKey");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_group_member_tag_expire_notice_time_");
        sb.append(conversationId);
        sb.append('_');
        sb.append(tagKey);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    private final <K, V> HashMap<K, V> readMapByParcelInner(String str, Class<V> cls, boolean z) {
        if (!z && !isVersionOk(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_parcel");
        byte[] bytes = this.uidKeva.getBytes(StringBuilderCache.release(sb), null);
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        parcelObtain.unmarshall(bytes, 0, bytes.length);
        parcelObtain.setDataPosition(0);
        HashMap<K, V> hashMap = parcelObtain.readHashMap(cls.getClassLoader());
        parcelObtain.recycle();
        return hashMap;
    }

    public final <T> List<T> readListByParcel(String key, Class<T> cls, Type typeForJson, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(typeForJson, "typeForJson");
        System.currentTimeMillis();
        if (!z) {
            return null;
        }
        return (List) GsonUtil.LIZIZ(this.uidKeva.getString(String.valueOf(key), null), typeForJson);
    }

    public final <K, V> HashMap<K, V> readMapByParcel(String key, Class<V> cls, Type typeForJson, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(typeForJson, "typeForJson");
        System.currentTimeMillis();
        if (!z) {
            return null;
        }
        return (HashMap) GsonUtil.LIZIZ(this.uidKeva.getString(String.valueOf(key), null), typeForJson);
    }
}
