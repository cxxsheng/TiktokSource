package com.ss.android.ugc.aweme.lancet;

import X.C461700Hwr;
import java.util.ServiceLoader;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ServiceLoaderLancet {
    public static <S> ServiceLoader<S> load(Class<S> cls) {
        if ((C461700Hwr.LIZIZ & 4) > 0) {
            C461700Hwr.LIZLLL();
        }
        return (ServiceLoader) Origin.call();
    }

    public static <S> ServiceLoader<S> load(Class<S> cls, ClassLoader classLoader) {
        if ((C461700Hwr.LIZIZ & 4) > 0) {
            C461700Hwr.LIZLLL();
        }
        return (ServiceLoader) Origin.call();
    }
}
