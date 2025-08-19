package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache;

import X.C986110bew;
import X.C986290bfE;
import X.ComponentCallbacksC985810beS;
import X.InterfaceC985130bdM;
import X.InterfaceC986300bfF;
import X.InterfaceC986380bfN;
import Y.ASListenerS14S0100000_23;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.vh.DefaultRenderCardProvider;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.vh.RecyclerViewPoolProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS167S0101000_23;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS70S0001000_23;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2FeedPrerenderManager implements InterfaceC985130bdM {
    public final RecyclerView LIZ;
    public final NearbyC2FeedPrerenderPoolManager LIZIZ;
    public final List<C2Model> LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Future<?> LJIIIZ;
    public final Direction LJIIJ;
    public RecyclerView.Recycler LJIIJJI;
    public List<? extends RecyclerView.ViewHolder> LJIIL;
    public final Function1<? super RecyclerView.Recycler, Unit> LJIILIIL;
    public final Function0<RecyclerView.Recycler> LJIILJJIL;
    public final Map<String, C986290bfE> LJIILL;
    public final int LJIILLIIL;
    public final List<InterfaceC986300bfF<C2Model>> LJIIZILJ;
    public final ComponentCallbacksC985810beS LJIJ;

    @Override // X.InterfaceC985130bdM
    public final NearbyC2FeedPrerenderPoolManager LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        if (this.LJII && this.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        if (!LJ() && this.LJIIIZ == null) {
            this.LJIIIZ = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0bet
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII = true;
                }
            }, 10L, TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.util.ArrayList] */
    @Override // X.InterfaceC985130bdM
    public final void LIZLLL(final Scene scene, Direction direction) {
        int i;
        ArrayList arrayList;
        C2Model c2Model;
        NearbyC2CardData nearbyC2CardData;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String schema;
        List<C986290bfE> list;
        ?? EmptyList;
        ?? EmptyList2;
        RecyclerView recyclerView;
        List<RecyclerView.ViewHolder> scrapList;
        int size;
        C2Model c2Model2;
        NearbyC2CardData nearbyC2CardData2;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        String schema2;
        List<C986290bfE> list2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(direction, "direction");
        RecyclerView recyclerView2 = this.LIZ;
        if (recyclerView2 == null || !recyclerView2.isAttachedToWindow()) {
            return;
        }
        if (!LJ()) {
            new ALambdaS854S0100000_23(this, 46);
            return;
        }
        if (NearbyC2FeedPreRenderExp.LJIIJJI && scene != Scene.FEEDS_SCROLL_ING && this.LJ != 0) {
            C986110bew.LIZ(AFLambdaS321S0000000_23.get$arr$(75));
            return;
        }
        if (((List) NearbyC2FeedPreRenderExp.LIZLLL.getValue()).contains(scene)) {
            new ALambdaS854S0100000_23(scene, 47);
            return;
        }
        this.LJI = false;
        new ALambdaS854S0100000_23(scene, 48);
        int[] iArrLIZLLL = UtilsKt.LIZLLL(this.LIZ);
        new ALambdaS838S0100000_7(iArrLIZLLL, 1061);
        Direction direction2 = Direction.DOWN;
        if (direction == direction2) {
            i = iArrLIZLLL[1];
        } else {
            i = iArrLIZLLL[0];
        }
        if (direction == direction2) {
            arrayList = new ArrayList();
            while (true) {
                i++;
                if (arrayList.size() >= this.LJIILLIIL) {
                    break;
                }
                List<C2Model> list3 = this.LIZJ;
                if (list3 != null) {
                    size = list3.size();
                } else {
                    size = 0;
                }
                if (i >= size) {
                    break;
                }
                List<C2Model> list4 = this.LIZJ;
                if (list4 != null) {
                    c2Model2 = (C2Model) CollectionsKt___CollectionsKt.getOrNull(list4, i);
                } else {
                    c2Model2 = null;
                }
                if ((c2Model2 instanceof NearbyC2CardData) && (nearbyC2CardData2 = (NearbyC2CardData) c2Model2) != null && (nearbyC2DynamicCard2 = nearbyC2CardData2.getNearbyC2DynamicCard()) != null && (schema2 = nearbyC2DynamicCard2.getSchema()) != null && (list2 = NearbyC2FeedPreRenderExp.LJIIIIZZ) != null && CollectionsKt___CollectionsKt.contains(list2, UtilsKt.LJI(schema2, this.LJIILL, true))) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        } else {
            int i2 = this.LJIILLIIL;
            arrayList = new ArrayList();
            for (int i3 = i - 1; arrayList.size() < i2 && i3 >= 0; i3--) {
                List<C2Model> list5 = this.LIZJ;
                if (list5 != null) {
                    c2Model = (C2Model) CollectionsKt___CollectionsKt.getOrNull(list5, i3);
                } else {
                    c2Model = null;
                }
                if ((c2Model instanceof NearbyC2CardData) && (nearbyC2CardData = (NearbyC2CardData) c2Model) != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && (schema = nearbyC2DynamicCard.getSchema()) != null && (list = NearbyC2FeedPreRenderExp.LJIIIIZZ) != null && CollectionsKt___CollectionsKt.contains(list, UtilsKt.LJI(schema, this.LJIILL, true))) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        RecyclerView.Recycler recycler = this.LJIIJJI;
        if (recycler != null && (scrapList = recycler.getScrapList()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scrapList, 10));
            Iterator it = scrapList.iterator();
            while (it.hasNext()) {
                EmptyList.add(Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getLayoutPosition()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList2.addAll(EmptyList);
        List<? extends RecyclerView.ViewHolder> list6 = this.LJIIL;
        if (list6 != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
            Iterator it2 = list6.iterator();
            while (it2.hasNext()) {
                EmptyList2.add(Integer.valueOf(((RecyclerView.ViewHolder) it2.next()).getLayoutPosition()));
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList2.addAll(EmptyList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (!arrayList2.contains(Integer.valueOf(((Number) next).intValue()))) {
                arrayList3.add(next);
            }
        }
        new ALambdaS540S0200000_15(arrayList3, (List<Integer>) arrayList, (List<Integer>) 81);
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            final int iIntValue = ((Number) it4.next()).intValue();
            if (!this.LJI && (recyclerView = this.LIZ) != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bf0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2Model c2Model3;
                        final NearbyC2CardData nearbyC2CardData3;
                        NearbyC2DynamicCard nearbyC2DynamicCard3;
                        String schema3;
                        final C986290bfE c986290bfELJI;
                        RecyclerView.Adapter adapter;
                        RecyclerView.ViewHolder viewHolder;
                        RecyclerView.ViewHolder viewHolder2;
                        AbstractC988070bi6 abstractC988070bi6;
                        NearbyC2FeedPrerenderManager nearbyC2FeedPrerenderManager = this.a;
                        final Scene scene2 = scene;
                        final int i4 = iIntValue;
                        nearbyC2FeedPrerenderManager.getClass();
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        RecyclerView recyclerView3 = nearbyC2FeedPrerenderManager.LIZ;
                        if (recyclerView3 != null && recyclerView3.isAttachedToWindow() && nearbyC2FeedPrerenderManager.LJ()) {
                            if (NearbyC2FeedPreRenderExp.LJIIJJI && scene2 != Scene.FEEDS_SCROLL_ING && nearbyC2FeedPrerenderManager.LJ != 0) {
                                C986110bew.LIZ(AFLambdaS321S0000000_23.get$arr$(74));
                                return;
                            }
                            new ALambdaS70S0001000_23(i4, 0);
                            List<C2Model> list7 = nearbyC2FeedPrerenderManager.LIZJ;
                            if (list7 != null) {
                                c2Model3 = (C2Model) CollectionsKt___CollectionsKt.getOrNull(list7, i4);
                            } else {
                                c2Model3 = null;
                            }
                            if (!(c2Model3 instanceof NearbyC2CardData) || (nearbyC2CardData3 = (NearbyC2CardData) c2Model3) == null || (nearbyC2DynamicCard3 = nearbyC2CardData3.getNearbyC2DynamicCard()) == null || (schema3 = nearbyC2DynamicCard3.getSchema()) == null || (c986290bfELJI = UtilsKt.LJI(schema3, nearbyC2FeedPrerenderManager.LJIILL, true)) == null || (adapter = nearbyC2FeedPrerenderManager.LIZ.getAdapter()) == null) {
                                return;
                            }
                            C986360bfL<C2Model> c986360bfL = new C986360bfL<>(adapter.getItemViewType(i4), nearbyC2CardData3);
                            C986260bfB c986260bfB = new C986260bfB("unknown", false, -6, null);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                Iterator it5 = ((ArrayList) nearbyC2FeedPrerenderManager.LJIIZILJ).iterator();
                                while (it5.hasNext()) {
                                    c986260bfB = ((InterfaceC986300bfF) it5.next()).LIZ(scene2, i4, c986290bfELJI, c986360bfL);
                                    if (c986260bfB.LIZIZ) {
                                        break;
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.ca.nea80", "grencar", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            final int iHashCode = c986360bfL.LIZIZ.hashCode();
                            boolean zLJIILLIIL = false;
                            final C986260bfB c986260bfB2 = c986260bfB;
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Integer numValueOf;
                                    C986250bfA c986250bfA;
                                    C986260bfB c986260bfB3 = c986260bfB2;
                                    if (c986260bfB3 != null && (c986250bfA = c986260bfB3.LIZLLL) != null && c986250bfA.LIZ()) {
                                        return;
                                    }
                                    Pair[] pairArr = new Pair[6];
                                    pairArr[0] = TuplesKt.to("session_id", String.valueOf(iHashCode));
                                    C986260bfB c986260bfB4 = c986260bfB2;
                                    String str = null;
                                    if (c986260bfB4 != null) {
                                        numValueOf = Integer.valueOf(c986260bfB4.LIZJ);
                                    } else {
                                        numValueOf = null;
                                    }
                                    pairArr[1] = TuplesKt.to("result", String.valueOf(numValueOf));
                                    C986260bfB c986260bfB5 = c986260bfB2;
                                    if (c986260bfB5 != null) {
                                        str = c986260bfB5.LIZ;
                                    }
                                    pairArr[2] = TuplesKt.to("source", str);
                                    pairArr[3] = TuplesKt.to("template", c986290bfELJI.toString());
                                    pairArr[4] = TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, scene2.name());
                                    pairArr[5] = TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis2));
                                    C1002310c54.LIZJ("feeds_prerenderable_lynx_fetch", MapsKt__MapsKt.mapOf(pairArr));
                                }
                            });
                            final C986250bfA c986250bfA = c986260bfB.LIZLLL;
                            if (nearbyC2FeedPrerenderManager.LJI) {
                                new ALambdaS70S0001000_23(i4, 1);
                                return;
                            }
                            if (c986250bfA == null) {
                                new ALambdaS70S0001000_23(i4, 2);
                                return;
                            }
                            if (c986250bfA.LIZ()) {
                                new ALambdaS167S0101000_23(i4, nearbyC2CardData3, 0);
                                return;
                            }
                            c986250bfA.LIZLLL = NearbyC2FeedPrerenderPoolManager.State.RENDERING;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            if (((Boolean) NearbyC2FeedPreRenderExp.LJII.getValue()).booleanValue()) {
                                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bNH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        NearbyC2DynamicCard nearbyC2DynamicCard4 = nearbyC2CardData3.getNearbyC2DynamicCard();
                                        if (nearbyC2DynamicCard4 != null) {
                                            C996910bwM.LIZJ(nearbyC2DynamicCard4, false);
                                        }
                                    }
                                });
                            }
                            C986370bfM c986370bfM = c986250bfA.LIZJ;
                            if (c986370bfM != null) {
                                viewHolder = c986370bfM.LIZ;
                            } else {
                                viewHolder = null;
                            }
                            if ((viewHolder instanceof AbstractC988070bi6) && (abstractC988070bi6 = (AbstractC988070bi6) viewHolder) != null) {
                                C988080bi7 c988080bi7 = abstractC988070bi6.o;
                                c988080bi7.getClass();
                                Iterator it6 = ((ArrayList) c988080bi7.a).iterator();
                                while (it6.hasNext()) {
                                    InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it6.next();
                                    if (interfaceC986800bg3 instanceof AbstractC992160boh) {
                                        zLJIILLIIL |= ((AbstractC992160boh) interfaceC986800bg3).LJIILLIIL(nearbyC2CardData3);
                                    }
                                }
                            }
                            final long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                            if (!zLJIILLIIL) {
                                final boolean z = false;
                                final int iHashCode2 = c986360bfL.LIZIZ.hashCode();
                                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1002310c54.LIZJ("feeds_prerender_lynx_action", MapsKt__MapsKt.mapOf(TuplesKt.to("result", String.valueOf(z ? 1 : 0)), TuplesKt.to("session_id", String.valueOf(iHashCode2)), TuplesKt.to("template", c986250bfA.LIZIZ.toString()), TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, scene2.name()), TuplesKt.to("position", String.valueOf(i4)), TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis4))));
                                    }
                                });
                                return;
                            }
                            C986370bfM c986370bfM2 = c986250bfA.LIZJ;
                            if (c986370bfM2 != null) {
                                viewHolder2 = c986370bfM2.LIZ;
                            } else {
                                viewHolder2 = null;
                            }
                            Intrinsics.checkNotNull(viewHolder2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.BaseNearbyC2ViewHolder");
                            ((AbstractC988070bi6) viewHolder2).p = null;
                            c986250bfA.LIZLLL = NearbyC2FeedPrerenderPoolManager.State.RENDERED;
                            c986250bfA.LIZ = i4;
                            NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager = nearbyC2FeedPrerenderManager.LIZIZ;
                            if (nearbyC2FeedPrerenderPoolManager != null) {
                                nearbyC2FeedPrerenderPoolManager.LIZ(c986290bfELJI, c986360bfL, c986250bfA);
                            }
                            final boolean z2 = true;
                            final int iHashCode3 = c986360bfL.LIZIZ.hashCode();
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf6
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1002310c54.LIZJ("feeds_prerender_lynx_action", MapsKt__MapsKt.mapOf(TuplesKt.to("result", String.valueOf(z2 ? 1 : 0)), TuplesKt.to("session_id", String.valueOf(iHashCode3)), TuplesKt.to("template", c986250bfA.LIZIZ.toString()), TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, scene2.name()), TuplesKt.to("position", String.valueOf(i4)), TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis4))));
                                }
                            });
                            new ALambdaS167S0101000_23(i4, nearbyC2CardData3, 1);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0beS, android.content.ComponentCallbacks] */
    public NearbyC2FeedPrerenderManager(RecyclerView recyclerView, final NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager, List<C2Model> list) {
        this.LIZ = recyclerView;
        this.LIZIZ = nearbyC2FeedPrerenderPoolManager;
        this.LIZJ = list;
        boolean z = NearbyC2FeedPreRenderExp.LJIIJJI;
        this.LIZLLL = !z;
        this.LJIIIIZZ = !((Boolean) NearbyC2FeedPreRenderExp.LJI.getValue()).booleanValue();
        this.LJIIJ = Direction.DOWN;
        this.LJIILIIL = new ALambdaS907S0100000_23(this, 50);
        ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 49);
        this.LJIILJJIL = aLambdaS854S0100000_23;
        this.LJIILL = new LinkedHashMap();
        this.LJIILLIIL = ((Number) NearbyC2FeedPreRenderExp.LIZJ.getValue()).intValue();
        ArrayList arrayList = new ArrayList();
        this.LJIIZILJ = arrayList;
        ?? r3 = new ComponentCallbacks() { // from class: X.0beS
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager2 = this.a.LIZIZ;
                if (nearbyC2FeedPrerenderPoolManager2 != null) {
                    nearbyC2FeedPrerenderPoolManager2.LIZIZ();
                }
            }
        };
        this.LJIJ = r3;
        if (nearbyC2FeedPrerenderPoolManager != null) {
            InterfaceC986300bfF<C2Model> interfaceC986300bfF = new InterfaceC986300bfF<C2Model>(nearbyC2FeedPrerenderPoolManager) { // from class: X.0bf7
                public final NearbyC2FeedPrerenderPoolManager LIZ;

                {
                    Intrinsics.checkNotNullParameter(nearbyC2FeedPrerenderPoolManager, "nearbyC2FeedPrerenderPoolManager");
                    this.LIZ = nearbyC2FeedPrerenderPoolManager;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x003f A[DONT_GENERATE] */
                @Override // X.InterfaceC986300bfF
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C986260bfB LIZ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene r7, int r8, X.C986290bfE r9, X.C986360bfL<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r10) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "scene"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "templateKey"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "dataKey"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager r1 = r6.LIZ
                        r1.getClass()
                        monitor-enter(r1)
                        java.util.Map<X.0bfE, X.0bfC> r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L49
                        java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L49
                        java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L49
                        X.0bfC r0 = (X.C986270bfC) r0     // Catch: java.lang.Throwable -> L49
                        r5 = 0
                        if (r0 == 0) goto L29
                        java.lang.Object r4 = r0.get(r10)     // Catch: java.lang.Throwable -> L49
                        X.0bfA r4 = (X.C986250bfA) r4     // Catch: java.lang.Throwable -> L49
                        goto L2a
                    L29:
                        r4 = r5
                    L2a:
                        r3 = 0
                        r2 = 1
                        if (r4 == 0) goto L3f
                        boolean r0 = r4.LIZ()     // Catch: java.lang.Throwable -> L49
                        if (r0 != r2) goto L3f
                        monitor-exit(r1)
                        if (r4 == 0) goto L40
                        X.0bfB r1 = new X.0bfB
                        java.lang.String r0 = "PrerenderPool"
                        r1.<init>(r0, r2, r2, r4)
                        return r1
                    L3f:
                        monitor-exit(r1)
                    L40:
                        X.0bfB r2 = new X.0bfB
                        java.lang.String r1 = "PrerenderPool"
                        r0 = -4
                        r2.<init>(r1, r3, r0, r5)
                        return r2
                    L49:
                        r0 = move-exception
                        monitor-exit(r1)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C986220bf7.LIZ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene, int, X.0bfE, X.0bfL):X.0bfB");
                }
            };
            RecyclerViewPoolProvider recyclerViewPoolProvider = new RecyclerViewPoolProvider(recyclerView, aLambdaS854S0100000_23);
            DefaultRenderCardProvider defaultRenderCardProvider = new DefaultRenderCardProvider(recyclerView, aLambdaS854S0100000_23);
            arrayList.add(interfaceC986300bfF);
            arrayList.add(recyclerViewPoolProvider);
            arrayList.add(defaultRenderCardProvider);
        }
        AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(r3);
        if (z) {
            Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.FpsRecyclerView");
            FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) recyclerView;
            fpsRecyclerView.LJJ(new InterfaceC986380bfN() { // from class: X.0ber
                @Override // X.InterfaceC986380bfN
                public final void onTouch(MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 2) {
                        this.LIZ.LIZLLL = true;
                    }
                }
            });
            fpsRecyclerView.addOnScrollListener(new ASListenerS14S0100000_23(this, 0));
        }
    }
}
