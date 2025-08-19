package com.bytedance.ies.bullet.secure;

import X.C1522490pc4;
import X.C1522530pc8;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.bullet.base.depend.INetworkDepend;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HybridSecureManager {
    public static final Lazy<HybridSecureManager> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(161));
    public HybridSecureConfig LIZ;
    public final Map<String, HybridSecureConfig> LIZIZ = new LinkedHashMap();

    public final ArgusContainerDelegate LIZIZ() {
        HybridSecureConfig hybridSecureConfig = this.LIZ;
        if (hybridSecureConfig != null && hybridSecureConfig.LJ) {
            C1522530pc8.LIZ.getClass();
            if (C1522530pc8.LIZIZ != null) {
                Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
                if (!C1522490pc4.LIZ().LIZ) {
                    C1522530pc8.LIZ();
                    return new ArgusContainerDelegate();
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final HybridSecureConfig LIZ(String bid) {
        HybridSecureConfig hybridSecureConfig;
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (Intrinsics.areEqual("default_bid", bid)) {
            HybridLogger.INSTANCE.i("HybridSecureManager", "getSecureConfig: get global config", null, null);
            return this.LIZ;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSecureConfig: get config for ");
        sb.append(bid);
        hybridLogger.i("HybridSecureManager", StringBuilderCache.release(sb), null, null);
        HybridSecureConfig hybridSecureConfig2 = (HybridSecureConfig) ((LinkedHashMap) this.LIZIZ).get(bid);
        if (hybridSecureConfig2 != null && (hybridSecureConfig = this.LIZ) != null) {
            HybridSecureConfig hybridSecureConfigLIZ = hybridSecureConfig.LIZ();
            Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> function3 = hybridSecureConfig2.LIZ;
            if (function3 != null) {
                hybridSecureConfigLIZ.LIZ = function3;
            }
            Function3<? super Context, ? super String, ? super Function0<Unit>, ? extends View> function32 = hybridSecureConfig2.LIZIZ;
            if (function32 != null) {
                hybridSecureConfigLIZ.LIZIZ = function32;
            }
            INetworkDepend iNetworkDepend = hybridSecureConfig2.LIZJ;
            if (iNetworkDepend != null) {
                hybridSecureConfigLIZ.LIZJ = iNetworkDepend;
            }
            SccConfig sccConfig = hybridSecureConfig2.LIZLLL;
            if (sccConfig == null) {
                return hybridSecureConfigLIZ;
            }
            SccConfig sccConfig2 = hybridSecureConfigLIZ.LIZLLL;
            if (sccConfig2 != null) {
                sccConfig2.LIZIZ(sccConfig);
                return hybridSecureConfigLIZ;
            }
            hybridSecureConfigLIZ.LIZLLL = sccConfig;
            return hybridSecureConfigLIZ;
        }
        return null;
    }
}
