package com.ss.android.ugc.aweme.im.abtest;

import X.C1740710vI2;
import X.C1750190vXK;
import X.C559630LqQ;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("strategy_config_data_opt_by_parcel")
/* loaded from: classes29.dex */
public final class StrategyConfigDataParcelOpt {
    public static final StrategyConfigDataParcelOpt LIZ = new StrategyConfigDataParcelOpt();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(287));

    public static StrategyConfigData LIZ(boolean z) {
        String str;
        if (((Number) LIZIZ.getValue()).intValue() == 0) {
            return null;
        }
        IMKevaConfig.Companion.getClass();
        long j = C1750190vXK.LIZ().getUidKeva().getLong("aweme_version_key", -1L);
        long jLJI = C1740710vI2.LJI();
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read currentVersionCode=");
        sb.append(jLJI);
        sb.append("  dataVersionCode=");
        sb.append(j);
        sb.append(" transform=");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            str = "aweme_config_data_transform_key";
        } else {
            str = "aweme_config_data_key";
        }
        if (j != jLJI) {
            if (j != -1) {
                C1750190vXK.LIZ().getUidKeva().erase(str);
            }
            return null;
        }
        byte[] bytes = C1750190vXK.LIZ().getUidKeva().getBytes(str, null);
        if (bytes == null) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("readData: currentVersionCode=");
        sb2.append(jLJI);
        sb2.append("  dataVersionCode=");
        sb2.append(j);
        sb2.append(" transform=");
        sb2.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        try {
            return (StrategyConfigData) AutoParcelManager.getInstance().unparcel(bytes, StrategyConfigData.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.str52", "rea", "java/lang/Throwable", ProfileManager.VERSION);
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().getUidKeva().erase(str);
            C559630LqQ.LIZLLL(th, true);
            IMModuleTag iMModuleTag2 = IMModuleTag.STRATEGY;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("readData: unparcel fail : ");
            sb3.append(Log.getStackTraceString(th));
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
            return null;
        }
    }
}
