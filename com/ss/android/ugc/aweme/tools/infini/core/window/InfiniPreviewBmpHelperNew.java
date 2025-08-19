package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.InterfaceC741680SwN;
import android.util.LruCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;

/* loaded from: classes11.dex */
public final class InfiniPreviewBmpHelperNew extends BaseInfiniPreviewBmpHelper {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 452));

    @Override // com.ss.android.ugc.aweme.tools.infini.core.window.BaseInfiniPreviewBmpHelper
    public final LruCache<Integer, InterfaceC741680SwN> LIZ() {
        return (LruCache) this.LIZJ.getValue();
    }
}
