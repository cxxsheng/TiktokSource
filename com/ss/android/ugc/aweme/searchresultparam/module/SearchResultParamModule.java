package com.ss.android.ugc.aweme.searchresultparam.module;

import X.C0Z4H;
import X.C0ZHL;
import X.C1172670gVq;
import X.C1181130gjU;
import X.C897930Z4i;
import Y.AObjectS82S0200000_26;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultParamModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1164));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1165));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        String strLJIIJ;
        C1172670gVq c1172670gVq;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0)) != null && (c1172670gVq = (C1172670gVq) this.e.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIJ);
            sb.append(" 垂搜页面销毁");
            C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
            c1172670gVq.b.remove(strLJIIJ);
            c1172670gVq.c.remove(strLJIIJ);
            c1172670gVq.d.remove(strLJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H c0z4h = (C0Z4H) this.d.getValue();
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(this, moduleContext, 22));
        }
    }
}
