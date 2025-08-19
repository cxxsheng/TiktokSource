package com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.vh;

import X.AbstractC991550bni;
import X.C986020ben;
import X.C986250bfA;
import X.C986260bfB;
import X.C986290bfE;
import X.C986360bfL;
import X.C986370bfM;
import X.C992170boi;
import X.InterfaceC986300bfF;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS70S0001000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecyclerViewPoolProvider implements InterfaceC986300bfF<C992170boi> {
    public final Function0<RecyclerView.Recycler> LIZ;
    public final RecyclerView LIZIZ;

    public RecyclerViewPoolProvider(RecyclerView recyclerView, Function0 recyclerGetInvoke) {
        Intrinsics.checkNotNullParameter(recyclerGetInvoke, "recyclerGetInvoke");
        this.LIZ = recyclerGetInvoke;
        this.LIZIZ = recyclerView;
    }

    @Override // X.InterfaceC986300bfF
    public final C986260bfB LIZ(Scene scene, int i, C986290bfE templateKey, C986360bfL<C992170boi> dataKey) {
        int iLJ;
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
        if (recycledView instanceof AbstractC991550bni) {
            AbstractC991550bni abstractC991550bni = (AbstractC991550bni) recycledView;
            if (AbstractC991550bni.j.contains(Integer.valueOf(abstractC991550bni.getItemViewType()))) {
                if (!abstractC991550bni.i && (iLJ = UtilsKt.LJ(abstractC991550bni, this.LIZIZ, this.LIZ.invoke(), i)) != 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("卡片[position=");
                    sb.append(i);
                    sb.append("]从RecycledViewPool中获取到的ViewHolder没走bind");
                    C986020ben.LIZ(StringBuilderCache.release(sb));
                    return new C986260bfB("RecyclerViewPool", false, iLJ, null);
                }
                if (!abstractC991550bni.i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("卡片[position=");
                    sb2.append(i);
                    sb2.append("]从RecycledViewPool中获取到的ViewHolder尝试走bind失败");
                    C986020ben.LIZ(StringBuilderCache.release(sb2));
                    return new C986260bfB("RecyclerViewPool", false, -7, null);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("卡片[position=");
                sb3.append(i);
                sb3.append("]从RecycledViewPool中获取到ViewHolder用于预渲染");
                C986020ben.LIZ(StringBuilderCache.release(sb3));
                return new C986260bfB("RecyclerViewPool", true, 1, new C986250bfA(templateKey, new C986370bfM(recycledView), NearbyC2FeedPrerenderPoolManager.State.INIT));
            }
        }
        new ALambdaS70S0001000_23(i, 9);
        return new C986260bfB("RecyclerViewPool", false, -4, null);
    }
}
