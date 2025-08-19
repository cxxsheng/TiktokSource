package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.vh;

import X.AbstractC988070bi6;
import X.C986250bfA;
import X.C986260bfB;
import X.C986290bfE;
import X.C986360bfL;
import X.C986370bfM;
import X.C991940boL;
import X.InterfaceC986300bfF;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS70S0001000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecyclerViewPoolProvider implements InterfaceC986300bfF<C2Model> {
    public final Function0<RecyclerView.Recycler> LIZ;
    public final RecyclerView LIZIZ;

    public RecyclerViewPoolProvider(RecyclerView recyclerView, Function0 recyclerGetInvoke) {
        Intrinsics.checkNotNullParameter(recyclerGetInvoke, "recyclerGetInvoke");
        this.LIZ = recyclerGetInvoke;
        this.LIZIZ = recyclerView;
    }

    @Override // X.InterfaceC986300bfF
    public final C986260bfB LIZ(Scene scene, int i, C986290bfE templateKey, C986360bfL<C2Model> dataKey) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView == null) {
            return new C986260bfB("RecyclerViewPool", false, -1, null);
        }
        if (scene == Scene.FEEDS_SCROLL_ING) {
            return new C986260bfB("RecyclerViewPool", false, -2, null);
        }
        RecyclerView.ViewHolder recycledView = recyclerView.getRecycledViewPool().getRecycledView(dataKey.LIZ);
        if (recycledView instanceof AbstractC988070bi6) {
            AbstractC988070bi6 abstractC988070bi6 = (AbstractC988070bi6) recycledView;
            abstractC988070bi6.getClass();
            if (abstractC988070bi6 instanceof C991940boL) {
                if (!abstractC988070bi6.f2768m && (iLJFF = UtilsKt.LJFF(abstractC988070bi6, this.LIZIZ, this.LIZ.invoke(), i)) != 1) {
                    new ALambdaS70S0001000_23(i, 5);
                    return new C986260bfB("RecyclerViewPool", false, iLJFF, null);
                }
                if (!abstractC988070bi6.f2768m) {
                    new ALambdaS70S0001000_23(i, 6);
                    return new C986260bfB("RecyclerViewPool", false, -7, null);
                }
                new ALambdaS70S0001000_23(i, 7);
                return new C986260bfB("RecyclerViewPool", true, 1, new C986250bfA(templateKey, new C986370bfM(recycledView), NearbyC2FeedPrerenderPoolManager.State.INIT));
            }
        }
        new ALambdaS70S0001000_23(i, 8);
        return new C986260bfB("RecyclerViewPool", false, -4, null);
    }
}
