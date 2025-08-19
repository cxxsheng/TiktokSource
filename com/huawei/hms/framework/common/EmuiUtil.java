package com.huawei.hms.framework.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.android.os.BuildEx;

/* loaded from: classes3.dex */
public class EmuiUtil {
    public static int emuiType = -1;

    static {
        initEmuiType();
    }

    public static boolean isEMUI() {
        if (-1 != emuiType) {
            return true;
        }
        return false;
    }

    public static int getEMUIVersionCode() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        int iIntValue;
        Object staticFieldObj = ReflectionUtils.getStaticFieldObj("com.huawei.android.os.BuildEx$VERSION", "EMUI_SDK_INT");
        if (staticFieldObj != null) {
            try {
                iIntValue = ((Integer) staticFieldObj).intValue();
            } catch (ClassCastException e) {
                Logger.e("KPMS_Util_Emui", "getEMUIVersionCode ClassCastException:", e);
            }
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the emui version code is::");
        sb.append(iIntValue);
        Logger.d("KPMS_Util_Emui", StringBuilderCache.release(sb));
        return iIntValue;
    }

    public static boolean isUpPVersion() {
        if (ReflectionUtils.checkCompatible("com.huawei.android.os.BuildEx")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.huawei.android.os.BuildEx.VERSION.EMUI_SDK_INT: ");
            sb.append(BuildEx.VERSION.EMUI_SDK_INT);
            Logger.d("KPMS_Util_Emui", StringBuilderCache.release(sb));
            if (BuildEx.VERSION.EMUI_SDK_INT < 17) {
                return false;
            }
            return true;
        }
        Logger.w("KPMS_Util_Emui", "com.huawei.android.os.BuildEx : false");
        return false;
    }

    public static void initEmuiType() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        int eMUIVersionCode = getEMUIVersionCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEmuiType emuiVersionCode=");
        sb.append(eMUIVersionCode);
        Logger.d("KPMS_Util_Emui", StringBuilderCache.release(sb));
        if (eMUIVersionCode >= 17) {
            emuiType = 90;
        } else if (eMUIVersionCode >= 15) {
            emuiType = 81;
        } else if (eMUIVersionCode >= 14) {
            emuiType = 60;
        } else if (eMUIVersionCode >= 11) {
            emuiType = 50;
        } else if (eMUIVersionCode >= 10) {
            emuiType = 41;
        } else if (eMUIVersionCode >= 9) {
            emuiType = 40;
        } else if (eMUIVersionCode >= 8) {
            emuiType = 31;
        } else if (eMUIVersionCode >= 7) {
            emuiType = 30;
        }
        if (emuiType == -1) {
            Logger.i("KPMS_Util_Emui", "emuiType is unkown");
        }
    }
}
