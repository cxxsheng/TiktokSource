package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import X.AbstractC988070bi6;
import X.C984690bce;
import X.C986110bew;
import X.C986250bfA;
import X.C986270bfC;
import X.C986280bfD;
import X.C986290bfE;
import X.C986330bfI;
import X.C986360bfL;
import X.C986370bfM;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2ViewCacheExtension;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS115S0201000_23;
import kotlin.jvm.internal.ALambdaS167S0101000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2ViewCacheExtension extends RecyclerView.ViewCacheExtension {
    public final NearbyC2FeedPrerenderManager LIZ;
    public final C984690bce LIZIZ;
    public final NearbyC2FeedPrerenderPoolManager LIZJ;
    public final List<C2Model> LIZLLL;
    public final List<Integer> LJ = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public final View getViewForPositionAndType(RecyclerView.Recycler recycler, final int i, int i2) {
        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager;
        NearbyC2CardData nearbyC2CardData;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String schema;
        boolean z;
        Direction direction;
        Direction value;
        boolean z2;
        List<Integer> listLIZJ;
        final int i3;
        MutableLiveData<Direction> mutableLiveData;
        RecyclerView.ViewHolder viewHolder;
        AbstractC988070bi6 abstractC988070bi6;
        RecyclerView.RecycledViewPool recycledViewPool;
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        if (this.LIZLLL == null || (nearbyC2FeedPrerenderManager = this.LIZ) == null || nearbyC2FeedPrerenderManager.LJIILL == null || this.LIZJ == null) {
            return null;
        }
        Function1<? super RecyclerView.Recycler, Unit> function1 = nearbyC2FeedPrerenderManager.LJIILIIL;
        if (function1 != null) {
            function1.invoke(recycler);
        }
        if (!this.LIZ.LJ()) {
            return null;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL, i);
        if (orNull instanceof NearbyC2CardData) {
            nearbyC2CardData = (NearbyC2CardData) orNull;
        } else {
            nearbyC2CardData = null;
        }
        if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && (schema = nearbyC2DynamicCard.getSchema()) != null) {
            boolean z3 = false;
            final C986290bfE c986290bfELJI = UtilsKt.LJI(schema, this.LIZ.LJIILL, false);
            if (c986290bfELJI == null) {
                return null;
            }
            List<C986290bfE> list = NearbyC2FeedPreRenderExp.LJIIIIZZ;
            if (list != null && !list.contains(c986290bfELJI)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager2 = this.LIZ;
            nearbyC2FeedPrerenderManager2.getClass();
            if (!nearbyC2FeedPrerenderManager2.LJFF) {
                RecyclerView recyclerView = nearbyC2FeedPrerenderManager2.LIZ;
                if (recyclerView != null) {
                    recycledViewPool = recyclerView.getRecycledViewPool();
                } else {
                    recycledViewPool = null;
                }
                if (!(recycledViewPool instanceof C986330bfI)) {
                    recycledViewPool = null;
                }
                if (recycledViewPool != null) {
                    size = recycledViewPool.size();
                } else {
                    size = 0;
                }
                NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = nearbyC2FeedPrerenderManager2.LIZIZ;
                if (nearbyC2FeedPrerenderPoolManager != null) {
                    synchronized (nearbyC2FeedPrerenderPoolManager) {
                        Iterator it = ((LinkedHashMap) nearbyC2FeedPrerenderPoolManager.LIZIZ).entrySet().iterator();
                        size2 = 0;
                        while (it.hasNext()) {
                            size2 += ((C986270bfC) ((Map.Entry) it.next()).getValue()).size();
                        }
                    }
                } else {
                    size2 = 0;
                }
                if (size + size2 >= ((Number) NearbyC2FeedPreRenderExp.LIZJ.getValue()).intValue()) {
                    RecyclerView recyclerView2 = nearbyC2FeedPrerenderManager2.LIZ;
                    if (recyclerView2 != null) {
                        recyclerView2.setItemViewCacheSize(((Number) NearbyC2FeedPreRenderExp.LJFF.getValue()).intValue());
                    }
                    C986110bew.LIZ(AFLambdaS321S0000000_23.get$arr$(73));
                    nearbyC2FeedPrerenderManager2.LJFF = true;
                }
            }
            C986250bfA c986250bfALJ = this.LIZJ.LJ(c986290bfELJI, new C986360bfL<>(i2, nearbyC2CardData));
            if (c986250bfALJ != null) {
                new ALambdaS115S0201000_23(c986250bfALJ, i, nearbyC2CardData, 1);
                if (c986250bfALJ.LIZ != -1) {
                    final int iHashCode = nearbyC2CardData.hashCode();
                    final int i4 = 1;
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            List<Integer> listLIZJ2;
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("session_id", String.valueOf(iHashCode)), TuplesKt.to("result", String.valueOf(i4)), TuplesKt.to("template", c986290bfELJI.toString()), TuplesKt.to("position", String.valueOf(i)));
                            int i5 = i4;
                            NearbyC2ViewCacheExtension nearbyC2ViewCacheExtension = this;
                            C986290bfE c986290bfE = c986290bfELJI;
                            if (i5 != 1) {
                                NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager2 = nearbyC2ViewCacheExtension.LIZJ;
                                if (nearbyC2FeedPrerenderPoolManager2 != null) {
                                    listLIZJ2 = nearbyC2FeedPrerenderPoolManager2.LIZJ(c986290bfE);
                                } else {
                                    listLIZJ2 = null;
                                }
                                mapMutableMapOf.put("prerender_positions", String.valueOf(listLIZJ2));
                            }
                            C1002310c54.LIZJ("feeds_prerendered_lynx_fetch", mapMutableMapOf);
                        }
                    });
                }
                C986370bfM c986370bfM = c986250bfALJ.LIZJ;
                if (c986370bfM != null) {
                    viewHolder = c986370bfM.LIZ;
                } else {
                    viewHolder = null;
                }
                if (viewHolder instanceof AbstractC988070bi6) {
                    abstractC988070bi6 = (AbstractC988070bi6) viewHolder;
                } else {
                    abstractC988070bi6 = null;
                }
                if (abstractC988070bi6 != null) {
                    abstractC988070bi6.getClass();
                    abstractC988070bi6.p = new C986280bfD<>(c986290bfELJI, nearbyC2CardData);
                }
                if (viewHolder == null) {
                    return null;
                }
                return viewHolder.itemView;
            }
            if (!((ArrayList) this.LJ).contains(Integer.valueOf(i))) {
                if (((ArrayList) this.LJ).size() >= 2) {
                    ((ArrayList) this.LJ).remove(0);
                }
                ((ArrayList) this.LJ).add(Integer.valueOf(i));
                NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager3 = this.LIZ;
                C984690bce c984690bce = this.LIZIZ;
                NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager2 = this.LIZJ;
                if (nearbyC2FeedPrerenderManager3 != null) {
                    direction = nearbyC2FeedPrerenderManager3.LJIIJ;
                } else {
                    direction = null;
                }
                if (c984690bce != null && (mutableLiveData = c984690bce.d) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                if (direction == value) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    i3 = -1;
                } else {
                    if (nearbyC2FeedPrerenderPoolManager2 != null) {
                        listLIZJ = nearbyC2FeedPrerenderPoolManager2.LIZJ(c986290bfELJI);
                    } else {
                        listLIZJ = null;
                    }
                    if (listLIZJ == null || listLIZJ.isEmpty()) {
                        z3 = true;
                    }
                    if (z3) {
                        i3 = -2;
                    } else if (i < ((Number) CollectionsKt___CollectionsKt.first((List) listLIZJ)).intValue()) {
                        i3 = -3;
                    } else if (i > ((Number) CollectionsKt___CollectionsKt.last((List) listLIZJ)).intValue()) {
                        i3 = -4;
                    } else {
                        i3 = -5;
                    }
                }
                final int iHashCode2 = nearbyC2CardData.hashCode();
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<Integer> listLIZJ2;
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("session_id", String.valueOf(iHashCode2)), TuplesKt.to("result", String.valueOf(i3)), TuplesKt.to("template", c986290bfELJI.toString()), TuplesKt.to("position", String.valueOf(i)));
                        int i5 = i3;
                        NearbyC2ViewCacheExtension nearbyC2ViewCacheExtension = this;
                        C986290bfE c986290bfE = c986290bfELJI;
                        if (i5 != 1) {
                            NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager22 = nearbyC2ViewCacheExtension.LIZJ;
                            if (nearbyC2FeedPrerenderPoolManager22 != null) {
                                listLIZJ2 = nearbyC2FeedPrerenderPoolManager22.LIZJ(c986290bfE);
                            } else {
                                listLIZJ2 = null;
                            }
                            mapMutableMapOf.put("prerender_positions", String.valueOf(listLIZJ2));
                        }
                        C1002310c54.LIZJ("feeds_prerendered_lynx_fetch", mapMutableMapOf);
                    }
                });
            }
            new ALambdaS167S0101000_23(i, nearbyC2CardData, 2);
            return null;
        }
        return null;
    }

    public NearbyC2ViewCacheExtension(NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager, C984690bce c984690bce, NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager, List<C2Model> list) {
        this.LIZ = nearbyC2FeedPrerenderManager;
        this.LIZIZ = c984690bce;
        this.LIZJ = nearbyC2FeedPrerenderPoolManager;
        this.LIZLLL = list;
    }
}
