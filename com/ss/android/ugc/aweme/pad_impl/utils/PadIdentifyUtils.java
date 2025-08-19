package com.ss.android.ugc.aweme.pad_impl.utils;

import X.C0IIF;
import X.C109X;
import X.C440180H7t;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.experiment.settings.AndroidPadModelListSettings;
import com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils;
import com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils$mobDevInfo$1;
import com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils$mobNotInLibDevInfo$1;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class PadIdentifyUtils {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("pad_identify", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(246));
    public static volatile Boolean LIZJ;
    public static final C0IIF LIZLLL;
    public static boolean LJ;
    public static volatile boolean LJFF;
    public static final ReentrantLock LJI;
    public static final Condition LJII;
    public static long LJIIIIZZ;
    public static Boolean LJIIIZ;

    public static String LIZJ() {
        return (String) LIZIZ.getValue();
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        LJI = reentrantLock;
        LJII = reentrantLock.newCondition();
        if (C440180H7t.LIZJ()) {
            C0IIF c0iif = new ConfigurationCallbacks() { // from class: X.0IIF
                @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                public final void onChanged() {
                    C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                    Lazy lazy = AndroidPadModelListSettings.LIZ;
                    boolean zLIZ = c385001UvLJ.LIZ("android_pad_model_white_list", "com/ss/android/ugc/aweme/pad_impl/experiment/settings/AndroidPadModelListSettings", "ExpGroup1", false);
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    C0IIF c0iif2 = PadIdentifyUtils.LIZLLL;
                    if (c0iif2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configurationCallbacks");
                        c0iif2 = null;
                    }
                    settingsManager.unregisterConfigurationCallbacks(c0iif2);
                    GlobalScope globalScope = GlobalScope.INSTANCE;
                    BuildersKt__Builders_commonKt.launch$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PadIdentifyUtils$mobDevInfo$1(zLIZ, null), 2, null);
                    if (zLIZ) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PadIdentifyUtils$mobNotInLibDevInfo$1(null), 2, null);
                }
            };
            LIZLLL = c0iif;
            SettingsManager.getInstance().registerConfigurationCallbacks(c0iif);
        }
    }

    public static boolean LIZIZ() {
        try {
            return Intrinsics.areEqual(DeviceUtils.getSystemProperty("ro.build.characteristics"), "tablet");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ut.pad2", "chistab4", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("PadIdentifyUtils", "get tablet properties error");
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x033d A[Catch: all -> 0x037a, TryCatch #3 {all -> 0x037a, blocks: (B:87:0x031f, B:89:0x032a, B:91:0x032e, B:92:0x0332, B:96:0x033d, B:99:0x0344, B:101:0x034b, B:103:0x0351), top: B:122:0x031f }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [double] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils.LIZ():boolean");
    }
}
