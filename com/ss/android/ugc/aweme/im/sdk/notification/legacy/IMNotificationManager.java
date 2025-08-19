package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.AbstractC2246591Cpi;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1836630xmk;
import X.C1854550yFe;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C2246721Cpv;
import X.C2246741Cpx;
import X.C2246801Cq3;
import X.InterfaceC1866230yYU;
import X.InterfaceC2246651Cpo;
import Y.AContinuationS27S2100000_48;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.FormatExtra;
import com.ss.android.ugc.aweme.im.service.model.LivePushMessage;
import com.ss.android.ugc.aweme.im.service.model.NoticePushExtra;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class IMNotificationManager {
    public static final IMNotificationManager LIZJ;
    public NotificationWindow LIZ;
    public boolean LIZIZ;

    static {
        new Object() { // from class: X.1Cpy
        };
        C2246741Cpx.LIZ.getClass();
        LIZJ = C2246741Cpx.LIZIZ;
    }

    public static boolean LIZIZ() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        Activity activityLJFF = C2246801Cq3.LJFF();
        if (activityLJFF == null) {
            return false;
        }
        String localClassName = activityLJFF.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.minigame.social.SocialZoomActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.antiAddictionService().LJJJJL() != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0163, code lost:
    
        if (com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl.LIZ().LJI() != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.IMNotificationManager.LIZ(java.lang.String):boolean");
    }

    public final void LIZJ(final NoticePushMessage message) {
        boolean z;
        Long roomId;
        Long roomOwnerId;
        String requestId;
        String liveType;
        String gameId;
        String gameRoomId;
        String functionType;
        InterfaceC2246651Cpo interfaceC2246651Cpo;
        Intrinsics.checkNotNullParameter(message, "message");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getXrtcAwemeService().isInAvCall() || LIZIZ() || platformAbility.getLive().isAudienceLinkEngineOn()) {
            return;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        Activity activityLJFF = C2246801Cq3.LJFF();
        String functionType2 = null;
        if (activityLJFF != null) {
            String localClassName = activityLJFF.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.bytedance.android.formatimpl.enterroom.FormatPlayActivity", false, 2, (Object) null)) {
                return;
            }
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return;
        }
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zLJIIL = C1865790yXm.LJIIL();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!TextUtils.equals(activityLJ.getLocalClassName(), "live.LiveBroadcastActivity") && !TextUtils.equals(activityLJ.getLocalClassName(), "live.LiveBgBroadcastActivity") && !TextUtils.equals(activityLJ.getLocalClassName(), "live.TransparentLiveBroadcastActivity")) {
            z = false;
        } else {
            z = true;
        }
        booleanRef.element = z;
        platformAbility.getLive().LJJIFFI(activityLJ, new ALambdaS888S0100000_4(booleanRef, 298));
        if (!zIsTeenModeON && !zLJIIL && !booleanRef.element) {
            AbstractC2246591Cpi abstractC2246591CpiLIZJ = NotificationManager.LIZJ();
            if (Intrinsics.areEqual(platformAbility.getRelation().LIZ(abstractC2246591CpiLIZJ), Boolean.TRUE) && abstractC2246591CpiLIZJ != null && abstractC2246591CpiLIZJ.b) {
                WeakReference<InterfaceC2246651Cpo> weakReference = NotificationManager.LIZ;
                if (weakReference != null && (interfaceC2246651Cpo = weakReference.get()) != null) {
                    interfaceC2246651Cpo.LIZ(null, true);
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "IMNotificationManager_onGetDirectInviteMessage");
                transmitHandler.postDelayed(new Runnable() { // from class: X.1Cp6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ(message);
                    }
                }, 500L);
                return;
            }
            AbstractC2246591Cpi abstractC2246591CpiLJJZ = platformAbility.getRelation().LJJZ(activityLJ, message);
            if (abstractC2246591CpiLJJZ != null) {
                IMProxy.get().getInnerPushService().LJJIJIL(abstractC2246591CpiLJJZ);
            }
            String queryParameter = Uri.parse(message.getOpenUrl()).getQueryParameter("from_user_type");
            new C1854550yFe();
            NoticePushExtra extra = message.getExtra();
            if (extra != null) {
                roomId = extra.getRoomId();
            } else {
                roomId = null;
            }
            String strValueOf = String.valueOf(roomId);
            NoticePushExtra extra2 = message.getExtra();
            if (extra2 != null) {
                roomOwnerId = extra2.getRoomOwnerId();
            } else {
                roomOwnerId = null;
            }
            String strValueOf2 = String.valueOf(roomOwnerId);
            String fromUid = message.getFromUid();
            NoticePushExtra extra3 = message.getExtra();
            if (extra3 != null) {
                requestId = extra3.getRequestId();
            } else {
                requestId = null;
            }
            NoticePushExtra extra4 = message.getExtra();
            if (extra4 != null) {
                liveType = extra4.getLiveType();
            } else {
                liveType = null;
            }
            NoticePushExtra extra5 = message.getExtra();
            if (extra5 != null) {
                functionType2 = extra5.getFunctionType();
            }
            C1854550yFe.LJIIIZ("interact_invite", "interact_invite", strValueOf, strValueOf2, fromUid, requestId, liveType, functionType2, queryParameter);
            new C1854550yFe();
            NoticePushExtra extra6 = message.getExtra();
            String str = "";
            if (extra6 == null || (gameId = extra6.getGameId()) == null) {
                gameId = "";
            }
            NoticePushExtra extra7 = message.getExtra();
            if (extra7 == null || (gameRoomId = extra7.getGameRoomId()) == null) {
                gameRoomId = "";
            }
            String fromUid2 = message.getFromUid();
            NoticePushExtra extra8 = message.getExtra();
            if (extra8 != null && (functionType = extra8.getFunctionType()) != null) {
                str = functionType;
            }
            HashMap map = new HashMap();
            map.put("mp_id", gameId);
            map.put("room_id", gameRoomId);
            map.put("action_type", "show");
            map.put("from_user_id", fromUid2);
            map.put("invitation_type", str);
            C1866710yZG.LJFF("inner_calling_push", map);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    public final void LIZLLL(String pushType, String pushSource) {
        NotificationWindow notificationWindow;
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        Intrinsics.checkNotNullParameter(pushSource, "pushSource");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            int i = 0;
            if (InnerPushService.createIInnerPushServicebyMonsterPlugin(false).isInnerPushShowing() || NotificationManager.LIZLLL(false) || ((notificationWindow = this.LIZ) != null && notificationWindow.a)) {
                Task.delay(5000L).continueWith(new AContinuationS27S2100000_48(this, pushType, pushSource, 0), Task.UI_THREAD_EXECUTOR);
            } else {
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (proxy != null && proxy.getLiveProxy() != null && HomepageComplexServiceImpl.LIZ().LJI() && "hotvideo_push".equals(pushType)) {
                    i = 3;
                } else {
                    IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
                    if (proxy2 != null && proxy2.getLiveProxy() != null && HomepageComplexServiceImpl.LIZ().LJI() && "live_video_preview".equals(pushType)) {
                        i = 4;
                    } else {
                        IIMMainProxy proxy3 = C1754270vdu.LIZ().getProxy();
                        if ((proxy3 != null && proxy3.getLiveProxy() != null && HomepageComplexServiceImpl.LIZ().LJI()) || "business_reservation".equals(pushType)) {
                            i = 2;
                        } else {
                            IIMMainProxy proxy4 = C1754270vdu.LIZ().getProxy();
                            if (proxy4 == null || proxy4.getLiveProxy() == null || !HomepageComplexServiceImpl.LIZ().LJI()) {
                                i = 1;
                            }
                        }
                    }
                }
                C1836630xmk.LIZ.fetchRecommendAnchor(i).continueWith(new AContinuationS27S2100000_48(this, pushSource, pushType, 1), Task.UI_THREAD_EXECUTOR);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void LJ(final LivePushMessage livePushMessage, final String pushType, final String pushSource) {
        int i;
        String strLIZ;
        String str;
        String vsEpisodeStage;
        if (!TextUtils.isEmpty(livePushMessage.getNickname()) && !TextUtils.isEmpty(livePushMessage.getText())) {
            String str2 = "old";
            if (LIZ(pushType)) {
                Intrinsics.checkNotNullParameter(pushType, "pushType");
                Intrinsics.checkNotNullParameter(pushSource, "pushSource");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("push type: ");
                sb.append(pushType);
                String info = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(info, "info");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("show success: ");
                sb2.append(info);
                IMLog.i("LivePushTracer", StringBuilderCache.release(sb2));
                if (!TextUtils.isEmpty(livePushMessage.getSchema())) {
                    NotificationContentBuilder.LIZJ.getValue().getClass();
                    if (TextUtils.equals(pushType, "hotvideo_push")) {
                        i = 14;
                    } else if (TextUtils.equals(pushType, "live_video_preview")) {
                        i = 16;
                    } else {
                        i = 4;
                    }
                    String nickname = livePushMessage.getNickname();
                    String nickname2 = livePushMessage.getNickname();
                    String text = livePushMessage.getText();
                    UrlModel avatar = livePushMessage.getAvatar();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(livePushMessage.getSchema());
                    sb3.append("&request_page=");
                    LIZJ.getClass();
                    InterfaceC1866230yYU liveProxy = C1754270vdu.LIZ().getProxy().getLiveProxy();
                    String strLIZ2 = null;
                    if (liveProxy != null) {
                        strLIZ = ((C2246721Cpv) liveProxy).LIZ();
                    } else {
                        strLIZ = null;
                    }
                    sb3.append(strLIZ);
                    sb3.append("&anchor_type=");
                    if (livePushMessage.getAnchorType() != 0) {
                        str = "new";
                    } else {
                        str = "old";
                    }
                    sb3.append(str);
                    String strRelease = StringBuilderCache.release(sb3);
                    long anchorId = livePushMessage.getAnchorId();
                    int anchorType = livePushMessage.getAnchorType();
                    FormatExtra formatExtra = livePushMessage.getFormatExtra();
                    if (formatExtra != null) {
                        vsEpisodeStage = formatExtra.getVsEpisodeStage();
                    } else {
                        vsEpisodeStage = null;
                    }
                    NotificationContent notificationContent = new NotificationContent(i, null, null, null, null, null, null, avatar, null, nickname2, nickname, null, text, null, strRelease, Long.valueOf(anchorId), Integer.valueOf(anchorType), false, null, 0, null, "", null, "", "", 0, null, null, null, Boolean.FALSE, Boolean.FALSE, true, null, false, 0, Boolean.TRUE, vsEpisodeStage, null, -1L, null);
                    this.LIZ = null;
                    NotificationWindow notificationWindow = new NotificationWindow();
                    notificationWindow.show(notificationContent);
                    long anchorId2 = livePushMessage.getAnchorId();
                    long roomId = livePushMessage.getRoomId();
                    InterfaceC1866230yYU liveProxy2 = C1754270vdu.LIZ().getProxy().getLiveProxy();
                    if (liveProxy2 != null) {
                        strLIZ2 = ((C2246721Cpv) liveProxy2).LIZ();
                    }
                    int anchorType2 = livePushMessage.getAnchorType();
                    String requestId = livePushMessage.getRequestId();
                    String logPb = livePushMessage.getLogPb();
                    int liveType = livePushMessage.getLiveType();
                    FormatExtra formatExtra2 = livePushMessage.getFormatExtra();
                    String schema = livePushMessage.getSchema();
                    HashMap map = new HashMap();
                    map.put("enter_from_merge", "inner_push");
                    map.put("enter_method", "inner_push");
                    if (liveType == 1) {
                        map.put("author_id", String.valueOf(anchorId2));
                    } else {
                        map.put("anchor_id", String.valueOf(anchorId2));
                    }
                    map.put("room_id", String.valueOf(roomId));
                    map.put("request_page", strLIZ2);
                    if (anchorType2 != 0) {
                        str2 = "new";
                    }
                    map.put("anchor_type", str2);
                    map.put("action_type", "click");
                    map.put("request_id", requestId);
                    map.put("log_pb", logPb);
                    String queryParameter = Uri.parse(schema).buildUpon().build().getQueryParameter("extra_params");
                    queryParameter.toString();
                    HashMap map2 = new HashMap();
                    if (!StringUtils.isEmpty(queryParameter)) {
                        try {
                            JSONObject jSONObject = new JSONObject(queryParameter);
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String strOptString = jSONObject.optString(next);
                                if (!StringUtils.isEmpty(next) && !StringUtils.isEmpty(strOptString)) {
                                    map2.put(next, strOptString);
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Logger", "logInnerPushLiveShow", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    map.putAll(map2);
                    if (!TextUtils.isEmpty(pushType)) {
                        map.put("push_type", pushType);
                    }
                    if (!TextUtils.isEmpty(pushSource)) {
                        map.put("push_source", pushSource);
                    }
                    try {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
                        if (mapCreateReportParams.isEmpty()) {
                            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", PageFinder.via(ActivityStack.getTopActivity()));
                        }
                        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (key != null && value != null) {
                                map.put(key, value.toString());
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.Logger", "logInnerPushLiveShow", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    String str3 = "livesdk_live_show";
                    if (liveType == 1) {
                        if (formatExtra2 != null) {
                            map.put("vs_episode_id", String.valueOf(formatExtra2.getVsEpisodeId()));
                            map.put("vs_season_id", String.valueOf(formatExtra2.getVsSeasonId()));
                            map.put("vs_episode_stage", formatExtra2.getVsEpisodeStage());
                            map.put("vs_is_portrait_content", String.valueOf(formatExtra2.getVsIsPortraitContent()));
                        }
                        map.put("is_vs", ProfileManager.VERSION);
                        if (!formatExtra2.getVsIsNew()) {
                            str3 = "vs_livesdk_live_show";
                        }
                        C1866710yZG.LJFF(str3, map);
                    } else {
                        C1866710yZG.LJFF("livesdk_live_show", map);
                    }
                    this.LIZ = notificationWindow;
                    return;
                }
                return;
            }
            if (this.LIZIZ) {
                this.LIZIZ = false;
                Task.delay(5000L).continueWith(new Continuation() { // from class: X.1Cpu
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        this.a.LJ(livePushMessage, pushType, pushSource);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            long anchorId3 = livePushMessage.getAnchorId();
            long roomId2 = livePushMessage.getRoomId();
            int anchorType3 = livePushMessage.getAnchorType();
            HashMap map3 = new HashMap();
            map3.put("enter_from_merge", "inner_push");
            map3.put("enter_method", "inner_push");
            map3.put("anchor_id", String.valueOf(anchorId3));
            map3.put("room_id", String.valueOf(roomId2));
            if (anchorType3 != 0) {
                str2 = "new";
            }
            map3.put("anchor_type", str2);
            C1866710yZG.LJFF("livesdk_live_push_abandon", map3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("push type: ");
            sb4.append(pushType);
            String info2 = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullParameter(info2, "info");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("show fail: ");
            sb5.append(info2);
            IMLog.i("LivePushTracer", StringBuilderCache.release(sb5));
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("nickname is ");
        sb6.append(livePushMessage.getNickname());
        sb6.append(", text is ");
        sb6.append(livePushMessage.getText());
        String info3 = StringBuilderCache.release(sb6);
        Intrinsics.checkNotNullParameter(info3, "info");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("message check error for ");
        sb7.append(info3);
        IMLog.i("LivePushTracer", StringBuilderCache.release(sb7));
    }
}
