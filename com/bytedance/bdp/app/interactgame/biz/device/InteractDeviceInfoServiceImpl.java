package com.bytedance.bdp.app.interactgame.biz.device;

import X.C1C2U;
import X.C438470H1e;
import X.C438480H1f;
import X.C472670IYs;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NetInfoUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.util.SystemInfoUtil;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class InteractDeviceInfoServiceImpl extends DeviceInfoService {
    public final BdpAppContext a;
    public final Lazy b;
    public final C438480H1f c;
    public final C438470H1e d;
    public final C1C2U e;
    public volatile int mCacheBattery;
    public volatile int mCacheWifiSignal;

    public final BdpAppContext getMAppContext() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService
    public RealtimeDeviceInfo getRealtimeDeviceInfo() {
        return this.e;
    }

    public final RealtimeDeviceInfo.DeviceScore getMCacheDeviceScore() {
        return (RealtimeDeviceInfo.DeviceScore) this.b.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        BdpAndroidComponentService bdpAndroidComponentService = (BdpAndroidComponentService) BdpManager.getInst().getService(BdpAndroidComponentService.class);
        bdpAndroidComponentService.unregisterReceiver(this.a.getApplicationContext(), this.c);
        bdpAndroidComponentService.unregisterReceiver(this.a.getApplicationContext(), this.d);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService
    public void onAppCreate() {
        try {
            BdpAndroidComponentService bdpAndroidComponentService = (BdpAndroidComponentService) BdpManager.getInst().getService(BdpAndroidComponentService.class);
            bdpAndroidComponentService.registerReceiver(this.a.getApplicationContext(), this.c, new IntentFilter("android.intent.action.BATTERY_CHANGED"), false);
            Application applicationContext = this.a.getApplicationContext();
            C438470H1e c438470H1e = this.d;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            bdpAndroidComponentService.registerReceiver(applicationContext, c438470H1e, intentFilter, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.dev.int126", "oappc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(getTAG(), e);
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS841S0100000_10(this, 15));
    }

    public final RealtimeDeviceInfo.ScreenInfo getViewInfo() {
        Application applicationContext = getAppContext().getApplicationContext();
        InteractViewService interactViewService = (InteractViewService) getAppContext().getService(InteractViewService.class);
        float pixelRadio = DevicesUtil.getPixelRadio(applicationContext);
        int viewWidth = interactViewService.getViewWidth();
        int viewHeight = interactViewService.getViewHeight();
        double d = pixelRadio;
        int iCeil = (int) Math.ceil(viewWidth / d);
        int iCeil2 = (int) Math.ceil(viewHeight / d);
        boolean z = false;
        if (Intrinsics.areEqual(((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).getLaunchType(), "independent")) {
            Pair<Integer, Integer> pairLIZ = C472670IYs.LIZ(getAppContext(), iCeil, iCeil2);
            if (iCeil != pairLIZ.getFirst().intValue()) {
                z = true;
            }
            iCeil = pairLIZ.getFirst().intValue();
            iCeil2 = pairLIZ.getSecond().intValue();
        }
        float fontSize = DevicesUtil.getFontSize(applicationContext);
        int iPx2dip = UIUtils.px2dip(applicationContext, DevicesUtil.getStatusBarHeight(applicationContext));
        RealtimeDeviceInfo.ViewSafeArea viewSafeAreaConstructSafeArea = SystemInfoUtil.constructSafeArea(this.a, iCeil, iCeil2, z);
        Intrinsics.checkNotNullExpressionValue(viewSafeAreaConstructSafeArea, "constructSafeArea(mAppCo… screenHeight, swappedWH)");
        return new RealtimeDeviceInfo.ScreenInfo(iCeil, iCeil2, iCeil, iCeil2, iPx2dip, viewSafeAreaConstructSafeArea, DevicesUtil.getPixelRadio(applicationContext), fontSize, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H1f] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0H1e] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1C2U] */
    public InteractDeviceInfoServiceImpl(BdpAppContext mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.a = mAppContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 20));
        this.c = new BroadcastReceiver() { // from class: X.0H1f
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
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(this.LIZ.getTAG(), intent.getAction(), Integer.valueOf(this.LIZ.mCacheBattery));
                    }
                }
            }
        };
        this.d = new BroadcastReceiver() { // from class: X.0H1e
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
                this.LIZ.mCacheWifiSignal = NetInfoUtil.getWifiSignalLevel(intent.getIntExtra("newRssi", 1));
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.LIZ.getTAG(), intent.getAction(), Integer.valueOf(this.LIZ.mCacheWifiSignal));
                }
            }
        };
        this.e = new RealtimeDeviceInfo() { // from class: X.1C2U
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
            public final RealtimeDeviceInfo.DeviceScore getDeviceScore() {
                RealtimeDeviceInfo.DeviceScore mCacheDeviceScore = this.LIZ.getMCacheDeviceScore();
                Intrinsics.checkNotNullExpressionValue(mCacheDeviceScore, "mCacheDeviceScore");
                return mCacheDeviceScore;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final String getDeviceId() {
                return BdpAppInfoUtil.getInstance().getDeviceId(this.LIZ.getAppContext().getAppInfo().getAppId());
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
