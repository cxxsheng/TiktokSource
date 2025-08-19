package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C1299250jo0;
import X.C1709030uSw;
import X.C1723450uqC;
import X.C1749990vX0;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.InterfaceC1705040uMV;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.EnterpriseChatProtectSetting;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.ThreadRootWrapperSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialGroupVoipEntrySetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FastReplyMobInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams;
import com.ss.android.ugc.aweme.im.service.model.IMFloatModeExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.im.service.model.SelectMsgModel;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KMutableProperty1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class SessionInfo implements InterfaceC1705040uMV, Serializable {
    public static final Companion Companion = new Companion();
    public static final LRUCache<String, Integer> chatRoomState = new LRUCache<>(20);
    public static int enterChatCount;
    public String afterActionSchema;
    public boolean autoFocus;
    public String autoOpenKey;
    public boolean awemeIsPhoto;
    public BackFlowInfo backFlowInfo;
    public Map<String, String> blockMsgLocalStatus;
    public int chatType;
    public boolean chatWallpaperSet;
    public int checkAndJumpToCall;
    public long enterChatReadIndex;
    public int enterFrom;
    public String enterFromForEnterMob;
    public boolean expandToFullWhenInput;
    public String extraJson;
    public FastReplyMobInfo fastReplyMobInfo;
    public boolean fromHalfScreen;
    public HalfFastReplyInfo halfFastReplyInfo;
    public boolean hasAirborneMsg;
    public Integer hlgBusinessType;
    public boolean incentiveMark;
    public boolean isClickedInteractiveAcb;
    public boolean isEnteredFromEnterChatParamsRefactor;
    public boolean isInPadMode;
    public Boolean isPeerStrange;
    public boolean isPreloadTmp;
    public boolean loadingByFragmentInFullScreen;
    public boolean loadingByHalfScreen;
    public Map<String, String> logExtras;
    public PitayaTaskInfo mangoF2FTaskInfo;
    public MangoShareTaskInfo mangoTaskInfo;
    public boolean multiActivity;
    public boolean needShowAdReportBtn;
    public long oldReadIndex;
    public boolean openAchievePage;
    public boolean openSayHello;
    public String openSchema;
    public int padModeBottomBarHeight;
    public boolean padModeInitIsLandScope;
    public Integer petWidgetType;
    public int preloadMsgSerialId;
    public String previousChatConversationID;
    public String previousChatType;
    public String previousGroupCategory;
    public RecommendQuestion recommendQuestion;
    public boolean rightSlideIn;
    public int scene;
    public String schemaJumpConfig;
    public int scrollTime;
    public SearchAdQuestion searchAdQuestion;
    public String selectMsgIds;
    public List<Message> selectMsgList;
    public int selectMsgType;
    public String sessionPageId;
    public String shareId;
    public int showGroupInviteDialog;
    public Long targetMsgId;
    public long targetMsgOrderIndex;
    public String taskInfo;
    public String taskType;
    public String tempTitle;
    public ShareFromThirdPartModel thirdPartModel;
    public boolean withFastEmoji;
    public String conversationId = "";
    public String btmSourceToken = "";
    public HashMap<String, String> localMap = new HashMap<>();
    public String previousPage = "";
    public String secondPreviousPage = "";
    public List<Long> readers = new ArrayList();
    public long lastMessageId = -1;
    public int clearOtherChatMode = -1;
    public int actionType = -1;
    public float floatPageHeightBias = 1.0f;
    public int floatPageHeightPx = -1;
    public float autoChangeBiasOnInput = -1.0f;
    public String targetMsgUUID = "";
    public boolean targetMsgHighlight = true;
    public boolean isCanScrollToBottom = true;
    public int chatRoomId = -1;
    public String enterFromForMob = "";
    public String enterMethodForMob = "";
    public String groupDescription = "";
    public int relationTag = -1;
    public boolean awemeIsSingleLayout = true;
    public final Ext ext = new Ext(null, 0, false, null, null, false, null, null, false, true, 0, null);
    public final MessageRelatedRecorder messageRelatedRecorder = new MessageRelatedRecorder(0, 0, 0, 0, 0, 0, 0, 0, 0, 0);

    public static /* synthetic */ void getChatType$annotations() {
    }

    public static /* synthetic */ void getEnterFrom$annotations() {
    }

    public static /* synthetic */ void getScene$annotations() {
    }

    @JvmStatic
    public static final SessionInfo loadFrom(Context context, EnterChatParamsV2 enterChatParamsV2, IMUser iMUser, Conversation conversation) {
        Companion.getClass();
        return Companion.LIZJ(context, enterChatParamsV2, iMUser, conversation);
    }

    public List<Long> getSingleChatFromRoleIds() {
        return null;
    }

    public String getSingleChatFromSecUserId() {
        return null;
    }

    public IMUser getSingleChatFromUser() {
        return null;
    }

    public String getSingleChatFromUserId() {
        return null;
    }

    public void initTransientFields() {
    }

    public boolean isThreadRoot() {
        return false;
    }

    public static final class Ext implements Serializable {
        public transient WeakReference<Context> a;
        public String enterChatCreateGroupType;
        public String enterFromForEnterMob;
        public boolean enterSelectChatMsgActivity;
        public Integer extStatus;
        public String firstLabel;
        public int fragmentOpenWay;
        public boolean loadHalfByFragment;
        public String mobGroupType;
        public boolean noEvent;
        public String secondLabel;
        public int showCount;
        public boolean showLiveFloat;

        public final Ext copy(String str, int i, boolean z, String str2, String str3, boolean z2, Integer num, String str4, boolean z3, boolean z4, int i2, String str5) {
            return new Ext(str, i, z, str2, str3, z2, num, str4, z3, z4, i2, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ext)) {
                return false;
            }
            Ext ext = (Ext) obj;
            return Intrinsics.areEqual(this.enterFromForEnterMob, ext.enterFromForEnterMob) && this.showCount == ext.showCount && this.showLiveFloat == ext.showLiveFloat && Intrinsics.areEqual(this.firstLabel, ext.firstLabel) && Intrinsics.areEqual(this.secondLabel, ext.secondLabel) && this.noEvent == ext.noEvent && Intrinsics.areEqual(this.extStatus, ext.extStatus) && Intrinsics.areEqual(this.mobGroupType, ext.mobGroupType) && this.enterSelectChatMsgActivity == ext.enterSelectChatMsgActivity && this.loadHalfByFragment == ext.loadHalfByFragment && this.fragmentOpenWay == ext.fragmentOpenWay && Intrinsics.areEqual(this.enterChatCreateGroupType, ext.enterChatCreateGroupType);
        }

        public int hashCode() {
            String str = this.enterFromForEnterMob;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.showCount) * 31) + (this.showLiveFloat ? 1231 : 1237)) * 31;
            String str2 = this.firstLabel;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.secondLabel;
            int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.noEvent ? 1231 : 1237)) * 31;
            Integer num = this.extStatus;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.mobGroupType;
            int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.enterSelectChatMsgActivity ? 1231 : 1237)) * 31) + (this.loadHalfByFragment ? 1231 : 1237)) * 31) + this.fragmentOpenWay) * 31;
            String str5 = this.enterChatCreateGroupType;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "Ext(enterFromForEnterMob=" + this.enterFromForEnterMob + ", showCount=" + this.showCount + ", showLiveFloat=" + this.showLiveFloat + ", firstLabel=" + this.firstLabel + ", secondLabel=" + this.secondLabel + ", noEvent=" + this.noEvent + ", extStatus=" + this.extStatus + ", mobGroupType=" + this.mobGroupType + ", enterSelectChatMsgActivity=" + this.enterSelectChatMsgActivity + ", loadHalfByFragment=" + this.loadHalfByFragment + ", fragmentOpenWay=" + this.fragmentOpenWay + ", enterChatCreateGroupType=" + this.enterChatCreateGroupType + ')';
        }

        public final String getEnterChatCreateGroupType() {
            return this.enterChatCreateGroupType;
        }

        public final String getEnterFromForEnterMob() {
            return this.enterFromForEnterMob;
        }

        public final boolean getEnterSelectChatMsgActivity() {
            return this.enterSelectChatMsgActivity;
        }

        public final Integer getExtStatus() {
            return this.extStatus;
        }

        public final String getFirstLabel() {
            return this.firstLabel;
        }

        public final int getFragmentOpenWay() {
            return this.fragmentOpenWay;
        }

        public final boolean getLoadHalfByFragment() {
            return this.loadHalfByFragment;
        }

        public final String getMobGroupType() {
            return this.mobGroupType;
        }

        public final boolean getNoEvent() {
            return this.noEvent;
        }

        public final String getSecondLabel() {
            return this.secondLabel;
        }

        public final int getShowCount() {
            return this.showCount;
        }

        public final boolean getShowLiveFloat() {
            return this.showLiveFloat;
        }

        public final Context getContext() {
            WeakReference<Context> weakReference = this.a;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        public Ext() {
            this(null, 0, false, null, null, false, null, null, false, true, 0, null);
        }

        public final void setEnterChatCreateGroupType(String str) {
            this.enterChatCreateGroupType = str;
        }

        public final void setEnterFromForEnterMob(String str) {
            this.enterFromForEnterMob = str;
        }

        public final void setEnterSelectChatMsgActivity(boolean z) {
            this.enterSelectChatMsgActivity = z;
        }

        public final void setExtStatus(Integer num) {
            this.extStatus = num;
        }

        public final void setFirstLabel(String str) {
            this.firstLabel = str;
        }

        public final void setFragmentOpenWay(int i) {
            this.fragmentOpenWay = i;
        }

        public final void setLoadHalfByFragment(boolean z) {
            this.loadHalfByFragment = z;
        }

        public final void setMobGroupType(String str) {
            this.mobGroupType = str;
        }

        public final void setNoEvent(boolean z) {
            this.noEvent = z;
        }

        public final void setSecondLabel(String str) {
            this.secondLabel = str;
        }

        public final void setShowCount(int i) {
            this.showCount = i;
        }

        public final void setShowLiveFloat(boolean z) {
            this.showLiveFloat = z;
        }

        public final void setContext(Context context) {
            this.a = new WeakReference<>(context);
        }

        public Ext(String str, int i, boolean z, String str2, String str3, boolean z2, Integer num, String str4, boolean z3, boolean z4, int i2, String str5) {
            this.enterFromForEnterMob = str;
            this.showCount = i;
            this.showLiveFloat = z;
            this.firstLabel = str2;
            this.secondLabel = str3;
            this.noEvent = z2;
            this.extStatus = num;
            this.mobGroupType = str4;
            this.enterSelectChatMsgActivity = z3;
            this.loadHalfByFragment = z4;
            this.fragmentOpenWay = i2;
            this.enterChatCreateGroupType = str5;
        }
    }

    public static final class MessageRelatedRecorder implements Serializable {
        public final long enterTime;
        public long firstActionBarClickTime;
        public long firstAudioClickTime;
        public long firstCameraClickTime;
        public long firstEmojiPanelShowTime;
        public long firstKeyBoardShowTime;
        public long firstMessageSendTime;
        public long firstPlusPanelShowTime;
        public long lastMessageSendTime;
        public String lastMessageSenderWhenEnter;
        public int messageReceiveCount;
        public int messageSendCount;

        public final long getEnterTime() {
            return this.enterTime;
        }

        public final long getFirstActionBarClickTime() {
            return this.firstActionBarClickTime;
        }

        public final long getFirstAudioClickTime() {
            return this.firstAudioClickTime;
        }

        public final long getFirstCameraClickTime() {
            return this.firstCameraClickTime;
        }

        public final long getFirstEmojiPanelShowTime() {
            return this.firstEmojiPanelShowTime;
        }

        public final long getFirstKeyBoardShowTime() {
            return this.firstKeyBoardShowTime;
        }

        public final long getFirstMessageSendTime() {
            return this.firstMessageSendTime;
        }

        public final long getFirstPlusPanelShowTime() {
            return this.firstPlusPanelShowTime;
        }

        public final long getLastMessageSendTime() {
            return this.lastMessageSendTime;
        }

        public final String getLastMessageSenderWhenEnter() {
            return this.lastMessageSenderWhenEnter;
        }

        public final int getMessageReceiveCount() {
            return this.messageReceiveCount;
        }

        public final int getMessageSendCount() {
            return this.messageSendCount;
        }

        public MessageRelatedRecorder() {
            this(0, 0L, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L);
        }

        public final void setFirstActionBarClickTime(long j) {
            this.firstActionBarClickTime = j;
        }

        public final void setFirstAudioClickTime(long j) {
            this.firstAudioClickTime = j;
        }

        public final void setFirstCameraClickTime(long j) {
            this.firstCameraClickTime = j;
        }

        public final void setFirstEmojiPanelShowTime(long j) {
            this.firstEmojiPanelShowTime = j;
        }

        public final void setFirstKeyBoardShowTime(long j) {
            this.firstKeyBoardShowTime = j;
        }

        public final void setFirstMessageSendTime(long j) {
            this.firstMessageSendTime = j;
        }

        public final void setFirstPlusPanelShowTime(long j) {
            this.firstPlusPanelShowTime = j;
        }

        public final void setLastMessageSendTime(long j) {
            this.lastMessageSendTime = j;
        }

        public final void setMessageReceiveCount(int i) {
            this.messageReceiveCount = i;
        }

        public final void setMessageSendCount(int i) {
            this.messageSendCount = i;
        }

        public final void onEnter(String str) {
            String strLJ;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII == null) {
                return;
            }
            Message lastMessage = conversationLJII.getLastMessage();
            if (lastMessage != null) {
                strLJ = C1749990vX0.LJ(Long.valueOf(lastMessage.getSender()));
            } else {
                strLJ = null;
            }
            this.lastMessageSenderWhenEnter = strLJ;
        }

        public final void setFirst(KMutableProperty1<MessageRelatedRecorder, Long> filed, long j) {
            Intrinsics.checkNotNullParameter(filed, "filed");
            if (filed.get(this).longValue() == 0) {
                filed.set(this, Long.valueOf(j - this.enterTime));
            }
        }

        public MessageRelatedRecorder(int i, long j, int i2, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
            this.messageSendCount = i;
            this.lastMessageSendTime = j;
            this.messageReceiveCount = i2;
            this.firstMessageSendTime = j2;
            this.firstKeyBoardShowTime = j3;
            this.firstAudioClickTime = j4;
            this.firstEmojiPanelShowTime = j5;
            this.firstPlusPanelShowTime = j6;
            this.firstActionBarClickTime = j7;
            this.firstCameraClickTime = j8;
            this.enterTime = System.currentTimeMillis();
        }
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

    public final String getAutoOpenKey() {
        return this.autoOpenKey;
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

    public final Map<String, String> getBlockMsgLocalStatus() {
        return this.blockMsgLocalStatus;
    }

    public final String getBtmSourceToken() {
        return this.btmSourceToken;
    }

    public final int getChatRoomId() {
        return this.chatRoomId;
    }

    public String getChatThemeConversationId() {
        return this.conversationId;
    }

    public final int getChatType() {
        return this.chatType;
    }

    public final boolean getChatWallpaperSet() {
        return this.chatWallpaperSet;
    }

    public final int getCheckAndJumpToCall() {
        return this.checkAndJumpToCall;
    }

    public final int getClearOtherChatMode() {
        return this.clearOtherChatMode;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getEnterChatReadIndex() {
        return this.enterChatReadIndex;
    }

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromForEnterMob() {
        return this.enterFromForEnterMob;
    }

    public final String getEnterFromForMob() {
        return this.enterFromForMob;
    }

    public final String getEnterMethodForMob() {
        return this.enterMethodForMob;
    }

    public final boolean getExpandToFullWhenInput() {
        return this.expandToFullWhenInput;
    }

    public final Ext getExt() {
        return this.ext;
    }

    public final String getExtraJson() {
        return this.extraJson;
    }

    public final FastReplyMobInfo getFastReplyMobInfo() {
        return this.fastReplyMobInfo;
    }

    public final float getFloatPageHeightBias() {
        return this.floatPageHeightBias;
    }

    public final int getFloatPageHeightPx() {
        return this.floatPageHeightPx;
    }

    public final boolean getFromHalfScreen() {
        return this.fromHalfScreen;
    }

    public final String getGroupDescription() {
        return this.groupDescription;
    }

    public final HalfFastReplyInfo getHalfFastReplyInfo() {
        return this.halfFastReplyInfo;
    }

    public final boolean getHasAirborneMsg() {
        return this.hasAirborneMsg;
    }

    public final Integer getHlgBusinessType() {
        return this.hlgBusinessType;
    }

    public final boolean getIncentiveMark() {
        return this.incentiveMark;
    }

    public final long getLastMessageId() {
        return this.lastMessageId;
    }

    public final boolean getLoadingByFragmentInFullScreen() {
        return this.loadingByFragmentInFullScreen;
    }

    public final boolean getLoadingByHalfScreen() {
        return this.loadingByHalfScreen;
    }

    public final HashMap<String, String> getLocalMap() {
        return this.localMap;
    }

    public final Map<String, String> getLogExtras() {
        return this.logExtras;
    }

    public final PitayaTaskInfo getMangoF2FTaskInfo() {
        return this.mangoF2FTaskInfo;
    }

    public final MangoShareTaskInfo getMangoTaskInfo() {
        return this.mangoTaskInfo;
    }

    public final MessageRelatedRecorder getMessageRelatedRecorder() {
        return this.messageRelatedRecorder;
    }

    public final boolean getMultiActivity() {
        return this.multiActivity;
    }

    public final boolean getNeedShowAdReportBtn() {
        return this.needShowAdReportBtn;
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

    public final int getPadModeBottomBarHeight() {
        return this.padModeBottomBarHeight;
    }

    public final boolean getPadModeInitIsLandScope() {
        return this.padModeInitIsLandScope;
    }

    public final Integer getPetWidgetType() {
        return this.petWidgetType;
    }

    public final int getPreloadMsgSerialId() {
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

    public final List<Long> getReaders() {
        return this.readers;
    }

    public final RecommendQuestion getRecommendQuestion() {
        return this.recommendQuestion;
    }

    public final int getRelationTag() {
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

    public final int getScrollTime() {
        return this.scrollTime;
    }

    public final SearchAdQuestion getSearchAdQuestion() {
        return this.searchAdQuestion;
    }

    public final String getSecondPreviousPage() {
        return this.secondPreviousPage;
    }

    public final String getSelectMsgIds() {
        return this.selectMsgIds;
    }

    public final List<Message> getSelectMsgList() {
        return this.selectMsgList;
    }

    public final int getSelectMsgType() {
        return this.selectMsgType;
    }

    public final String getSessionPageId() {
        return this.sessionPageId;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final int getShowGroupInviteDialog() {
        return this.showGroupInviteDialog;
    }

    public final boolean getTargetMsgHighlight() {
        return this.targetMsgHighlight;
    }

    public final Long getTargetMsgId() {
        return this.targetMsgId;
    }

    public final long getTargetMsgOrderIndex() {
        return this.targetMsgOrderIndex;
    }

    public final String getTargetMsgUUID() {
        return this.targetMsgUUID;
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

    public final boolean isCanScrollToBottom() {
        return this.isCanScrollToBottom;
    }

    public final boolean isClickInteractiveAcb() {
        return this.isClickedInteractiveAcb;
    }

    public final boolean isClickedInteractiveAcb() {
        return this.isClickedInteractiveAcb;
    }

    public final boolean isEnteredFromEnterChatParamsRefactor() {
        return this.isEnteredFromEnterChatParamsRefactor;
    }

    public final boolean isInPadMode() {
        return this.isInPadMode;
    }

    public final Boolean isPeerStrange() {
        return this.isPeerStrange;
    }

    public final boolean isPreloadTmp() {
        return this.isPreloadTmp;
    }

    public final boolean isFriendChat() {
        if (this.chatType == 0) {
            return true;
        }
        return false;
    }

    public final boolean isStrangerChat() {
        if (this.chatType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isAuthorSupporterChat() {
        if (this.chatType == 4) {
            return true;
        }
        return false;
    }

    public final boolean isConsultChat() {
        if (this.chatType == 5) {
            return true;
        }
        return false;
    }

    public final boolean isFormatChat() {
        if (this.chatType == 7) {
            return true;
        }
        return false;
    }

    public final boolean isGroupChat() {
        if (this.chatType == 3) {
            return true;
        }
        return false;
    }

    public final boolean isGroupShowVideoCallViewOnTitleBar() {
        if (this.loadingByHalfScreen || groupDisableVoipEntranceReason() != NoEntranceReason.ENABLE) {
            return false;
        }
        return true;
    }

    public final boolean isShareMerge() {
        if (this.chatType == 6) {
            return true;
        }
        return false;
    }

    public final boolean isThreadChat() {
        if (this.chatType == 10) {
            return true;
        }
        return false;
    }

    public final boolean fromThirdShare() {
        String appName;
        ShareFromThirdPartModel shareFromThirdPartModel = this.thirdPartModel;
        if (shareFromThirdPartModel != null) {
            appName = shareFromThirdPartModel.getAppName();
        } else {
            appName = null;
        }
        return !TextUtils.isEmpty(appName);
    }

    public final SessionInfo getCorrectSessionInfo() {
        if (isThreadRoot()) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.ThreadRootWrapperSessionInfo");
            return ((ThreadRootWrapperSessionInfo) this).getAttachSessionInfo();
        }
        return this;
    }

    public final boolean isEnterpriseChat() {
        Lazy lazy = EnterpriseChatProtectSetting.LIZ;
        if (((Boolean) EnterpriseChatProtectSetting.LIZ.getValue()).booleanValue()) {
            return isEnterpriseChatOrUser();
        }
        if (this.chatType == 2) {
            return true;
        }
        return false;
    }

    public final boolean isEnterpriseChatOrUser() {
        IMUser singleChatFromUser;
        if (this.chatType == 2 || ((singleChatFromUser = getSingleChatFromUser()) != null && singleChatFromUser.isEnterprise())) {
            return true;
        }
        return false;
    }

    public final boolean isSingleChat() {
        int i = this.chatType;
        if (i == 0 || i == 1 || i == 2 || i == 4 || i == 7) {
            return true;
        }
        return false;
    }

    public final void appendEnterChatRoomReportParams() {
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            return;
        }
        long unreadCount = conversationLJII.getUnreadCount();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (unreadCount > 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_message_unread", str);
        linkedHashMap.put("unread_message_cnt", String.valueOf(unreadCount));
        linkedHashMap.put("enter_chat_time", String.valueOf(System.currentTimeMillis()));
        appendLogExtras(linkedHashMap);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n[conversationId: ");
        sb.append(this.conversationId);
        sb.append(" \n chatType: ");
        sb.append(this.chatType);
        sb.append(" \n enterFrom: ");
        sb.append(this.enterFrom);
        sb.append(" \n scene: ");
        sb.append(this.scene);
        sb.append(" \nenterFromForMob: ");
        sb.append(this.enterFromForMob);
        sb.append(" \n]");
        return StringBuilderCache.release(sb);
    }

    public final NoEntranceReason groupDisableVoipEntranceReason() {
        String strLJJJI;
        if (!C1299250jo0.LIZ()) {
            return NoEntranceReason.BANNED_BY_VOIP_SETTING;
        }
        if (!isGroupChat()) {
            return NoEntranceReason.UNKNOWN;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            return NoEntranceReason.UNKNOWN;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LLIL(conversationLJII)) {
            return NoEntranceReason.BANNED_BY_GROUP_TYPE;
        }
        if (!C1754270vdu.LIZIZ().LJIILIIL()) {
            return NoEntranceReason.BANNED_BY_GROUP_SETTING;
        }
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
            return NoEntranceReason.GROUP_NOT_VALID;
        }
        if (conversationLJII.getMemberCount() <= 1) {
            return NoEntranceReason.GROUP_MEMBER_LESS_THAN_LIMIT;
        }
        if ((!((Boolean) ImSocialGroupVoipEntrySetting.LIZ.getValue()).booleanValue() || (strLJJJI = ConversationExtKt.LJJJI(conversationLJII)) == null || strLJJJI.length() == 0) && ConversationExtKt.LJJJJIZL(conversationLJII) > C1754270vdu.LIZIZ().LJIIL()) {
            return NoEntranceReason.GROUP_LIMIT_MORE_THAN_LIMIT;
        }
        return NoEntranceReason.ENABLE;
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

    public final void setAutoOpenKey(String str) {
        this.autoOpenKey = str;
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

    public final void setBlockMsgLocalStatus(Map<String, String> map) {
        this.blockMsgLocalStatus = map;
    }

    public final void setCanScrollToBottom(boolean z) {
        this.isCanScrollToBottom = z;
    }

    public final void setChatRoomId(int i) {
        this.chatRoomId = i;
    }

    public final void setChatType(int i) {
        this.chatType = i;
    }

    public final void setChatWallpaperSet(boolean z) {
        this.chatWallpaperSet = z;
    }

    public final void setCheckAndJumpToCall(int i) {
        this.checkAndJumpToCall = i;
    }

    public final void setClearOtherChatMode(int i) {
        this.clearOtherChatMode = i;
    }

    public final void setClickedInteractiveAcb(boolean z) {
        this.isClickedInteractiveAcb = z;
    }

    public final void setEnterChatReadIndex(long j) {
        this.enterChatReadIndex = j;
    }

    public final void setEnterFrom(int i) {
        this.enterFrom = i;
    }

    public final void setEnterFromForEnterMob(String str) {
        this.enterFromForEnterMob = str;
    }

    public final void setEnterFromForMob(String str) {
        this.enterFromForMob = str;
    }

    public final void setEnterMethodForMob(String str) {
        this.enterMethodForMob = str;
    }

    public final void setEnteredFromEnterChatParamsRefactor(boolean z) {
        this.isEnteredFromEnterChatParamsRefactor = z;
    }

    public final void setExpandToFullWhenInput(boolean z) {
        this.expandToFullWhenInput = z;
    }

    public final void setExtraJson(String str) {
        this.extraJson = str;
    }

    public final void setFastReplyMobInfo(FastReplyMobInfo fastReplyMobInfo) {
        this.fastReplyMobInfo = fastReplyMobInfo;
    }

    public final void setFloatPageHeightBias(float f) {
        this.floatPageHeightBias = f;
    }

    public final void setFloatPageHeightPx(int i) {
        this.floatPageHeightPx = i;
    }

    public final void setFromHalfScreen(boolean z) {
        this.fromHalfScreen = z;
    }

    public final void setGroupDescription(String str) {
        this.groupDescription = str;
    }

    public final void setHalfFastReplyInfo(HalfFastReplyInfo halfFastReplyInfo) {
        this.halfFastReplyInfo = halfFastReplyInfo;
    }

    public final void setHasAirborneMsg(boolean z) {
        this.hasAirborneMsg = z;
    }

    public final void setHlgBusinessType(Integer num) {
        this.hlgBusinessType = num;
    }

    public final void setInPadMode(boolean z) {
        this.isInPadMode = z;
    }

    public final void setIncentiveMark(boolean z) {
        this.incentiveMark = z;
    }

    public final void setLastMessageId(long j) {
        this.lastMessageId = j;
    }

    public final void setLoadingByFragmentInFullScreen(boolean z) {
        this.loadingByFragmentInFullScreen = z;
    }

    public final void setMangoF2FTaskInfo(PitayaTaskInfo pitayaTaskInfo) {
        this.mangoF2FTaskInfo = pitayaTaskInfo;
    }

    public final void setMangoTaskInfo(MangoShareTaskInfo mangoShareTaskInfo) {
        this.mangoTaskInfo = mangoShareTaskInfo;
    }

    public final void setMultiActivity(boolean z) {
        this.multiActivity = z;
    }

    public final void setNeedShowAdReportBtn(boolean z) {
        this.needShowAdReportBtn = z;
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

    public final void setOpenSchema(String str) {
        this.openSchema = str;
    }

    public final void setPadModeBottomBarHeight(int i) {
        this.padModeBottomBarHeight = i;
    }

    public final void setPadModeInitIsLandScope(boolean z) {
        this.padModeInitIsLandScope = z;
    }

    public final void setPeerStrange(Boolean bool) {
        this.isPeerStrange = bool;
    }

    public final void setPetWidgetType(Integer num) {
        this.petWidgetType = num;
    }

    public final void setPreloadMsgSerialId(int i) {
        this.preloadMsgSerialId = i;
    }

    public final void setPreloadTmp(boolean z) {
        this.isPreloadTmp = z;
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

    public final void setRecommendQuestion(RecommendQuestion recommendQuestion) {
        this.recommendQuestion = recommendQuestion;
    }

    public final void setRelationTag(int i) {
        this.relationTag = i;
    }

    public final void setRightSlideIn(boolean z) {
        this.rightSlideIn = z;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSchemaJumpConfig(String str) {
        this.schemaJumpConfig = str;
    }

    public final void setScrollTime(int i) {
        this.scrollTime = i;
    }

    public final void setSearchAdQuestion(SearchAdQuestion searchAdQuestion) {
        this.searchAdQuestion = searchAdQuestion;
    }

    public final void setSelectMsgIds(String str) {
        this.selectMsgIds = str;
    }

    public final void setSelectMsgList(List<Message> list) {
        this.selectMsgList = list;
    }

    public final void setSelectMsgType(int i) {
        this.selectMsgType = i;
    }

    public final void setSessionPageId(String str) {
        this.sessionPageId = str;
    }

    public final void setShareId(String str) {
        this.shareId = str;
    }

    public final void setShowGroupInviteDialog(int i) {
        this.showGroupInviteDialog = i;
    }

    public final void setTargetMsgHighlight(boolean z) {
        this.targetMsgHighlight = z;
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

    public final void setTaskType(String str) {
        this.taskType = str;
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

    public final boolean isSameConversation(String str) {
        return Intrinsics.areEqual(this.conversationId, str);
    }

    public final void setBtmSourceToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.btmSourceToken = str;
    }

    public final void setConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
    }

    public final void setLocalMap(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.localMap = map;
    }

    public final void setPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPage = str;
    }

    public final void setReaders(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.readers = list;
    }

    public final void setSecondPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secondPreviousPage = str;
    }

    public final void setTargetMsgUUID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetMsgUUID = str;
    }

    public final boolean isSameConversation(SessionInfo sessionInfo) {
        String str;
        if (sessionInfo != null) {
            str = sessionInfo.conversationId;
        } else {
            str = null;
        }
        return isSameConversation(str);
    }

    public final void setLoadingByHalfScreen(boolean z) {
        chatRoomState.LIZJ(this.conversationId, Integer.valueOf(z ? 1 : 0));
        this.loadingByHalfScreen = z;
    }

    public static final class Companion {
        public static int LIZIZ(String str) {
            Integer numLIZIZ;
            if (str == null || (numLIZIZ = SessionInfo.chatRoomState.LIZIZ(str)) == null) {
                return -1;
            }
            return numLIZIZ.intValue();
        }

        public static void LIZ(IMConsultSessionInfo iMConsultSessionInfo, JSONObject jSONObject) {
            String strOptString = jSONObject.optString("entrance_from", "");
            if (strOptString != null && strOptString.length() != 0) {
                iMConsultSessionInfo.setEnterMethodForMob(strOptString);
            }
            iMConsultSessionInfo.setConsultRole(jSONObject.optInt("role", 1));
            String strOptString2 = jSONObject.optString("biz_info", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            iMConsultSessionInfo.setBizInfo(strOptString2);
            String strOptString3 = jSONObject.optString("source", "msg_center");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            iMConsultSessionInfo.setSource(strOptString3);
            iMConsultSessionInfo.setShowBackIcon(jSONObject.optBoolean("show_back_icon", false));
            iMConsultSessionInfo.setSpSecUid(jSONObject.optString("sec_uid", ""));
            iMConsultSessionInfo.setToken(jSONObject.optString("token", ""));
            iMConsultSessionInfo.setConsultScene(jSONObject.optString(Scene.SCENE_SERVICE, ""));
            iMConsultSessionInfo.setEnterFromForMob("live_im");
            iMConsultSessionInfo.setEnterMethodForMob(jSONObject.optString("enter_method", ""));
            iMConsultSessionInfo.setEntranceFrom(jSONObject.optString("entrance_from", ""));
        }

        @JvmStatic
        public static SessionInfo LIZJ(Context context, EnterChatParamsV2 enterChatParams, IMUser iMUser, Conversation conversation) throws JSONException {
            SessionInfo groupSessionInfo;
            String conversationId;
            Map<String, String> ext;
            String str;
            int unreadCount;
            List<Message> unreadGroupOwnerMessages;
            HalfFastReplyInfo halfFastReplyInfo;
            boolean z;
            int iIntValue;
            int iIntValue2;
            boolean zBooleanValue;
            boolean zBooleanValue2;
            String enterMethodForEnterMob;
            long readIndex;
            String enterMethodForMob;
            String targetMsgUUID;
            String conversationId2;
            Intrinsics.checkNotNullParameter(enterChatParams, "enterChatParams");
            String strValueOf = String.valueOf(enterChatParams.getType());
            if (Intrinsics.areEqual(strValueOf, ChatRoomEnterType.TypeFriend.getValue())) {
                groupSessionInfo = new SingleSessionInfo();
                groupSessionInfo.setChatType(0);
            } else if (Intrinsics.areEqual(strValueOf, ChatRoomEnterType.TypeStranger.getValue())) {
                groupSessionInfo = new SingleSessionInfo();
                groupSessionInfo.setChatType(1);
            } else if (Intrinsics.areEqual(strValueOf, ChatRoomEnterType.TypeEnterprise.getValue())) {
                groupSessionInfo = new SingleSessionInfo();
                groupSessionInfo.setChatType(2);
            } else if (Intrinsics.areEqual(strValueOf, ChatRoomEnterType.TypeConsult.getValue())) {
                groupSessionInfo = new IMConsultSessionInfo();
                groupSessionInfo.setChatType(5);
            } else if (Intrinsics.areEqual(strValueOf, ChatRoomEnterType.TypeFormatSingle.getValue())) {
                groupSessionInfo = new SingleSessionInfo();
                groupSessionInfo.setChatType(7);
            } else if (Intrinsics.areEqual(strValueOf, ChatRoomEnterType.TypeThread.getValue())) {
                groupSessionInfo = new ThreadSessionInfo();
                groupSessionInfo.setChatType(10);
            } else {
                groupSessionInfo = new GroupSessionInfo();
                groupSessionInfo.setChatType(3);
            }
            EnterChatParamsV2.BusinessExtra businessExtra = enterChatParams.getBusinessExtra();
            if (conversation != null && (conversationId2 = conversation.getConversationId()) != null) {
                groupSessionInfo.setConversationId(conversationId2);
            }
            FastReplyMobInfo fastReplyMobInfo = null;
            String str2 = "";
            if (groupSessionInfo instanceof SingleSessionInfo) {
                SingleSessionInfo singleSessionInfo = (SingleSessionInfo) groupSessionInfo;
                singleSessionInfo.setChatExt(businessExtra.getChatExt());
                singleSessionInfo.setImAdLog(businessExtra.getImAdLog());
                singleSessionInfo.setShareUserId(businessExtra.getShareUserId());
                groupSessionInfo.getExt().setShowCount(businessExtra.getShowCount());
                groupSessionInfo.setExtraJson(businessExtra.getExtraJson());
                EnterChatReadStateParams enterChatReadStateParams = businessExtra.getEnterChatReadStateParams();
                if (enterChatReadStateParams != null) {
                    groupSessionInfo.setLastMessageId(enterChatReadStateParams.getLastMsgId());
                    Long[] readers = enterChatReadStateParams.getReaders();
                    Intrinsics.checkNotNullExpressionValue(readers, "getReaders(...)");
                    groupSessionInfo.setReaders(ArraysKt___ArraysKt.toMutableList(readers));
                }
                singleSessionInfo.fillChatExt(businessExtra.getExt(), businessExtra.getExtraJson());
                if (iMUser != null) {
                    singleSessionInfo.setFromUser(iMUser);
                }
                singleSessionInfo.fillWithImUser();
            } else {
                if (groupSessionInfo instanceof ThreadSessionInfo) {
                    String conversationId3 = enterChatParams.getConversationId();
                    if (conversationId3 != null) {
                        ThreadInfo threadInfo = enterChatParams.getThreadInfo();
                        if (threadInfo != null && threadInfo.isValid()) {
                            ThreadInfo threadInfo2 = enterChatParams.getThreadInfo();
                            if (threadInfo2 != null) {
                                ThreadSessionInfo threadSessionInfo = (ThreadSessionInfo) groupSessionInfo;
                                threadSessionInfo.setAttachedConversationId(threadInfo2.getRootConversationId());
                                threadSessionInfo.setAttachedConversationShortId(threadInfo2.getRootConversationShortId());
                                threadSessionInfo.setRootMsgId(threadInfo2.getRootMsgId());
                                threadSessionInfo.setRootMsgType(threadInfo2.getRootMsgType());
                                threadSessionInfo.setRootMsgClientId(threadInfo2.getRootMsgClientId());
                                threadSessionInfo.setThreadOutDisPlayMsgCount(threadInfo2.getThreadOutDisplayMsgCount());
                            }
                        } else if (conversation != null) {
                            ThreadSessionInfo threadSessionInfo2 = (ThreadSessionInfo) groupSessionInfo;
                            String strLJLI = ConversationExtKt.LJLI(conversation);
                            if (strLJLI == null) {
                                strLJLI = "";
                            }
                            threadSessionInfo2.setAttachedConversationId(strLJLI);
                            threadSessionInfo2.setAttachedConversationShortId(Long.valueOf(conversation.getRootConversationShortId()));
                            String strValueOf2 = String.valueOf(conversation.getRootMessageId());
                            if (strValueOf2 == null) {
                                strValueOf2 = "";
                            }
                            threadSessionInfo2.setRootMsgId(strValueOf2);
                            String rootMessageClientId = conversation.getRootMessageClientId();
                            if (rootMessageClientId == null) {
                                rootMessageClientId = "";
                            }
                            threadSessionInfo2.setRootMsgClientId(rootMessageClientId);
                            threadSessionInfo2.setThreadOutDisPlayMsgCount(Integer.valueOf(conversation.getThreadMessageCount()));
                        }
                        groupSessionInfo.setConversationId(conversationId3);
                    }
                } else if (groupSessionInfo instanceof GroupSessionInfo) {
                    String conversationId4 = enterChatParams.getConversationId();
                    if (conversationId4 != null) {
                        groupSessionInfo.setConversationId(conversationId4);
                        GroupSessionInfo groupSessionInfo2 = (GroupSessionInfo) groupSessionInfo;
                        groupSessionInfo2.setGroupCheckMessage(businessExtra.getGroupCheckMsg());
                        if (Intrinsics.areEqual(enterChatParams.getEnterFromForMob(), "social_page_mango2025") || Intrinsics.areEqual(enterChatParams.getEnterFromForMob(), "main_page_mango2025")) {
                            groupSessionInfo.setEnterFromForMob(enterChatParams.getEnterFromForMob());
                        }
                        EnterChatReadStateParams enterChatReadStateParams2 = businessExtra.getEnterChatReadStateParams();
                        if (enterChatReadStateParams2 != null) {
                            groupSessionInfo.setLastMessageId(enterChatReadStateParams2.getLastMsgId());
                            Long[] readers2 = enterChatReadStateParams2.getReaders();
                            Intrinsics.checkNotNullExpressionValue(readers2, "getReaders(...)");
                            groupSessionInfo.setReaders(ArraysKt___ArraysKt.toMutableList(readers2));
                        }
                        groupSessionInfo2.update(conversation);
                        if (conversation == null) {
                            unreadCount = 0;
                        } else if (conversation.isMute() && conversation.getUnreadCount() > 0) {
                            unreadCount = 1;
                        } else {
                            unreadCount = (int) conversation.getUnreadCount();
                        }
                        groupSessionInfo.getExt().setShowCount(unreadCount);
                        SessionInfo.Companion.getClass();
                        long readIndex2 = -1;
                        if (ConversationExtKt.LJLJL(conversation)) {
                            if (ConversationExtKt.LJLLI(conversation)) {
                                groupSessionInfo2.setHasAirborneMsg(true);
                                if (conversation != null) {
                                    readIndex2 = conversation.getReadIndex();
                                }
                                groupSessionInfo2.setOldReadIndex(readIndex2);
                            }
                        } else if (conversation != null && (unreadGroupOwnerMessages = conversation.getUnreadGroupOwnerMessages()) != null && !unreadGroupOwnerMessages.isEmpty()) {
                            groupSessionInfo2.setHasAirborneMsg(true);
                            if (conversation != null) {
                                readIndex2 = conversation.getReadIndex();
                            }
                            groupSessionInfo2.setOldReadIndex(readIndex2);
                        }
                    }
                } else if (groupSessionInfo instanceof IMConsultSessionInfo) {
                    if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
                        groupSessionInfo.setConversationId(conversationId);
                        IMConsultSessionInfo iMConsultSessionInfo = (IMConsultSessionInfo) groupSessionInfo;
                        String spUid = enterChatParams.getSpUid();
                        if (spUid == null) {
                            spUid = "";
                        }
                        iMConsultSessionInfo.setSpUid(spUid);
                        try {
                            JSONObject jSONObject = new JSONObject(businessExtra.getExtraJson());
                            if (!jSONObject.has("sec_uid")) {
                                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                                if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_service_provider_sec_uid")) != null) {
                                    jSONObject.put("sec_uid", str);
                                }
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                            SessionInfo.Companion.getClass();
                            LIZ((IMConsultSessionInfo) groupSessionInfo, jSONObject);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ses4", "fillSessionInfo", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog2.LJI(e);
                        }
                        groupSessionInfo.getExt().setShowCount(businessExtra.getShowCount());
                        EnterChatReadStateParams enterChatReadStateParams3 = businessExtra.getEnterChatReadStateParams();
                        if (enterChatReadStateParams3 != null) {
                            groupSessionInfo.setLastMessageId(enterChatReadStateParams3.getLastMsgId());
                            Long[] readers3 = enterChatReadStateParams3.getReaders();
                            Intrinsics.checkNotNullExpressionValue(readers3, "getReaders(...)");
                            groupSessionInfo.setReaders(ArraysKt___ArraysKt.toMutableList(readers3));
                        }
                    }
                }
                return groupSessionInfo;
            }
            groupSessionInfo.appendEnterChatRoomReportParams();
            groupSessionInfo.setAutoOpenKey(businessExtra.getOpenSchema());
            if (groupSessionInfo.getEnterFrom() == 12) {
                groupSessionInfo.setChatType(4);
                groupSessionInfo.getConversationId();
                int i = C1709030uSw.LIZ;
            } else if (C1709030uSw.LIZIZ(groupSessionInfo.getConversationId())) {
                groupSessionInfo.setChatType(4);
            }
            groupSessionInfo.getExt().setContext(context);
            groupSessionInfo.setActionType(businessExtra.getActionType());
            groupSessionInfo.setAwemeIsPhoto(businessExtra.getAwemeIsPhoto());
            groupSessionInfo.setAwemeIsSingleLayout(businessExtra.getAwemeIsSingleLayout());
            groupSessionInfo.setClearOtherChatMode(businessExtra.getClearOtherChatMode());
            groupSessionInfo.setHlgBusinessType(businessExtra.getHlgBusinessType());
            groupSessionInfo.setOpenSchema(businessExtra.getOpenSchema());
            groupSessionInfo.setRecommendQuestion(businessExtra.getRecommendQuestion());
            Serializable fastReplyRefInfo = businessExtra.getFastReplyRefInfo();
            if (fastReplyRefInfo instanceof HalfFastReplyInfo) {
                halfFastReplyInfo = (HalfFastReplyInfo) fastReplyRefInfo;
            } else {
                halfFastReplyInfo = null;
            }
            groupSessionInfo.setHalfFastReplyInfo(halfFastReplyInfo);
            Serializable fastReplyMobInfo2 = businessExtra.getFastReplyMobInfo();
            if (fastReplyMobInfo2 instanceof FastReplyMobInfo) {
                fastReplyMobInfo = (FastReplyMobInfo) fastReplyMobInfo2;
            }
            groupSessionInfo.setFastReplyMobInfo(fastReplyMobInfo);
            groupSessionInfo.setSearchAdQuestion(businessExtra.getSearchAdQuestion());
            groupSessionInfo.setBackFlowInfo(businessExtra.getBackFlowInfo());
            groupSessionInfo.setSchemaJumpConfig(businessExtra.getSchemaJumpConfig());
            groupSessionInfo.setShareId(businessExtra.getShareId());
            groupSessionInfo.setShowGroupInviteDialog(businessExtra.getShowGroupInviteDialog());
            groupSessionInfo.setTaskInfo(businessExtra.getTaskInfo());
            groupSessionInfo.setMangoTaskInfo(businessExtra.getMangoTaskInfo());
            groupSessionInfo.setMangoF2FTaskInfo(businessExtra.getMangoF2FTaskInfo());
            groupSessionInfo.setTaskType(businessExtra.getTaskType());
            IMFloatModeExt floatModeExt = businessExtra.getFloatModeExt();
            if (floatModeExt != null) {
                groupSessionInfo.setFloatPageHeightBias(floatModeExt.getFloatPageHeightBias());
                groupSessionInfo.setExpandToFullWhenInput(floatModeExt.getExpandToFullWhenInput());
            }
            groupSessionInfo.setTargetMsgOrderIndex(businessExtra.getTargetMsgOrderIndex());
            groupSessionInfo.setTargetMsgUUID(businessExtra.getTargetMsgUUid());
            if (businessExtra.getTargetMsgOrderIndex() <= 0 && ((targetMsgUUID = groupSessionInfo.getTargetMsgUUID()) == null || targetMsgUUID.length() == 0)) {
                z = true;
            } else {
                z = false;
            }
            groupSessionInfo.setCanScrollToBottom(z);
            groupSessionInfo.setThirdPartModel(businessExtra.getThirdPartModel());
            groupSessionInfo.setTempTitle(businessExtra.getTempTitle());
            Integer relationTag = businessExtra.getRelationTag();
            if (relationTag != null) {
                iIntValue = relationTag.intValue();
            } else {
                iIntValue = -1;
            }
            groupSessionInfo.setRelationTag(iIntValue);
            Integer preloadMsgSerialId = businessExtra.getPreloadMsgSerialId();
            if (preloadMsgSerialId != null) {
                iIntValue2 = preloadMsgSerialId.intValue();
            } else {
                iIntValue2 = 0;
            }
            groupSessionInfo.setPreloadMsgSerialId(iIntValue2);
            String previousPage = businessExtra.getPreviousPage();
            if (previousPage == null) {
                previousPage = "";
            }
            groupSessionInfo.setPreviousPage(previousPage);
            String secondPreviousPage = businessExtra.getSecondPreviousPage();
            if (secondPreviousPage == null) {
                secondPreviousPage = "";
            }
            groupSessionInfo.setSecondPreviousPage(secondPreviousPage);
            groupSessionInfo.setPreviousChatType(businessExtra.getPreviousChatType());
            groupSessionInfo.setPreviousChatConversationID(businessExtra.getPreviousChatConversationID());
            groupSessionInfo.setPreviousGroupCategory(businessExtra.getPreviousGroupCategory());
            groupSessionInfo.setRightSlideIn(businessExtra.getRightSlideIn());
            groupSessionInfo.setTargetMsgId(businessExtra.getTargetMsgId());
            groupSessionInfo.setAutoFocus(businessExtra.getAutoFocus());
            groupSessionInfo.setWithFastEmoji(businessExtra.getWithFastEmoji());
            groupSessionInfo.setCheckAndJumpToCall(businessExtra.getCheckAndJumpToCall());
            Boolean multiActivity = businessExtra.getMultiActivity();
            if (multiActivity != null) {
                zBooleanValue = multiActivity.booleanValue();
            } else {
                zBooleanValue = false;
            }
            groupSessionInfo.setMultiActivity(zBooleanValue);
            String groupDescription = businessExtra.getGroupDescription();
            if (groupDescription == null) {
                groupDescription = "";
            }
            groupSessionInfo.setGroupDescription(groupDescription);
            groupSessionInfo.setExpandToFullWhenInput(businessExtra.getAutoFullModeOnInput());
            groupSessionInfo.setAutoChangeBiasOnInput(businessExtra.getAutoChangeBiasOnInput());
            groupSessionInfo.setNeedShowAdReportBtn(businessExtra.getNeedShowAdReportBtn());
            groupSessionInfo.setAfterActionSchema(businessExtra.getAfterActionSchema());
            groupSessionInfo.setScene(businessExtra.getScene());
            SelectMsgModel selectMsgModel = businessExtra.getSelectMsgModel();
            if (selectMsgModel != null) {
                groupSessionInfo.setSelectMsgType(selectMsgModel.getSelectMsgType());
                groupSessionInfo.setSelectMsgIds(selectMsgModel.getSelectMsgIds());
                groupSessionInfo.getExt().setEnterSelectChatMsgActivity(selectMsgModel.getEnterSelectChatMsgActivity());
            }
            groupSessionInfo.getExt().setEnterFromForEnterMob(businessExtra.getEnterFromForEnterMob());
            groupSessionInfo.getExt().setShowLiveFloat(Intrinsics.areEqual(businessExtra.getShouldShowLiveFloat(), Boolean.TRUE));
            groupSessionInfo.getExt().setFirstLabel(businessExtra.getFirstLabel());
            groupSessionInfo.getExt().setSecondLabel(businessExtra.getSecondLabel());
            Ext ext2 = groupSessionInfo.getExt();
            Boolean noEvent = businessExtra.getNoEvent();
            if (noEvent != null) {
                zBooleanValue2 = noEvent.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            ext2.setNoEvent(zBooleanValue2);
            groupSessionInfo.getExt().setExtStatus(businessExtra.getExtStatus());
            groupSessionInfo.getExt().setMobGroupType(businessExtra.getMobGroupType());
            groupSessionInfo.setEnterFrom(businessExtra.getEnterFromEnum());
            groupSessionInfo.setEnterFromForMob(enterChatParams.getEnterFromForMob());
            if (IMExtensionsKt.isNonNullOrEmpty(enterChatParams.getEnterMethodForMob())) {
                enterMethodForEnterMob = enterChatParams.getEnterMethodForMob();
            } else {
                enterMethodForEnterMob = businessExtra.getEnterMethodForEnterMob();
            }
            groupSessionInfo.setEnterMethodForMob(enterMethodForEnterMob);
            groupSessionInfo.setEnterFromForEnterMob(businessExtra.getEnterFromForEnterMob());
            if (businessExtra.getNeedHalfScreen() && (context instanceof FragmentActivity) && businessExtra.getEnterFromEnum() == 0) {
                groupSessionInfo.setEnterFrom(16);
            }
            if (businessExtra.getEnterFromEnum() == 6 && ((enterMethodForMob = enterChatParams.getEnterMethodForMob()) == null || enterMethodForMob.length() == 0)) {
                groupSessionInfo.setEnterMethodForMob("share_toast");
            }
            groupSessionInfo.setFloatPageHeightPx(businessExtra.getHalfScreenHeightPx());
            groupSessionInfo.setFloatPageHeightBias(businessExtra.getHalfScreenHeightRate());
            groupSessionInfo.setEnteredFromEnterChatParamsRefactor(true);
            groupSessionInfo.setOpenSayHello(businessExtra.getOpenSayHello());
            groupSessionInfo.appendLogExtras(enterChatParams.getMobExtra());
            groupSessionInfo.setPetWidgetType(businessExtra.getPetWidgetType());
            groupSessionInfo.setOpenAchievePage(businessExtra.getOpenAchievePage());
            if (PlatformAbility.LIZIZ.getBizSessionLegou().LJIILL()) {
                String btmSourceToken = businessExtra.getBtmSourceToken();
                if (btmSourceToken != null) {
                    str2 = btmSourceToken;
                }
                groupSessionInfo.setBtmSourceToken(str2);
            }
            if (conversation != null) {
                readIndex = conversation.getReadIndex();
            } else {
                readIndex = 0;
            }
            groupSessionInfo.setEnterChatReadIndex(readIndex);
            return groupSessionInfo;
        }
    }

    public final void appendLogExtras(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map2 = this.logExtras;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        this.logExtras = linkedHashMap;
    }

    public final void removeLogExtra(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.logExtras;
        if (TypeIntrinsics.isMutableMap(map) && map != null) {
            map.remove(key);
        }
    }

    public final Map<String, String> convertPramsFromLogExtra(Map<String, String> target, String[] keys, boolean z) {
        Map<String, String> map;
        String str;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (String str2 : keys) {
            if ((z || !target.containsKey(str2)) && (map = this.logExtras) != null && (str = map.get(str2)) != null) {
                target.put(str2, str);
            }
        }
        return target;
    }

    public static /* synthetic */ Map convertPramsFromLogExtra$default(SessionInfo sessionInfo, Map map, String[] strArr, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            sessionInfo.convertPramsFromLogExtra(map, strArr, z);
            return map;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertPramsFromLogExtra");
    }
}
