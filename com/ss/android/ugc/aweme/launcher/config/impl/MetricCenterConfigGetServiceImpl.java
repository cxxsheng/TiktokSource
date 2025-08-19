package com.ss.android.ugc.aweme.launcher.config.impl;

import X.C1289300jXx;
import X.C1289310jXy;
import X.C1289320jXz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.spi.IMetricCenterConfigGetService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class MetricCenterConfigGetServiceImpl implements IMetricCenterConfigGetService {
    public static final Lazy<C1289300jXx> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS325S0000000_27.get$arr$(974));

    public static MetricCenterConfigGetServiceImpl LIZLLL() {
        return new MetricCenterConfigGetServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.spi.IMetricCenterConfigGetService
    public final void LIZIZ() {
    }

    public static IMetricCenterConfigGetService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMetricCenterConfigGetService.class, false);
        if (serviceFromMap != null) {
            return (IMetricCenterConfigGetService) serviceFromMap;
        }
        return new MetricCenterConfigGetServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.spi.IMetricCenterConfigGetService
    public final Boolean getEnable() {
        C1289300jXx value = LIZ.getValue();
        if (value != null) {
            int iLIZ = value.LIZ();
            boolean z = true;
            if (1 != iLIZ) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.spi.IMetricCenterConfigGetService
    public final long getLimit() {
        if (LIZ.getValue() != null) {
            return r0.LIZJ();
        }
        return 5000L;
    }

    @Override // com.ss.android.ugc.aweme.spi.IMetricCenterConfigGetService
    public final Map<String, Integer> LIZ() {
        C1289300jXx value = LIZ.getValue();
        if (value != null) {
            HashMap map = new HashMap();
            List<C1289310jXy> listLIZIZ = value.LIZIZ();
            if (listLIZIZ != null) {
                for (C1289310jXy c1289310jXy : listLIZIZ) {
                    String strLIZ = c1289310jXy.LIZ();
                    List<C1289320jXz> listLIZIZ2 = c1289310jXy.LIZIZ();
                    if (listLIZIZ2 != null) {
                        for (C1289320jXz c1289320jXz : listLIZIZ2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZ);
                            sb.append(c1289320jXz.LIZIZ());
                            map.put(StringBuilderCache.release(sb), Integer.valueOf(c1289320jXz.LIZ()));
                        }
                    }
                }
            }
            return map;
        }
        return null;
    }
}
