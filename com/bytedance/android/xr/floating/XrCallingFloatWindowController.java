package com.bytedance.android.xr.floating;

import X.AbstractC1816710xGc;
import X.C1815230xEE;
import X.C1816600xGR;
import X.C1818770xJw;
import X.C1822300xPd;
import X.C1822340xPh;
import X.C1822350xPi;
import X.C1822560xQ3;
import X.C1822990xQk;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import X.InterfaceC1328140kYb;
import X.InterfaceC1813140xAr;
import X.InterfaceC1823710xRu;
import X.RunnableC1815510xEg;
import android.app.Activity;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.view.Display;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptExp;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.XrPerfMonitorImpl;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.chain.StickerDispatcher;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrDeviceUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.IXrFeedShareAbility;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantExtInfoRequest;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrCallingFloatWindowController implements ComponentCallbacks2 {
    public static IXrFloatWindow b;
    public static XrFloatingWindowParam c;
    public static Integer d;
    public static boolean e;
    public static InterfaceC1328140kYb i;
    public static final XrCallingFloatWindowController a = new XrCallingFloatWindowController();
    public static final C1815230xEE f = new InterfaceC1823710xRu() { // from class: X.0xEE
        @Override // X.InterfaceC1823710xRu
        public final void onWindowShow() throws JSONException {
            Lazy lazy = RoomInfoUtils.LIZ;
            XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
            if (xrRoomInfoLIZ != null) {
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJJIJLIJ(xrRoomInfoLIZ, Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }

        @Override // X.InterfaceC1823710xRu
        public final void LIZLLL() throws JSONException, PendingIntent.CanceledException {
            IXrFeedShareAbility iXrFeedShareAbility;
            String str;
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJ() && XrFeedShareSceneManager.LJJIFFI() && (iXrFeedShareAbility = XrFeedShareSceneManager.o) != null && iXrFeedShareAbility.isFloatWindowCleanScreenStatus()) {
                XrCallingFloatWindowController.LIZ();
                String str2 = C1817500xHt.LIZ;
                if (XrFeedShareSceneManager.LJIILLIIL()) {
                    str = "co_play_watch";
                } else {
                    str = "co_play_game";
                }
                C1817500xHt.LJ(str);
            }
        }

        @Override // X.InterfaceC1823710xRu
        public final void LJFF() {
            AbstractC1814990xDq abstractC1814990xDq;
            if (!XrAbnormalTerminalOptExp.LIZ()) {
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "374", "float_permission_lost", 3);
                Lazy lazy = RoomInfoUtils.LIZ;
                XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
                if (xrRoomInfoLIZ != null && (abstractC1814990xDq = xrRoomInfoLIZ.LJJIIZ) != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:109:0x0176, code lost:
        
            if (r5 > 0.78f) goto L110;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x0178, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x017a, code lost:
        
            if (r0 == null) goto L242;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x017c, code lost:
        
            r0.fsFloatWindowMuteAudio();
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x017f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x019a, code lost:
        
            if (r5 > 0.825f) goto L110;
         */
        /* JADX WARN: Code restructure failed: missing block: B:133:0x01c7, code lost:
        
            if (r5 > 0.78f) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x01c9, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:135:0x01cb, code lost:
        
            if (r0 == null) goto L243;
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:0x01cd, code lost:
        
            r0.fsFloatWindowInviteMember();
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:0x01d0, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:145:0x01eb, code lost:
        
            if (r5 > 0.825f) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:159:0x022b, code lost:
        
            if (r5 > 0.39f) goto L160;
         */
        /* JADX WARN: Code restructure failed: missing block: B:160:0x022d, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x022f, code lost:
        
            if (r0 == null) goto L244;
         */
        /* JADX WARN: Code restructure failed: missing block: B:162:0x0231, code lost:
        
            r0.B0();
         */
        /* JADX WARN: Code restructure failed: missing block: B:163:0x0234, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:171:0x0253, code lost:
        
            if (r5 > 0.41666666f) goto L160;
         */
        /* JADX WARN: Code restructure failed: missing block: B:183:0x0283, code lost:
        
            if (r5 > 0.39f) goto L184;
         */
        /* JADX WARN: Code restructure failed: missing block: B:184:0x0285, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:185:0x0287, code lost:
        
            if (r0 == null) goto L245;
         */
        /* JADX WARN: Code restructure failed: missing block: B:186:0x0289, code lost:
        
            r0.H1();
         */
        /* JADX WARN: Code restructure failed: missing block: B:187:0x028c, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:195:0x02ad, code lost:
        
            if (r5 > 0.41666666f) goto L184;
         */
        /* JADX WARN: Code restructure failed: missing block: B:206:0x02db, code lost:
        
            if (r5 > 0.39f) goto L207;
         */
        /* JADX WARN: Code restructure failed: missing block: B:207:0x02dd, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:208:0x02df, code lost:
        
            if (r0 == null) goto L246;
         */
        /* JADX WARN: Code restructure failed: missing block: B:209:0x02e1, code lost:
        
            r0.I1();
         */
        /* JADX WARN: Code restructure failed: missing block: B:210:0x02e4, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:218:0x0305, code lost:
        
            if (r5 > 0.41666666f) goto L207;
         */
        /* JADX WARN: Code restructure failed: missing block: B:238:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:240:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:241:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:242:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:243:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:244:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:245:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:246:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
        
            if (r5 > 0.68f) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
        
            if (r0 == null) goto L238;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        
            r0.fsFloatWindowCheckAndShowIMPage();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
        
            if (r5 > 0.725f) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
        
            if (r5 > 0.0f) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00c5, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00c7, code lost:
        
            if (r0 == null) goto L240;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00c9, code lost:
        
            r0.fsFloatWindowClose();
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00cc, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00e7, code lost:
        
            if (r5 > 0.0f) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x011c, code lost:
        
            if (r5 > 0.0f) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x011e, code lost:
        
            r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0120, code lost:
        
            if (r0 == null) goto L241;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0122, code lost:
        
            r0.fsFloatWindowRecoverFullScreen();
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0125, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0140, code lost:
        
            if (r5 > 0.0f) goto L83;
         */
        /* JADX WARN: Removed duplicated region for block: B:102:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0180  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x01ad  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01d1  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x01fc  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x020b  */
        /* JADX WARN: Removed duplicated region for block: B:164:0x0235  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x0256  */
        /* JADX WARN: Removed duplicated region for block: B:176:0x0266  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x028d  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x02be  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x02e5  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x030c  */
        /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0102  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0143  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0153  */
        @Override // X.InterfaceC1823710xRu
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJ(java.lang.Float r18, java.lang.Float r19, X.C1815250xEG r20) throws org.json.JSONException, android.app.PendingIntent.CanceledException {
            /*
                Method dump skipped, instructions count: 824
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1815230xEE.LJ(java.lang.Float, java.lang.Float, X.0xEG):void");
        }
    };
    public static final Function2<Aweme, String, Unit> g = AFLambdaS449S0000000_36.get$arr$(0);
    public static final C1822340xPh h = new InterfaceC1234520i7b() { // from class: X.0xPh
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            XrCallingFloatWindowController.LIZIZ();
        }
    };

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final void LIZLLL() {
        IXrFloatWindow iXrFloatWindow = b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.LJIJ();
        }
        XQContext xQContext = XQContext.INSTANCE;
        xQContext.getContextSecurity().unregisterComponentCallbacks(this);
        IXrFloatWindow iXrFloatWindow2 = b;
        if (iXrFloatWindow2 != null) {
            iXrFloatWindow2.hide();
        }
        b = null;
        i = null;
        InterfaceC1813140xAr mainProxy = xQContext.getMainProxy();
        if (mainProxy != null) {
            mainProxy.LIZJ(null);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0(h);
        }
    }

    public static void LIZIZ() {
        boolean z;
        boolean z2;
        Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
        if (activityLJ == null) {
            XrPerfMonitorImpl xrPerfMonitorImpl = XrPerfMonitorImpl.LIZ;
            activityLJ = ActivityStack.getValidTopActivity();
            if (activityLJ == null) {
                return;
            }
        }
        XQContext xQContext = XQContext.INSTANCE;
        InterfaceC1813140xAr mainProxy = xQContext.getMainProxy();
        if (mainProxy != null && mainProxy.LJI(activityLJ)) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1813140xAr mainProxy2 = xQContext.getMainProxy();
        if (mainProxy2 != null && mainProxy2.LIZLLL(activityLJ, true)) {
            z2 = true;
        } else {
            z2 = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkVolume, isInFeedDetailPage = ");
        sb.append(z);
        sb.append(", isInMainFeedPage = ");
        sb.append(z2);
        String strRelease = StringBuilderCache.release(sb);
        Integer numValueOf = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingFloatWindowController", strRelease, 1);
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJ()) {
            if (!z && !z2) {
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null) {
                    numValueOf = Integer.valueOf(xrFeedShareLocalInfo.LJIIL);
                }
                XrFeedShareSceneManager.LJJJJZ(numValueOf, false);
                return;
            }
            XrFeedShareSceneManager.LJJJJZ(0, false);
        }
    }

    public static void LIZ() throws PendingIntent.CanceledException {
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        String str = Build.MANUFACTURER;
        str.getClass();
        if (str.equals("Xiaomi") && Build.VERSION.SDK_INT < 29) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) contextSecurity.getSystemService("appops");
                Class<?> cls = appOpsManager.getClass();
                Class<?> cls2 = Integer.TYPE;
                if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{10021, Integer.valueOf(Process.myUid()), contextSecurity.getPackageName()})).intValue() != 0 && !XQContextImpl.LJIIIIZZ().isAppForeground()) {
                    XrToast xrToast = XrToast.a;
                    ToastType toastType = ToastType.TYPE_SHOW_GLOBAL;
                    xrToast.getClass();
                    XrToast.LIZJ(null, "请允许在后台弹出界面，才能直接跳转回通话", toastType, null);
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.fl.per.xrb", "canbastfoxi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        RoomInfoUtils.LJI(true, false, false, 14);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTrimMemory, level=");
        sb.append(i2);
        xrRtcLogger.LJI("XrCallingFloatWindowController", StringBuilderCache.release(sb));
    }

    public static void LJ(boolean z) {
        ViewGroup rootView;
        if (z) {
            IXrFloatWindow iXrFloatWindow = b;
            if (iXrFloatWindow != null) {
                iXrFloatWindow.hide();
                return;
            }
            return;
        }
        IXrFloatWindow iXrFloatWindow2 = b;
        if (iXrFloatWindow2 != null) {
            iXrFloatWindow2.show();
        }
        IXrFloatWindow iXrFloatWindow3 = b;
        if (iXrFloatWindow3 == null || (rootView = iXrFloatWindow3.getRootView()) == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(rootView, new RunnableC1815510xEg(rootView), 2000L);
    }

    public static void LJI(boolean z) throws JSONException {
        String str;
        long jLongValue;
        ServerRoom serverRoom;
        String roomId;
        Long longOrNull;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = RoomInfoUtils.LIZ;
        final XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        AbstractC1816710xGc<ResultData<VoipInfoV2>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<VoipInfoV2>>() { // from class: X.0xEv
            /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
            @Override // X.AbstractC1816710xGc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1816720xGd LIZ() {
                /*
                    r17 = this;
                    X.0xGd r6 = new X.0xGd
                    java.lang.String r7 = "ext_info"
                    kotlin.Lazy r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
                    r5 = 0
                    if (r0 == 0) goto L63
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L63
                    java.lang.String r0 = r0.getCallId()
                    if (r0 == 0) goto L63
                    long r0 = java.lang.Long.parseLong(r0)
                    java.lang.Long r8 = java.lang.Long.valueOf(r0)
                L1f:
                    r0 = r17
                    long r9 = r3
                    com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
                    if (r0 == 0) goto L61
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L61
                    java.lang.Long r0 = r0.getFromImUid()
                    long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
                    if (r0 == 0) goto L61
                    long r1 = r0.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 != 0) goto L61
                    r0 = 1
                L42:
                    java.lang.String r11 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
                    com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ()
                    if (r0 == 0) goto L54
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
                    if (r0 == 0) goto L54
                    java.lang.Integer r5 = r0.getCallType()
                L54:
                    java.lang.String r13 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r5)
                    r12 = 0
                    r16 = 208(0xd0, float:2.91E-43)
                    r14 = r12
                    r15 = r12
                    r6.<init>(r7, r8, r9, r11, r12, r13, r14, r15, r16)
                    return r6
                L61:
                    r0 = 0
                    goto L42
                L63:
                    r8 = r5
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815660xEv.LIZ():X.0xGd");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false, false, 6);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportParticipantExtInfo, onError, ");
                sb.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 3);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0049 A[PHI: r5
              0x0049: PHI (r5v1 com.bytedance.android.xr.xrsdk_api.model.Individual) = 
              (r5v0 com.bytedance.android.xr.xrsdk_api.model.Individual)
              (r5v3 com.bytedance.android.xr.xrsdk_api.model.Individual)
              (r5v3 com.bytedance.android.xr.xrsdk_api.model.Individual)
             binds: [B:23:0x0046, B:14:0x0026, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.Object r13, java.util.List r14) throws org.json.JSONException {
                /*
                    r12 = this;
                    com.bytedance.android.xferrari.network.ResultData r13 = (com.bytedance.android.xferrari.network.ResultData) r13
                    super.onSuccess(r13, r14)
                    if (r13 == 0) goto L44
                    java.lang.Object r0 = r13.getData()
                    com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2 r0 = (com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2) r0
                    if (r0 == 0) goto L44
                    com.bytedance.android.xr.xrsdk_api.model.Call r4 = r0.getCall_info()
                    if (r4 == 0) goto L44
                    com.bytedance.android.xr.group.room.XrRoomInfo r2 = r5
                    com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2 r3 = new com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2
                    r7 = 0
                    if (r2 == 0) goto L45
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r2.LIZJ
                    if (r0 == 0) goto L45
                    com.bytedance.android.xr.xrsdk_api.model.Individual r5 = r0.getIndividual()
                L24:
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r2.LIZJ
                    if (r0 == 0) goto L49
                    X.0xGv r0 = r0.getRoomMetaData()
                    if (r0 == 0) goto L49
                    com.bytedance.android.xr.xrsdk_api.model.BizInfo r6 = r0.LIZJ()
                L32:
                    r8 = r7
                    r9 = r7
                    r10 = r7
                    r11 = r7
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                    com.bytedance.android.xr.chatroom.data.server.ServerRoom r1 = com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils.LIZLLL(r3)
                    if (r2 == 0) goto L44
                    com.bytedance.android.xr.group.room.RoomUpdateReason r0 = com.bytedance.android.xr.group.room.RoomUpdateReason.HTTP
                    r2.LJJJJLI(r1, r0, r7)
                L44:
                    return
                L45:
                    r5 = r7
                    if (r2 == 0) goto L49
                    goto L24
                L49:
                    r6 = r7
                    goto L32
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815660xEv.onSuccess(java.lang.Object, java.util.List):void");
            }
        };
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("p:share_small_window", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (xrRoomInfoLIZ != null && (serverRoom = xrRoomInfoLIZ.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = -1;
        }
        C1816600xGR.LIZLLL(new ParticipantExtInfoRequest(jLongValue, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), abstractC1816710xGc);
    }

    public final void LJII(XrFloatingWindowParam floatWindowParams) {
        ViewGroup rootView;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(floatWindowParams, "floatWindowParams");
        c = floatWindowParams;
        C1822300xPd c1822300xPd = C1822300xPd.LIZ;
        XrFloatingWindowParam xrFloatingWindowParam = c;
        Intrinsics.checkNotNull(xrFloatingWindowParam);
        IXrFloatWindow iXrFloatWindowCreateXrFloatWindow = c1822300xPd.createXrFloatWindow(xrFloatingWindowParam);
        b = iXrFloatWindowCreateXrFloatWindow;
        iXrFloatWindowCreateXrFloatWindow.LJIILLIIL();
        IXrFloatWindow iXrFloatWindow = b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.LJIJI(i);
        }
        IXrFloatWindow iXrFloatWindow2 = b;
        if (iXrFloatWindow2 != null) {
            iXrFloatWindow2.show();
        }
        XQContext xQContext = XQContext.INSTANCE;
        InterfaceC1813140xAr mainProxy = xQContext.getMainProxy();
        if (mainProxy != null) {
            mainProxy.LIZJ(g);
        }
        xQContext.getContextSecurity().registerComponentCallbacks(this);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(h);
        }
        if (XrSuccessSetting.LIZIZ()) {
            OperationManager operationManager = OperationManager.LIZ;
            Lazy lazy = RoomInfoUtils.LIZ;
            operationManager.LIZ(1, new StickerDispatcher(new C1822350xPi(RoomInfoUtils.LIZ()), new C1822990xQk(new C1818770xJw(), null, null, null, null, AFLambdaS334S0000000_36.get$arr$(111), 0L, null)));
        }
        Lazy lazy2 = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        if (xrRoomInfoLIZ != null && (xrEvnModel = xrRoomInfoLIZ.LJI) != null) {
            xrEvnModel.setFirstTimeToFloatWindow(false);
        }
        IXrFloatWindow iXrFloatWindow3 = b;
        if (iXrFloatWindow3 != null && (rootView = iXrFloatWindow3.getRootView()) != null) {
            TimonTransmit.android_view_View_postDelayed(rootView, new RunnableC1815510xEg(rootView), 2000L);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        boolean z;
        Activity activityLJIIIIZZ;
        Window window;
        WindowManager windowManager;
        Display defaultDisplay;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged, newConfig=");
        sb.append(newConfig);
        sb.append(", enableTabletAdaption=");
        Lazy lazy = XrDeviceUtils.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue() && ((Boolean) XrDeviceUtils.LIZIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        xrRtcLogger.LJI("XrCallingFloatWindowController", StringBuilderCache.release(sb));
        if (((Boolean) lazy.getValue()).booleanValue() && ((Boolean) XrDeviceUtils.LIZIZ.getValue()).booleanValue() && (activityLJIIIIZZ = XrAppEnvImpl.LIZ().LJIIIIZZ()) != null && (window = activityLJIIIIZZ.getWindow()) != null && (windowManager = window.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && (numValueOf = Integer.valueOf(defaultDisplay.getRotation())) != null && !Intrinsics.areEqual(numValueOf, d)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onConfigurationChanged, rotation changed, newRotation=");
            sb2.append(numValueOf);
            xrRtcLogger.LJI("XrCallingFloatWindowController", StringBuilderCache.release(sb2));
            IXrFloatWindow iXrFloatWindow = b;
            if (iXrFloatWindow != null) {
                iXrFloatWindow.onFloatingUiEvent(IXrFloatWindow.FloatingUIEvent.ADAPT_FOR_PAD_ROTATION.getValue(), Boolean.valueOf(XrDeviceUtils.LIZ()), "activity_resume");
            }
            d = numValueOf;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.xr.floating.XrFloatingWindowParam LIZJ(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.XrCallingFloatWindowController.LIZJ(java.lang.Object):com.bytedance.android.xr.floating.XrFloatingWindowParam");
    }

    public final void onFloatingUiEvent(int i2, Object obj) {
        IXrFloatWindow iXrFloatWindow = b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.onFloatingUiEvent(i2, obj, "activity_resume");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.xr.floating.XrFloatingWindowParam LJFF(java.lang.Boolean r18, boolean r19, boolean r20, boolean r21, int r22) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.XrCallingFloatWindowController.LJFF(java.lang.Boolean, boolean, boolean, boolean, int):com.bytedance.android.xr.floating.XrFloatingWindowParam");
    }
}
