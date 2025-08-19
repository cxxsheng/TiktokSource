package com.bytedance.android.xr.business.floatwindow.permission;

import X.C1759240vlv;
import X.C1816900xGv;
import X.C1817110xHG;
import X.C1820900xNN;
import X.C1820940xNR;
import X.C726002lj;
import X.InterfaceC1873207Ff;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.widget.XrPermissionDialog;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class PermissionRequestDialogActivity extends AppCompatActivity {
    public static final C1820900xNN f = new Object() { // from class: X.0xNN
    };
    public static WeakReference<PermissionRequestCallback> g;
    public boolean b;
    public boolean c;
    public XrPermissionDialog d;
    public final int a = 10;
    public final C1820940xNR e = new BroadcastReceiver() { // from class: X.0xNR
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Intent intent) {
            PermissionRequestCallback permissionRequestCallback;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            PermissionRequestDialogActivity permissionRequestDialogActivity = this.LIZ;
            if (permissionRequestDialogActivity.b) {
                permissionRequestDialogActivity.W3();
            } else {
                WeakReference<PermissionRequestCallback> weakReference = PermissionRequestDialogActivity.g;
                if (weakReference != null && (permissionRequestCallback = weakReference.get()) != null) {
                    permissionRequestCallback.onDenied();
                }
            }
            PermissionRequestDialogActivity permissionRequestDialogActivity2 = this.LIZ;
            permissionRequestDialogActivity2.c = true;
            permissionRequestDialogActivity2.finish();
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    public final void W3() {
        final PthreadTimer pthreadTimer = new PthreadTimer("PermissionRequestDialogActivity");
        final Ref.IntRef intRef = new Ref.IntRef();
        pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0xNK
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() {
                PermissionRequestDialogActivity permissionRequestDialogActivity = this.b;
                permissionRequestDialogActivity.getClass();
                if (!C19590911e4.LJFF(permissionRequestDialogActivity)) {
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element;
                    if (i >= this.b.a) {
                        XQContext.INSTANCE.getMainHandler().post(RunnableC1820890xNM.a);
                    } else {
                        intRef2.element = i + 1;
                        return;
                    }
                } else {
                    XQContext.INSTANCE.getMainHandler().post(RunnableC1820880xNL.a);
                }
                cancel();
                pthreadTimer.cancel();
            }
        }, 0L, 100L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        overridePendingTransition(0, 0);
        super.onResume();
        if (this.b) {
            W3();
            this.c = true;
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.bu.fl.per.per58", "com_bytedance_android_xr_business_floatwindow_permission_PermissionRequestDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.x.bu.fl.per.per58", "com_bytedance_android_xr_business_floatwindow_permission_PermissionRequestDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        PermissionRequestCallback permissionRequestCallback;
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        XrPermissionDialog xrPermissionDialog = this.d;
        if (xrPermissionDialog != null) {
            xrPermissionDialog.dismiss();
        }
        if (!this.c) {
            if (!this.b) {
                WeakReference<PermissionRequestCallback> weakReference = g;
                if (weakReference != null && (permissionRequestCallback = weakReference.get()) != null) {
                    permissionRequestCallback.onDenied();
                }
            } else if (this.b) {
                W3();
            }
        }
        try {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, this.e);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.per.per58", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onDissmissPermissionDialog(C1759240vlv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 2) {
            finish();
        }
    }

    public static String X3(String str) {
        if (str == null) {
            return "通话";
        }
        switch (str.hashCode()) {
            case 48:
                str.equals("0");
                return "通话";
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return "通话";
                }
                return "一起看";
            case 50:
                if (!str.equals("2")) {
                    return "通话";
                }
                return "一起玩";
            default:
                return "通话";
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        String strLJIILLIIL;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        String str;
        String name = PermissionRequestDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        supportRequestWindowFeature(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4561);
        if (getIntent() == null) {
            finish();
        } else {
            if (Build.VERSION.SDK_INT >= 26) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, this.e, new IntentFilter(), 2);
            } else {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, this.e, new IntentFilter());
            }
            boolean booleanExtra = getIntent().getBooleanExtra("is_guide", false);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(getIntent().getStringExtra("room_id"));
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJI()) {
                strLJIILLIIL = ProfileManager.VERSION;
            } else if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null) {
                strLJIILLIIL = roomMetaData.LJIILLIIL();
            } else {
                strLJIILLIIL = null;
            }
            String string = getResources().getString(R.string.__res_0x7f11ba6d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{X3(strLJIILLIIL)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            if (booleanExtra) {
                String string2 = getResources().getString(C726002lj.LIZIZ.showFloatWindowContentResId());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                str = String.format(string2, Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                String string3 = getResources().getString(R.string.__res_0x7f11ba6b);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                str = String.format(string3, Arrays.copyOf(new Object[]{X3(strLJIILLIIL)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            XrPermissionDialog xrPermissionDialog = new XrPermissionDialog(this, booleanExtra, str2, str, new InterfaceC1873207Ff() { // from class: X.0xNP
                /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
                @Override // X.InterfaceC1873207Ff
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ() throws org.json.JSONException {
                    /*
                        r14 = this;
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r3 = r14.LIZ
                        r3.getClass()
                        int r1 = android.os.Build.VERSION.SDK_INT
                        r0 = 24
                        if (r1 < r0) goto L8b
                        X.C19590911e4.LJ(r3)
                    Le:
                        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
                        android.content.Intent r0 = r3.getIntent()
                        java.lang.String r4 = "room_id"
                        java.lang.String r0 = r0.getStringExtra(r4)
                        com.bytedance.android.xr.group.room.XrRoomInfo r7 = X.C1817110xHG.LIZJ(r0)
                        com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
                        r13 = 1
                        if (r7 == 0) goto L89
                        com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
                        if (r0 == 0) goto L89
                        java.lang.Long r0 = r0.getFromImUid()
                        long r5 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
                        if (r0 == 0) goto L89
                        long r1 = r0.longValue()
                        int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                        if (r0 != 0) goto L89
                        r0 = 1
                    L3a:
                        java.lang.String r8 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
                        r1 = 0
                        if (r7 == 0) goto L87
                        com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
                    L43:
                        java.lang.String r9 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJII(r0)
                        if (r7 == 0) goto L85
                        java.lang.String r11 = r7.LJII()
                        com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
                        if (r0 == 0) goto L55
                        java.lang.Integer r1 = r0.getCallType()
                    L55:
                        java.lang.String r7 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r1)
                        android.content.Intent r0 = r3.getIntent()
                        java.lang.String r6 = r0.getStringExtra(r4)
                        android.content.Intent r1 = r3.getIntent()
                        java.lang.String r0 = "reason"
                        java.lang.String r10 = r1.getStringExtra(r0)
                        android.content.Intent r1 = r3.getIntent()
                        java.lang.String r0 = "source"
                        java.lang.String r12 = r1.getStringExtra(r0)
                        if (r12 != 0) goto L79
                        java.lang.String r12 = "none"
                    L79:
                        com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIZILJ(r6, r7, r8, r9, r10, r11, r12, r13)
                        java.lang.String r0 = "grant"
                        X.C1820910xNO.LIZ = r0
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r0 = r14.LIZ
                        r0.b = r13
                        return
                    L85:
                        r11 = r1
                        goto L55
                    L87:
                        r0 = r1
                        goto L43
                    L89:
                        r0 = 0
                        goto L3a
                    L8b:
                        X.C19590911e4.LJII(r3)
                        goto Le
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1820920xNP.LIZ():void");
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
                @Override // X.InterfaceC1873207Ff
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ() throws org.json.JSONException {
                    /*
                        r13 = this;
                        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r0 = r13.LIZ
                        android.content.Intent r0 = r0.getIntent()
                        java.lang.String r5 = "room_id"
                        java.lang.String r0 = r0.getStringExtra(r5)
                        com.bytedance.android.xr.group.room.XrRoomInfo r4 = X.C1817110xHG.LIZJ(r0)
                        com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
                        r3 = 1
                        if (r4 == 0) goto L98
                        com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
                        if (r0 == 0) goto L98
                        java.lang.Long r0 = r0.getFromImUid()
                        long r6 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
                        if (r0 == 0) goto L98
                        long r1 = r0.longValue()
                        int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                        if (r0 != 0) goto L98
                        r0 = 1
                    L2e:
                        java.lang.String r7 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
                        r10 = 0
                        if (r4 == 0) goto L96
                        com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
                    L37:
                        java.lang.String r8 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJII(r0)
                        if (r4 == 0) goto L94
                        com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
                        if (r0 == 0) goto L94
                        java.lang.Integer r0 = r0.getCallType()
                    L45:
                        java.lang.String r6 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r0)
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r0 = r13.LIZ
                        android.content.Intent r0 = r0.getIntent()
                        java.lang.String r5 = r0.getStringExtra(r5)
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r0 = r13.LIZ
                        android.content.Intent r1 = r0.getIntent()
                        java.lang.String r0 = "reason"
                        java.lang.String r9 = r1.getStringExtra(r0)
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r0 = r13.LIZ
                        android.content.Intent r1 = r0.getIntent()
                        java.lang.String r0 = "source"
                        java.lang.String r11 = r1.getStringExtra(r0)
                        if (r11 != 0) goto L6f
                        java.lang.String r11 = "none"
                    L6f:
                        if (r4 == 0) goto L75
                        java.lang.String r10 = r4.LJII()
                    L75:
                        r12 = 0
                        com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIZILJ(r5, r6, r7, r8, r9, r10, r11, r12)
                        java.lang.String r0 = "cancel"
                        X.C1820910xNO.LIZ = r0
                        java.lang.ref.WeakReference<com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback> r0 = com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity.g
                        if (r0 == 0) goto L8c
                        java.lang.Object r0 = r0.get()
                        com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback r0 = (com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback) r0
                        if (r0 == 0) goto L8c
                        r0.onDenied()
                    L8c:
                        com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity r0 = r13.LIZ
                        r0.c = r3
                        r0.finish()
                        return
                    L94:
                        r0 = r10
                        goto L45
                    L96:
                        r0 = r10
                        goto L37
                    L98:
                        r0 = 0
                        goto L2e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1820920xNP.LIZIZ():void");
                }
            });
            this.d = xrPermissionDialog;
            xrPermissionDialog.setCancelable(false);
            XrPermissionDialog xrPermissionDialog2 = this.d;
            if (xrPermissionDialog2 != null) {
                xrPermissionDialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0xNQ
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws JSONException {
                        ServerRoom serverRoom2;
                        String strLJII;
                        PermissionRequestCallback permissionRequestCallback;
                        ServerRoom serverRoom3;
                        boolean z = false;
                        if (i != 4 || keyEvent.getAction() != 1) {
                            return false;
                        }
                        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
                        XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(this.a.getIntent().getStringExtra("room_id"));
                        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                        if (xrRoomInfoLIZJ2 != null && (serverRoom3 = xrRoomInfoLIZJ2.LIZJ) != null) {
                            Long fromImUid = serverRoom3.getFromImUid();
                            long jLIZJ = XrUserManager.LIZJ();
                            if (fromImUid != null && fromImUid.longValue() == jLIZJ) {
                                z = true;
                            }
                        }
                        String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(z);
                        Integer callType = null;
                        if (xrRoomInfoLIZJ2 != null) {
                            serverRoom2 = xrRoomInfoLIZJ2.LIZJ;
                        } else {
                            serverRoom2 = null;
                        }
                        String strLJII2 = XrRtcMonitorHelper.LJII(serverRoom2);
                        if (xrRoomInfoLIZJ2 != null) {
                            strLJII = xrRoomInfoLIZJ2.LJII();
                            ServerRoom serverRoom4 = xrRoomInfoLIZJ2.LIZJ;
                            if (serverRoom4 != null) {
                                callType = serverRoom4.getCallType();
                            }
                        } else {
                            strLJII = null;
                        }
                        String strLJI = XrRtcMonitorHelper.LJI(callType);
                        String stringExtra = this.a.getIntent().getStringExtra("room_id");
                        String stringExtra2 = this.a.getIntent().getStringExtra(MiPushCommandMessage.KEY_REASON);
                        String stringExtra3 = this.a.getIntent().getStringExtra("source");
                        if (stringExtra3 == null) {
                            stringExtra3 = "none";
                        }
                        XrRtcMonitorHelper.LJIIZILJ(stringExtra, strLJI, strLJIIIIZZ, strLJII2, stringExtra2, strLJII, stringExtra3, false);
                        C1820910xNO.LIZ = "cancel";
                        WeakReference<PermissionRequestCallback> weakReference = PermissionRequestDialogActivity.g;
                        if (weakReference != null && (permissionRequestCallback = weakReference.get()) != null) {
                            permissionRequestCallback.onDenied();
                        }
                        PermissionRequestDialogActivity permissionRequestDialogActivity = this.a;
                        permissionRequestDialogActivity.c = true;
                        permissionRequestDialogActivity.finish();
                        return true;
                    }
                });
            }
            XrPermissionDialog xrPermissionDialog3 = this.d;
            if (xrPermissionDialog3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(xrPermissionDialog3);
            }
        }
        EventBus.getDefault().register(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r13, android.view.KeyEvent r14) throws org.json.JSONException {
        /*
            r12 = this;
            long r3 = com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet.getInteractionEventType(r13)
            boolean r0 = X.C1261570ipE.LIZIZ()
            if (r0 == 0) goto L22
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
            boolean r0 = X.C1261510ip8.LIZ
            if (r0 == 0) goto L22
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Class<com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity> r0 = com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity.class
            java.lang.String r7 = r0.getName()
            r8 = 0
            X.C1261570ipE.LJ(r3, r5, r7, r8)
        L22:
            r0 = 4
            if (r13 != r0) goto La9
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "room_id"
            java.lang.String r0 = r0.getStringExtra(r4)
            com.bytedance.android.xr.group.room.XrRoomInfo r5 = X.C1817110xHG.LIZJ(r0)
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
            r3 = 1
            if (r5 == 0) goto Lb2
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r5.LIZJ
            if (r0 == 0) goto Lb2
            java.lang.Long r0 = r0.getFromImUid()
            long r6 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto Lb2
            long r1 = r0.longValue()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto Lb2
            r0 = 1
        L51:
            java.lang.String r6 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r0)
            r1 = 0
            if (r5 == 0) goto Lb0
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r5.LIZJ
        L5a:
            java.lang.String r7 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJII(r0)
            if (r5 == 0) goto Lae
            java.lang.String r9 = r5.LJII()
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r5.LIZJ
            if (r0 == 0) goto L6c
            java.lang.Integer r1 = r0.getCallType()
        L6c:
            java.lang.String r5 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r1)
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = r0.getStringExtra(r4)
            android.content.Intent r1 = r12.getIntent()
            java.lang.String r0 = "reason"
            java.lang.String r8 = r1.getStringExtra(r0)
            android.content.Intent r1 = r12.getIntent()
            java.lang.String r0 = "source"
            java.lang.String r10 = r1.getStringExtra(r0)
            if (r10 != 0) goto L90
            java.lang.String r10 = "none"
        L90:
            r11 = 0
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIZILJ(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r0 = "cancel"
            X.C1820910xNO.LIZ = r0
            java.lang.ref.WeakReference<com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback> r0 = com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity.g
            if (r0 == 0) goto La7
            java.lang.Object r0 = r0.get()
            com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback r0 = (com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback) r0
            if (r0 == 0) goto La7
            r0.onDenied()
        La7:
            r12.c = r3
        La9:
            boolean r0 = super.onKeyDown(r13, r14)
            return r0
        Lae:
            r9 = r1
            goto L6c
        Lb0:
            r0 = r1
            goto L5a
        Lb2:
            r0 = 0
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity.onKeyDown(int, android.view.KeyEvent):boolean");
    }
}
