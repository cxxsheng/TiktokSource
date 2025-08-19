package com.bytedance.android.xrtc.notification;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.ab.XrFix14NotificationANRExp;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public final class XRtcBackgroundIncomingCallService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        stopForeground(true);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Integer numValueOf;
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        Notification notification = null;
        if (intent != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("xrtc_notification_id", 20001));
            notification = (Notification) intent.getParcelableExtra("xrtc_notification_entity");
        } else {
            numValueOf = null;
        }
        if (notification != null && numValueOf != null) {
            notification.flags = 32;
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                iXrtcSdkServiceLJ.LJJIJIIJIL();
            }
            if (((Boolean) XrFix14NotificationANRExp.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 34) {
                startForeground(numValueOf.intValue(), notification, 2);
            } else {
                startForeground(numValueOf.intValue(), notification);
            }
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(XRtcBackgroundIncomingCallService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(XRtcBackgroundIncomingCallService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(XRtcBackgroundIncomingCallService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
