package com.ss.android.ugc.aweme.live.livehostimpl;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BgBroadcastAccessibilityEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes35.dex */
public final class AudioAccessibilityService extends AccessibilityService {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String string;
        if (accessibilityEvent != null && accessibilityEvent.getEventType() == 32) {
            CharSequence packageName = accessibilityEvent.getPackageName();
            if (packageName == null || (string = packageName.toString()) == null) {
                string = "";
            }
            ILiveService service = Live.getService();
            if (service != null && service.eventBus() != null) {
                RxBus.LIZJ().LIZ(new BgBroadcastAccessibilityEvent(string));
            }
        }
    }

    public static void com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(AudioAccessibilityService audioAccessibilityService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        audioAccessibilityService.com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService__attachBaseContext$___twin___(context);
    }

    public static int com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(AudioAccessibilityService audioAccessibilityService, Intent intent, int i, int i2) {
        int iCom_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService__onStartCommand$___twin___ = audioAccessibilityService.com_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(AudioAccessibilityService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AudioAccessibilityService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(AudioAccessibilityService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_ugc_aweme_live_livehostimpl_AudioAccessibilityService__onStartCommand$___twin___;
    }
}
