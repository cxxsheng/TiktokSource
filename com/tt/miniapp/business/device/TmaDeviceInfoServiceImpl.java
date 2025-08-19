package com.tt.miniapp.business.device;

import android.R;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NetInfoUtil;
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
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.NavigationBarUtil;
import com.tt.miniapp.util.SystemInfoUtil;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TmaDeviceInfoServiceImpl extends DeviceInfoService {
    public final MiniAppContext mAppContext;
    public final TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1 mBatteryStateReceiver;
    public volatile int mCacheBattery;
    public volatile int mCacheWifiSignal;
    public final TmaDeviceInfoServiceImpl$mRealtimeDeviceInfo$1 mRealtimeDeviceInfo;
    public final TmaDeviceInfoServiceImpl$mWifiStateReceiver$1 mWifiStateReceiver;

    public final MiniAppContext getMAppContext() {
        return this.mAppContext;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService
    public RealtimeDeviceInfo getRealtimeDeviceInfo() {
        return this.mRealtimeDeviceInfo;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        BdpAndroidComponentService bdpAndroidComponentService = (BdpAndroidComponentService) BdpManager.getInst().getService(BdpAndroidComponentService.class);
        bdpAndroidComponentService.unregisterReceiver(this.mAppContext.getApplicationContext(), this.mBatteryStateReceiver);
        bdpAndroidComponentService.unregisterReceiver(this.mAppContext.getApplicationContext(), this.mWifiStateReceiver);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService
    public void onAppCreate() {
        try {
            BdpAndroidComponentService bdpAndroidComponentService = (BdpAndroidComponentService) BdpManager.getInst().getService(BdpAndroidComponentService.class);
            bdpAndroidComponentService.registerReceiver(this.mAppContext.getApplicationContext(), this.mBatteryStateReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"), false);
            Application applicationContext = this.mAppContext.getApplicationContext();
            TmaDeviceInfoServiceImpl$mWifiStateReceiver$1 tmaDeviceInfoServiceImpl$mWifiStateReceiver$1 = this.mWifiStateReceiver;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            bdpAndroidComponentService.registerReceiver(applicationContext, tmaDeviceInfoServiceImpl$mWifiStateReceiver$1, intentFilter, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.dev.tma3", "oappc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(getTAG(), e);
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS841S0100000_10(this, 136));
    }

    public final RealtimeDeviceInfo.ScreenInfo getViewInfo() {
        int measuredWidth;
        int iCeil;
        int iCeil2;
        View view;
        int iCeil3;
        int iCeil4;
        int iCeil5;
        Application applicationContext = getAppContext().getApplicationContext();
        MiniAppViewService miniAppViewService = (MiniAppViewService) getAppContext().getService(MiniAppViewService.class);
        float pixelRadio = DevicesUtil.getPixelRadio(applicationContext);
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class);
        FragmentActivity currentActivity = miniAppStatusService.getCurrentActivity();
        AppbrandSinglePage currentPage = null;
        if (currentActivity != null && miniAppStatusService.isFloatState()) {
            View viewFindViewById = currentActivity.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int width = viewFindViewById.getWidth();
                int height = viewFindViewById.getHeight();
                double d = pixelRadio;
                iCeil = (int) Math.ceil(width / d);
                iCeil2 = (int) Math.ceil(height / d);
                if (iCeil != 0) {
                }
            }
            double d2 = pixelRadio;
            iCeil = (int) Math.ceil(DevicesUtil.getScreenWidth(applicationContext) / d2);
            iCeil2 = (int) Math.ceil(DevicesUtil.getScreenHeight(applicationContext) / d2);
        } else {
            Object parent = miniAppViewService.getMiniAppView().getParent();
            if ((parent instanceof View) && (view = (View) parent) != null) {
                measuredWidth = view.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int measuredHeight = miniAppViewService.getMiniAppView().getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                double d3 = pixelRadio;
                iCeil = (int) Math.ceil(measuredWidth / d3);
                iCeil2 = (int) Math.ceil(measuredHeight / d3);
                if (iCeil != 0 || iCeil2 == 0) {
                }
            }
            double d22 = pixelRadio;
            iCeil = (int) Math.ceil(DevicesUtil.getScreenWidth(applicationContext) / d22);
            iCeil2 = (int) Math.ceil(DevicesUtil.getScreenHeight(applicationContext) / d22);
        }
        AppbrandViewWindowBase topNormalViewWindow = miniAppViewService.getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            int renderHeight = currentPage.getRenderHeight();
            if (renderHeight > 0) {
                iCeil3 = (int) Math.ceil(renderHeight / pixelRadio);
            } else {
                iCeil3 = iCeil2;
            }
            int renderWidth = currentPage.getRenderWidth();
            if (renderWidth > 0) {
                iCeil4 = (int) Math.ceil(renderWidth / pixelRadio);
            } else {
                iCeil4 = iCeil;
            }
        } else {
            iCeil3 = iCeil2;
            iCeil4 = iCeil;
        }
        float fontSize = DevicesUtil.getFontSize(applicationContext);
        if (!miniAppStatusService.isFloatState()) {
            iCeil5 = iCeil3;
        } else {
            int screenHeight = UIUtils.getScreenHeight(applicationContext);
            if (currentPage != null) {
                int measuredHeight2 = currentPage.getMeasuredHeight();
                if (measuredHeight2 != 0) {
                    screenHeight = measuredHeight2;
                }
                if (currentPage.isTabPage()) {
                    screenHeight -= (int) UIUtils.dip2Px(applicationContext, 50.0f);
                }
            }
            if (!TextUtils.equals("custom", NavigationBarUtil.getNavigationStyle(this.mAppContext))) {
                screenHeight -= UIUtils.getTitleBarHeight(applicationContext);
            }
            iCeil5 = (int) Math.ceil(screenHeight / pixelRadio);
        }
        int iPx2dip = UIUtils.px2dip(applicationContext, DevicesUtil.getStatusBarHeight(applicationContext));
        RealtimeDeviceInfo.ViewSafeArea viewSafeAreaConstructSafeArea = SystemInfoUtil.constructSafeArea(this.mAppContext, iCeil, iCeil2, false);
        Intrinsics.checkNotNullExpressionValue(viewSafeAreaConstructSafeArea, "constructSafeArea(mAppCo… screenHeight, swappedWH)");
        return new RealtimeDeviceInfo.ScreenInfo(iCeil, iCeil2, iCeil4, iCeil3, iPx2dip, viewSafeAreaConstructSafeArea, DevicesUtil.getPixelRadio(applicationContext), fontSize, iCeil5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl$mWifiStateReceiver$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl$mRealtimeDeviceInfo$1] */
    public TmaDeviceInfoServiceImpl(MiniAppContext mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        this.mBatteryStateReceiver = new BroadcastReceiver() { // from class: com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1
            public AsyncContext _async_context;

            public void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1__onReceive$___twin___(Context context, Intent intent) {
                String action;
                Intrinsics.checkNotNullParameter(context, "context");
                if (intent != null) {
                    action = intent.getAction();
                } else {
                    action = null;
                }
                if (Intrinsics.areEqual(action, "android.intent.action.BATTERY_CHANGED")) {
                    this.this$0.mCacheBattery = intent.getIntExtra("level", 0);
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(this.this$0.getTAG(), intent.getAction(), Integer.valueOf(this.this$0.mCacheBattery));
                    }
                }
            }

            public static void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1 tmaDeviceInfoServiceImpl$mBatteryStateReceiver$1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(tmaDeviceInfoServiceImpl$mBatteryStateReceiver$1, context, intent);
            }

            public static void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1 tmaDeviceInfoServiceImpl$mBatteryStateReceiver$1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                tmaDeviceInfoServiceImpl$mBatteryStateReceiver$1.com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mBatteryStateReceiver$1__onReceive$___twin___(context, intent);
            }
        };
        this.mWifiStateReceiver = new BroadcastReceiver() { // from class: com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl$mWifiStateReceiver$1
            public AsyncContext _async_context;

            public void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1__onReceive$___twin___(Context context, Intent intent) {
                String action;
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
                this.this$0.mCacheWifiSignal = NetInfoUtil.getWifiSignalLevel(intent.getIntExtra("newRssi", 1));
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.this$0.getTAG(), intent.getAction(), Integer.valueOf(this.this$0.mCacheWifiSignal));
                }
            }

            public static void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(TmaDeviceInfoServiceImpl$mWifiStateReceiver$1 tmaDeviceInfoServiceImpl$mWifiStateReceiver$1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(tmaDeviceInfoServiceImpl$mWifiStateReceiver$1, context, intent);
            }

            public static void com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(TmaDeviceInfoServiceImpl$mWifiStateReceiver$1 tmaDeviceInfoServiceImpl$mWifiStateReceiver$1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                tmaDeviceInfoServiceImpl$mWifiStateReceiver$1.com_tt_miniapp_business_device_TmaDeviceInfoServiceImpl$mWifiStateReceiver$1__onReceive$___twin___(context, intent);
            }
        };
        this.mRealtimeDeviceInfo = new RealtimeDeviceInfo() { // from class: com.tt.miniapp.business.device.TmaDeviceInfoServiceImpl$mRealtimeDeviceInfo$1
            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public int getBattery() {
                return this.this$0.mCacheBattery;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public RealtimeDeviceInfo.DeviceScore getDeviceScore() {
                return TmaDeviceInfoUtils.INSTANCE.getCacheDeviceScore();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public RealtimeDeviceInfo.ScreenInfo getScreenInfo() {
                return this.this$0.getViewInfo();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public int getWifiSignal() {
                return this.this$0.mCacheWifiSignal;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public String getDeviceId() {
                return BdpAppInfoUtil.getInstance().getDeviceId(this.this$0.getAppContext().getAppInfo().getAppId());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public String getLanguage() {
                Locale currentLocale = LocaleManager.getInst().getCurrentLocale(this.this$0.getAppContext().getApplicationContext());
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
