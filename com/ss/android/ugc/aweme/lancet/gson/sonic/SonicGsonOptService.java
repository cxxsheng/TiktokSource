package com.ss.android.ugc.aweme.lancet.gson.sonic;

import android.os.Build;
import android.os.Process;
import com.bytedance.android.common.sonic.SonicJsonParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interfaces.ISonicGsonOptService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SonicGsonOptService implements ISonicGsonOptService {
    public static volatile SonicGsonOptService singletonServiceImplInstanceOfSPI;
    public final String TAG = "SonicGsonOpt";
    public final Lazy isMainProcess$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(967));

    public static SonicGsonOptService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (SonicGsonOptService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new SonicGsonOptService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.ISonicGsonOptService
    public boolean isSonicGsonEnable() {
        return SonicGsonOpt.Companion.getSonicEnable();
    }

    private final boolean isMainProcess() {
        return ((Boolean) this.isMainProcess$delegate.getValue()).booleanValue();
    }

    private final boolean isSupportArm64() {
        return ArraysKt___ArraysKt.contains(supportedABIs(), "arm64-v8a");
    }

    private final boolean isApk64Bit() {
        try {
            return Process.is64Bit();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.gs.son4.son5", "isapk1bit2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.ISonicGsonOptService
    public void preloadSonicGsonLibrary() {
        if (isMainProcess() && isApk64Bit() && isSupportArm64()) {
            SonicJsonParser.isNeonSupported();
        }
    }

    private final String[] supportedABIs() {
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        if (SUPPORTED_ABIS.length == 0) {
            String str = Build.CPU_ABI2;
            if (str != null && str.length() != 0) {
                return new String[]{Build.CPU_ABI, str};
            }
            return new String[]{Build.CPU_ABI};
        }
        Intrinsics.checkNotNull(SUPPORTED_ABIS);
        return SUPPORTED_ABIS;
    }

    public static ISonicGsonOptService createISonicGsonOptServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISonicGsonOptService.class, z);
        if (serviceFromMap != null) {
            return (ISonicGsonOptService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.ISonicGsonOptService
    public void setSonicGsonEnable(boolean z) {
        if (!z) {
            SonicGsonOpt.Companion.setSonicEnable(false);
            return;
        }
        if (!isMainProcess()) {
            SonicGsonOpt.Companion.setSonicEnable(false);
        } else if (isApk64Bit() && isSupportArm64() && SonicJsonParser.isNeonSupported()) {
            SonicGsonOpt.Companion.setSonicEnable(true);
        } else {
            SonicGsonOpt.Companion.setSonicEnable(false);
        }
    }
}
