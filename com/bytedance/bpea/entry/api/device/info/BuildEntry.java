package com.bytedance.bpea.entry.api.device.info;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class BuildEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getSerial(Cert cert) {
        return Companion.getSerial(cert);
    }

    @JvmStatic
    public static final String getSerialUnsafe(Cert cert) {
        return Companion.getSerialUnsafe(cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getSerial(Cert cert) {
            try {
                return BuildEntry.Companion.getSerialUnsafe(cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BuildEntry$Companion", "gser4", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSerialUnsafe(Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_build_getSerial", 101200), (BuildEntry$Companion$getSerialUnsafe$1) new Function0<String>() { // from class: com.bytedance.bpea.entry.api.device.info.BuildEntry$Companion$getSerialUnsafe$1
                /* renamed from: com_bytedance_bpea_entry_api_device_info_BuildEntry$Companion$getSerialUnsafe$1_-1595850603_android_os_Build_SERIAL, reason: not valid java name */
                public static String m383x9ad47b67() {
                    if (HeliosOptimize.shouldSkip(102002, Build.class)) {
                        return Build.SERIAL;
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102002, Build.class, objArr)) {
                        return Build.SERIAL;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
                    extraInfo.setHashTokenValue(-1595850603);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102002, "android/os/Build", "SERIAL", Build.class, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(102002, "android/os/Build", "SERIAL", Build.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String str = Build.SERIAL;
                    heliosApiHook.postInvoke(102002, "android/os/Build", "SERIAL", Build.class, objArr, str, extraInfo, true);
                    return str;
                }

                /* renamed from: com_bytedance_bpea_entry_api_device_info_BuildEntry$Companion$getSerialUnsafe$1_-1595850603_android_os_Build_getSerial, reason: not valid java name */
                public static String m384x67f53e97() {
                    if (HeliosOptimize.shouldSkip(101200, Build.class)) {
                        return Build.getSerial();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(101200, Build.class, objArr)) {
                        return Build.getSerial();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(-1595850603);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String serial = Build.getSerial();
                    heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, serial, extraInfo, true);
                    return serial;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    if (Build.VERSION.SDK_INT >= 26) {
                        return m384x67f53e97();
                    }
                    return m383x9ad47b67();
                }
            });
        }
    }
}
