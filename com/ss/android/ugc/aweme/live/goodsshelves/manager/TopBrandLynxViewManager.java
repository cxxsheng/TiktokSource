package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import X.C2321491FnE;
import X.C2342311Gfi;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TopBrandLynxViewManager {
    public final String LIZ;
    public Map<String, Object> LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public Map<String, ? extends Object> LIZLLL;
    public final Lazy LJ;
    public final String LJFF;
    public C2321491FnE LJI;

    public TopBrandLynxViewManager() {
        this("");
    }

    public TopBrandLynxViewManager(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 282));
        this.LJFF = C2342311Gfi.LJIJ();
    }
}
