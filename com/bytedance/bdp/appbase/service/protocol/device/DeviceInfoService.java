package com.bytedance.bdp.appbase.service.protocol.device;

import X.C1C2V;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NetInfoUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DeviceInfoService extends ContextService<BdpAppContext> {
    public final String TAG;
    public final C1C2V mRealtimeDeviceInfo;

    public void onAppCreate() {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public RealtimeDeviceInfo getRealtimeDeviceInfo() {
        return this.mRealtimeDeviceInfo;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final RegularDeviceInfo getRegularDeviceInfo() {
        return BdpDeviceInfoUtils.getRegularDeviceInfo();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1C2V] */
    public DeviceInfoService(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "DeviceInfoService";
        this.mRealtimeDeviceInfo = new RealtimeDeviceInfo() { // from class: X.1C2V
            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final int getBattery() {
                return DevicesUtil.getCurrentBattery(context.getApplicationContext());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final RealtimeDeviceInfo.DeviceScore getDeviceScore() {
                return new RealtimeDeviceInfo.DeviceScore(0.0d, 0.0d, 0.0d, 0.0d);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final int getWifiSignal() {
                return NetInfoUtil.getWifiSignal(context.getApplicationContext());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final String getDeviceId() {
                return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId(this.LIZ.getAppContext().getAppInfo().getAppId());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final String getLanguage() {
                Locale currentLocale = LocaleManager.getInst().getCurrentLocale(context.getApplicationContext());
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

            @Override // com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo
            public final RealtimeDeviceInfo.ScreenInfo getScreenInfo() {
                Context currentActivity = context.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = context.getApplicationContext();
                }
                int iCeil = (int) Math.ceil(DevicesUtil.getScreenWidth(currentActivity) / DevicesUtil.getPixelRadio(currentActivity));
                int screenHeight = (DevicesUtil.getScreenHeight(currentActivity) * iCeil) / DevicesUtil.getScreenWidth(currentActivity);
                return new RealtimeDeviceInfo.ScreenInfo(iCeil, screenHeight, (int) Math.ceil(WindowAdapterUtil.getScreenAvailableWidth(currentActivity) / DevicesUtil.getPixelRadio(currentActivity)), screenHeight, UIUtils.px2dip(currentActivity, DevicesUtil.getStatusBarHeight(currentActivity)), this.LIZ.constructSafeArea(currentActivity, iCeil, screenHeight), DevicesUtil.getPixelRadio(currentActivity), DevicesUtil.getFontSize(context.getApplicationContext()), -1);
            }
        };
    }

    public RealtimeDeviceInfo.ViewSafeArea constructSafeArea(Context context, int i, int i2) {
        int iPx2dip;
        int i3;
        try {
            iPx2dip = UIUtils.px2dip(context, DevicesUtil.getStatusBarHeight(context));
            i3 = i2 - iPx2dip;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.dev.dev34", "con6safare", "java/lang/Exception", ProfileManager.VERSION);
            iPx2dip = 0;
            BdpLogger.e(this.TAG, e);
            i3 = i2;
        }
        return new RealtimeDeviceInfo.ViewSafeArea(0, i, iPx2dip, i2, i, i3);
    }
}
