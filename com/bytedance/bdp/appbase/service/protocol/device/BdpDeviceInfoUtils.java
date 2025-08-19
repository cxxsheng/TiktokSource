package com.bytedance.bdp.appbase.service.protocol.device;

import android.os.Build;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.TimeZone;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpDeviceInfoUtils {
    public static final BdpDeviceInfoUtils INSTANCE = new BdpDeviceInfoUtils();
    public static RegularDeviceInfo LIZ;

    @JvmStatic
    public static final RegularDeviceInfo getRegularDeviceInfo() {
        String strValueOf;
        RegularDeviceInfo regularDeviceInfo = LIZ;
        if (regularDeviceInfo == null) {
            try {
                strValueOf = String.valueOf(TimeZone.getDefault().getRawOffset() / 1000);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.dev.bdp73", "gtim7off1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BdpDeviceInfoUtils", "getTimezoneOffsetError", e);
                strValueOf = "";
            }
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            regularDeviceInfo = new RegularDeviceInfo("Android", RELEASE, MANUFACTURER, BRAND, MODEL, strValueOf);
            LIZ = regularDeviceInfo;
        }
        return regularDeviceInfo;
    }
}
