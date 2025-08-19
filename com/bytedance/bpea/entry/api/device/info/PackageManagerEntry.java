package com.bytedance.bpea.entry.api.device.info;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS155S0101000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PackageManagerEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final List<ApplicationInfo> getInstalledApplications(PackageManager packageManager, int i, Cert cert) {
        return Companion.getInstalledApplications(packageManager, i, cert);
    }

    @JvmStatic
    public static final List<ApplicationInfo> getInstalledApplicationsUnsafe(PackageManager packageManager, int i, Cert cert) {
        return Companion.getInstalledApplicationsUnsafe(packageManager, i, cert);
    }

    @JvmStatic
    public static final List<PackageInfo> getInstalledPackages(PackageManager packageManager, int i, Cert cert) {
        return Companion.getInstalledPackages(packageManager, i, cert);
    }

    @JvmStatic
    public static final List<PackageInfo> getInstalledPackagesUnsafe(PackageManager packageManager, int i, Cert cert) {
        return Companion.getInstalledPackagesUnsafe(packageManager, i, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final List<ApplicationInfo> getInstalledApplications(PackageManager packageManager, int i, Cert cert) {
            List<ApplicationInfo> arrayList = new ArrayList<>();
            try {
                arrayList = PackageManagerEntry.Companion.getInstalledApplicationsUnsafe(packageManager, i, cert);
                return arrayList;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.PackageManagerEntry$Companion", "getInstalledApplications", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return arrayList;
            }
        }

        @JvmStatic
        public final List<ApplicationInfo> getInstalledApplicationsUnsafe(PackageManager packageManager, int i, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_packageManger_getInstalledApplications", 101304), new ALambdaS155S0101000_10(packageManager, i, 0));
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…ions(flags)\n            }");
            return (List) objCheckAndCall;
        }

        @JvmStatic
        public final List<PackageInfo> getInstalledPackages(PackageManager packageManager, int i, Cert cert) {
            List<PackageInfo> arrayList = new ArrayList<>();
            try {
                arrayList = PackageManagerEntry.Companion.getInstalledPackagesUnsafe(packageManager, i, cert);
                return arrayList;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.PackageManagerEntry$Companion", "getInstalledPackages", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return arrayList;
            }
        }

        @JvmStatic
        public final List<PackageInfo> getInstalledPackagesUnsafe(PackageManager packageManager, int i, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_packageManger_getInstalledPackages", 101309), new ALambdaS155S0101000_10(packageManager, i, 1));
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…ages(flags)\n            }");
            return (List) objCheckAndCall;
        }
    }
}
