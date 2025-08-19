package com.bytedance.android.xr.impl.notification;

import X.AbstractC1819820xLd;
import X.C1098404Bf;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1818660xJl;
import X.C1818670xJm;
import X.C1820470xMg;
import X.C1828450xZY;
import X.C1832570xgC;
import X.InterfaceC1819890xLk;
import X.ViewOnTouchListenerC832890Wf6;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.floatwindow.RoundKornerLinearLayout;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class XrBaseAvCallRingNotification extends AbstractC1819820xLd {
    public final AppCompatImageView A;
    public final TextView B;
    public final TextView C;
    public final RoundKornerLinearLayout D;
    public AppCompatTextView E;
    public final View F;
    public C1828450xZY G;
    public final boolean H;
    public C1818660xJl I;

    /* renamed from: J, reason: collision with root package name */
    public PthreadTimer f7401J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public ViewOnTouchListenerC832890Wf6 f7402O;
    public final String r;
    public final InterfaceC1819890xLk s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7403t;
    public final int u;
    public final boolean v;
    public final C1098404Bf w;
    public final FrameLayout x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void LJI() {
    }

    @Override // X.AbstractC1820110xM6
    public final boolean LJJ() {
        return false;
    }

    public abstract void LJJIII();

    public abstract void LJJIIJ(String str);

    public abstract void LJJIIZI();

    public abstract void LJJIJ();

    public abstract void LJJIJIIJI();

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final View LIZJ() {
        return this.w;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final int LJ() {
        return this.u;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final boolean LJII() {
        return this.v;
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIILLIIL() {
        this.h[0] = 4;
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIL() {
        C1818670xJm.LIZJ(this.I);
    }

    @Override // X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void LJIIIZ() {
        super.LJIIIZ();
        XrRtcLogger.LIZ.LIZIZ(this.r, "IncomingNotification", "onDismiss");
        PthreadTimer pthreadTimer = this.f7401J;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.f7401J = null;
    }

    @Override // X.AbstractC1819820xLd, X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void onShow() {
        super.onShow();
        XrRtcLogger.LIZ.LIZIZ(this.r, "IncomingNotification", "onShow");
        PthreadTimer pthreadTimer = this.f7401J;
        if (pthreadTimer == null) {
            PthreadTimer pthreadTimer2 = new PthreadTimer("XrBaseAvCallRingNotification");
            this.f7401J = pthreadTimer2;
            pthreadTimer2.scheduleAtFixedRate(new TransmitTimerTask() { // from class: X.0xNI
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        final XrBaseAvCallRingNotification xrBaseAvCallRingNotification = this.b;
                        TextView textView = xrBaseAvCallRingNotification.C;
                        if (textView != null) {
                            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0xNJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    XrBaseAvCallRingNotification xrBaseAvCallRingNotification2 = xrBaseAvCallRingNotification;
                                    TextView textView2 = xrBaseAvCallRingNotification2.C;
                                    if (textView2 != null) {
                                        int i = xrBaseAvCallRingNotification2.K;
                                        if (i != 1) {
                                            if (i != 2) {
                                                str = "...";
                                            } else {
                                                str = "..";
                                            }
                                        } else {
                                            str = ".";
                                        }
                                        textView2.setText(str);
                                    }
                                    XrBaseAvCallRingNotification xrBaseAvCallRingNotification3 = xrBaseAvCallRingNotification;
                                    int i2 = xrBaseAvCallRingNotification3.K;
                                    if (i2 == 3) {
                                        xrBaseAvCallRingNotification3.K = 1;
                                    } else {
                                        xrBaseAvCallRingNotification3.K = i2 + 1;
                                    }
                                }
                            });
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, 0L, 500L);
        } else {
            pthreadTimer.scheduleAtFixedRate(new TransmitTimerTask() { // from class: X.0xNI
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        final XrBaseAvCallRingNotification xrBaseAvCallRingNotification = this.b;
                        TextView textView = xrBaseAvCallRingNotification.C;
                        if (textView != null) {
                            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0xNJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    XrBaseAvCallRingNotification xrBaseAvCallRingNotification2 = xrBaseAvCallRingNotification;
                                    TextView textView2 = xrBaseAvCallRingNotification2.C;
                                    if (textView2 != null) {
                                        int i = xrBaseAvCallRingNotification2.K;
                                        if (i != 1) {
                                            if (i != 2) {
                                                str = "...";
                                            } else {
                                                str = "..";
                                            }
                                        } else {
                                            str = ".";
                                        }
                                        textView2.setText(str);
                                    }
                                    XrBaseAvCallRingNotification xrBaseAvCallRingNotification3 = xrBaseAvCallRingNotification;
                                    int i2 = xrBaseAvCallRingNotification3.K;
                                    if (i2 == 3) {
                                        xrBaseAvCallRingNotification3.K = 1;
                                    } else {
                                        xrBaseAvCallRingNotification3.K = i2 + 1;
                                    }
                                }
                            });
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, 0L, 500L);
        }
        LJJIIJ("show");
    }

    public final boolean LJJIFFI() {
        String localClassName;
        String localClassName2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.r;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localClassName=");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            localClassName = topActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        sb.append(localClassName);
        xrRtcLogger.LIZIZ(str, "canStartVideoCapture", StringBuilderCache.release(sb));
        Activity topActivity2 = ActivityStack.getTopActivity();
        if (topActivity2 == null || (localClassName2 = topActivity2.getLocalClassName()) == null || (!Intrinsics.areEqual(localClassName2, "closefriends.CloseFriendsActivity") && !StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "MomentActivity", false, 2, (Object) null))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03f9  */
    /* JADX WARN: Type inference failed for: r0v126, types: [X.0xJl, X.0xK4] */
    @Override // X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification.LJIIIIZZ():void");
    }

    public final void LJJIIZ(String callId) {
        String roomId;
        Intrinsics.checkNotNullParameter(callId, "callId");
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (this.i && xrRoomInfoLIZJ != null) {
            ServerRoom serverRoom = xrRoomInfoLIZJ.LIZJ;
            if (serverRoom != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            if (!Intrinsics.areEqual(callId, roomId)) {
                String str = C1817500xHt.LIZ;
                C1817500xHt.LJJIIZI("call_push_show", new JSONObject());
            }
        }
    }

    @Override // X.AbstractC1820110xM6
    public void LJJI(int i) {
        this.L = i;
        if (XrClearInnerPush.LIZJ) {
            if (i != InteractState.EFFECT_GAME.getValue() && i != InteractState.FEED_SHARE.getValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xr/innerpush, enable touch because of -> ");
                sb.append(i);
                IMLog.i(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.w, this.f7402O);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xr/innerpush, disable touch because of coPlay, coWatch -> ");
            sb2.append(i);
            IMLog.i(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.w, null);
        }
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIJJLI(boolean z) {
        boolean zLJIILIIL;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfoLIZ;
        C1828450xZY c1828450xZY;
        XrEvnModel xrEvnModel2;
        if (C1820470xMg.LIZ() && this.M) {
            Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
            if (currentActivity != null) {
                zLJIILIIL = XrAppEnvImpl.LIZ().LJIILIIL(currentActivity, new String[]{"android.permission.CAMERA"});
            } else {
                zLJIILIIL = false;
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            String str = this.r;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentInteractState=");
            sb.append(this.L);
            xrRtcLogger.LIZIZ(str, "showNotificationVideo", StringBuilderCache.release(sb));
            if (z && zLJIILIIL) {
                Lazy lazy = RoomInfoUtils.LIZ;
                if (!RoomInfoUtils.LIZJ() && this.H && LJJIFFI() && this.L == InteractState.OFF.getValue() && (xrRoomInfoLIZ = RoomInfoUtils.LIZ()) != null && xrRoomInfoLIZ.LJJIJIIJI() && XrHostInquireUtils.LIZ().LJII() && (c1828450xZY = this.G) != null && c1828450xZY.getVisibility() == 8 && !NotificationManager.LIZ().LJJJLL(ActivityStack.getTopActivity())) {
                    this.D.setVisibility(0);
                    this.F.setVisibility(0);
                    C1828450xZY c1828450xZY2 = this.G;
                    if (c1828450xZY2 != null) {
                        c1828450xZY2.setVisibility(0);
                    }
                    IMLog.i("xr/innerpush, showNotificationVideo startVideoCapture");
                    XRLiveCoreController.a.getClass();
                    IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                    if (iXRLiveCore != null) {
                        iXRLiveCore.startVideoCapture("showNotificationVideo");
                    }
                    XrRoomInfo xrRoomInfoLIZ2 = RoomInfoUtils.LIZ();
                    if (xrRoomInfoLIZ2 != null && (xrEvnModel2 = xrRoomInfoLIZ2.LJI) != null) {
                        xrEvnModel2.setStartVideoCaptureAdvance(true);
                    }
                    Context context = this.w.getContext();
                    AppCompatTextView appCompatTextView = this.E;
                    if (appCompatTextView != null) {
                        Intrinsics.checkNotNull(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1832570xgC.LIZ(16, context), R.color.ConstTextInverse));
                    }
                    TextView textView = this.B;
                    if (textView != null) {
                        Intrinsics.checkNotNull(context);
                        textView.setTextColor(C1832570xgC.LIZIZ(context));
                    }
                    TextView textView2 = this.C;
                    if (textView2 != null) {
                        Intrinsics.checkNotNull(context);
                        textView2.setTextColor(C1832570xgC.LIZIZ(context));
                        return;
                    }
                    return;
                }
            }
            this.D.setVisibility(8);
            this.F.setVisibility(8);
            C1828450xZY c1828450xZY3 = this.G;
            if (c1828450xZY3 != null) {
                c1828450xZY3.setVisibility(8);
            }
            IMLog.i("xr/innerpush, showNotificationVideo stopVideoCapture");
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
            if (iXRLiveCore2 != null) {
                iXRLiveCore2.stopVideoCapture("showNotificationVideo");
            }
            Lazy lazy2 = RoomInfoUtils.LIZ;
            XrRoomInfo xrRoomInfoLIZ3 = RoomInfoUtils.LIZ();
            if (xrRoomInfoLIZ3 != null && (xrEvnModel = xrRoomInfoLIZ3.LJI) != null) {
                xrEvnModel.setStartVideoCaptureAdvance(false);
            }
            Context context2 = this.w.getContext();
            AppCompatTextView appCompatTextView2 = this.E;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0605e7));
            }
            TextView textView3 = this.B;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0600bb));
            }
            TextView textView4 = this.C;
            if (textView4 == null) {
                return;
            }
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0600bb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f A[PHI: r6 r14
      0x009f: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:44:0x009c, B:39:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r14v1 com.bytedance.android.xr.xrsdk_api.model.TraceInfo) = (r14v0 com.bytedance.android.xr.xrsdk_api.model.TraceInfo), (r14v3 com.bytedance.android.xr.xrsdk_api.model.TraceInfo) binds: [B:44:0x009c, B:39:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIJZLJL(com.bytedance.android.xr.group.room.XrRoomInfo r15, java.lang.String r16) throws org.json.JSONException {
        /*
            java.lang.String r0 = "roomId"
            r5 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
            r14 = 0
            if (r15 == 0) goto La8
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r15.LIZJ
            if (r0 == 0) goto La8
            java.lang.Integer r0 = r0.getCallType()
        L14:
            java.lang.String r10 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r0)
            if (r15 == 0) goto La5
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r15.LIZJ
        L1c:
            java.lang.String r12 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJII(r0)
            if (r12 != 0) goto L24
            java.lang.String r12 = ""
        L24:
            com.bytedance.android.xrsdk.api.host.context.IXQContextApi r0 = com.bytedance.android.xrtc.host.context.XQContextImpl.LJIIIIZZ()
            boolean r0 = r0.isAppForeground()
            java.lang.String r1 = "0"
            java.lang.String r8 = "1"
            if (r0 == 0) goto La3
            r7 = r1
        L33:
            if (r15 == 0) goto La1
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r15.LIZJ
        L37:
            boolean r0 = X.C1813570xBY.LIZJ(r0)
            java.lang.String r11 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
            kotlin.Lazy<com.bytedance.android.xr.utils.SystemInteractManager> r0 = com.bytedance.android.xr.utils.SystemInteractManager.LJIIIIZZ
            com.bytedance.android.xr.utils.SystemInteractManager r0 = X.C1812620xA1.LIZ()
            r0.getClass()
            boolean r0 = com.bytedance.android.xr.utils.SystemInteractManager.LJ()
            if (r0 != 0) goto L4f
            r8 = r1
        L4f:
            r2 = 0
            if (r15 == 0) goto L9b
            X.0xHR r1 = r15.LJJIIZI
            if (r1 == 0) goto L5b
            java.lang.String r0 = "show_call"
            X.C1817220xHR.LJ(r1, r0, r2)
        L5b:
            com.bytedance.android.xr.xrsdk_api.model.TraceInfo r0 = r15.LIZLLL
            if (r0 == 0) goto L81
            java.lang.Long r0 = r0.getCreate_time()
            if (r0 == 0) goto L81
            long r3 = r0.longValue()
            com.bytedance.android.xr.xrsdk_api.model.TraceInfo r0 = r15.LIZLLL
            if (r0 == 0) goto L81
            java.util.Map r2 = r0.getDurations()
            if (r2 == 0) goto L81
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "duration_inner_push_real_show"
            r2.put(r0, r1)
        L81:
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r15.LJI
            if (r0 == 0) goto L9b
            java.lang.String r6 = r0.getSource()
        L89:
            com.bytedance.android.xr.xrsdk_api.model.TraceInfo r14 = r15.LIZLLL
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r15.LJI
            if (r0 == 0) goto L9f
            boolean r13 = r0.getHasShownNotificationPush()
        L93:
            java.lang.String r9 = "app_top_banner"
            r15 = 14080(0x3700, float:1.973E-41)
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJJIJ(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        L9b:
            r6 = r14
            if (r15 == 0) goto L9f
            goto L89
        L9f:
            r13 = 0
            goto L93
        La1:
            r0 = r14
            goto L37
        La3:
            r7 = r8
            goto L33
        La5:
            r0 = r14
            goto L1c
        La8:
            r0 = r14
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification.LJJIIJZLJL(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(final kotlin.jvm.functions.Function0<kotlin.Unit> r10, final kotlin.jvm.functions.Function0<kotlin.Unit> r11) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r0 = "onGranted"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "onDenied"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            boolean r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.LJIILLIIL()
            if (r0 == 0) goto L52
            java.lang.String r1 = r9.r
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.b
            if (r0 == 0) goto L50
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getRoomId()
        L23:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L52
            r1 = 1
        L2a:
            kotlin.Lazy r0 = com.bytedance.android.xr.utils.XrPermissionUtils.LIZ
            boolean r2 = r9.H
            com.bytedance.android.xrsdk.api.host.context.IXQContextApi r0 = com.bytedance.android.xrtc.host.context.XQContextImpl.LJIIIIZZ()
            android.app.Activity r7 = r0.LJ()
            boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r7)
            if (r0 == 0) goto L91
            if (r2 == 0) goto L4d
            if (r1 != 0) goto L4d
            java.lang.String[] r6 = com.bytedance.android.xr.business.config.RtcConfig.LJFF
        L42:
            com.bytedance.android.xr.utils.XrPermissionUtils$requestPermission$permissionRequestCallback$1 r5 = new com.bytedance.android.xr.utils.XrPermissionUtils$requestPermission$permissionRequestCallback$1
            r5.<init>()
            if (r1 == 0) goto L54
            r5.onGranted()
            return
        L4d:
            java.lang.String[] r6 = com.bytedance.android.xr.business.config.RtcConfig.LJI
            goto L42
        L50:
            r0 = 0
            goto L23
        L52:
            r1 = 0
            goto L2a
        L54:
            kotlin.Lazy r0 = com.bytedance.android.xr.utils.XrPermissionUtils.LIZ
            java.lang.Object r8 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi r8 = (com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi) r8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            com.bytedance.android.xferrari.context.XQContext r0 = com.bytedance.android.xferrari.context.XQContext.INSTANCE     // Catch: java.lang.Exception -> L7c
            android.content.Context r0 = r0.getContextSecurity()     // Catch: java.lang.Exception -> L7c
            android.content.res.Resources r1 = r0.getResources()     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L74
            r0 = 2131868497(0x7f11bb51, float:1.9371066E38)
            goto L77
        L74:
            r0 = 2131868482(0x7f11bb42, float:1.9371036E38)
        L77:
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Exception -> L7c
            goto L8a
        L7c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.x.ut.XrPermissionUtils"
            java.lang.String r0 = "repe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = ""
        L8a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r8.LJIIJJI(r7, r6, r5, r0)
            return
        L91:
            com.bytedance.android.xr.utils.toast.XrToast r0 = com.bytedance.android.xr.utils.toast.XrToast.a
            r1 = 0
            r2 = 2131868421(0x7f11bb05, float:1.9370912E38)
            com.bytedance.android.xr.utils.toast.ToastType r3 = com.bytedance.android.xr.utils.toast.ToastType.TYPE_NORMAL
            r5 = 9
            r4 = r1
            com.bytedance.android.xr.utils.toast.XrToast.LIZLLL(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification.LJJIJIIJIL(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrBaseAvCallRingNotification(Context context, Intent intent, String callId, InterfaceC1819890xLk callback, String token) {
        super(context, token);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(token, "token");
        this.r = callId;
        this.s = callback;
        this.i = intent.getBooleanExtra("is_push_on_call", false);
        intent.putExtra("enter_av_call_from_inner_push", true);
        this.f7403t = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(162));
        this.u = NotificationWidget.NotificationDisPlayPriority.PRIORITY_FIRST.getValue();
        this.v = true;
        C1098404Bf c1098404Bf = new C1098404Bf(AppContextManager.INSTANCE.getApplicationContext());
        c1098404Bf.addView(LayoutInflater.from(XQContext.INSTANCE.getContext()).inflate(R.layout.__res_0x7f0d456c, (ViewGroup) null));
        this.w = c1098404Bf;
        this.x = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id._5_res_0x7f0a001c);
        this.y = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id._7_res_0x7f0a001e);
        this.z = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id._6_res_0x7f0a001d);
        this.A = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id._4_res_0x7f0a001b);
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.jk);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.jl);
        this.D = (RoundKornerLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id._0fj_res_0x7f0aac43);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.i_2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f087536);
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.H = intent.getIntExtra("video_call_camera_off_status", 0) == 0;
        this.f7401J = new PthreadTimer("XrBaseAvCallRingNotification");
        this.K = 1;
        this.L = InteractState.OFF.getValue();
    }
}
