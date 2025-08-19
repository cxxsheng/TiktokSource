package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C0FF8;
import X.C0G0D;
import X.C1754140vdh;
import X.C1865790yXm;
import X.C1919880zx1;
import X.C2244521CmN;
import X.C2245481Cnv;
import X.C2245821CoT;
import Y.ACallableS392S0100000_4;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMPlatformInnerPushPromoteChatSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBizAccountPushFilterLight;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendActiveSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendOnlineAndLaunchLandingSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImFriendActivePushControlSetting;
import com.ss.android.ugc.aweme.im.service.experiment.MessageTabPerfKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FriendActivePushHandler extends IMCBaseInnerPushHandler {
    public static long lastReceiverMessageTime;
    public static final C2244521CmN Companion = new Object() { // from class: X.1CmN
    };
    public static final String tag = "launch_remind";
    public static String lastReceiverMessageExtra = "";

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "launch_remind";
    }

    public static final long getLastReceiverMessageTime() {
        Companion.getClass();
        return lastReceiverMessageTime;
    }

    public static final void setLastReceiverMessageTime(long j) {
        Companion.getClass();
        lastReceiverMessageTime = j;
    }

    private final boolean isInChatRoomAndNeedEnterChat(FriendActiveContent friendActiveContent) {
        Integer clickOtherFieldType = friendActiveContent.getClickOtherFieldType();
        if (clickOtherFieldType != null && clickOtherFieldType.intValue() == 2 && C1865790yXm.LJ()) {
            return true;
        }
        return false;
    }

    private final boolean isNoPushWhenHitReverseLiveExp(boolean z) {
        if (!z) {
            return false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getFeedLiveShare().LIZJ() && platformAbility.getFeedLiveShare().canCreateFlsRoom()) {
            return false;
        }
        return true;
    }

    private final BaseBannerView obtainWidget(InnerPushMessage innerPushMessage) {
        String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
        if (IMPlatformInnerPushPromoteChatSetting.LIZ(businessType()) && BannerPlatformExp.INSTANCE.accessedPlatform(innerPushMessage)) {
            return new FriendActiveNotificationWidgetNB(this);
        }
        return new FriendActiveNotificationWidget();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        boolean z = true;
        if (((Number) FriendActiveSwitchSettings.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return new CheckResult(z, "friend_active_exp");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        boolean z = true;
        if (((Number) FriendActiveSwitchSettings.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return new CheckResult(z, "friend_active_exp");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            showInnerPush((InnerPushMessage) it.next());
        }
    }

    private final boolean canShowMissCallPushInterval(FriendActiveContent friendActiveContent) {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null) {
            return iIMXRtcProxyLJJJLZIJ.LJJ(Long.valueOf(friendActiveContent.getRoomId()), Long.valueOf(friendActiveContent.getLastCallTime()), friendActiveContent.getFromSecUid());
        }
        return true;
    }

    private final void tryQueryUser(String str) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = "";
        userRequestParam.LIZIZ = str;
        c0ff8.LIZJ(tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, AFLambdaS407S0000000_48.get$arr$(77));
    }

    public final void setUserActiveStatus(FriendActiveContent friendActiveContent) {
        FragmentActivity fragmentActivity;
        if (friendActiveContent.getFromSecUid() == null) {
            return;
        }
        String fromSecUid = friendActiveContent.getFromSecUid();
        if (fromSecUid == null) {
            fromSecUid = "";
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            ALambdaS163S1200000_36 aLambdaS163S1200000_36 = new ALambdaS163S1200000_36(friendActiveContent, fromSecUid, fragmentActivity, 15);
            if (MessageTabPerfKt.isMainThread()) {
                aLambdaS163S1200000_36.invoke();
            } else {
                Task.call(new ACallableS392S0100000_4(aLambdaS163S1200000_36, 34), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    private final void logFriendActionPushError(InnerPushMessage innerPushMessage) {
        HashMap map = new HashMap();
        try {
            map.put("local_time_ms", String.valueOf(TimeUtils.getServerTimeMillis()));
            String extraStr = innerPushMessage.getExtraStr();
            if (extraStr == null) {
                extraStr = "";
            }
            map.put("logid", JSONObjectProtectorUtils.getString(new JSONObject(extraStr), "log_id"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri7", "lfri1actpuser", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("logFriendActionPushError " + e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_push", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler", "logFriendActionPushError", "(Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        long jDoubleValue;
        Intrinsics.checkNotNullParameter(message, "message");
        IMLog.i(tag, "showInnerPush " + message + " message.extraStr " + message.getExtraStr());
        Lazy lazy = ImFriendActivePushControlSetting.LIZIZ;
        Boolean boolLIZ = ((C1919880zx1) lazy.getValue()).LIZ();
        if (boolLIZ == null || boolLIZ.booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - lastReceiverMessageTime;
            Double dLIZJ = ((C1919880zx1) lazy.getValue()).LIZJ();
            if (dLIZJ != null) {
                jDoubleValue = (long) dLIZJ.doubleValue();
            } else {
                jDoubleValue = 0;
            }
            if (jCurrentTimeMillis < jDoubleValue * 1000) {
                IMLog.i("error occur,last extra " + lastReceiverMessageExtra + "  ,cur extra " + message.getExtraStr());
                Boolean boolLIZIZ = ((C1919880zx1) lazy.getValue()).LIZIZ();
                if (boolLIZIZ == null || boolLIZIZ.booleanValue()) {
                    logFriendActionPushError(message);
                    return;
                }
                return;
            }
        }
        lastReceiverMessageExtra = message.getExtraStr();
        lastReceiverMessageTime = System.currentTimeMillis();
        try {
            FriendActiveContent.Companion.getClass();
            FriendActiveContent friendActiveContentLIZ = C2245481Cnv.LIZ(message);
            if (friendActiveContentLIZ != null) {
                showFriendActivePushInner(friendActiveContentLIZ, message.getBusinessType(), message);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri7", "sinnpus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String str = tag;
            StringBuilder sb = new StringBuilder("showInnerPush error ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            IMLog.i(str, sb.toString());
        }
    }

    private final void tryQueryUser(String str, Function1<? super IMUser, Unit> function1) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = "";
        userRequestParam.LIZIZ = str;
        c0ff8.LIZJ(tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, function1);
    }

    public final QueryResult canShowPush(FriendActiveContent friendActiveContent, IMUser iMUser) {
        long jCurrentTimeMillis;
        User curUser;
        if (isInChatRoomAndNeedEnterChat(friendActiveContent) && FriendOnlineAndLaunchLandingSetting.LIZ()) {
            IMLog.i("current in chatroom can't show push");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "im_scene");
        }
        Long lValueOf = null;
        if (C1754140vdh.LIZJ(null)) {
            IMLog.i("ReverseSenderExpHelper.isLightInteractionReverse");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "light_interaction_reverse");
        }
        CheckResult checkResultLIZ = C2245821CoT.LIZ();
        if (!checkResultLIZ.getPass()) {
            IMLog.i("!checkCommonCondition");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, checkResultLIZ.getReason());
        }
        boolean z = true;
        if (((Boolean) ABIMBizAccountPushFilterLight.LIZ.getValue()).booleanValue() && (((curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isBusinessAccount()) || iMUser.isBusinessAccount())) {
            IMLog.i(tag, "isBusinessAccount");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "business_account");
        }
        CheckResult checkResultLIZIZ = C2245821CoT.LIZIZ(ImPushInLiveExperiment.LIZ());
        if (!checkResultLIZIZ.getPass()) {
            IMLog.i(tag, "!checkShowNotification");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZIZ.getReason());
        }
        C2244521CmN c2244521CmN = Companion;
        String tag2 = tag;
        c2244521CmN.getClass();
        Intrinsics.checkNotNullParameter(tag2, "tag");
        String timestamp = friendActiveContent.getTimestamp();
        if (timestamp != null) {
            lValueOf = Long.valueOf(Long.parseLong(timestamp));
        }
        long jLJII = C0G0D.LJII(lValueOf);
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        String fromSecUid = friendActiveContent.getFromSecUid();
        Intrinsics.checkNotNull(fromSecUid);
        Long lLJIIJ = UserActiveStatusManager.LJIIJ(fromSecUid);
        if (lLJIIJ != null) {
            jCurrentTimeMillis = lLJIIJ.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (jLJII - jCurrentTimeMillis > UserActiveStatusManager.LJIILIIL().LIZJ.LIZIZ()) {
            IMLog.i(tag2, "!isOverTime");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "active_over_time");
        }
        if (!UserActiveStatusManager.LJIL()) {
            IMLog.i(tag2, "!isUserActiveStatusFetchEnabled");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "active_status_enabled");
        }
        if (isNoPushWhenHitReverseLiveExp(friendActiveContent.isFeedLiveRemindType())) {
            IMLog.i(tag2, "isHitReverseLiveExp");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "reverse_live_exp");
        }
        if (friendActiveContent.isMissCallRemind() && !canShowMissCallPushInterval(friendActiveContent)) {
            IMLog.i(tag2, "miss call discard");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "miss_call_remind");
        }
        String fromSecUid2 = friendActiveContent.getFromSecUid();
        if (fromSecUid2 != null) {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = fromSecUid2;
            c0ff8.LIZJ(tag2);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            if (iMUserLJJIFFI != null) {
                if (iMUserLJJIFFI.getFollowStatus() != 2) {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isFollowEach ");
                sb.append(z);
                sb.append('}');
                IMLog.i(tag2, StringBuilderCache.release(sb));
                if (z) {
                    return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
                }
                return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "not_follow_each");
            }
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "unknown");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "unknown");
    }

    public final void showFriendActivePushInner(FriendActiveContent content, String str, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(content, "content");
        tryQueryUser(content.getFromSecUid(), new ALambdaS73S1300000_48(this, content, str, innerPushMessage, 4));
    }

    public final InnerPushRequest obtainInnerPushRequest(String str, FriendActiveContent friendActiveContent, InnerPushMessage innerPushMessage, IMUser iMUser) {
        InnerPushRequest innerPushRequest = new InnerPushRequest(str, InnerPushPriority.Priority20, new BannerWindowConfig(obtainWidget(innerPushMessage), friendActiveContent, str), KickInnerPushPolicy.None, innerPushMessage, new ALambdaS321S0300000_48(this, friendActiveContent, iMUser, 9));
        innerPushRequest.setMaxRetryCount(100);
        innerPushRequest.setMaxOverTime(300000);
        innerPushRequest.setAdaptOldPush(true);
        return innerPushRequest;
    }
}
