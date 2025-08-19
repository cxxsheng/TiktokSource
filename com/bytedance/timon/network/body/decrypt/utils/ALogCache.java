package com.bytedance.timon.network.body.decrypt.utils;

import X.C1243260iLh;
import X.C1243490iM4;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;

/* loaded from: classes21.dex */
public final class ALogCache {
    public final Map<String, Pair<String, Throwable>> LIZ;

    public ALogCache() {
        int iLIZ;
        Lazy lazy = DownLinkEncryptionConfigManager.LIZ;
        C1243260iLh c1243260iLh = DownLinkEncryptionConfigManager.LIZIZ;
        if (c1243260iLh != null && (iLIZ = c1243260iLh.LIZ()) != 0 && Random.Default.nextInt(iLIZ) == 0) {
            this.LIZ = new LinkedHashMap();
        }
    }

    public final void LIZIZ() {
        final Map<String, Pair<String, Throwable>> map = this.LIZ;
        if (map != null) {
            final ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.network.body.decrypt.utils.ALogCache$report$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    for (Map.Entry entry : map.entrySet()) {
                        iLoggerLIZLLL.e((String) entry.getKey(), (String) ((Pair) entry.getValue()).getFirst(), (Throwable) ((Pair) entry.getValue()).getSecond());
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZ(ALogCache aLogCache, String str, String str2) {
        Map<String, Pair<String, Throwable>> map = aLogCache.LIZ;
        if (map != null) {
            map.put(str, new Pair<>(str2, null));
        }
    }
}
