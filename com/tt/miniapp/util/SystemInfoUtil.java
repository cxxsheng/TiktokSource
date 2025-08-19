package com.tt.miniapp.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class SystemInfoUtil {
    public static RealtimeDeviceInfo.DeviceScore getDeviceScores(Context context) {
        double dOptDouble;
        double dOptDouble2;
        double dOptDouble3;
        JSONObject jSONObject = SettingsDAO.getJSONObject(context, Settings.BDP_DEVICE_SCORES);
        double dOptDouble4 = 0.0d;
        if (jSONObject != null) {
            if (!"0".equals(jSONObject.optString("cpu", "0"))) {
                dOptDouble = jSONObject.optDouble("cpu", 0.0d);
            } else {
                dOptDouble = 0.0d;
            }
            if (!"0".equals(jSONObject.optString("gpu", "0"))) {
                dOptDouble2 = jSONObject.optDouble("gpu", 0.0d);
            } else {
                dOptDouble2 = 0.0d;
            }
            if (!"0".equals(jSONObject.optString("memory", "0"))) {
                dOptDouble3 = jSONObject.optDouble("memory", 0.0d);
            } else {
                dOptDouble3 = 0.0d;
            }
            if (!"0".equals(jSONObject.optString("overall", "0"))) {
                dOptDouble4 = jSONObject.optDouble("overall", 0.0d);
            }
        } else {
            dOptDouble = 0.0d;
            dOptDouble2 = 0.0d;
            dOptDouble3 = 0.0d;
        }
        return new RealtimeDeviceInfo.DeviceScore(dOptDouble, dOptDouble2, dOptDouble3, dOptDouble4);
    }

    public static RealtimeDeviceInfo.ViewSafeArea constructSafeArea(BdpAppContext bdpAppContext, int i, int i2, boolean z) {
        int iCeil;
        int iPx2dip;
        int i3;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        int i4 = i;
        int iCeil2 = i2;
        Application applicationContext = bdpAppContext.getApplicationContext();
        int i5 = 0;
        try {
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            if (currentActivity != null && Build.VERSION.SDK_INT >= 28 && (rootWindowInsets = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow()).getRootWindowInsets()) != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null && Build.VERSION.SDK_INT >= 28) {
                iPx2dip = (int) Math.ceil(displayCutout.getSafeInsetLeft() / DevicesUtil.getPixelRadio(applicationContext));
                try {
                    int iCeil3 = (int) Math.ceil(displayCutout.getSafeInsetTop() / DevicesUtil.getPixelRadio(applicationContext));
                    if (z) {
                        try {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("tma_SystemInfoUtil", "constructSafeArea swap safeArea Left Top when swappedWH.", "width:", Integer.valueOf(i4), "height:", Integer.valueOf(iCeil2), "safeAreaLeft:", Integer.valueOf(iCeil3), "safeAreaTop:", Integer.valueOf(iPx2dip));
                            }
                            i5 = iPx2dip;
                            iPx2dip = iCeil3;
                        } catch (Exception e) {
                            e = e;
                            i5 = iCeil3;
                            iCeil = i4;
                            CatcherTrace.reportThrowable(e, "c.tt.m.uti.sys27", "con6safare", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            i3 = iCeil2;
                            return new RealtimeDeviceInfo.ViewSafeArea(i5, iCeil, iPx2dip, iCeil2, i4, i3);
                        }
                    } else {
                        i5 = iCeil3;
                    }
                    iCeil = i4 - ((int) Math.ceil(displayCutout.getSafeInsetRight() / DevicesUtil.getPixelRadio(applicationContext)));
                } catch (Exception e2) {
                    e = e2;
                    iCeil = i4;
                }
                try {
                    iCeil2 -= (int) Math.ceil(displayCutout.getSafeInsetBottom() / DevicesUtil.getPixelRadio(applicationContext));
                    i3 = iCeil2 - i5;
                    i4 = iCeil - iPx2dip;
                    int i6 = iPx2dip;
                    iPx2dip = i5;
                    i5 = i6;
                } catch (Exception e3) {
                    e = e3;
                    int i7 = iPx2dip;
                    iPx2dip = i5;
                    i5 = i7;
                    CatcherTrace.reportThrowable(e, "c.tt.m.uti.sys27", "con6safare", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    i3 = iCeil2;
                    return new RealtimeDeviceInfo.ViewSafeArea(i5, iCeil, iPx2dip, iCeil2, i4, i3);
                }
            } else {
                iPx2dip = UIUtils.px2dip(applicationContext, DevicesUtil.getStatusBarHeight(applicationContext));
                i3 = iCeil2 - iPx2dip;
                iCeil = i4;
            }
        } catch (Exception e4) {
            e = e4;
            iCeil = i4;
            iPx2dip = 0;
        }
        return new RealtimeDeviceInfo.ViewSafeArea(i5, iCeil, iPx2dip, iCeil2, i4, i3);
    }
}
