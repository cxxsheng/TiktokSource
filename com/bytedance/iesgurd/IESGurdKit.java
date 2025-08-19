package com.bytedance.iesgurd;

import X.C1557370qWK;
import X.C1557530qWa;
import X.C1560340qb7;
import X.C1560420qbF;
import X.InterfaceC1557390qWM;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class IESGurdKit {
    public static final Map<String, InterfaceC1557390qWM> LIZ = new ConcurrentHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IESGurdKit$debuggable$2) new Function0<Boolean>() { // from class: com.bytedance.iesgurd.IESGurdKit$debuggable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.geckox.debugtool.ui.GeckoDebugMenuActivity");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.iesgurd.IESGurdKit$debuggable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Boolean.valueOf(Result.m1873isSuccessimpl(objCreateFailure));
        }
    });

    public static long LIZIZ(String str, String str2) {
        boolean z;
        ChannelMeta channelMetaLIZJ;
        Long lLIZ;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || str2.length() == 0 || (channelMetaLIZJ = C1560340qb7.LIZJ(str, str2)) == null || channelMetaLIZJ.getForbidden() || (lLIZ = C1560340qb7.LIZ(str, str2, channelMetaLIZJ, "")) == null) {
            return 0L;
        }
        return lLIZ.longValue();
    }

    public static void LIZ(String str, String str2) {
        if (str.length() != 0 && str2.length() != 0) {
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            String str3 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
            if (str3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IESGurdKit.cleanCache: ");
                sb.append(str);
                sb.append('-');
                sb.append(str2);
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
                C1560340qb7.LJFF(str, str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str3);
                String str4 = File.separator;
                sb2.append(str4);
                sb2.append(str);
                sb2.append(str4);
                sb2.append(str2);
                C1560420qbF.LIZJ(new File(StringBuilderCache.release(sb2)));
                new C1557530qWa(CleanStrategy.BUSINESS_CALL, 1, str, str2, 0L, 0, ReportExperiment.MASK_REPORT).LIZIZ();
                C1557370qWK.LIZ(str, str2);
            }
        }
    }
}
