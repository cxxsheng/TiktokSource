package com.bytedance.android.xr.business.model;

import X.C1816820xGn;
import android.app.Activity;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.manager.xr.JoinRoomStatus;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrEvnModel {
    public String acceptClickFrom;
    public String acceptShowType;
    public long acceptToShowDurationMs;
    public long acceptToShowPoint;
    public Long activityCreateTime;
    public long audioCallDurationMs;
    public AwemeCallExtraParam.ApplyEffectParams autoApplyEffectParams;
    public boolean autoOpenCastVideoPanel;
    public Activity baseActivity;
    public long callDuration;
    public long callDurationMs;
    public String callEndAppendParams;
    public String callId;
    public long callStartPoint;
    public long callVideoEndPointMs;
    public long callVoiceDurationMs;
    public boolean callerPreJoinRoom;
    public String callingSecUid;
    public boolean cancelForEachOtherCall;
    public C1816820xGn chatInfo;
    public long clickAcceptTime;
    public String clickFrom;
    public String conversationId;
    public long currentTypeStartMs;
    public AwemeCallExtraParam.CustomerCallParams customerCallParams;
    public Timer durationTimer;
    public TimerTask durationTimerTask;
    public boolean enableZoom;
    public long endPutVoipTime;
    public String enterFrom;
    public String enterFromForFeed;
    public String enterMethodForFeed;
    public String enterMethodForFollow;
    public HashMap<String, Object> eventExt;
    public Long firstFrameTime;
    public long floatWindowStartMs;
    public FlowerTaskModel flowerTaskModel;
    public String followUid;
    public boolean forbidAutoAccept;
    public long gameDuration;
    public boolean gotFirstFrame;
    public boolean gotRealFirstFrame;
    public boolean hasClickAccept;
    public boolean hasEnableLocalAudioOpened;
    public boolean hasEnterFullScreen;
    public boolean hasJoinRtcRoom;
    public boolean hasRelease;
    public boolean hasRequestFloatWindowPermissionWhenBackground;
    public boolean hasShowFloatWindow;
    public boolean hasShownNotificationPush;
    public boolean hasSpreadRoom;
    public boolean hasSwitchGroupCall;
    public String initAwemeId;
    public Integer initAwemeType;
    public String invokeSource;
    public boolean isAutoAccept;
    public boolean isChangeUiModeNight;
    public boolean isCleanAllScreen;
    public boolean isEachOtherCallIgnoreRoom;
    public boolean isEnterPushInCall;
    public boolean isFeedShareCall;
    public boolean isFeedShareCallCallee;
    public volatile boolean isFeedShareFloatWindow;
    public volatile boolean isFloatWindow;
    public boolean isFromNotificationFeedShare;
    public volatile boolean isFromPush;
    public boolean isFromWindow;
    public boolean isInPersonDetail;
    public boolean isInitGameCall;
    public boolean isInvitePanelOpen;
    public boolean isKefuCallV2;
    public boolean isPreJoinRoom;
    public Boolean isRemoteOrUpRemote;
    public boolean isSelfEnter;
    public Boolean isShareSticker;
    public boolean isSmoothEnterFeed;
    public boolean isToolPanelOpen;
    public JoinRoomStatus joinRoomStatus;
    public AwemeCallExtraParam.XrFeedShareLiveParams liveParam;
    public long matchWaitTimeSt;
    public volatile int memberCount;
    public XrMobParams mobParams;
    public Integer onlineDot;
    public String onlineStatus;
    public int otherDown;
    public int otherUp;
    public HashMap<String, XrParticipantInfoExt> participantExt;
    public long preJoinRoom;
    public int selfDown;
    public int selfUp;
    public final Lazy sessionId$delegate;
    public boolean showByWsPullTimeout;
    public boolean showMicGuide;
    public String showType;
    public String source;
    public long startAcceptTime;
    public long startJoinRoomTime;
    public boolean startVideoCaptureAdvance;
    public String subEventPage;
    public long videoCallDurationMs;
    public boolean xrCallingPreviewOptEnable;
    public boolean zoomInGameScene;
    public boolean supportGameCallBackCall = true;
    public volatile int cameraFacing = 1;
    public String voipSessionId = "";
    public long initTime = SystemClock.elapsedRealtime();
    public HashSet<Integer> invalidRoomId = new HashSet<>();
    public AtomicBoolean useStatus = new AtomicBoolean(false);
    public AtomicBoolean isNotificationShow = new AtomicBoolean(false);
    public AtomicBoolean canSwitchOntheCall = new AtomicBoolean(false);
    public boolean delayFinishActivity = true;
    public Set<String> rtcRoomParticipants = new LinkedHashSet();
    public Integer backToPageType = 0;
    public String firstFrameUserId = "";
    public Map<Long, Long> initOtherUserActiveStatus = new LinkedHashMap();
    public Map<Long, String> initToUidMap = new LinkedHashMap();
    public boolean isFirstTimeToFloatWindow = true;
    public boolean isSwitchToWindow = true;

    public final String getAcceptClickFrom() {
        return this.acceptClickFrom;
    }

    public final String getAcceptShowType() {
        return this.acceptShowType;
    }

    public final long getAcceptToShowDurationMs() {
        return this.acceptToShowDurationMs;
    }

    public final long getAcceptToShowPoint() {
        return this.acceptToShowPoint;
    }

    public final Long getActivityCreateTime() {
        return this.activityCreateTime;
    }

    public final long getAudioCallDurationMs() {
        return this.audioCallDurationMs;
    }

    public final AwemeCallExtraParam.ApplyEffectParams getAutoApplyEffectParams() {
        return this.autoApplyEffectParams;
    }

    public final boolean getAutoOpenCastVideoPanel() {
        return this.autoOpenCastVideoPanel;
    }

    public final Integer getBackToPageType() {
        return this.backToPageType;
    }

    public final Activity getBaseActivity() {
        return this.baseActivity;
    }

    public final long getCallDuration() {
        return this.callDuration;
    }

    public final long getCallDurationMs() {
        return this.callDurationMs;
    }

    public final String getCallEndAppendParams() {
        return this.callEndAppendParams;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final long getCallStartPoint() {
        return this.callStartPoint;
    }

    public final long getCallVideoEndPointMs() {
        return this.callVideoEndPointMs;
    }

    public final long getCallVoiceDurationMs() {
        return this.callVoiceDurationMs;
    }

    public final boolean getCallerPreJoinRoom() {
        return this.callerPreJoinRoom;
    }

    public final String getCallingSecUid() {
        return this.callingSecUid;
    }

    public final int getCameraFacing() {
        return this.cameraFacing;
    }

    public final AtomicBoolean getCanSwitchOntheCall() {
        return this.canSwitchOntheCall;
    }

    public final boolean getCancelForEachOtherCall() {
        return this.cancelForEachOtherCall;
    }

    public final C1816820xGn getChatInfo() {
        return this.chatInfo;
    }

    public final long getClickAcceptTime() {
        return this.clickAcceptTime;
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getCurrentTypeStartMs() {
        return this.currentTypeStartMs;
    }

    public final AwemeCallExtraParam.CustomerCallParams getCustomerCallParams() {
        return this.customerCallParams;
    }

    public final boolean getDelayFinishActivity() {
        return this.delayFinishActivity;
    }

    public final boolean getEnableZoom() {
        return this.enableZoom;
    }

    public final long getEndPutVoipTime() {
        return this.endPutVoipTime;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromForFeed() {
        return this.enterFromForFeed;
    }

    public final String getEnterMethodForFeed() {
        return this.enterMethodForFeed;
    }

    public final String getEnterMethodForFollow() {
        return this.enterMethodForFollow;
    }

    public final HashMap<String, Object> getEventExt() {
        return this.eventExt;
    }

    public final Long getFirstFrameTime() {
        return this.firstFrameTime;
    }

    public final String getFirstFrameUserId() {
        return this.firstFrameUserId;
    }

    public final long getFloatWindowStartMs() {
        return this.floatWindowStartMs;
    }

    public final FlowerTaskModel getFlowerTaskModel() {
        return this.flowerTaskModel;
    }

    public final String getFollowUid() {
        return this.followUid;
    }

    public final boolean getForbidAutoAccept() {
        return this.forbidAutoAccept;
    }

    public final long getGameDuration() {
        return this.gameDuration;
    }

    public final boolean getGotFirstFrame() {
        return this.gotFirstFrame;
    }

    public final boolean getGotRealFirstFrame() {
        return this.gotRealFirstFrame;
    }

    public final boolean getHasClickAccept() {
        return this.hasClickAccept;
    }

    public final boolean getHasEnableLocalAudioOpened() {
        return this.hasEnableLocalAudioOpened;
    }

    public final boolean getHasEnterFullScreen() {
        return this.hasEnterFullScreen;
    }

    public final boolean getHasJoinRtcRoom() {
        return this.hasJoinRtcRoom;
    }

    public final boolean getHasRelease() {
        return this.hasRelease;
    }

    public final boolean getHasRequestFloatWindowPermissionWhenBackground() {
        return this.hasRequestFloatWindowPermissionWhenBackground;
    }

    public final boolean getHasShowFloatWindow() {
        return this.hasShowFloatWindow;
    }

    public final boolean getHasShownNotificationPush() {
        return this.hasShownNotificationPush;
    }

    public final boolean getHasSpreadRoom() {
        return this.hasSpreadRoom;
    }

    public final boolean getHasSwitchGroupCall() {
        return this.hasSwitchGroupCall;
    }

    public final String getInitAwemeId() {
        return this.initAwemeId;
    }

    public final Integer getInitAwemeType() {
        return this.initAwemeType;
    }

    public final Map<Long, Long> getInitOtherUserActiveStatus() {
        return this.initOtherUserActiveStatus;
    }

    public final long getInitTime() {
        return this.initTime;
    }

    public final Map<Long, String> getInitToUidMap() {
        return this.initToUidMap;
    }

    public final HashSet<Integer> getInvalidRoomId() {
        return this.invalidRoomId;
    }

    public final String getInvokeSource() {
        return this.invokeSource;
    }

    public final JoinRoomStatus getJoinRoomStatus() {
        return this.joinRoomStatus;
    }

    public final AwemeCallExtraParam.XrFeedShareLiveParams getLiveParam() {
        return this.liveParam;
    }

    public final long getMatchWaitTimeSt() {
        return this.matchWaitTimeSt;
    }

    public final int getMemberCount() {
        return this.memberCount;
    }

    public final XrMobParams getMobParams() {
        return this.mobParams;
    }

    public final Integer getOnlineDot() {
        return this.onlineDot;
    }

    public final String getOnlineStatus() {
        return this.onlineStatus;
    }

    public final int getOtherDown() {
        return this.otherDown;
    }

    public final int getOtherUp() {
        return this.otherUp;
    }

    public final HashMap<String, XrParticipantInfoExt> getParticipantExt() {
        return this.participantExt;
    }

    public final long getPreJoinRoom() {
        return this.preJoinRoom;
    }

    public final Set<String> getRtcRoomParticipants() {
        return this.rtcRoomParticipants;
    }

    public final int getSelfDown() {
        return this.selfDown;
    }

    public final int getSelfUp() {
        return this.selfUp;
    }

    public final boolean getShowByWsPullTimeout() {
        return this.showByWsPullTimeout;
    }

    public final boolean getShowMicGuide() {
        return this.showMicGuide;
    }

    public final String getShowType() {
        return this.showType;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getStartAcceptTime() {
        return this.startAcceptTime;
    }

    public final long getStartJoinRoomTime() {
        return this.startJoinRoomTime;
    }

    public final boolean getStartVideoCaptureAdvance() {
        return this.startVideoCaptureAdvance;
    }

    public final String getSubEventPage() {
        return this.subEventPage;
    }

    public final boolean getSupportGameCallBackCall() {
        return this.supportGameCallBackCall;
    }

    public final AtomicBoolean getUseStatus() {
        return this.useStatus;
    }

    public final long getVideoCallDurationMs() {
        return this.videoCallDurationMs;
    }

    public final String getVoipSessionId() {
        return this.voipSessionId;
    }

    public final boolean getXrCallingPreviewOptEnable() {
        return this.xrCallingPreviewOptEnable;
    }

    public final boolean getZoomInGameScene() {
        return this.zoomInGameScene;
    }

    public final boolean isAutoAccept() {
        return this.isAutoAccept;
    }

    public final boolean isChangeUiModeNight() {
        return this.isChangeUiModeNight;
    }

    public final boolean isCleanAllScreen() {
        return this.isCleanAllScreen;
    }

    public final boolean isEachOtherCallIgnoreRoom() {
        return this.isEachOtherCallIgnoreRoom;
    }

    public final boolean isEnterPushInCall() {
        return this.isEnterPushInCall;
    }

    public final boolean isFeedShareCall() {
        return this.isFeedShareCall;
    }

    public final boolean isFeedShareCallCallee() {
        return this.isFeedShareCallCallee;
    }

    public final boolean isFeedShareFloatWindow() {
        return this.isFeedShareFloatWindow;
    }

    public final boolean isFirstTimeToFloatWindow() {
        return this.isFirstTimeToFloatWindow;
    }

    public final boolean isFloatWindow() {
        return this.isFloatWindow;
    }

    public final boolean isFromNotificationFeedShare() {
        return this.isFromNotificationFeedShare;
    }

    public final boolean isFromPush() {
        return this.isFromPush;
    }

    public final boolean isFromWindow() {
        return this.isFromWindow;
    }

    public final boolean isInPersonDetail() {
        return this.isInPersonDetail;
    }

    public final boolean isInitGameCall() {
        return this.isInitGameCall;
    }

    public final boolean isInvitePanelOpen() {
        return this.isInvitePanelOpen;
    }

    public final boolean isKefuCallV2() {
        return this.isKefuCallV2;
    }

    public final AtomicBoolean isNotificationShow() {
        return this.isNotificationShow;
    }

    public final boolean isPreJoinRoom() {
        return this.isPreJoinRoom;
    }

    public final Boolean isRemoteOrUpRemote() {
        return this.isRemoteOrUpRemote;
    }

    public final boolean isSelfEnter() {
        return this.isSelfEnter;
    }

    public final Boolean isShareSticker() {
        return this.isShareSticker;
    }

    public final boolean isSmoothEnterFeed() {
        return this.isSmoothEnterFeed;
    }

    public final boolean isSwitchToWindow() {
        return this.isSwitchToWindow;
    }

    public final boolean isToolPanelOpen() {
        return this.isToolPanelOpen;
    }

    public final void initFloatWindowDuration() {
        this.floatWindowStartMs = SystemClock.elapsedRealtime();
    }

    public final String getSessionId() {
        return (String) this.sessionId$delegate.getValue();
    }

    public final boolean isFromNotification() {
        return TextUtils.equals(this.enterFrom, "top_banner");
    }

    public final boolean isJoiningRtcRoom() {
        if (this.joinRoomStatus == JoinRoomStatus.JOINING) {
            return true;
        }
        return false;
    }

    public final synchronized void cancelScheduleDurationTimer() {
        Timer timer = this.durationTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.durationTimer = null;
        this.durationTimerTask = null;
    }

    public final String generateSessionId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        long jLIZJ = XrUserManager.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(jLIZJ);
        return StringBuilderCache.release(sb);
    }

    public final long getCallingDurationMs() {
        if (this.callStartPoint <= 0) {
            return 0L;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.callStartPoint;
        this.callDurationMs = jElapsedRealtime;
        return jElapsedRealtime;
    }

    public final long getCallingDuration() {
        if (this.callStartPoint == 0) {
            return 0L;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.callStartPoint;
        this.callDurationMs = jElapsedRealtime;
        if (this.callVideoEndPointMs > 0) {
            this.callVoiceDurationMs = SystemClock.elapsedRealtime() - this.callVideoEndPointMs;
        } else {
            this.callVoiceDurationMs = jElapsedRealtime;
        }
        long jCeil = (long) Math.ceil(this.callDurationMs / 1000.0d);
        this.callDuration = jCeil;
        return jCeil;
    }

    public XrEvnModel() {
        boolean z = false;
        IXrConfigFetchApi iXrConfigFetchApiLJJJJI = XrConfigFetchImpl.LJJJJI();
        if (iXrConfigFetchApiLJJJJI != null && iXrConfigFetchApiLJJJJI.LJJII()) {
            z = true;
        }
        this.enableZoom = z;
        this.joinRoomStatus = JoinRoomStatus.INIT;
        this.sessionId$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.xr.business.model.XrEvnModel$sessionId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return this.this$0.generateSessionId();
            }
        });
        this.flowerTaskModel = new FlowerTaskModel();
        this.callerPreJoinRoom = true;
        this.participantExt = new HashMap<>();
    }

    public final void setAcceptClickFrom(String str) {
        this.acceptClickFrom = str;
    }

    public final void setAcceptToShowDurationMs(long j) {
        this.acceptToShowDurationMs = j;
    }

    public final void setAcceptToShowPoint(long j) {
        this.acceptToShowPoint = j;
    }

    public final void setActivityCreateTime(Long l) {
        this.activityCreateTime = l;
    }

    public final void setAudioCallDurationMs(long j) {
        this.audioCallDurationMs = j;
    }

    public final void setAutoAccept(boolean z) {
        this.isAutoAccept = z;
    }

    public final void setAutoApplyEffectParams(AwemeCallExtraParam.ApplyEffectParams applyEffectParams) {
        this.autoApplyEffectParams = applyEffectParams;
    }

    public final void setAutoOpenCastVideoPanel(boolean z) {
        this.autoOpenCastVideoPanel = z;
    }

    public final void setBackToPageType(Integer num) {
        this.backToPageType = num;
    }

    public final void setBaseActivity(Activity activity) {
        this.baseActivity = activity;
    }

    public final void setCallDuration(long j) {
        this.callDuration = j;
    }

    public final void setCallDurationMs(long j) {
        this.callDurationMs = j;
    }

    public final void setCallEndAppendParams(String str) {
        this.callEndAppendParams = str;
    }

    public final void setCallId(String str) {
        this.callId = str;
    }

    public final void setCallStartPoint(long j) {
        this.callStartPoint = j;
    }

    public final void setCallVideoEndPointMs(long j) {
        this.callVideoEndPointMs = j;
    }

    public final void setCallVoiceDurationMs(long j) {
        this.callVoiceDurationMs = j;
    }

    public final void setCallerPreJoinRoom(boolean z) {
        this.callerPreJoinRoom = z;
    }

    public final void setCallingSecUid(String str) {
        this.callingSecUid = str;
    }

    public final void setCameraFacing(int i) {
        this.cameraFacing = i;
    }

    public final void setCancelForEachOtherCall(boolean z) {
        this.cancelForEachOtherCall = z;
    }

    public final void setChangeUiModeNight(boolean z) {
        this.isChangeUiModeNight = z;
    }

    public final void setChatInfo(C1816820xGn c1816820xGn) {
        this.chatInfo = c1816820xGn;
    }

    public final void setCleanAllScreen(boolean z) {
        this.isCleanAllScreen = z;
    }

    public final void setClickAcceptTime(long j) {
        this.clickAcceptTime = j;
    }

    public final void setClickFrom(String str) {
        this.clickFrom = str;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setCurrentTypeStartMs(long j) {
        this.currentTypeStartMs = j;
    }

    public final void setCustomerCallParams(AwemeCallExtraParam.CustomerCallParams customerCallParams) {
        this.customerCallParams = customerCallParams;
    }

    public final void setDelayFinishActivity(boolean z) {
        this.delayFinishActivity = z;
    }

    public final void setEachOtherCallIgnoreRoom(boolean z) {
        this.isEachOtherCallIgnoreRoom = z;
    }

    public final void setEnableZoom(boolean z) {
        this.enableZoom = z;
    }

    public final void setEndPutVoipTime(long j) {
        this.endPutVoipTime = j;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromForFeed(String str) {
        this.enterFromForFeed = str;
    }

    public final void setEnterMethodForFeed(String str) {
        this.enterMethodForFeed = str;
    }

    public final void setEnterMethodForFollow(String str) {
        this.enterMethodForFollow = str;
    }

    public final void setEnterPushInCall(boolean z) {
        this.isEnterPushInCall = z;
    }

    public final void setEventExt(HashMap<String, Object> map) {
        this.eventExt = map;
    }

    public final void setFeedShareCall(boolean z) {
        this.isFeedShareCall = z;
    }

    public final void setFeedShareCallCallee(boolean z) {
        this.isFeedShareCallCallee = z;
    }

    public final void setFeedShareFloatWindow(boolean z) {
        this.isFeedShareFloatWindow = z;
    }

    public final void setFirstFrameTime(Long l) {
        this.firstFrameTime = l;
    }

    public final void setFirstTimeToFloatWindow(boolean z) {
        this.isFirstTimeToFloatWindow = z;
    }

    public final void setFloatWindow(boolean z) {
        this.isFloatWindow = z;
    }

    public final void setFloatWindowStartMs(long j) {
        this.floatWindowStartMs = j;
    }

    public final void setFollowUid(String str) {
        this.followUid = str;
    }

    public final void setForbidAutoAccept(boolean z) {
        this.forbidAutoAccept = z;
    }

    public final void setFromNotificationFeedShare(boolean z) {
        this.isFromNotificationFeedShare = z;
    }

    public final void setFromPush(boolean z) {
        this.isFromPush = z;
    }

    public final void setFromWindow(boolean z) {
        this.isFromWindow = z;
    }

    public final void setGameDuration(long j) {
        this.gameDuration = j;
    }

    public final void setGotFirstFrame(boolean z) {
        this.gotFirstFrame = z;
    }

    public final void setGotRealFirstFrame(boolean z) {
        this.gotRealFirstFrame = z;
    }

    public final void setHasClickAccept(boolean z) {
        this.hasClickAccept = z;
    }

    public final void setHasEnableLocalAudioOpened(boolean z) {
        this.hasEnableLocalAudioOpened = z;
    }

    public final void setHasEnterFullScreen(boolean z) {
        this.hasEnterFullScreen = z;
    }

    public final void setHasJoinRtcRoom(boolean z) {
        this.hasJoinRtcRoom = z;
    }

    public final void setHasRelease(boolean z) {
        this.hasRelease = z;
    }

    public final void setHasRequestFloatWindowPermissionWhenBackground(boolean z) {
        this.hasRequestFloatWindowPermissionWhenBackground = z;
    }

    public final void setHasShowFloatWindow(boolean z) {
        this.hasShowFloatWindow = z;
    }

    public final void setHasShownNotificationPush(boolean z) {
        this.hasShownNotificationPush = z;
    }

    public final void setHasSpreadRoom(boolean z) {
        this.hasSpreadRoom = z;
    }

    public final void setHasSwitchGroupCall(boolean z) {
        this.hasSwitchGroupCall = z;
    }

    public final void setInPersonDetail(boolean z) {
        this.isInPersonDetail = z;
    }

    public final void setInitAwemeId(String str) {
        this.initAwemeId = str;
    }

    public final void setInitAwemeType(Integer num) {
        this.initAwemeType = num;
    }

    public final void setInitGameCall(boolean z) {
        this.isInitGameCall = z;
    }

    public final void setInitTime(long j) {
        this.initTime = j;
    }

    public final void setInvitePanelOpen(boolean z) {
        this.isInvitePanelOpen = z;
    }

    public final void setInvokeSource(String str) {
        this.invokeSource = str;
    }

    public final void setKefuCallV2(boolean z) {
        this.isKefuCallV2 = z;
    }

    public final void setLiveParam(AwemeCallExtraParam.XrFeedShareLiveParams xrFeedShareLiveParams) {
        this.liveParam = xrFeedShareLiveParams;
    }

    public final void setMatchWaitTimeSt(long j) {
        this.matchWaitTimeSt = j;
    }

    public final void setMemberCount(int i) {
        this.memberCount = i;
    }

    public final void setOnlineDot(Integer num) {
        this.onlineDot = num;
    }

    public final void setOnlineStatus(String str) {
        this.onlineStatus = str;
    }

    public final void setOtherDown(int i) {
        this.otherDown = i;
    }

    public final void setOtherUp(int i) {
        this.otherUp = i;
    }

    public final void setPreJoinRoom(boolean z) {
        this.isPreJoinRoom = z;
    }

    public final void setRemoteOrUpRemote(Boolean bool) {
        this.isRemoteOrUpRemote = bool;
    }

    public final void setSelfDown(int i) {
        this.selfDown = i;
    }

    public final void setSelfEnter(boolean z) {
        this.isSelfEnter = z;
    }

    public final void setSelfUp(int i) {
        this.selfUp = i;
    }

    public final void setShareSticker(Boolean bool) {
        this.isShareSticker = bool;
    }

    public final void setShowByWsPullTimeout(boolean z) {
        this.showByWsPullTimeout = z;
    }

    public final void setShowMicGuide(boolean z) {
        this.showMicGuide = z;
    }

    public final void setShowType(String str) {
        this.showType = str;
    }

    public final void setSmoothEnterFeed(boolean z) {
        this.isSmoothEnterFeed = z;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setStartAcceptTime(long j) {
        this.startAcceptTime = j;
    }

    public final void setStartJoinRoomTime(long j) {
        this.startJoinRoomTime = j;
    }

    public final void setStartVideoCaptureAdvance(boolean z) {
        this.startVideoCaptureAdvance = z;
    }

    public final void setSubEventPage(String str) {
        this.subEventPage = str;
    }

    public final void setSupportGameCallBackCall(boolean z) {
        this.supportGameCallBackCall = z;
    }

    public final void setSwitchToWindow(boolean z) {
        this.isSwitchToWindow = z;
    }

    public final void setToolPanelOpen(boolean z) {
        this.isToolPanelOpen = z;
    }

    public final void setVideoCallDurationMs(long j) {
        this.videoCallDurationMs = j;
    }

    public final void setXrCallingPreviewOptEnable(boolean z) {
        this.xrCallingPreviewOptEnable = z;
    }

    public final void setZoomInGameScene(boolean z) {
        this.zoomInGameScene = z;
    }

    private final TimerTask getDurationTimerTask(final Function1<? super String, Unit> function1) {
        return new TransmitTimerTask() { // from class: X.0xNG
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    final String elapsedTime = DateUtils.formatElapsedTime(this.b.getCallingDuration());
                    Handler mainHandler = XQContext.INSTANCE.getMainHandler();
                    final Function1<String, Unit> function12 = function1;
                    mainHandler.post(new Runnable() { // from class: X.0375
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function1<String, Unit> function13 = function12;
                            String str = elapsedTime;
                            Intrinsics.checkNotNull(str);
                            function13.invoke(str);
                        }
                    });
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
    }

    public final void setCanSwitchOntheCall(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.canSwitchOntheCall = atomicBoolean;
    }

    public final void setFirstFrameUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstFrameUserId = str;
    }

    public final void setFlowerTaskModel(FlowerTaskModel flowerTaskModel) {
        Intrinsics.checkNotNullParameter(flowerTaskModel, "<set-?>");
        this.flowerTaskModel = flowerTaskModel;
    }

    public final void setInitOtherUserActiveStatus(Map<Long, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.initOtherUserActiveStatus = map;
    }

    public final void setInitToUidMap(Map<Long, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.initToUidMap = map;
    }

    public final void setInvalidRoomId(HashSet<Integer> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.invalidRoomId = hashSet;
    }

    public final void setJoinRoomStatus(JoinRoomStatus joinRoomStatus) {
        Intrinsics.checkNotNullParameter(joinRoomStatus, "<set-?>");
        this.joinRoomStatus = joinRoomStatus;
    }

    public final void setNotificationShow(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.isNotificationShow = atomicBoolean;
    }

    public final void setParticipantExt(HashMap<String, XrParticipantInfoExt> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.participantExt = map;
    }

    public final void setPreJoinRoom(long j) {
        this.preJoinRoom = j;
    }

    public final void setRtcRoomParticipants(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.rtcRoomParticipants = set;
    }

    public final void setUseStatus(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.useStatus = atomicBoolean;
    }

    public final void setVoipSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.voipSessionId = str;
    }

    public final void updateGameDuration(long j) {
        this.gameDuration += j;
    }

    public final void setAcceptShowType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.acceptShowType == null) {
            this.acceptShowType = type;
        }
    }

    public final void setMobParams(XrMobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (this.mobParams != null) {
            return;
        }
        this.mobParams = mobParams;
    }

    public final boolean isRoomIdValid(String str) {
        if (str != null && !this.invalidRoomId.contains(Integer.valueOf(str.hashCode()))) {
            return true;
        }
        return false;
    }

    public final synchronized void startScheduleDurationTimer(Function1<? super String, Unit> durationUpdate) {
        Intrinsics.checkNotNullParameter(durationUpdate, "durationUpdate");
        if (this.durationTimer == null) {
            this.durationTimer = new PthreadTimer("el/XrEvnModel");
        }
        TimerTask durationTimerTask = getDurationTimerTask(durationUpdate);
        this.durationTimerTask = durationTimerTask;
        Timer timer = this.durationTimer;
        if (timer != null) {
            timer.schedule(durationTimerTask, 0L, 300L);
        }
    }
}
