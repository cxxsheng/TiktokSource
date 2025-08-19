package com.lynx.tasm.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.TextPaint;
import android.view.Display;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import java.util.Locale;

/* loaded from: classes46.dex */
public class DeviceUtils {
    public static String sCpuABI = null;
    public static Typeface sDefaultTypeface = null;
    public static int sIs64Bit = -1;
    public static boolean sIsMiui;
    public static boolean sIsMiuiInited;
    public static boolean sIsTypefaceInit;

    public static boolean isHuaWei() {
        return "HUAWEI".equals(Build.MANUFACTURER);
    }

    public static boolean is64BitDevice() {
        if (sIs64Bit == -1) {
            sIs64Bit = getCpuAbi().contains("64") ? 1 : 0;
        }
        if (sIs64Bit == 1) {
            return true;
        }
        return false;
    }

    public static boolean isMeizu() {
        String str = Build.BRAND;
        if (str == null || str.toLowerCase(Locale.ENGLISH).indexOf("meizu") <= -1) {
            return false;
        }
        return true;
    }

    public static boolean isMeizu15() {
        if (isMeizu()) {
            String str = Build.DEVICE;
            if (!android.text.TextUtils.isEmpty(str)) {
                return str.contains("15");
            }
            return false;
        }
        return false;
    }

    public static synchronized boolean isMiui() {
        if (!sIsMiuiInited) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    sIsMiui = true;
                }
            } catch (Exception unused) {
            }
            sIsMiuiInited = true;
        }
        return sIsMiui;
    }

    public static synchronized Typeface getDefaultTypeface() {
        if (!isMiui()) {
            return null;
        }
        if (sIsTypefaceInit) {
            return sDefaultTypeface;
        }
        try {
            TextPaint paint = new TextView(LynxEnv.inst().getAppContext()).getPaint();
            if (paint != null) {
                sDefaultTypeface = paint.getTypeface();
            }
        } catch (Exception unused) {
            LLog.e("Lynx", "get default typeface failed");
        }
        sIsTypefaceInit = true;
        return sDefaultTypeface;
    }

    public static String getCpuAbi() {
        if (sCpuABI == null) {
            try {
                StringBuilder sb = new StringBuilder();
                if (Build.SUPPORTED_ABIS.length > 0) {
                    int i = 0;
                    while (true) {
                        String[] strArr = Build.SUPPORTED_ABIS;
                        if (i >= strArr.length) {
                            break;
                        }
                        sb.append(strArr[i]);
                        if (i != strArr.length - 1) {
                            sb.append(", ");
                        }
                        i++;
                    }
                } else {
                    sb = new StringBuilder(Build.CPU_ABI);
                }
                if (android.text.TextUtils.isEmpty(sb.toString())) {
                    sCpuABI = "unknown";
                }
                sCpuABI = sb.toString();
            } catch (Exception unused) {
                LLog.e("DeviceUtils", "Lynx get unknown CPU ABIs");
                sCpuABI = "unknown";
            }
        }
        return sCpuABI;
    }

    public static float getRefreshRate(LynxContext lynxContext) {
        if (lynxContext == null) {
            return 60.0f;
        }
        return getRefreshRate(lynxContext.getContext());
    }

    public static float getRefreshRate(Context context) {
        Display display;
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        if (displayManager != null && (display = displayManager.getDisplay(0)) != null) {
            return display.getRefreshRate();
        }
        return 60.0f;
    }
}
