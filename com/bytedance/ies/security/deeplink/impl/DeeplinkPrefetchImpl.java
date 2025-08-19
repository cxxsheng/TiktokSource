package com.bytedance.ies.security.deeplink.impl;

import X.C1532150pre;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.security.deeplink.IDeepLinkSecurityService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.deeplink.impl.config.StrategyPrefetchV2;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class DeeplinkPrefetchImpl implements IDeepLinkSecurityService {
    public static volatile DeeplinkPrefetchImpl LIZJ;
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(38));

    public static DeeplinkPrefetchImpl LIZLLL() {
        if (LIZJ == null) {
            synchronized (DeeplinkPrefetchImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new DeeplinkPrefetchImpl();
                }
            }
        }
        return LIZJ;
    }

    public static IDeepLinkSecurityService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDeepLinkSecurityService.class, false);
        if (serviceFromMap != null) {
            return (IDeepLinkSecurityService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.bytedance.ies.security.deeplink.IDeepLinkSecurityService
    public final void LIZ(Context context) {
        long jLongValue;
        if (SettingsManager.getInstance().getBooleanValue("roma_schema_enabled", true)) {
            long jNanoTime = System.nanoTime();
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            String channelPath = GeckoUtils.getChannelPath("offlineX", c1532150pre.LIZ(), "roma_schema_config_v2");
            Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), "roma_schema_config_v2");
            StrategyPrefetchV2 strategyPrefetchV2 = StrategyPrefetchV2.LIZJ;
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (latestChannelVersion != null) {
                jLongValue = latestChannelVersion.longValue();
            } else {
                jLongValue = -1;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            strategyPrefetchV2.getClass();
            StrategyPrefetchV2.LIZLLL(context, channelPath, lValueOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadDeeplinkConfigV2 costTime: ");
            sb.append((System.nanoTime() - jNanoTime) / 1000);
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0265 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024d A[PHI: r21
      0x024d: PHI (r21v3 X.0iIK) = (r21v1 X.0iIK), (r21v10 X.0iIK) binds: [B:81:0x023b, B:85:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b9  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.Map] */
    @Override // com.bytedance.ies.security.deeplink.IDeepLinkSecurityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1241180iIL LIZIZ(X.C1238980iEn r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.security.deeplink.impl.DeeplinkPrefetchImpl.LIZIZ(X.0iEn, java.lang.String):X.0iIL");
    }
}
