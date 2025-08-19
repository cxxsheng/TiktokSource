package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C0FF8;
import X.C1865790yXm;
import X.C2245581Co5;
import X.C2245671CoE;
import X.C2245821CoT;
import X.C997103oM;
import Y.ACallableS135S0200000_42;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMPlatformInnerPushPromoteChatSetting;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendOnlineAndLaunchLandingSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFriendOnlinePushSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendOnlinePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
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
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ColdLaunchFriendOnlinePushHandler extends IMCBaseInnerPushHandler {
    public final String tag = "notify_online_friends";

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "notify_online_friends";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return C2245581Co5.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return C2245581Co5.LIZ();
    }

    private final BaseBannerView obtainWidget(InnerPushMessage innerPushMessage) {
        String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
        if (IMPlatformInnerPushPromoteChatSetting.LIZ(businessType()) && BannerPlatformExp.INSTANCE.accessedPlatform(innerPushMessage)) {
            return new FriendOnlineColdLaunchNotificationWidgetNB(this);
        }
        return new FriendOnlineColdLaunchNotificationWidget();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            showInnerPush((InnerPushMessage) it.next());
        }
    }

    public final IMUser tryQueryUser(String str) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = "";
        userRequestParam.LIZIZ = str;
        c0ff8.LIZJ(this.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        return IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
    }

    private final boolean isInChatRoomAndNeedEnterChat(ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent) {
        InnerPushMessage innerPushMessage;
        String extraStr;
        JSONObject jSONObject;
        if (coldLaunchFriendsOnlinePushContent != null && (innerPushMessage = coldLaunchFriendsOnlinePushContent.getInnerPushMessage()) != null && (extraStr = innerPushMessage.getExtraStr()) != null) {
            try {
                jSONObject = new JSONObject(extraStr);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.ColdLaunchFriendOnlinePushHandler", "isInChatRoomAndNeedEnterChat", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            if (jSONObject.optInt("click_other_field_type") == 2 && C1865790yXm.LJ()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(final InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        C2245671CoE c2245671CoE = ImFriendOnlinePushSetting.LIZ;
        long jMax = Math.max(((Number) ImFriendOnlinePushSetting.LJ.getValue()).intValue() - jCurrentTimeMillis, 0L);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ColdLaunchFriendOnlinePushHandler_showInnerPush");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1Co8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C2245601Co7 c2245601Co7 = ColdLaunchFriendsOnlinePushContent.Companion;
                    InnerPushMessage innerPushMessage = message;
                    c2245601Co7.getClass();
                    ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContentLIZ = C2245601Co7.LIZ(innerPushMessage);
                    if (coldLaunchFriendsOnlinePushContentLIZ != null) {
                        ColdLaunchFriendOnlinePushHandler coldLaunchFriendOnlinePushHandler = this.a;
                        InnerPushMessage innerPushMessage2 = message;
                        coldLaunchFriendOnlinePushHandler.showFriendActivePushInner(coldLaunchFriendsOnlinePushContentLIZ, innerPushMessage2.getBusinessType(), innerPushMessage2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.ColdLaunchFriendOnlinePushHandler$showInnerPush$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.i(this.a.tag, "showInnerPush error " + e);
                }
            }
        }, jMax);
    }

    public final QueryResult checkShowCondition(ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent) {
        CheckResult checkResultLIZ = C2245581Co5.LIZ();
        if (isInChatRoomAndNeedEnterChat(coldLaunchFriendsOnlinePushContent) && FriendOnlineAndLaunchLandingSetting.LIZ()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "in chat room");
        }
        if (!checkResultLIZ.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, checkResultLIZ.getReason());
        }
        DefaultFlavorService.LIZIZ().LJJJJZ();
        if (!UserActiveStatusManager.LJIL()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "active_status");
        }
        CheckResult checkResultLIZ2 = C2245821CoT.LIZ();
        if (!checkResultLIZ2.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, checkResultLIZ2.getReason());
        }
        List<IMUser> userList = coldLaunchFriendsOnlinePushContent.getUserList();
        if (userList != null && userList.isEmpty()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "empty_online_friends");
        }
        CheckResult checkResultLIZIZ = C2245821CoT.LIZIZ(false);
        if (!checkResultLIZIZ.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZIZ.getReason());
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public final void showFriendActivePushInner(final ColdLaunchFriendsOnlinePushContent content, final String str, final InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(content, "content");
        Task.call(new ACallableS135S0200000_42(content, this, 4), ImThreadManager.LIZ()).continueWith(new Continuation() { // from class: X.1Co6
            @Override // bolts.Continuation
            public final Object then(Task task) {
                String strAddInnerPushRequest;
                Intrinsics.checkNotNullParameter(task, "task");
                content.setUserList((List) task.getResult());
                ColdLaunchFriendOnlinePushHandler coldLaunchFriendOnlinePushHandler = this;
                String strBusinessType = str;
                if (strBusinessType == null) {
                    strBusinessType = coldLaunchFriendOnlinePushHandler.businessType();
                }
                InnerPushRequest innerPushRequestObtainInnerPushRequest = coldLaunchFriendOnlinePushHandler.obtainInnerPushRequest(strBusinessType, content, innerPushMessage);
                String[] strArr = IMPlatformInnerPushPromoteChatSetting.LIZ;
                if (!IMPlatformInnerPushPromoteChatSetting.LIZ(this.businessType())) {
                    strAddInnerPushRequest = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).addInnerPushRequest(innerPushRequestObtainInnerPushRequest, this);
                } else {
                    strAddInnerPushRequest = this.addInnerPushRequest(innerPushRequestObtainInnerPushRequest);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showInnerPush requestId ");
                sb.append(strAddInnerPushRequest);
                StringBuilderCache.release(sb);
                return 0;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final InnerPushRequest obtainInnerPushRequest(String str, ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent, InnerPushMessage innerPushMessage) {
        InnerPushRequest innerPushRequest = new InnerPushRequest(str, InnerPushPriority.Priority20, new BannerWindowConfig(obtainWidget(innerPushMessage), coldLaunchFriendsOnlinePushContent, str), KickInnerPushPolicy.None, innerPushMessage, new ALambdaS573S0200000_48(this, coldLaunchFriendsOnlinePushContent, 37));
        innerPushRequest.setMaxRetryCount(1000);
        C2245671CoE c2245671CoE = ImFriendOnlinePushSetting.LIZ;
        innerPushRequest.setMaxOverTime(((Number) ImFriendOnlinePushSetting.LIZLLL.getValue()).intValue());
        innerPushRequest.setAdaptOldPush(true);
        return innerPushRequest;
    }
}
