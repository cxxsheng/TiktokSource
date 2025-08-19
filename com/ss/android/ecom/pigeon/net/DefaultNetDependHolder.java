package com.ss.android.ecom.pigeon.net;

import X.C783000Ugp;
import android.content.Context;
import com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DefaultNetDependHolder {
    public static final DefaultNetDependHolder LIZ = new DefaultNetDependHolder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(149));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(150));
    public static C783000Ugp LIZLLL;

    public final IPigeonKVCacheDepend getPigeonDefaultCacheHandler() {
        return LIZLLL;
    }

    public final DefaultFrontierImpl getFrontierImpl() {
        return (DefaultFrontierImpl) LIZIZ.getValue();
    }

    public final DefaultHttpImpl getHttpImpl() {
        return (DefaultHttpImpl) LIZJ.getValue();
    }

    public final void createPigeonDefaultCacheHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZLLL = new C783000Ugp();
    }
}
