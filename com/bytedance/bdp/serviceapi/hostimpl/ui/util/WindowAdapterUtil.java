package com.bytedance.bdp.serviceapi.hostimpl.ui.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public class WindowAdapterUtil {
    public static Boolean isLargeScreenAndABOpen;

    public static boolean isInRange(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static boolean isLargeScreenAndABOpen() {
        Boolean bool = isLargeScreenAndABOpen;
        if (bool != null) {
            return bool.booleanValue();
        }
        BdpLargeScreenConfigBase bdpLargeScreenConfigBase = BdpLargeScreenConfigBase.INSTANCE;
        if (!bdpLargeScreenConfigBase.enableDeviceAdapt()) {
            Boolean bool2 = Boolean.FALSE;
            isLargeScreenAndABOpen = bool2;
            return bool2.booleanValue();
        }
        if (!bdpLargeScreenConfigBase.enableLibVersion()) {
            Boolean bool3 = Boolean.FALSE;
            isLargeScreenAndABOpen = bool3;
            return bool3.booleanValue();
        }
        BdpWindowAdapterABService bdpWindowAdapterABService = (BdpWindowAdapterABService) BdpManager.getInst().getService(BdpWindowAdapterABService.class);
        if (!bdpWindowAdapterABService.enableAB()) {
            Boolean bool4 = Boolean.FALSE;
            isLargeScreenAndABOpen = bool4;
            return bool4.booleanValue();
        }
        if (bdpWindowAdapterABService.isFold()) {
            isLargeScreenAndABOpen = Boolean.valueOf(bdpLargeScreenConfigBase.getPadOptFoldEnable());
        } else {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            int screenHeight = DevicesUtil.getScreenHeight(hostApplication);
            int screenWidth = DevicesUtil.getScreenWidth(hostApplication);
            double padOptLargeScreenWidthHeightRate = bdpLargeScreenConfigBase.getPadOptLargeScreenWidthHeightRate();
            int padOptLargeScreenWidthMin = bdpLargeScreenConfigBase.getPadOptLargeScreenWidthMin();
            boolean z = false;
            if (screenHeight == 0 || screenWidth == 0) {
                return false;
            }
            if (screenHeight > screenWidth) {
                if (screenWidth / (screenHeight * 1.0d) >= padOptLargeScreenWidthHeightRate && screenWidth >= padOptLargeScreenWidthMin) {
                    z = true;
                }
                isLargeScreenAndABOpen = Boolean.valueOf(z);
            } else {
                if (screenHeight / (screenWidth * 1.0d) >= padOptLargeScreenWidthHeightRate && screenHeight >= padOptLargeScreenWidthMin) {
                    z = true;
                }
                isLargeScreenAndABOpen = Boolean.valueOf(z);
            }
        }
        return isLargeScreenAndABOpen.booleanValue();
    }

    public static Activity getActivityByContext(Context context) {
        while (context instanceof ContextWrapper) {
            try {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ui.uti.WindowAdapterUtil", "getActivityByContext", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static int getPaddingMin0(Context context) {
        Activity activityByContext = getActivityByContext(context);
        if (activityByContext != null && (activityByContext instanceof WindowAdapterActivity)) {
            return ((WindowAdapterActivity) activityByContext).getPaddingMin0();
        }
        return 0;
    }

    public static boolean isAdaptLargeScreen(Context context) {
        Activity activityByContext = getActivityByContext(context);
        if (activityByContext != null && (activityByContext instanceof WindowAdapterActivity)) {
            return ((WindowAdapterActivity) activityByContext).isAdaptLargeScreen();
        }
        return false;
    }

    public static boolean isAdaptLargeScreenAndEnableOrientation(Context context) {
        if (isAdaptLargeScreen(context) && BdpLargeScreenConfigBase.INSTANCE.getPadOptOrientationEnable()) {
            return true;
        }
        return false;
    }

    public static int getScreenAvailableWidth(Context context) {
        Activity activityByContext;
        int paddingMin0;
        if (context == null) {
            context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
        int screenWidth = DevicesUtil.getScreenWidth(context);
        if (isLargeScreenAndABOpen() && (activityByContext = getActivityByContext(context)) != null && (activityByContext instanceof WindowAdapterActivity) && (paddingMin0 = screenWidth - (((WindowAdapterActivity) activityByContext).getPaddingMin0() * 2)) > 0) {
            return paddingMin0;
        }
        return screenWidth;
    }

    public static int getScreenAvailableWidthByResizeable(Context context, boolean z) {
        float screenHeight;
        if (context == null) {
            context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
        float screenWidth = DevicesUtil.getScreenWidth(context);
        if (!isLargeScreenAndABOpen()) {
            return (int) screenWidth;
        }
        if (!z) {
            if (screenWidth >= UIUtils.dip2Px(context, 600.0f)) {
                screenHeight = (int) ((DevicesUtil.getScreenHeight(context) * 375.0d) / 812.0d);
            } else {
                screenHeight = screenWidth;
            }
            return (int) Math.min(screenHeight, screenWidth);
        }
        if (!isInRange(screenWidth, 0.0f, UIUtils.dip2Px(context, 703.0f))) {
            if (isInRange(screenWidth, UIUtils.dip2Px(context, 704.0f), UIUtils.dip2Px(context, 1023.0f))) {
                screenWidth = UIUtils.dip2Px(context, 540.0f);
            } else {
                screenWidth = UIUtils.dip2Px(context, 620.0f);
            }
        }
        return (int) screenWidth;
    }
}
