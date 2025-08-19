package com.bytedance.android.xr.business.helper;

import X.C1817110xHG;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.C19590911e4;
import X.InterfaceC1813980xCD;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.awemepaas_adapt.DefaultIMXrtcFlavorService;
import com.bytedance.android.xr.awemepaas_adapt.IIMXrtcFlavorService;
import com.bytedance.android.xr.business.ab.XrBackgroundPushOpt;
import com.bytedance.android.xr.business.helper.XRtcBackgroundIncomingNotificationHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.activity.RequestPermissionActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.awemepushapi.settings.IMHuaweiVoipSetting;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS6S1301000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XRtcBackgroundIncomingNotificationHelper {
    public static NotificationManager LIZ;
    public static boolean LIZIZ;
    public static Integer LIZJ;
    public static Integer LIZLLL;
    public static Integer LJ;

    public static void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/background, cancelNotification with no id, currentShowNotificationId = ");
        sb.append(LIZJ);
        IMLog.i(StringBuilderCache.release(sb));
        LJ();
        Integer num = LIZJ;
        if (num != null) {
            int iIntValue = num.intValue();
            NotificationManager notificationManager = LIZ;
            if (notificationManager != null) {
                notificationManager.cancel(iIntValue);
            }
        }
    }

    public static void LJ() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelNotification, notificationId=");
        sb.append(LIZJ);
        sb.append(", isServiceStarted=");
        sb.append(LIZIZ);
        xrRtcLogger.LJI("XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb));
        if (LIZIZ) {
            Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
            try {
                Class<?> clsLJIIL = XrtcHostInquireServiceImpl.LIZ().LJIIL();
                if (clsLJIIL == null) {
                    return;
                }
                contextSecurity.stopService(new Intent(contextSecurity, clsLJIIL));
                LIZIZ = false;
                if (!XrBackgroundPushOpt.LIZ()) {
                    AVNoticeManager.LJIIIIZZ("stopService");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.xrt3", "lonot2sercla", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(3:36|3|4)|(9:8|(9:10|(0)|34|14|15|(5:19|(4:21|(0)|25|(1:41)(1:30))|24|25|(1:39)(1:38))|23|25|(0)(0))|13|34|14|15|(4:17|19|(0)|24)(0)|25|(0)(0))|12|34|14|15|(0)(0)|25|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046), top: B:34:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046), top: B:34:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046), top: B:34:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            r6 = 1
            java.lang.String r1 = android.os.Build.MODEL     // Catch: java.lang.Throwable -> L29
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = "realme"
            if (r0 != 0) goto L15
            java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L29
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L27
        L15:
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L29
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L29
            java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L29
            boolean r0 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L29
        L27:
            r5 = 1
            goto L2a
        L29:
            r5 = 0
        L2a:
            java.lang.String r1 = android.os.Build.MODEL     // Catch: java.lang.Throwable -> L52
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = "oneplus"
            if (r0 != 0) goto L3e
            java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L52
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L52
            if (r0 != 0) goto L50
        L3e:
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L52
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L52
            if (r0 != 0) goto L52
            java.lang.String r0 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L52
            boolean r0 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L52
        L50:
            r4 = 1
            goto L53
        L52:
            r4 = 0
        L53:
            boolean r3 = X.C0HJN.LIZJ()
            boolean r2 = com.ss.android.ugc.aweme.utils.imm.RomUtils.isHuaweiOrHonor()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "xr/background, isRealMe="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", isOnePlus="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isOppo="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", isHuawei="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r5 != 0) goto L8f
            if (r4 != 0) goto L8f
            if (r3 != 0) goto L8f
            if (r2 != 0) goto L8f
            r6 = 0
        L8f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.helper.XRtcBackgroundIncomingNotificationHelper.LIZIZ():boolean");
    }

    public static final void LIZLLL(int i, Notification notification, Context context, Intent intent, String str) {
        IXrtcSdkService iXrtcSdkServiceLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/background, show notification opt ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        IMLog.i(StringBuilderCache.release(sb));
        if (Build.VERSION.SDK_INT >= 26) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xr/background, show notification opt1, notificationId=");
            sb2.append(i);
            IMLog.i(StringBuilderCache.release(sb2));
            NotificationManager notificationManager = LIZ;
            if (notificationManager != null) {
                notificationManager.notify(i, notification);
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcSdkService.class, false);
            if (serviceFromMap != null) {
                iXrtcSdkServiceLIZ = (IXrtcSdkService) serviceFromMap;
            } else {
                iXrtcSdkServiceLIZ = XrtcSdkServiceImpl.LIZ();
            }
            iXrtcSdkServiceLIZ.LJJIJIIJIL();
        } else {
            IMLog.i("xr/background, show notification opt2");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
        }
        if ((((Number) XrBackgroundPushOpt.LIZ.getValue()).intValue() & 1) == 1) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
            if (xrRoomInfoLIZJ != null) {
                xrRoomInfoLIZJ.LJJJI(new InterfaceC1813980xCD() { // from class: X.0xDi
                    @Override // X.InterfaceC1813980xCD
                    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        RoomState.Companion.getClass();
                        if (C1814930xDk.LIZ(toState) || toState == RoomState.ONTHECALL) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("xr/background, cancelNotification because toState is ");
                            sb3.append(toState);
                            IMLog.i(StringBuilderCache.release(sb3));
                            XRtcBackgroundIncomingNotificationHelper.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1813980xCD
                    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
                    }
                });
            }
        }
    }

    public static void LIZJ(Context context, String roomId, int i, Notification notification, Intent fullScreenIntent, boolean z) {
        IIMXrtcFlavorService iIMXrtcFlavorServiceLIZJ;
        NotificationManager notificationManager;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj;
        XrEvnModel xrEvnModel;
        String str = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(fullScreenIntent, "fullScreenIntent");
        IMLog.i("xr/background, showIncomingCallNotification");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMXrtcFlavorService.class, false);
        if (serviceFromMap != null) {
            iIMXrtcFlavorServiceLIZJ = (IIMXrtcFlavorService) serviceFromMap;
        } else {
            iIMXrtcFlavorServiceLIZJ = DefaultIMXrtcFlavorService.LIZJ();
        }
        iIMXrtcFlavorServiceLIZJ.LIZIZ();
        Boolean boolValueOf = null;
        if (IMHuaweiVoipSetting.getEnable()) {
            if (z) {
                Integer num = LJ;
                if (num != null && i == num.intValue()) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("normal notification ");
                    sb.append(LJ);
                    sb.append(" has shown, so return");
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb), 1);
                    return;
                }
                LIZLLL = Integer.valueOf(i);
            } else {
                Integer num2 = LIZLLL;
                if (num2 != null && i == num2.intValue()) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("voip notification ");
                    sb2.append(LIZLLL);
                    sb2.append(" has shown, so return");
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb2), 1);
                    return;
                }
                LJ = Integer.valueOf(i);
            }
        }
        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("showIncomingCallNotification, start, roomId=");
        sb3.append(roomId);
        sb3.append(",notificationId=");
        sb3.append(i);
        C1822560xQ3.LIZLLL(xrRtcLogger3, null, "XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb3), 1);
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            notificationManager = (NotificationManager) systemService;
        } else {
            notificationManager = null;
        }
        LIZ = notificationManager;
        try {
            Class<?> clsLJIIL = XrtcHostInquireServiceImpl.LIZ().LJIIL();
            if (clsLJIIL != null) {
                Intent intent = new Intent(context, clsLJIIL);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                intent.putExtra("xrtc_notification_id", i);
                intent.putExtra("xrtc_notification_entity", notification);
                LIZJ = Integer.valueOf(i);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("xr/background, showIncomingCallNotification fullscreen, isDeviceSupport=");
                sb4.append(LIZIZ());
                sb4.append(", exp=");
                Lazy lazy = XrBackgroundPushOpt.LIZ;
                if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb4.append(z2);
                sb4.append(", voipSource=");
                sb4.append(z);
                sb4.append(", permission=");
                sb4.append(C19590911e4.LJFF(context));
                sb4.append(", isFs = ");
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
                if (xrRoomInfoLIZJ != null) {
                    boolValueOf = Boolean.valueOf(xrRoomInfoLIZJ.LJJIIJ());
                }
                sb4.append(boolValueOf);
                sb4.append(", isF2 = ");
                XrFeedShareSceneManager.a.getClass();
                sb4.append(XrFeedShareSceneManager.LJIILLIIL());
                IMLog.i(StringBuilderCache.release(sb4));
                if (LIZIZ() && C19590911e4.LJFF(context) && !z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (Build.VERSION.SDK_INT < 29) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 && (z4 || z3)) {
                    IMLog.i("xr/background, showIncomingCallNotification fullscreen");
                    XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(roomId);
                    if (xrRoomInfoLIZJ2 != null && (xrEvnModel = xrRoomInfoLIZJ2.LJI) != null) {
                        xrEvnModel.setForbidAutoAccept(true);
                    }
                    Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
                    if (currentActivity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, fullScreenIntent);
                    }
                    String str2 = C1817500xHt.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("enter_from", "full");
                    C1817500xHt.LJJIIZI("xr_av_call_background_enter_full_screen", jSONObject);
                    final ALambdaS6S1301000_36 aLambdaS6S1301000_36 = new ALambdaS6S1301000_36(i, notification, context, intent, roomId, 0);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "XRtcBackgroundIncomingNotificationHelper_activityLaunchChecked");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0x8E
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Activity currentActivity2 = XQContextImpl.LJIIIIZZ().getCurrentActivity();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("xr/background, activityLaunchChecked topActivity is ");
                            sb5.append(currentActivity2);
                            IMLog.i(StringBuilderCache.release(sb5));
                            if (currentActivity2 != null && !(currentActivity2 instanceof XrAvCallActivity) && !(currentActivity2 instanceof RequestPermissionActivity)) {
                                aLambdaS6S1301000_36.invoke();
                            }
                        }
                    }, 2000L);
                } else {
                    IMLog.i("xr/background, showIncomingCallNotification notify");
                    LIZLLL(i, notification, context, intent, roomId);
                    String str3 = C1817500xHt.LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("enter_from", "notify");
                    C1817500xHt.LJJIIZI("xr_av_call_background_enter_full_screen", jSONObject2);
                }
                String str4 = C1817500xHt.LIZ;
                JSONObject jSONObject3 = new JSONObject();
                if (!z) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                jSONObject3.put("is_voip", obj);
                if (!C19590911e4.LJFF(context)) {
                    str = "0";
                }
                jSONObject3.put("has_overlay_permission", str);
                C1817500xHt.LJJIIZI("xr_av_call_outer_push_show", jSONObject3);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("showIncomingCallNotification: getCustomView, start service, cost=");
                sb5.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb5.append(" ms, isForeground = ");
                sb5.append(XQContextImpl.LJIIIIZZ().isAppForeground());
                C1822560xQ3.LIZLLL(xrRtcLogger3, null, "XRtcBackgroundIncomingNotificationHelper", StringBuilderCache.release(sb5), 1);
                LIZIZ = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.xrt3", "lonot2sercla", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
