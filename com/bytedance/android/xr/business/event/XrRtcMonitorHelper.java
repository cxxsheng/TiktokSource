package com.bytedance.android.xr.business.event;

import X.C1812620xA1;
import X.C1817510xHu;
import X.C1817720xIF;
import X.C1825070xU6;
import X.InterfaceC1817310xHa;
import X.InterfaceC1818630xJi;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.event.interceptor.XrtcCommonParamInterceptor;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.event.XrBizType;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.utils.XrApiUtilsKt;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.business.XRSceneEnv$XRScene;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrRtcMonitorHelper {
    public static final XrRtcMonitorHelper LIZ = new XrRtcMonitorHelper();
    public static final Map<Integer, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(2100, "/im/voip/call/keepalive"), TuplesKt.to(2200, "/im/voip/call/ack"), TuplesKt.to(1203, "/im/voip/patch/v3"));
    public static final List<InterfaceC1818630xJi> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1818630xJi[]{new InterfaceC1818630xJi() { // from class: X.0xDg
        /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r7
          0x002c: PHI (r7v1 com.bytedance.android.xr.group.room.XrRoomInfo) = (r7v0 com.bytedance.android.xr.group.room.XrRoomInfo), (r7v2 com.bytedance.android.xr.group.room.XrRoomInfo) binds: [B:6:0x0022, B:8:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.InterfaceC1818630xJi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(java.lang.String r5, org.json.JSONObject r6, com.bytedance.android.xr.group.room.XrRoomInfo r7) throws org.json.JSONException {
            /*
                r4 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "params"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r1 = "video_call_dev"
                r0 = 0
                boolean r0 = kotlin.text.StringsKt.startsWith(r5, r1, r0)
                if (r0 == 0) goto L57
                java.lang.String r0 = "room_id"
                java.lang.String r1 = r6.optString(r0)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                int r0 = r1.length()
                if (r0 <= 0) goto L36
                if (r7 != 0) goto L2c
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
                com.bytedance.android.xr.group.room.XrRoomInfo r7 = X.C1817110xHG.LIZJ(r1)
                if (r7 == 0) goto L36
            L2c:
                com.bytedance.android.xr.business.model.XrEvnModel r0 = r7.LJI
                if (r0 == 0) goto L36
                java.lang.String r1 = r0.getSessionId()
                if (r1 != 0) goto L38
            L36:
                java.lang.String r1 = ""
            L38:
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                if (r0 == 0) goto L4c
                X.0xHu r0 = X.C1817510xHu.LIZ
                com.bytedance.android.xr.group.room.XrRoomInfo r0 = X.C1817510xHu.LIZJ()
                if (r0 == 0) goto L4c
                com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI
                java.lang.String r1 = r0.getSessionId()
            L4c:
                int r0 = r1.length()
                if (r0 <= 0) goto L58
                java.lang.String r0 = "session_id"
                r6.put(r0, r1)
            L57:
                return
            L58:
                com.bytedance.android.xr.log.XrRtcLogger r0 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "XrtcSessionIdInterceptor, miss sessionId, key="
                r1.append(r0)
                r1.append(r5)
                java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r2 = "XrtcSessionIdInterceptor"
                com.bytedance.android.xr.log.XrRtcLogger r1 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
                java.lang.String r0 = ""
                r1.LIZLLL(r2, r3, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1814890xDg.LIZ(java.lang.String, org.json.JSONObject, com.bytedance.android.xr.group.room.XrRoomInfo):void");
        }
    }, new XrtcCommonParamInterceptor()});
    public static long LIZLLL;
    public static boolean LJ;

    public static String LJIIIIZZ(boolean z) {
        return z ? "caller" : "callee";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AbandonShowOccupyReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AbandonShowOccupyReason[] $VALUES;
        public static final AbandonShowOccupyReason CANCEL_BY_CALL_EACH_OTHER;
        public static final AbandonShowOccupyReason DENY_VOIP_PERMISSION;
        public static final AbandonShowOccupyReason EXIT_LIVE_FAIL;
        public static final AbandonShowOccupyReason IN_APP_PUSH_ALREADY_SHOW;
        public static final AbandonShowOccupyReason LIVE_FEED_SHARE;
        public static final AbandonShowOccupyReason LIVE_HOST;
        public static final AbandonShowOccupyReason LIVE_WATCH;
        public static final AbandonShowOccupyReason NOTIFICATION_BLOCK_POLICY;
        public static final AbandonShowOccupyReason PULL_SERVER_ERROR;
        public static final AbandonShowOccupyReason SYSTEM_CALL;
        public static final AbandonShowOccupyReason TEEN_MODE_ON;
        public static final AbandonShowOccupyReason TRY_SEND_IN_APP_PUSH_REQUEST_IN_LIVE_SCENE;
        public static final AbandonShowOccupyReason USER_INFO_ERROR;
        public static final AbandonShowOccupyReason USER_INFO_NOT_VALID;
        public static final AbandonShowOccupyReason VOIP_BACKGROUND_NOTIFICATION_PERMISSION;
        public static final AbandonShowOccupyReason VOIP_CALL;
        public static final AbandonShowOccupyReason VOIP_STATE_NEED_NO_RING;
        public final String value;

        public static EnumEntries<AbandonShowOccupyReason> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static AbandonShowOccupyReason[] values() {
            return (AbandonShowOccupyReason[]) $VALUES.clone();
        }

        static {
            AbandonShowOccupyReason abandonShowOccupyReason = new AbandonShowOccupyReason("LIVE_HOST", 0, "live_host");
            LIVE_HOST = abandonShowOccupyReason;
            AbandonShowOccupyReason abandonShowOccupyReason2 = new AbandonShowOccupyReason("LIVE_WATCH", 1, "live_watcher");
            LIVE_WATCH = abandonShowOccupyReason2;
            AbandonShowOccupyReason abandonShowOccupyReason3 = new AbandonShowOccupyReason("LIVE_FEED_SHARE", 2, "live_feed_share");
            LIVE_FEED_SHARE = abandonShowOccupyReason3;
            AbandonShowOccupyReason abandonShowOccupyReason4 = new AbandonShowOccupyReason("EXIT_LIVE_FAIL", 3, "exit_live_fail");
            EXIT_LIVE_FAIL = abandonShowOccupyReason4;
            AbandonShowOccupyReason abandonShowOccupyReason5 = new AbandonShowOccupyReason("VOIP_CALL", 4, "voip_call");
            VOIP_CALL = abandonShowOccupyReason5;
            AbandonShowOccupyReason abandonShowOccupyReason6 = new AbandonShowOccupyReason("VOIP_STATE_NEED_NO_RING", 5, "voip_state_need_no_ring");
            VOIP_STATE_NEED_NO_RING = abandonShowOccupyReason6;
            AbandonShowOccupyReason abandonShowOccupyReason7 = new AbandonShowOccupyReason("VOIP_BACKGROUND_NOTIFICATION_PERMISSION", 6, "voip_background_notification_permission");
            VOIP_BACKGROUND_NOTIFICATION_PERMISSION = abandonShowOccupyReason7;
            AbandonShowOccupyReason abandonShowOccupyReason8 = new AbandonShowOccupyReason("SYSTEM_CALL", 7, "system_call");
            SYSTEM_CALL = abandonShowOccupyReason8;
            AbandonShowOccupyReason abandonShowOccupyReason9 = new AbandonShowOccupyReason("USER_INFO_ERROR", 8, "user_info_error");
            USER_INFO_ERROR = abandonShowOccupyReason9;
            AbandonShowOccupyReason abandonShowOccupyReason10 = new AbandonShowOccupyReason("USER_INFO_NOT_VALID", 9, "user_info_not_valid");
            USER_INFO_NOT_VALID = abandonShowOccupyReason10;
            AbandonShowOccupyReason abandonShowOccupyReason11 = new AbandonShowOccupyReason("TEEN_MODE_ON", 10, "teen_mode_on");
            TEEN_MODE_ON = abandonShowOccupyReason11;
            AbandonShowOccupyReason abandonShowOccupyReason12 = new AbandonShowOccupyReason("DENY_VOIP_PERMISSION", 11, "deny_voip_permission");
            DENY_VOIP_PERMISSION = abandonShowOccupyReason12;
            AbandonShowOccupyReason abandonShowOccupyReason13 = new AbandonShowOccupyReason("PULL_SERVER_ERROR", 12, "pull_server_error");
            PULL_SERVER_ERROR = abandonShowOccupyReason13;
            AbandonShowOccupyReason abandonShowOccupyReason14 = new AbandonShowOccupyReason("CANCEL_BY_CALL_EACH_OTHER", 13, "cancel_by_call_each_other");
            CANCEL_BY_CALL_EACH_OTHER = abandonShowOccupyReason14;
            AbandonShowOccupyReason abandonShowOccupyReason15 = new AbandonShowOccupyReason("IN_APP_PUSH_ALREADY_SHOW", 14, "in_app_push_already_show");
            IN_APP_PUSH_ALREADY_SHOW = abandonShowOccupyReason15;
            AbandonShowOccupyReason abandonShowOccupyReason16 = new AbandonShowOccupyReason("NOTIFICATION_BLOCK_POLICY", 15, "notification_block_policy");
            NOTIFICATION_BLOCK_POLICY = abandonShowOccupyReason16;
            AbandonShowOccupyReason abandonShowOccupyReason17 = new AbandonShowOccupyReason("TRY_SEND_IN_APP_PUSH_REQUEST_IN_LIVE_SCENE", 16, "try_send_in_app_push_in_live_scene");
            TRY_SEND_IN_APP_PUSH_REQUEST_IN_LIVE_SCENE = abandonShowOccupyReason17;
            AbandonShowOccupyReason[] abandonShowOccupyReasonArr = {abandonShowOccupyReason, abandonShowOccupyReason2, abandonShowOccupyReason3, abandonShowOccupyReason4, abandonShowOccupyReason5, abandonShowOccupyReason6, abandonShowOccupyReason7, abandonShowOccupyReason8, abandonShowOccupyReason9, abandonShowOccupyReason10, abandonShowOccupyReason11, abandonShowOccupyReason12, abandonShowOccupyReason13, abandonShowOccupyReason14, abandonShowOccupyReason15, abandonShowOccupyReason16, abandonShowOccupyReason17};
            $VALUES = abandonShowOccupyReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(abandonShowOccupyReasonArr);
        }

        public static AbandonShowOccupyReason valueOf(String str) {
            return (AbandonShowOccupyReason) Enum.valueOf(AbandonShowOccupyReason.class, str);
        }

        public AbandonShowOccupyReason(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ErrorCategory {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorCategory[] $VALUES;
        public static final ErrorCategory LiveCore;
        public static final ErrorCategory RTC;
        public final String value;

        public static EnumEntries<ErrorCategory> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ErrorCategory[] values() {
            return (ErrorCategory[]) $VALUES.clone();
        }

        static {
            ErrorCategory errorCategory = new ErrorCategory("RTC", 0, "rtc");
            RTC = errorCategory;
            ErrorCategory errorCategory2 = new ErrorCategory("LiveCore", 1, "live_core");
            LiveCore = errorCategory2;
            ErrorCategory[] errorCategoryArr = {errorCategory, errorCategory2};
            $VALUES = errorCategoryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorCategoryArr);
        }

        public static ErrorCategory valueOf(String str) {
            return (ErrorCategory) Enum.valueOf(ErrorCategory.class, str);
        }

        public ErrorCategory(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static String LIZ() {
        if (XQContextImpl.LJIIIIZZ().isAppForeground()) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static String LIZJ() {
        Lazy lazy = RoomInfoUtils.LIZ;
        if (RoomInfoUtils.LJ()) {
            return "live_watching";
        }
        if (XrEnvImpl.LIZ.detectCurrentScene(ActivityStack.getValidTopActivity()) == XRSceneEnv$XRScene.DY_LIVE_ANCHOR) {
            return "live_host";
        }
        return null;
    }

    public static String LJIIIZ() {
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        C1812620xA1.LIZ().getClass();
        if (SystemInteractManager.LJ()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static void LJJJJIZL() {
        LIZLLL = SystemClock.elapsedRealtime();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCallButtonClick callButtonClickTime = ");
        sb.append(LIZLLL);
        xrRtcLogger.LIZJ("XrRtcLogger", StringBuilderCache.release(sb));
    }

    public static String LJIIJ(Boolean bool) {
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJJJJJL(String str) {
        if (str != null && str.length() != 0) {
            if (str.length() > 1500) {
                String strSubstring = str.substring(0, 1500);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return str;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.bytedance.android.xr.statemachine.RoomState r2) {
        /*
            if (r2 == 0) goto L21
            int[] r1 = X.C1817720xIF.LIZIZ
            int r0 = r2.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L2c
            r0 = 2
            if (r1 == r0) goto L29
            r0 = 3
            if (r1 == r0) goto L26
            r0 = 4
            if (r1 == r0) goto L23
            if (r2 == 0) goto L21
            java.lang.String r0 = r2.getValue()
        L1c:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L21:
            r0 = 0
            goto L1c
        L23:
            java.lang.String r0 = "40000"
            return r0
        L26:
            java.lang.String r0 = "10000"
            return r0
        L29:
            java.lang.String r0 = "30000"
            return r0
        L2c:
            java.lang.String r0 = "20000"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZIZ(com.bytedance.android.xr.statemachine.RoomState):java.lang.String");
    }

    public static int LJFF(RingMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C1817720xIF.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i != 3) {
                if (i == 4) {
                    return 3;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 2;
        }
        return 1000;
    }

    public static String LJI(Integer num) {
        int value = CallType.Call_TYPE_1V1.getValue();
        if (num != null && num.intValue() == value) {
            return "personal";
        }
        int value2 = CallType.Call_TYPE_MULT.getValue();
        if (num != null && num.intValue() == value2) {
            return "group";
        }
        return "unknown";
    }

    public static String LJII(InterfaceC1817310xHa interfaceC1817310xHa) {
        if (interfaceC1817310xHa == null) {
            return null;
        }
        if (interfaceC1817310xHa.getVoipType() == VoipType.VOIP_TYPE_VIDEO) {
            if (interfaceC1817310xHa.isRoomInitCameraOff()) {
                return "new_audio";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        if (interfaceC1817310xHa.getVoipType() != VoipType.VOIP_TYPE_AUDIO) {
            return null;
        }
        return "audio";
    }

    public static void LJIL(String str) throws JSONException {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Scene.SCENE_SERVICE, "key_scene_activity_create");
            String strLJJJJJL = LJJJJJL(str);
            if (strLJJJJJL != null) {
                jSONObject.put("stack_trace", strLJJJJJL);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1excsta4", "org/json/JSONException", ProfileManager.VERSION);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_exception_stack", jSONObject, null, null);
    }

    public static void LJJIZ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("activity_source", 1);
            jSONObject3.put("activity_source", 1);
            jSONObject.put("invalid_param_type", i);
            jSONObject3.put("invalid_param_type", i);
            C1825070xU6.LIZ().LIZLLL("video_call_dev_create_activity_invalid_params", jSONObject, jSONObject2, jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "moinv4parinacoc", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(e, "xrtc_monitorInvalidParamInActivityOnCreate caught exception");
        }
    }

    public static void LJJJJI(Integer num) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (num != null) {
            try {
                jSONObject.put("scene_type", num.intValue());
                jSONObject3.put("scene_type", num.intValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "moxrtinscety", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere(e, "xrtc_monitorXrtcInitSceneType caught exception");
                return;
            }
        }
        C1825070xU6.LIZ().LIZLLL("video_call_dev_init_scene", jSONObject, jSONObject2, jSONObject3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r3) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r1 = X.C1817110xHG.LIZJ(r3)
            r3 = 0
            if (r1 == 0) goto L27
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r1.LJI
            if (r0 == 0) goto L27
            java.lang.String r2 = r0.getEnterMethodForFeed()
        L11:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r1.LIZJ
            if (r0 == 0) goto L2d
            java.lang.Integer r0 = r0.getServerRoomType()
            if (r0 == 0) goto L2b
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            boolean r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.l
            if (r0 == 0) goto L2b
            java.lang.String r2 = "call_mini"
        L26:
            return r2
        L27:
            r2 = r3
            if (r1 == 0) goto L35
            goto L11
        L2b:
            if (r1 == 0) goto L35
        L2d:
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r1.LJI
            if (r0 == 0) goto L35
            java.lang.String r3 = r0.getEnterFrom()
        L35:
            java.lang.String r1 = "others_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L3e
            return r1
        L3e:
            if (r2 != 0) goto L26
            java.lang.String r2 = "share_panel"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJ(java.lang.String):java.lang.String");
    }

    public static int LIZLLL(RoomRole role, XrEvnModel envModel) {
        long clickAcceptTime;
        long jElapsedRealtime;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(envModel, "envModel");
        int i = C1817720xIF.LIZJ[role.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                clickAcceptTime = envModel.getStartAcceptTime();
                if (clickAcceptTime > 0) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            clickAcceptTime = envModel.getClickAcceptTime();
            if (clickAcceptTime > 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } else {
                return 0;
            }
        }
        return (int) (jElapsedRealtime - clickAcceptTime);
    }

    public static String LJIIJJI(RoomRole roomRole, RoomUpdateReason roomUpdateReason) {
        if (roomRole == RoomRole.JOINER) {
            return "join";
        }
        if (roomRole == RoomRole.CALLER) {
            return "caller";
        }
        if (roomUpdateReason == RoomUpdateReason.PUSH) {
            return "push";
        }
        if (roomUpdateReason == RoomUpdateReason.PULL) {
            return "pull";
        }
        if (roomUpdateReason != RoomUpdateReason.LOGIN_SUCCESS && roomUpdateReason != RoomUpdateReason.PULL_COLD_START) {
            if (roomUpdateReason == RoomUpdateReason.PULL_RECONNECT) {
                return "pull_reconnect";
            }
            if (roomUpdateReason == RoomUpdateReason.IM_CMD) {
                return "im_cmd";
            }
            return "ws";
        }
        return "pull_cold_start";
    }

    public static void LJIILLIIL(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("phone_state", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lphocale", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("call_state", str2);
        LJJJI("video_call_dev_phone_call", jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJJJ(Integer num, Integer num2) {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        synchronized (xrRtcMonitorHelper) {
            if (num != null) {
                try {
                    jSONObject.put("action", num.intValue());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "morinplaact", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionMonitor.ensureNotReachHere(e, "xrtc_monitorVideoCallDevRingPlayerAction caught exception");
                }
            }
            if (num2 != null) {
                jSONObject.put(Scene.SCENE_SERVICE, num2.intValue());
            }
            C1825070xU6.LIZ().LIZLLL("video_call_dev_ring_player_action", jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void LJJJJJ(JSONObject jSONObject, TraceInfo traceInfo) throws JSONException {
        jSONObject.put("create_time", traceInfo.getCreate_time());
        Map<String, Long> durations = traceInfo.getDurations();
        if (durations != null) {
            for (Map.Entry<String, Long> entry : durations.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().longValue());
            }
        }
        Map<String, String> extra_info = traceInfo.getExtra_info();
        if (extra_info != null) {
            for (Map.Entry<String, String> entry2 : extra_info.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
        }
    }

    public static void LJJIJLIJ(XrRoomInfo roomInfo, Long l) throws JSONException {
        Integer callType;
        InitState initState;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        if (!LJ && LIZLLL > 0) {
            LJ = true;
            String strLJII = LJII(roomInfo.LIZJ);
            ServerRoom serverRoom = roomInfo.LIZJ;
            Integer numValueOf = null;
            if (serverRoom != null) {
                callType = serverRoom.getCallType();
            } else {
                callType = null;
            }
            String strLJI = LJI(callType);
            String enterFrom = roomInfo.LJI.getEnterFrom();
            ServerRoom serverRoom2 = roomInfo.LIZJ;
            if (serverRoom2 != null && (initState = serverRoom2.getInitState()) != null) {
                numValueOf = Integer.valueOf(initState.getEntrance_type());
            }
            if (strLJII != null) {
                try {
                    jSONObject.put("rtc_media_type", strLJII);
                    jSONObject2.put("rtc_media_type", strLJII);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicalvdis1", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            jSONObject.put("chat_type", strLJI);
            jSONObject2.put("chat_type", strLJI);
            if (l != null) {
                long jLongValue = l.longValue() - LIZLLL;
                jSONObject.put("duration", jLongValue);
                jSONObject2.put("duration", jLongValue);
            }
            jSONObject.put("cached", 0);
            jSONObject2.put("cached", 0);
            if (enterFrom != null) {
                jSONObject.put("enter_from", enterFrom);
            }
            if (numValueOf != null) {
                jSONObject.put("entrance_type", numValueOf.intValue());
            }
            xrRtcMonitorHelper.getClass();
            LJJJI("video_call_view_display", jSONObject, jSONObject2, null);
        }
    }

    public static void LJJJJ(String str, Integer num, Integer num2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (num != null) {
            try {
                jSONObject.put("result", num.intValue());
                jSONObject3.put("result", num.intValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "moxrpre33xmres", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere(e, "xrtc_monitorXrPrecompileXmlResult caught exception");
                return;
            }
        }
        if (num2 != null) {
            jSONObject.put("scene_type", num2.intValue());
            jSONObject3.put("scene_type", num2.intValue());
        }
        if (str != null) {
            jSONObject3.put("layout_id", str);
        }
        C1825070xU6.LIZ().LIZLLL("video_call_dev_precompile_xml_to_view", jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJIILIIL(String str, String str2, String str3, int i) throws JSONException {
        JSONObject params;
        JSONObject category;
        JSONObject metric = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 16) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 32) != 0) {
            metric = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lcalsec1exc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("exception_type", str2);
        }
        if (str3 != null) {
            params.put(MiPushMessage.KEY_EXTRA, str3);
        }
        LJJJI("video_call_dev_security_exception", params, category, metric);
    }

    public static void LJJ(String isSuccess, String method, int i, String scene) throws JSONException {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            jSONObject.put("is_success", isSuccess);
            jSONObject.put("method", method);
            jSONObject.put("duration", i);
            jSONObject.put(Scene.SCENE_SERVICE, scene);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1infv", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1825070xU6.LIZ().LIZLLL("video_call_dev_inflate_view", jSONObject, null, null);
        if (XrDebugUtils.LIZ()) {
            xrRtcMonitorHelper.getClass();
            LJJJI("video_call_dev_inflate_view", jSONObject, null, null);
        }
    }

    public static void LJJIIJ(int i, Integer num, String str, String str2) {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject.put("user_id", str);
            if (TextUtils.isEmpty(str2)) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject.put("sec_user_id", str2);
            jSONObject.put("query_scene", i);
            jSONObject.put("query_reason", num);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1qusitra1", "org/json/JSONException", ProfileManager.VERSION);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_query_user_info_result_track", jSONObject, null, null);
    }

    public static void LJJJI(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObject4 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject5 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        for (InterfaceC1818630xJi interfaceC1818630xJi : LIZJ) {
            interfaceC1818630xJi.LIZ(str, jSONObject, null);
            if (jSONObject2 != null) {
                interfaceC1818630xJi.LIZ(str, jSONObject2, null);
            }
        }
        IXQAppLogApi iXQAppLogApiLIZ = XrApiUtilsKt.LIZ();
        if (iXQAppLogApiLIZ != null) {
            iXQAppLogApiLIZ.onEventV3(str, jSONObject);
        }
        C1825070xU6.LIZ().LIZLLL(str, jSONObject2, jSONObject3, jSONObject4);
        C1825070xU6.LIZ().LIZJ(str, jSONObject2, jSONObject3, jSONObject5);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key->");
        sb.append(str);
        sb.append(',');
        sb.append(jSONObject);
        xrRtcLogger.LJI("XrRtcMonitorHelper", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJII(com.bytedance.android.xr.group.room.XrRoomInfo r20, java.lang.Integer r21, java.lang.String r22, java.lang.Boolean r23) throws org.json.JSONException {
        /*
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            org.json.JSONObject r19 = new org.json.JSONObject
            r19.<init>()
            java.lang.String r10 = "process"
            java.lang.String r9 = "is_cold_start"
            java.lang.String r8 = "rtc_media_type"
            java.lang.String r7 = "chat_type"
            java.lang.String r6 = "role_type"
            java.lang.String r5 = "source"
            java.lang.String r4 = "duration"
            java.lang.String r15 = "1"
            java.lang.String r1 = "roomInfo"
            r0 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            boolean r1 = r0.LJJIIZ()     // Catch: org.json.JSONException -> Lc8
            java.lang.String r3 = LJIIIIZZ(r1)     // Catch: org.json.JSONException -> Lc8
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = r0.LIZJ     // Catch: org.json.JSONException -> Lc8
            if (r1 == 0) goto L57
            java.lang.Integer r1 = r1.getCallType()     // Catch: org.json.JSONException -> Lc8
            if (r1 == 0) goto L57
            int r1 = r1.intValue()     // Catch: org.json.JSONException -> Lc8
        L3c:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: org.json.JSONException -> Lc8
            java.lang.String r2 = LJI(r1)     // Catch: org.json.JSONException -> Lc8
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = r0.LIZJ     // Catch: org.json.JSONException -> Lc8
            java.lang.String r1 = LJII(r1)     // Catch: org.json.JSONException -> Lc8
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI     // Catch: org.json.JSONException -> Lc8
            java.lang.String r0 = r0.getSource()     // Catch: org.json.JSONException -> Lc8
            if (r21 == 0) goto Le6
            int r13 = r21.intValue()     // Catch: org.json.JSONException -> Lc8
            goto L5e
        L57:
            com.bytedance.android.xr.xrsdk_api.model.CallType r1 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_NOT_USED     // Catch: org.json.JSONException -> Lc8
            int r1 = r1.getValue()     // Catch: org.json.JSONException -> Lc8
            goto L3c
        L5e:
            if (r13 < 0) goto Le6
            int r13 = r21.intValue()     // Catch: org.json.JSONException -> Lca
            long r13 = (long) r13     // Catch: org.json.JSONException -> Lca
            r17 = 20000(0x4e20, double:9.8813E-320)
            int r16 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r16 > 0) goto Le6
            int r13 = r21.intValue()     // Catch: org.json.JSONException -> Lca
            r12.put(r4, r13)     // Catch: org.json.JSONException -> Lca
            int r13 = r21.intValue()     // Catch: org.json.JSONException -> Lca
            r11.put(r4, r13)     // Catch: org.json.JSONException -> Lca
            int r4 = r3.length()     // Catch: org.json.JSONException -> Lca
            if (r4 <= 0) goto L85
            r12.put(r6, r3)     // Catch: org.json.JSONException -> Lca
            r11.put(r6, r3)     // Catch: org.json.JSONException -> Lca
        L85:
            int r3 = r2.length()     // Catch: org.json.JSONException -> Lca
            if (r3 <= 0) goto L91
            r12.put(r7, r2)     // Catch: org.json.JSONException -> Lca
            r11.put(r7, r2)     // Catch: org.json.JSONException -> Lca
        L91:
            if (r1 == 0) goto L9f
            int r2 = r1.length()     // Catch: org.json.JSONException -> Lca
            if (r2 <= 0) goto L9f
            r12.put(r8, r1)     // Catch: org.json.JSONException -> Lca
            r11.put(r8, r1)     // Catch: org.json.JSONException -> Lca
        L9f:
            r2 = r22
            int r1 = r2.length()     // Catch: org.json.JSONException -> Lca
            if (r1 <= 0) goto Lad
            r12.put(r10, r2)     // Catch: org.json.JSONException -> Lca
            r11.put(r10, r2)     // Catch: org.json.JSONException -> Lca
        Lad:
            if (r0 == 0) goto Lb5
            r12.put(r5, r0)     // Catch: org.json.JSONException -> Lca
            r11.put(r5, r0)     // Catch: org.json.JSONException -> Lca
        Lb5:
            if (r23 == 0) goto Ld4
            boolean r0 = r23.booleanValue()     // Catch: org.json.JSONException -> Lca
            if (r0 == 0) goto Lbf
            r0 = r15
            goto Lc1
        Lbf:
            java.lang.String r0 = "0"
        Lc1:
            r12.put(r9, r0)     // Catch: org.json.JSONException -> Lca
            r11.put(r9, r0)     // Catch: org.json.JSONException -> Lca
            goto Ld4
        Lc8:
            r3 = move-exception
            goto Lcb
        Lca:
            r3 = move-exception
        Lcb:
            java.lang.String r2 = "c.b.a.x.bu.ev.xrr"
            java.lang.String r1 = "lvicaldev1permopha"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r15)
        Ld4:
            kotlin.Lazy r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
            if (r0 == 0) goto Ldf
            r0.getClass()
        Ldf:
            java.lang.String r1 = "video_call_dev_performance_monitor_phase"
            r0 = r19
            LJJJI(r1, r12, r11, r0)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJJII(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.Integer, java.lang.String, java.lang.Boolean):void");
    }

    public static void LJIILL(String errorCode, String isSuccess, int i, String str, String taskType) throws JSONException {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        try {
            jSONObject.put("error_interval_code", "");
            jSONObject.put("error_code", errorCode);
            jSONObject.put("is_success", isSuccess);
            jSONObject.put("duration", i);
            if (str != null) {
                jSONObject.put("room_id", str);
            }
            jSONObject.put("task_type", taskType);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lflo2tare", "org/json/JSONException", ProfileManager.VERSION);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_flower_report_task", jSONObject, null, null);
    }

    public final void LJJIFFI(XrRoomInfo xrRoomInfo, boolean z, int i, String str, String str2) throws JSONException {
        ServerRoom serverRoom;
        String str3;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            String roomId = serverRoom.getRoomId();
            String strLJIIIIZZ = LJIIIIZZ(XrUserManager.LIZLLL(serverRoom.getFromImUid()));
            String strLJI = LJI(serverRoom.getCallType());
            String strLJII = LJII(serverRoom);
            JSONObject jSONObject = new JSONObject();
            if (roomId != null) {
                try {
                    jSONObject.put("room_id", roomId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "logVideoCallDevJoinRoom2", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            jSONObject.put("duration", i);
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject.put("is_success", str3);
            jSONObject.put("rtc_user_role", strLJIIIIZZ);
            jSONObject.put("chat_type", strLJI);
            jSONObject.put("rtc_media_type", strLJII);
            if (str != null) {
                jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            }
            if (str2 != null) {
                jSONObject.put("sub_reason", str2);
            }
            getClass();
            LJJJI("video_call_dev_join_room_2", jSONObject, null, null);
        }
    }

    public static void LJIILJJIL(String str, String str2, String str3, String str4, String str5, boolean z) throws JSONException {
        String str6;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lflwicle", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("rtc_user_role", str3);
        jSONObject.put("chat_type", str2);
        if (str4 != null) {
            jSONObject.put("rtc_media_type", str4);
        }
        if (str5 != null) {
            jSONObject.put("call_state", str5);
        }
        jSONObject.put("method", "manual");
        jSONObject.put("source", (Object) null);
        if (z) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        jSONObject.put("has_permission", str6);
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_click_float_window", jSONObject, null, null);
    }

    public static void LJJIII(String str, String str2, int i, int i2, int i3, String str3) {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject.put("user_id", str);
            if (TextUtils.isEmpty(str2)) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject.put("sec_user_id", str2);
            jSONObject.put("query_scene", i);
            jSONObject.put("query_type", i2);
            jSONObject.put("result", i3);
            String strLJJJJJL = LJJJJJL(str3);
            if (strLJJJJJL != null) {
                jSONObject.put("stack_trace", strLJJJJJL);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1qusi", "org/json/JSONException", ProfileManager.VERSION);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_query_user_info_result", jSONObject, null, null);
    }

    public static void LJJIL(String actionType, String chatType, String mediaType, String hostStatus, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(hostStatus, "hostStatus");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action_type", actionType);
            jSONObject.put("chat_type", chatType);
            jSONObject.put("media_type", mediaType);
            jSONObject.put("host_status", hostStatus);
            if (str != null) {
                jSONObject.put("strategy", str);
            }
            if (!z) {
                str2 = "call_safety_reminder_banner";
            } else {
                str2 = "call_safety_reminder_window";
            }
            LJJJI(str2, jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lxrsafnoe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJJIJIIJI(XrBizType bizType, String str, String str2, String str3, String str4, String str5) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        try {
            jSONObject.put("biz_type", bizType.getValue());
            if (str != null) {
                jSONObject.put("to_im_uids", str);
            }
            if (str2 != null) {
                jSONObject.put("conversation_id", str2);
            }
            jSONObject.put("chat_type", str3);
            jSONObject2.put("chat_type", str3);
            jSONObject.put("rtc_user_role", "caller");
            jSONObject2.put("rtc_user_role", "caller");
            jSONObject.put("rtc_media_type", str4);
            jSONObject2.put("rtc_media_type", str4);
            jSONObject.put("source", str5);
            jSONObject2.put("source", str5);
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            Integer numValueOf4 = null;
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                    numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("self_up", numValueOf);
                XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                    numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("self_down", numValueOf2);
                XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                    numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
                } else {
                    numValueOf3 = null;
                }
                jSONObject.put("other_up", numValueOf3);
                XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                    numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
                }
                jSONObject.put("other_down", numValueOf4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1stpu", "org/json/JSONException", ProfileManager.VERSION);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_start_put", jSONObject, jSONObject2, null);
    }

    public static void LJIJJ(String str, Integer num, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1anspat2res", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (num != null) {
            jSONObject.put("duration", num.intValue());
            jSONObject3.put("duration", num.intValue());
        }
        jSONObject.put("is_success", str2);
        jSONObject2.put("is_success", str2);
        if (str3 != null) {
            jSONObject.put("chat_type", str3);
            jSONObject2.put("chat_type", str3);
        }
        jSONObject.put("rtc_user_role", "callee");
        jSONObject2.put("rtc_user_role", "callee");
        if (str4 != null) {
            jSONObject.put("rtc_media_type", str4);
            jSONObject2.put("rtc_media_type", str4);
        }
        if (str5 != null) {
            jSONObject.put("source", str5);
            jSONObject2.put("source", str5);
        }
        if (str6 != null) {
            jSONObject.put("ws_pull_time_out", str6);
        }
        LJJJI("video_call_dev_answer_patch_result", jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJIIZILJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) throws JSONException {
        String str8;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lreflwipee", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("rtc_user_role", str3);
        jSONObject.put("chat_type", str2);
        if (str4 != null) {
            jSONObject.put("rtc_media_type", str4);
        }
        if (str6 != null) {
            jSONObject.put("call_state", str6);
        }
        if (str5 != null) {
            jSONObject.put("method", str5);
        }
        jSONObject.put("source", str7);
        if (z) {
            str8 = ProfileManager.VERSION;
        } else {
            str8 = "0";
        }
        jSONObject.put("has_request_permission", str8);
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_request_float_window_permission", jSONObject, null, null);
    }

    public static void LJIJJLI(String str, String str2, String str3, String str4, Integer num, String str5, String showType, int i) throws JSONException {
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Intrinsics.checkNotNullParameter(showType, "showType");
        if (str != null) {
            try {
                jSONObject.put("room_id", str);
                jSONObject2.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1clnot2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("chat_type", str2);
        jSONObject2.put("chat_type", str2);
        if (str3 != null) {
            jSONObject.put("source", str3);
            jSONObject2.put("source", str3);
        }
        jSONObject.put("rtc_user_role", "callee");
        jSONObject2.put("rtc_user_role", "callee");
        if (str4 != null) {
            jSONObject.put("rtc_media_type", str4);
            jSONObject2.put("rtc_media_type", str4);
        }
        if (num != null) {
            jSONObject.put("is_feed_share", num.intValue());
            jSONObject2.put("is_feed_share", num.intValue());
        }
        if (str5 != null) {
            jSONObject.put("room_state", str5);
            jSONObject2.put("is_feed_share", num);
        }
        jSONObject.put("show_type", showType);
        jSONObject2.put("show_type", showType);
        jSONObject.put("click_type", i);
        jSONObject2.put("click_type", i);
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_click_notification", jSONObject, jSONObject2, null);
    }

    public static void LJJI(XrRoomInfo roomInfo, int i, String str, String str2, Integer num, Integer num2, Integer num3, int i2) throws JSONException {
        JSONObject params;
        JSONObject category;
        JSONObject metric;
        String str3;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str4 = str2;
        String str5 = str;
        if ((i2 & 4) != 0) {
            str5 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            num = null;
        }
        if ((i2 & 32) != 0) {
            num2 = null;
        }
        if ((i2 & 64) != 0) {
            num3 = null;
        }
        if ((i2 & 128) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i2 & 256) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i2 & 512) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        ServerRoom serverRoom = roomInfo.LIZJ;
        if (serverRoom != null) {
            String roomId = serverRoom.getRoomId();
            String strLJIIIIZZ = LJIIIIZZ(XrUserManager.LIZLLL(serverRoom.getFromImUid()));
            String strLJI = LJI(serverRoom.getCallType());
            String strLJII = LJII(serverRoom);
            String source = roomInfo.LJI.getSource();
            if (roomInfo.LJI.getShowByWsPullTimeout()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            if (roomId != null) {
                try {
                    params.put("room_id", roomId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1joro", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            params.put("duration", i);
            metric.put("duration", i);
            if (str5 != null) {
                params.put("is_success", str5);
                category.put("is_success", str5);
            }
            params.put("rtc_user_role", strLJIIIIZZ);
            category.put("rtc_user_role", strLJIIIIZZ);
            params.put("chat_type", strLJI);
            category.put("chat_type", strLJI);
            if (strLJII != null) {
                params.put("rtc_media_type", strLJII);
                category.put("rtc_media_type", strLJII);
            }
            if (str4 != null) {
                params.put("rtc_stage", str4);
                category.put("rtc_stage", str4);
            }
            if (num3 != null) {
                params.put("error_code_1", num3.intValue());
            }
            if (num != null) {
                params.put("error_code", num.intValue());
            }
            if (num2 != null) {
                params.put(PushMessageHelper.ERROR_TYPE, num2.intValue());
            }
            if (source != null) {
                params.put("source", source);
            }
            params.put("ws_pull_time_out", str3);
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                    numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
                } else {
                    numValueOf = null;
                }
                params.put("self_up", numValueOf);
                XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                    numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
                } else {
                    numValueOf2 = null;
                }
                params.put("self_down", numValueOf2);
                XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                    numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
                } else {
                    numValueOf3 = null;
                }
                params.put("other_up", numValueOf3);
                XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                    numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
                } else {
                    numValueOf4 = null;
                }
                params.put("other_down", numValueOf4);
            }
            LJJJI("video_call_dev_join_room", params, category, metric);
        }
    }

    public static void LJIJ(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String requestAction, int i) throws JSONException {
        String str7;
        JSONObject params;
        String str8;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str7 = null;
        } else {
            str7 = "manual";
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        if ((i & 512) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lreflwiperese", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str3 != null) {
            params.put("rtc_user_role", str3);
        }
        if (str2 != null) {
            params.put("chat_type", str2);
        }
        if (str4 != null) {
            params.put("rtc_media_type", str4);
        }
        if (str5 != null) {
            params.put("call_state", str5);
        }
        if (str7 != null) {
            params.put("method", str7);
        }
        params.put("source", str6);
        if (z) {
            str8 = ProfileManager.VERSION;
        } else {
            str8 = "0";
        }
        params.put("result", str8);
        params.put("request_action", requestAction);
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_request_float_window_permission_result", params, null, null);
    }

    public static void LJJIIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) throws JSONException {
        JSONObject params;
        String str9 = str2;
        String str10 = str;
        String str11 = str5;
        String str12 = str4;
        String str13 = str3;
        String str14 = str8;
        String str15 = str7;
        String str16 = str6;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        JSONObject category = null;
        if ((i & 1) != 0) {
            str10 = null;
        }
        if ((i & 2) != 0) {
            str9 = null;
        }
        if ((i & 4) != 0) {
            str13 = null;
        }
        if ((i & 8) != 0) {
            str12 = null;
        }
        if ((i & 16) != 0) {
            str11 = null;
        }
        if ((i & 32) != 0) {
            str16 = null;
        }
        if ((i & 64) != 0) {
            str15 = null;
        }
        if ((i & 128) != 0) {
            str14 = null;
        }
        if ((i & 256) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 512) != 0) {
            category = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        if (str10 != null) {
            try {
                params.put("room_id", str10);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1rtabascal", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str9 != null) {
            params.put("source", str9);
            category.put("source", str9);
        }
        if (str13 != null) {
            params.put("is_background", str13);
            category.put("is_background", str13);
        }
        if (str12 != null) {
            params.put("in_lockscreen", str12);
            category.put("in_lockscreen", str12);
        }
        if (str16 != null) {
            params.put("chat_type", str16);
            category.put("chat_type", str16);
        }
        if (str11 != null) {
            params.put("occupy_reason", str11);
            category.put("occupy_reason", str11);
        }
        if (str15 != null) {
            params.put("rtc_user_role", str15);
            category.put("rtc_user_role", str15);
        }
        if (str14 != null) {
            params.put("rtc_media_type", str14);
            category.put("rtc_media_type", str14);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_rtc_abandon_show_call", params, category, null);
    }

    public static void LJJIIZI(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, TraceInfo traceInfo, int i) {
        String strLIZJ;
        JSONObject params;
        JSONObject category;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str8 = str4;
        String str9 = str3;
        String str10 = str2;
        String str11 = str;
        String str12 = str7;
        String str13 = str6;
        TraceInfo traceInfo2 = traceInfo;
        String str14 = str5;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        if ((i & 1) != 0) {
            str11 = null;
        }
        if ((i & 2) != 0) {
            str10 = null;
        }
        if ((i & 4) != 0) {
            str9 = null;
        }
        if ((i & 8) != 0) {
            str8 = null;
        }
        if ((i & 16) != 0) {
            str14 = null;
        }
        if ((i & 32) != 0) {
            str13 = null;
        }
        if ((i & 64) != 0) {
            str12 = null;
        }
        if ((i & 128) != 0) {
            num = null;
        }
        if ((i & 256) != 0) {
            strLIZJ = LIZJ();
        } else {
            strLIZJ = null;
        }
        if ((i & 512) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 1024) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 2048) != 0) {
            traceInfo2 = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        if (str11 != null) {
            try {
                params.put("room_id", str11);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1rtrec1cal", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str10 != null) {
            params.put("source", str10);
            category.put("source", str10);
        }
        if (str9 != null) {
            params.put("is_background", str9);
            category.put("is_background", str9);
        }
        if (str8 != null) {
            params.put("in_lockscreen", str8);
            category.put("in_lockscreen", str8);
        }
        if (str14 != null) {
            params.put("chat_type", str14);
            category.put("chat_type", str14);
        }
        if (str13 != null) {
            params.put("rtc_user_role", str13);
            category.put("rtc_user_role", str13);
        }
        if (str12 != null) {
            params.put("rtc_media_type", str12);
            category.put("rtc_media_type", str12);
        }
        if (strLIZJ != null) {
            params.put("event_page", strLIZJ);
            category.put("event_page", strLIZJ);
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
            XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
            } else {
                numValueOf = null;
            }
            params.put("self_up", numValueOf);
            XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
            } else {
                numValueOf2 = null;
            }
            params.put("self_down", numValueOf2);
            XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
            } else {
                numValueOf3 = null;
            }
            params.put("other_up", numValueOf3);
            XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
            } else {
                numValueOf4 = null;
            }
            params.put("other_down", numValueOf4);
        }
        if (num != null) {
            params.put("is_feed_share", num.intValue());
        }
        if (traceInfo2 != null) {
            LJJJJJ(params, traceInfo2);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_rtc_receive_call", params, category, null);
    }

    public static void LJJIJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, TraceInfo traceInfo, int i) throws JSONException {
        String strLIZJ;
        JSONObject params;
        JSONObject category;
        String str9;
        String str10 = str;
        String str11 = str8;
        String str12 = str7;
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        TraceInfo traceInfo2 = null;
        if ((i & 1) != 0) {
            str10 = null;
        }
        if ((i & 2) != 0) {
            str17 = null;
        }
        if ((i & 4) != 0) {
            str16 = null;
        }
        if ((i & 8) != 0) {
            str15 = null;
        }
        if ((i & 16) != 0) {
            str14 = null;
        }
        if ((i & 32) != 0) {
            str13 = null;
        }
        if ((i & 64) != 0) {
            str12 = null;
        }
        if ((i & 128) != 0) {
            str11 = null;
        }
        if ((i & 512) != 0) {
            strLIZJ = LIZJ();
        } else {
            strLIZJ = null;
        }
        if ((i & 2048) != 0) {
            z = false;
        }
        if ((i & 4096) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 8192) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 16384) == 0) {
            traceInfo2 = traceInfo;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        if (str10 != null) {
            try {
                params.put("room_id", str10);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1rtscal", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str17 != null) {
            params.put("source", str17);
            category.put("source", str17);
        }
        if (str16 != null) {
            params.put("is_background", str16);
            category.put("is_background", str16);
        }
        if (str15 != null) {
            params.put("in_lockscreen", str15);
            category.put("in_lockscreen", str15);
        }
        if (str14 != null) {
            params.put("show_type", str14);
            category.put("show_type", str14);
        }
        if (str13 != null) {
            params.put("chat_type", str13);
            category.put("chat_type", str13);
        }
        if (str12 != null) {
            params.put("rtc_user_role", str12);
            category.put("rtc_user_role", str12);
        }
        if (str11 != null) {
            params.put("rtc_media_type", str11);
            category.put("rtc_media_type", str11);
        }
        if (strLIZJ != null) {
            params.put("event_page", strLIZJ);
            category.put("event_page", strLIZJ);
        }
        if (traceInfo2 != null) {
            LJJJJJ(params, traceInfo2);
        }
        if (z) {
            str9 = ProfileManager.VERSION;
        } else {
            str9 = "0";
        }
        params.put("has_shown_notification_push", str9);
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_rtc_show_call", params, category, null);
    }

    public static void LJIJI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, JSONObject jSONObject, TraceInfo traceInfo, int i) throws JSONException {
        JSONObject category;
        Object obj = str5;
        Object obj2 = str4;
        Object obj3 = str3;
        Object obj4 = str2;
        Object obj5 = str;
        Object obj6 = str9;
        JSONObject params = jSONObject;
        String strLIZJ = str8;
        Object obj7 = str7;
        Object obj8 = str6;
        XrRtcMonitorHelper xrRtcMonitorHelper = LIZ;
        TraceInfo traceInfo2 = null;
        if ((i & 1) != 0) {
            obj5 = null;
        }
        if ((i & 2) != 0) {
            obj4 = null;
        }
        if ((i & 4) != 0) {
            obj3 = null;
        }
        if ((i & 8) != 0) {
            obj2 = null;
        }
        if ((i & 16) != 0) {
            obj = null;
        }
        if ((i & 32) != 0) {
            obj8 = null;
        }
        if ((i & 64) != 0) {
            obj7 = null;
        }
        if ((i & 128) != 0) {
            strLIZJ = LIZJ();
        }
        if ((i & 256) != 0) {
            obj6 = null;
        }
        if ((i & 512) != 0) {
            params = new JSONObject();
        }
        if ((i & 1024) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 2048) == 0) {
            traceInfo2 = traceInfo;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        if (obj5 != null) {
            try {
                params.put("room_id", obj5);
                category.put("room_id", obj5);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1anspat2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (obj4 != null) {
            params.put("chat_type", obj4);
            category.put("chat_type", obj4);
        }
        if (obj3 != null) {
            params.put("rtc_user_role", obj3);
            category.put("rtc_user_role", obj3);
        }
        if (obj2 != null) {
            params.put("rtc_media_type", obj2);
            category.put("rtc_media_type", obj2);
        }
        if (obj != null) {
            params.put("has_join_room", obj);
            category.put("has_join_room", obj);
        }
        if (obj8 != null) {
            params.put("source", obj8);
            category.put("source", obj8);
        }
        if (obj7 != null) {
            params.put("show_type", obj7);
            category.put("show_type", obj7);
        }
        if (obj6 != null) {
            params.put("ws_pull_time_out", obj6);
        }
        if (strLIZJ != null) {
            params.put("event_page", strLIZJ);
        }
        if (traceInfo2 != null) {
            LJJJJJ(params, traceInfo2);
        }
        xrRtcMonitorHelper.getClass();
        LJJJI("video_call_dev_answer_patch", params, category, null);
    }

    public static void LJJIJIIJIL(XrBizType bizType, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, Integer num2, int i) throws JSONException {
        String str9;
        JSONObject params;
        JSONObject category;
        JSONObject metric;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str10 = str;
        String str11 = str8;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        if ((i & 2) != 0) {
            str10 = null;
        }
        if ((i & 4) != 0) {
            str17 = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            str16 = null;
        }
        if ((i & 64) != 0) {
            str15 = null;
        }
        if ((i & 128) != 0) {
            str13 = null;
        }
        if ((i & 256) != 0) {
            str9 = null;
        } else {
            str9 = "caller";
        }
        if ((i & 512) != 0) {
            str14 = null;
        }
        if ((i & 1024) != 0) {
            str12 = null;
        }
        if ((i & 2048) != 0) {
            str11 = null;
        }
        if ((i & 4096) != 0) {
            num2 = null;
        }
        if ((i & 8192) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 16384) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 32768) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        try {
            params.put("biz_type", bizType.getValue());
            if (str10 != null) {
                params.put("room_id", str10);
            }
            if (str17 != null) {
                params.put("to_im_uid", str17);
            }
            if (num != null) {
                params.put("duration", num.intValue());
            }
            if (str13 != null) {
                params.put("chat_type", str13);
                category.put("chat_type", str13);
            }
            if (str16 != null) {
                params.put("is_success", str16);
                category.put("is_success", str16);
            }
            if (str15 != null) {
                params.put("error_code", str15);
                category.put("error_code", str15);
            }
            if (str9 != null) {
                params.put("rtc_user_role", str9);
                category.put("rtc_user_role", str9);
            }
            if (str14 != null) {
                params.put("rtc_media_type", str14);
                category.put("rtc_media_type", str14);
            }
            if (str12 != null) {
                params.put("source", str12);
                category.put("source", str12);
            }
            if (str11 != null) {
                params.put("is_degraded", str11);
                category.put("is_degraded", str11);
            }
            if (num2 != null) {
                params.put("entrance_type", num2.intValue());
                category.put("entrance_type", num2.intValue());
            }
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                    numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
                } else {
                    numValueOf = null;
                }
                params.put("self_up", numValueOf);
                XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                    numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
                } else {
                    numValueOf2 = null;
                }
                params.put("self_down", numValueOf2);
                XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                    numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
                } else {
                    numValueOf3 = null;
                }
                params.put("other_up", numValueOf3);
                XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                    numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
                } else {
                    numValueOf4 = null;
                }
                params.put("other_down", numValueOf4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1stpures", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJJI("video_call_dev_start_put_result", params, category, metric);
    }

    public static void LJJIJIL(String str, String str2, String str3, Integer num, Boolean bool, Integer num2, Integer num3, String str4, String str5, String str6, String str7, int i) throws JSONException {
        JSONObject params;
        JSONObject category;
        JSONObject metric;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str8;
        String str9 = str4;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        if ((i & 64) != 0) {
            num3 = null;
        }
        if ((i & 128) != 0) {
            str9 = null;
        }
        if ((i & 256) != 0) {
            str12 = null;
        }
        if ((i & 512) != 0) {
            str10 = null;
        }
        if ((i & 1024) != 0) {
            str11 = null;
        }
        if ((i & 2048) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 4096) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 8192) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1voi1api", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("rtc_user_role", str2);
            category.put("rtc_user_role", str2);
        }
        if (str3 != null) {
            params.put("rtc_media_type", str3);
            category.put("rtc_media_type", str3);
        }
        if (num != null) {
            params.put("duration", num.intValue());
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str8 = ProfileManager.VERSION;
            } else {
                str8 = "0";
            }
            params.put("is_success", str8);
        }
        if (num2 != null) {
            params.put("error_code", num2.intValue());
        }
        if (num3 != null) {
            params.put("error_interval_code", num3.intValue());
        }
        if (str9 != null) {
            params.put("voip_type", str9);
        }
        if (str12 != null) {
            params.put("chat_type", str12);
        }
        if (str10 != null) {
            params.put("source", str10);
        }
        if (str11 != null) {
            params.put("enter_from", str11);
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
            XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
            } else {
                numValueOf = null;
            }
            params.put("self_up", numValueOf);
            XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
            } else {
                numValueOf2 = null;
            }
            params.put("self_down", numValueOf2);
            XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
            } else {
                numValueOf3 = null;
            }
            params.put("other_up", numValueOf3);
            XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
            } else {
                numValueOf4 = null;
            }
            params.put("other_down", numValueOf4);
        }
        LJJJI("video_call_dev_voip_api", params, category, metric);
    }

    public static void LJJIJL(String str, String str2, String str3, Integer num, Boolean bool, Integer num2, Integer num3, String str4, String str5, String str6, Integer num4, int i) throws JSONException {
        JSONObject params;
        JSONObject category;
        JSONObject metric;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str7;
        String str8 = str4;
        String str9 = str6;
        String str10 = str5;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        if ((i & 64) != 0) {
            num3 = null;
        }
        if ((i & 128) != 0) {
            str8 = null;
        }
        if ((i & 256) != 0) {
            str10 = null;
        }
        if ((i & 512) != 0) {
            str9 = null;
        }
        if ((i & 1024) != 0) {
            num4 = null;
        }
        if ((i & 2048) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i & 4096) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 8192) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (str != null) {
            try {
                params.put("room_id", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1wshtapi", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (str2 != null) {
            params.put("rtc_user_role", str2);
            category.put("rtc_user_role", str2);
        }
        if (str3 != null) {
            params.put("rtc_media_type", str3);
            category.put("rtc_media_type", str3);
        }
        if (num != null) {
            params.put("duration", num.intValue());
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str7 = ProfileManager.VERSION;
            } else {
                str7 = "0";
            }
            params.put("is_success", str7);
        }
        if (num2 != null) {
            params.put("error_code", num2.intValue());
        }
        if (num3 != null) {
            params.put("error_interval_code", num3.intValue());
        }
        if (str8 != null) {
            params.put("voip_type", str8);
        }
        if (str10 != null) {
            params.put("chat_type", str10);
        }
        if (str9 != null) {
            params.put("source", str9);
        }
        if (num4 != null) {
            params.put("enable_ws", num4.intValue());
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
            XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
            } else {
                numValueOf = null;
            }
            params.put("self_up", numValueOf);
            XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
            } else {
                numValueOf2 = null;
            }
            params.put("self_down", numValueOf2);
            XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
            } else {
                numValueOf3 = null;
            }
            params.put("other_up", numValueOf3);
            XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
            } else {
                numValueOf4 = null;
            }
            params.put("other_down", numValueOf4);
        }
        LJJJI("video_call_dev_ws_http_api", params, category, metric);
    }

    public static void LJIIL(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i2) throws JSONException {
        JSONObject params;
        JSONObject category;
        JSONObject metric;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str14 = str6;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str5;
        String str19 = str;
        String str20 = str13;
        String str21 = str12;
        String str22 = str9;
        String str23 = str11;
        String str24 = str7;
        String str25 = str10;
        String str26 = str8;
        if ((i2 & 1) != 0) {
            str19 = null;
        }
        if ((i2 & 4) != 0) {
            str17 = null;
        }
        if ((i2 & 8) != 0) {
            str16 = null;
        }
        if ((i2 & 16) != 0) {
            str15 = null;
        }
        if ((i2 & 32) != 0) {
            str18 = null;
        }
        if ((i2 & 64) != 0) {
            str14 = null;
        }
        if ((i2 & 128) != 0) {
            str24 = null;
        }
        if ((i2 & 256) != 0) {
            str26 = null;
        }
        if ((i2 & 512) != 0) {
            str22 = null;
        }
        if ((i2 & 1024) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i2 & 2048) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i2 & 4096) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        if ((i2 & 16384) != 0) {
            str25 = null;
        }
        if ((32768 & i2) != 0) {
            str23 = null;
        }
        if ((65536 & i2) != 0) {
            str21 = null;
        }
        if ((i2 & 131072) != 0) {
            str20 = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (str19 != null) {
            try {
                params.put("room_id", str19);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lcaldev1rec1rea1firfra", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        params.put("duration", i);
        metric.put("duration", i);
        if (str17 != null) {
            params.put("chat_type", str17);
            category.put("chat_type", str17);
        }
        if (str16 != null) {
            params.put("rtc_user_role", str16);
            category.put("rtc_user_role", str16);
        }
        if (str15 != null) {
            params.put("rtc_media_type", str15);
            category.put("rtc_media_type", str15);
        }
        if (str18 != null) {
            params.put("enable_pre_join_room", str18);
        }
        if (str14 != null) {
            params.put("source", str14);
        }
        if (str24 != null) {
            params.put("show_source", str24);
        }
        if (str26 != null) {
            params.put("connected_reason", str26);
        }
        if (str25 != null) {
            params.put("is_success", str25);
        }
        if (str23 != null) {
            params.put("has_join_room", str23);
        }
        if (str21 != null) {
            params.put("has_mute_stream", str21);
        }
        if (str22 != null) {
            params.put("ws_pull_time_out", str22);
        }
        if (str20 != null) {
            params.put("show_type", str20);
            category.put("show_type", str20);
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
            XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
            } else {
                numValueOf = null;
            }
            params.put("self_up", numValueOf);
            XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
            } else {
                numValueOf2 = null;
            }
            params.put("self_down", numValueOf2);
            XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
            } else {
                numValueOf3 = null;
            }
            params.put("other_up", numValueOf3);
            XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
            } else {
                numValueOf4 = null;
            }
            params.put("other_down", numValueOf4);
        }
        LJJJI("video_call_dev_receive_real_first_frame", params, category, metric);
    }

    public static void LJJIIJZLJL(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i2) throws JSONException {
        JSONObject params;
        JSONObject category;
        JSONObject metric;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        String str15 = str6;
        String str16 = str4;
        String str17 = str3;
        String str18 = str2;
        String str19 = str5;
        String str20 = str;
        String str21 = str14;
        String str22 = str13;
        String str23 = str12;
        String str24 = str11;
        String str25 = str9;
        String str26 = str10;
        String str27 = str8;
        String str28 = str7;
        if ((i2 & 1) != 0) {
            str20 = null;
        }
        if ((i2 & 4) != 0) {
            str18 = null;
        }
        if ((i2 & 8) != 0) {
            str17 = null;
        }
        if ((i2 & 16) != 0) {
            str16 = null;
        }
        if ((i2 & 32) != 0) {
            str19 = null;
        }
        if ((i2 & 64) != 0) {
            str15 = null;
        }
        if ((i2 & 128) != 0) {
            str28 = null;
        }
        if ((i2 & 256) != 0) {
            str27 = null;
        }
        if ((i2 & 512) != 0) {
            str25 = null;
        }
        if ((i2 & 1024) != 0) {
            params = new JSONObject();
        } else {
            params = null;
        }
        if ((i2 & 2048) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i2 & 4096) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        if ((i2 & 16384) != 0) {
            str26 = null;
        }
        if ((32768 & i2) != 0) {
            str24 = null;
        }
        if ((65536 & i2) != 0) {
            str23 = null;
        }
        if ((131072 & i2) != 0) {
            str22 = null;
        }
        if ((i2 & 262144) != 0) {
            str21 = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (str20 != null) {
            try {
                params.put("room_id", str20);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1rec1firfra", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        params.put("duration", i);
        metric.put("duration", i);
        if (str18 != null) {
            params.put("chat_type", str18);
            category.put("chat_type", str18);
        }
        if (str17 != null) {
            params.put("rtc_user_role", str17);
            category.put("rtc_user_role", str17);
        }
        if (str16 != null) {
            params.put("rtc_media_type", str16);
            category.put("rtc_media_type", str16);
        }
        if (str19 != null) {
            params.put("enable_pre_join_room", str19);
        }
        if (str15 != null) {
            params.put("source", str15);
        }
        if (str21 != null) {
            params.put("from", str21);
        }
        if (str28 != null) {
            params.put("show_source", str28);
        }
        if (str27 != null) {
            params.put("connected_reason", str27);
        }
        if (str26 != null) {
            params.put("is_success", str26);
        }
        if (str24 != null) {
            params.put("has_join_room", str24);
        }
        if (str23 != null) {
            params.put("has_mute_stream", str23);
        }
        if (str25 != null) {
            params.put("ws_pull_time_out", str25);
        }
        if (str22 != null) {
            params.put("show_type", str22);
            category.put("show_type", str22);
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
            XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                numValueOf = Integer.valueOf(xrEvnModel4.getSelfUp());
            } else {
                numValueOf = null;
            }
            params.put("self_up", numValueOf);
            XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                numValueOf2 = Integer.valueOf(xrEvnModel3.getSelfUp());
            } else {
                numValueOf2 = null;
            }
            params.put("self_down", numValueOf2);
            XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                numValueOf3 = Integer.valueOf(xrEvnModel2.getOtherUp());
            } else {
                numValueOf3 = null;
            }
            params.put("other_up", numValueOf3);
            XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                numValueOf4 = Integer.valueOf(xrEvnModel.getOtherDown());
            } else {
                numValueOf4 = null;
            }
            params.put("other_down", numValueOf4);
        }
        LJJJI("video_call_dev_receive_first_frame", params, category, metric);
    }
}
