package com.minigame.merge.miniapp.business.device;

import X.C1783740wPR;
import X.C1C2W;
import X.C437830GzS;
import X.C484670Iso;
import X.C486620Ivx;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS284S0300000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TmgDeviceInfoServiceImpl extends DeviceInfoService {
    public final C484670Iso a;
    public final Lazy b;
    public final Lazy c;
    public final C437830GzS d;
    public final TmgDeviceInfoServiceImpl$mWifiStateReceiver$1 e;
    public final C1C2W f;
    public volatile int mCacheBattery;
    public volatile int mCacheWifiSignal;

    public final C484670Iso getMAppContext() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService
    public RealtimeDeviceInfo getRealtimeDeviceInfo() {
        return this.f;
    }

    public final RealtimeDeviceInfo.DeviceScore getMCacheDeviceScore() {
        return (RealtimeDeviceInfo.DeviceScore) this.b.getValue();
    }

    public final void tryGetDevicesInfo() {
        BdpPool.runOnAsyncIfMain(new ALambdaS841S0100000_10(this, 110));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        BdpAndroidComponentService bdpAndroidComponentService = (BdpAndroidComponentService) BdpManager.getInst().getService(BdpAndroidComponentService.class);
        try {
            bdpAndroidComponentService.unregisterReceiver(this.a.a, this.d);
            bdpAndroidComponentService.unregisterReceiver(this.a.a, this.e);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.dev.tmg", "odes", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(getTAG(), e);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService
    public void onAppCreate() {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a.a, this.d, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2);
                Application application = this.a.a;
                TmgDeviceInfoServiceImpl$mWifiStateReceiver$1 tmgDeviceInfoServiceImpl$mWifiStateReceiver$1 = this.e;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, tmgDeviceInfoServiceImpl$mWifiStateReceiver$1, intentFilter, 2);
            } else {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a.a, this.d, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                Application application2 = this.a.a;
                TmgDeviceInfoServiceImpl$mWifiStateReceiver$1 tmgDeviceInfoServiceImpl$mWifiStateReceiver$12 = this.e;
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.net.wifi.RSSI_CHANGED");
                intentFilter2.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application2, tmgDeviceInfoServiceImpl$mWifiStateReceiver$12, intentFilter2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.dev.tmg", "oappc", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(getTAG(), e);
        }
        final C486620Ivx foreBackgroundManager = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager();
        Intrinsics.checkNotNullExpressionValue(foreBackgroundManager, "appContext.getService(Mi…   .foreBackgroundManager");
        boolean z = !foreBackgroundManager.LIZIZ;
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("device init on appcreate process is background: ");
        sb.append(z);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        if (z) {
            foreBackgroundManager.LIZIZ(new C1783740wPR() { // from class: X.0wzc
                @Override // X.C1783740wPR, X.InterfaceC486690Iw4
                public final void onForeground() {
                    foreBackgroundManager.LJFF(this);
                    this.tryGetDevicesInfo();
                }
            });
        } else {
            tryGetDevicesInfo();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|(1:11)(2:8|(0))|12|(1:45)(4:16|(3:18|(2:20|(4:23|(1:25)|26|27))|43)(3:29|(2:(1:32)(1:36)|(1:34)(1:42))(2:(1:38)(1:41)|(0)(0))|35)|44|27)|28|106|46|(1:53)(1:52)|(3:57|104|58)|59|(4:108|78|(1:80)(1:81)|82)(14:63|112|64|110|65|(3:67|118|69)(1:68)|70|116|71|(2:120|73)(5:84|114|85|102|103)|100|101|102|103)|83|84|114|85|102|103|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02c8, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02c9, code lost:
    
        r9 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0123 A[PHI: r1 r8
      0x0123: PHI (r1v44 int) = (r1v40 int), (r1v46 int) binds: [B:39:0x0131, B:33:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r8v9 int) = (r8v5 int), (r8v11 int) binds: [B:39:0x0131, B:33:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0137 A[PHI: r1 r8
      0x0137: PHI (r1v42 int) = (r1v40 int), (r1v46 int) binds: [B:39:0x0131, B:33:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r8v7 int) = (r8v5 int), (r8v11 int) binds: [B:39:0x0131, B:33:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo.ScreenInfo getViewInfo() {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl.getViewInfo():com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo$ScreenInfo");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0GzS] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl$mWifiStateReceiver$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1C2W] */
    public TmgDeviceInfoServiceImpl(C484670Iso mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.a = mAppContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 128));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 366));
        this.d = new BroadcastReceiver() { // from class: X.0GzS
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                String action;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                if (Intrinsics.areEqual(action, "android.intent.action.BATTERY_CHANGED")) {
                    this.LIZ.mCacheBattery = intent.getIntExtra("level", 0);
                }
            }
        };
        this.e = new BroadcastReceiver() { // from class: com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl$mWifiStateReceiver$1
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                String action;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                String action2 = null;
                if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                if (!Intrinsics.areEqual(action, "android.net.wifi.RSSI_CHANGED")) {
                    if (intent != null) {
                        action2 = intent.getAction();
                    }
                    if (!Intrinsics.areEqual(action2, "android.net.wifi.WIFI_STATE_CHANGED")) {
                        return;
                    }
                }
                BdpPool.runOnAsyncIfMain(new ALambdaS284S0300000_10(this.LIZ, context, intent, 3));
            }
        };
        this.f = new RealtimeDeviceInfo() { // from class: X.1C2W
            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final int getBattery() {
                return this.LIZ.mCacheBattery;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final RealtimeDeviceInfo.ScreenInfo getScreenInfo() {
                return this.LIZ.getViewInfo();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final int getWifiSignal() {
                return this.LIZ.mCacheWifiSignal;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final String getDeviceId() {
                return HostAppInfoUtil.getInstance().getDeviceId();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final RealtimeDeviceInfo.DeviceScore getDeviceScore() {
                RealtimeDeviceInfo.DeviceScore mCacheDeviceScore = this.LIZ.getMCacheDeviceScore();
                Intrinsics.checkNotNullExpressionValue(mCacheDeviceScore, "mCacheDeviceScore");
                return mCacheDeviceScore;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final String getLanguage() {
                Locale currentLocale = LocaleManager.getInst().getCurrentLocale(this.LIZ.getAppContext().getApplicationContext());
                if (currentLocale == null) {
                    return null;
                }
                String language = currentLocale.getLanguage();
                String country = currentLocale.getCountry();
                if (!TextUtils.isEmpty(country)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(language);
                    sb.append('_');
                    sb.append(country);
                    return StringBuilderCache.release(sb);
                }
                return language;
            }
        };
    }
}
