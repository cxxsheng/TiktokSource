package com.ss.android.ugc.aweme.base.impl;

import X.C04O2;
import X.C0ZVU;
import X.C914630Zne;
import X.C936980aNh;
import X.C936990aNi;
import X.InterfaceC925600a5L;
import X.InterfaceC925620a5N;
import X.InterfaceC925660a5R;
import X.InterfaceC936920aNb;
import X.InterfaceC937000aNj;
import X.InterfaceC937240aO7;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBusinessBaseService implements InterfaceC925600a5L {
    @Override // X.InterfaceC925600a5L
    public InterfaceC925620a5N getALogService() {
        return C936980aNh.LIZJ();
    }

    @Override // X.InterfaceC925600a5L
    public C04O2 getLiveAppLogService() {
        return C936980aNh.LIZLLL();
    }

    @Override // X.InterfaceC925600a5L
    public InterfaceC936920aNb getLiveMonitorService() {
        return C936980aNh.LJIIIZ();
    }

    public InterfaceC937000aNj getImageLoaderService() {
        C936990aNi c936990aNi = null;
        if (!C936980aNh.LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = C936980aNh.LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LJI;
    }

    @Override // X.InterfaceC925600a5L
    public C0ZVU getLiveSettingService() {
        Lazy lazy = ServiceCache.LIZ;
        ((InterfaceC937240aO7) ServiceCache.LIZIZ(InterfaceC937240aO7.class)).initMidLayerIfNeed();
        return C936980aNh.LJIIJ();
    }

    @Override // X.InterfaceC925600a5L
    public InterfaceC925660a5R getNetworkService() {
        C936990aNi c936990aNi = null;
        if (!C936980aNh.LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = C936980aNh.LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LJ;
    }

    @Override // X.InterfaceC925600a5L
    public <T> T getLiveSettingValue(String key, T defaultValue) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Lazy lazy = ServiceCache.LIZ;
        ((InterfaceC937240aO7) ServiceCache.LIZIZ(InterfaceC937240aO7.class)).initMidLayerIfNeed();
        C0ZVU c0zvuLJIIJ = C936980aNh.LJIIJ();
        if (c0zvuLJIIJ == null || (t2 = (T) c0zvuLJIIJ.LIZ(new C914630Zne<>(key, defaultValue, defaultValue, defaultValue.getClass(), false))) == null) {
            return defaultValue;
        }
        return t2;
    }
}
