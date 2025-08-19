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
public final class DefaultRenderCardProvider implements InterfaceC986300bfF<C2Model> {
    public final RecyclerView LIZ;
    public final Function0<RecyclerView.Recycler> LIZIZ;

    public DefaultRenderCardProvider(RecyclerView recyclerView, Function0<RecyclerView.Recycler> recyclerGetInvoke) {
        Intrinsics.checkNotNullParameter(recyclerGetInvoke, "recyclerGetInvoke");
        this.LIZ = recyclerView;
        this.LIZIZ = recyclerGetInvoke;
    }

    @Override // X.InterfaceC986300bfF
    public final C986260bfB LIZ(Scene scene, int i, C986290bfE templateKey, C986360bfL<C2Model> dataKey) {
        RecyclerView.ViewHolder viewHolderCreateViewHolder;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView == null) {
            return new C986260bfB("CreateViewHolder", false, -1, null);
        }
        if (scene == Scene.FEEDS_SCROLL_ING) {
            return new C986260bfB("CreateViewHolder", false, -2, null);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null && (viewHolderCreateViewHolder = adapter.createViewHolder(this.LIZ, dataKey.LIZ)) != null && (viewHolderCreateViewHolder instanceof AbstractC988070bi6)) {
            AbstractC988070bi6 abstractC988070bi6 = (AbstractC988070bi6) viewHolderCreateViewHolder;
            if (abstractC988070bi6 instanceof C991940boL) {
                int iLJFF = UtilsKt.LJFF(abstractC988070bi6, this.LIZ, this.LIZIZ.invoke(), i);
                if (iLJFF != 1) {
                    return new C986260bfB("CreateViewHolder", false, iLJFF, null);
                }
                if (!abstractC988070bi6.f2768m) {
                    new ALambdaS70S0001000_23(i, 3);
                    return new C986260bfB("CreateViewHolder", false, -7, null);
                }
                new ALambdaS70S0001000_23(i, 4);
                return new C986260bfB("CreateViewHolder", true, 1, new C986250bfA(templateKey, new C986370bfM(viewHolderCreateViewHolder), NearbyC2FeedPrerenderPoolManager.State.INIT));
            }
        }
        return new C986260bfB("CreateViewHolder", false, -4, null);
    }
}
