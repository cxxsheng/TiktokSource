package com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender;

import X.C986020ben;
import X.C986110bew;
import X.C986140bez;
import X.C986290bfE;
import X.C992170boi;
import X.ComponentCallbacksC985760beN;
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
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.vh.RecyclerViewPoolProvider;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.TempoViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class FeedPrerenderManager {
    public final LifeMallPreRenderExp LIZ;
    public final RecyclerView LIZIZ;
    public final C986140bez LIZJ;
    public final List<C992170boi> LIZLLL;
    public Integer LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Future<?> LJIIJ;
    public final Direction LJIIJJI;
    public RecyclerView.Recycler LJIIL;
    public List<? extends RecyclerView.ViewHolder> LJIILIIL;
    public final Function1<? super RecyclerView.Recycler, Unit> LJIILJJIL;
    public final Function0<RecyclerView.Recycler> LJIILL;
    public final Map<String, C986290bfE> LJIILLIIL;
    public final int LJIIZILJ;
    public final List<InterfaceC986300bfF<C992170boi>> LJIJ;
    public final ComponentCallbacksC985760beN LJIJI;
    public int LJIJJ;

    public final boolean LIZ() {
        if (this.LJIIIIZZ && this.LJIIIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(C992170boi c992170boi) {
        List<C986290bfE> list;
        String str;
        List<C986290bfE> list2;
        String str2;
        List<C986290bfE> list3;
        if (c992170boi instanceof LynxViewModel) {
            Map<String, String> mapLJI = c992170boi.LIZIZ.LJI();
            if (mapLJI != null && (str2 = mapLJI.get("url")) != null && (list3 = this.LIZ.LJIIIIZZ) != null && CollectionsKt___CollectionsKt.contains(list3, UtilsKt.LJI(str2, this.LJIILLIIL, true))) {
                return true;
            }
            return false;
        }
        if (c992170boi instanceof TempoViewModel) {
            Map<String, String> mapLJI2 = c992170boi.LIZIZ.LJI();
            if (mapLJI2 != null && (str = mapLJI2.get("url")) != null && (list2 = this.LIZ.LJIIIIZZ) != null && CollectionsKt___CollectionsKt.contains(list2, UtilsKt.LJI(str, this.LJIILLIIL, true))) {
                return true;
            }
            return false;
        }
        if (c992170boi instanceof LiveViewModel) {
            List<C986290bfE> list4 = this.LIZ.LJIIIIZZ;
            if (list4 != null && list4.contains(new C986290bfE("native", "live_card"))) {
                return true;
            }
            return false;
        }
        if ((c992170boi instanceof VideoViewModel) && (list = this.LIZ.LJIIIIZZ) != null && list.contains(new C986290bfE("native", "video_card"))) {
            return true;
        }
        return false;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.util.ArrayList] */
    public final void LIZJ(final Scene scene, Direction direction) {
        int i;
        ArrayList arrayList;
        C992170boi c992170boi;
        ?? EmptyList;
        ?? EmptyList2;
        RecyclerView recyclerView;
        List<RecyclerView.ViewHolder> scrapList;
        int size;
        C992170boi c992170boi2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(direction, "direction");
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 == null || !recyclerView2.isAttachedToWindow()) {
            return;
        }
        if (!LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不允许预渲染，reason：");
            sb.append(this.LJIIIIZZ);
            sb.append(' ');
            sb.append(this.LJIIIZ);
            C986020ben.LIZ(StringBuilderCache.release(sb));
            return;
        }
        LifeMallPreRenderExp lifeMallPreRenderExp = this.LIZ;
        if (lifeMallPreRenderExp.LJIIJ && scene != Scene.FEEDS_SCROLL_ING && this.LJIJJ != 0) {
            C986110bew.LIZ(AFLambdaS321S0000000_23.get$arr$(116));
            return;
        }
        if (((List) lifeMallPreRenderExp.LJ.getValue()).contains(scene)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("此场景不允许预渲染，scene：");
            sb2.append(scene);
            C986020ben.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        this.LJII = false;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("当前预渲染场景：");
        sb3.append(scene);
        C986020ben.LIZ(StringBuilderCache.release(sb3));
        int[] iArrLIZLLL = UtilsKt.LIZLLL(this.LIZIZ);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("当前RecyclerView可见的第一个位置");
        sb4.append(iArrLIZLLL[0]);
        sb4.append(",最后一个可见的位置");
        sb4.append(iArrLIZLLL[1]);
        sb4.append('}');
        C986020ben.LIZ(StringBuilderCache.release(sb4));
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
                if (arrayList.size() < this.LJIIZILJ) {
                    List<C992170boi> list = this.LIZLLL;
                    if (list != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    if (i >= size) {
                        break;
                    }
                    List<C992170boi> list2 = this.LIZLLL;
                    if (list2 != null && (c992170boi2 = (C992170boi) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null && LIZIZ(c992170boi2)) {
                        arrayList.add(Integer.valueOf(i));
                    }
                } else {
                    break;
                }
            }
        } else {
            int i2 = this.LJIIZILJ;
            arrayList = new ArrayList();
            while (true) {
                i--;
                if (arrayList.size() >= i2 || i < 0) {
                    break;
                }
                List<C992170boi> list3 = this.LIZLLL;
                if (list3 != null && (c992170boi = (C992170boi) CollectionsKt___CollectionsKt.getOrNull(list3, i)) != null && LIZIZ(c992170boi)) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        RecyclerView.Recycler recycler = this.LJIIL;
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
        List<? extends RecyclerView.ViewHolder> list4 = this.LJIILIIL;
        if (list4 != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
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
        StringBuilder sb5 = new StringBuilder("需要预渲染的卡片位置有");
        sb5.append(arrayList3);
        sb5.append(",已经在RecyclerView中的卡片有");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.removeAll(arrayList3);
        sb5.append(arrayList4);
        sb5.append("=================================================");
        C986020ben.LIZ(sb5.toString());
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            final int iIntValue = ((Number) it4.next()).intValue();
            if (!this.LJII && (recyclerView = this.LIZIZ) != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bey
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C992170boi c992170boi3;
                        C986290bfE c986290bfE;
                        String str;
                        RecyclerView.Adapter adapter;
                        RecyclerView.ViewHolder viewHolder;
                        boolean zLJJIIZ;
                        RecyclerView.ViewHolder viewHolder2;
                        AbstractC991550bni abstractC991550bni;
                        BaseComponentView<? extends C992170boi> baseComponentView;
                        String str2;
                        final FeedPrerenderManager feedPrerenderManager = this.a;
                        final Scene scene2 = scene;
                        final int i3 = iIntValue;
                        feedPrerenderManager.getClass();
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        RecyclerView recyclerView3 = feedPrerenderManager.LIZIZ;
                        if (recyclerView3 != null && recyclerView3.isAttachedToWindow() && feedPrerenderManager.LIZ()) {
                            if (feedPrerenderManager.LIZ.LJIIJ && scene2 != Scene.FEEDS_SCROLL_ING && feedPrerenderManager.LJIJJ != 0) {
                                C986110bew.LIZ(AFLambdaS321S0000000_23.get$arr$(115));
                                return;
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("卡片[position=");
                            sb6.append(i3);
                            sb6.append("]开始预渲染");
                            C986020ben.LIZ(StringBuilderCache.release(sb6));
                            List<C992170boi> list5 = feedPrerenderManager.LIZLLL;
                            if (list5 == null || (c992170boi3 = (C992170boi) CollectionsKt___CollectionsKt.getOrNull(list5, i3)) == null) {
                                return;
                            }
                            if (c992170boi3 instanceof LynxViewModel) {
                                Map<String, String> mapLJI = c992170boi3.LIZIZ.LJI();
                                if (mapLJI == null || (str2 = mapLJI.get("url")) == null) {
                                    return;
                                } else {
                                    c986290bfE = UtilsKt.LJI(str2, feedPrerenderManager.LJIILLIIL, true);
                                }
                            } else if (c992170boi3 instanceof TempoViewModel) {
                                Map<String, String> mapLJI2 = c992170boi3.LIZIZ.LJI();
                                if (mapLJI2 == null || (str = mapLJI2.get("url")) == null) {
                                    return;
                                } else {
                                    c986290bfE = UtilsKt.LJI(str, feedPrerenderManager.LJIILLIIL, true);
                                }
                            } else if (c992170boi3 instanceof LiveViewModel) {
                                c986290bfE = new C986290bfE("native", "live_card");
                            } else if (!(c992170boi3 instanceof VideoViewModel)) {
                                return;
                            } else {
                                c986290bfE = new C986290bfE("native", "video_card");
                            }
                            if (c986290bfE == null || (adapter = feedPrerenderManager.LIZIZ.getAdapter()) == null) {
                                return;
                            }
                            C986360bfL<C992170boi> c986360bfL = new C986360bfL<>(adapter.getItemViewType(i3), c992170boi3);
                            C986260bfB c986260bfB = new C986260bfB("unknown", false, -6, null);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                Iterator it5 = ((ArrayList) feedPrerenderManager.LJIJ).iterator();
                                while (it5.hasNext()) {
                                    c986260bfB = ((InterfaceC986300bfF) it5.next()).LIZ(scene2, i3, c986290bfE, c986360bfL);
                                    if (c986260bfB.LIZIZ) {
                                        break;
                                    }
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.scr21.fee362", "grencar", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            final int iHashCode = c986360bfL.LIZIZ.hashCode();
                            final boolean z = false;
                            final C986290bfE c986290bfE2 = c986290bfE;
                            final C986260bfB c986260bfB2 = c986260bfB;
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf3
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
                                    String str3 = null;
                                    if (c986260bfB4 != null) {
                                        numValueOf = Integer.valueOf(c986260bfB4.LIZJ);
                                    } else {
                                        numValueOf = null;
                                    }
                                    pairArr[1] = TuplesKt.to("result", String.valueOf(numValueOf));
                                    C986260bfB c986260bfB5 = c986260bfB2;
                                    if (c986260bfB5 != null) {
                                        str3 = c986260bfB5.LIZ;
                                    }
                                    pairArr[2] = TuplesKt.to("source", str3);
                                    pairArr[3] = TuplesKt.to("template", c986290bfE2.toString());
                                    pairArr[4] = TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, scene2.name());
                                    pairArr[5] = TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis2));
                                    C1002310c54.LIZJ("feeds_prerenderable_lynx_fetch", MapsKt__MapsKt.mapOf(pairArr));
                                }
                            });
                            final C986250bfA c986250bfA = c986260bfB.LIZLLL;
                            if (feedPrerenderManager.LJII) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("卡片[position=");
                                sb7.append(i3);
                                sb7.append("]取消预渲染");
                                C986020ben.LIZ(StringBuilderCache.release(sb7));
                                return;
                            }
                            if (c986250bfA == null) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("卡片[position=");
                                sb8.append(i3);
                                sb8.append("]找不到可以使用ViewHolder用于预渲染");
                                C986020ben.LIZ(StringBuilderCache.release(sb8));
                                return;
                            }
                            if (c986250bfA.LIZ()) {
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("卡片[position=");
                                sb9.append(i3);
                                sb9.append("][数据为");
                                sb9.append(c992170boi3.hashCode());
                                sb9.append("]已经预渲染过了，跳过本次预渲染");
                                C986020ben.LIZ(StringBuilderCache.release(sb9));
                                return;
                            }
                            c986250bfA.LIZLLL = NearbyC2FeedPrerenderPoolManager.State.RENDERING;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
                            final LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(feedPrerenderManager.LIZ.LIZ);
                            if (lifeMallPreloadCoverExpLIZ != null && lifeMallPreloadCoverExpLIZ.LIZ()) {
                                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bN5
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        List<String> listLIZIZ;
                                        C319570CXw c319570CXwLIZ = c992170boi3.LIZIZ.LIZ();
                                        if (c319570CXwLIZ != null && (listLIZIZ = c319570CXwLIZ.LIZIZ()) != null) {
                                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                                            for (Object obj : listLIZIZ) {
                                                UrlModel urlModel = new UrlModel();
                                                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(obj));
                                                arrayList5.add(urlModel);
                                            }
                                            lifeMallPreloadCoverExpLIZ.LIZLLL(arrayList5, false);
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
                            if ((viewHolder instanceof AbstractC991550bni) && (abstractC991550bni = (AbstractC991550bni) viewHolder) != null && (baseComponentView = abstractC991550bni.d) != null) {
                                zLJJIIZ = baseComponentView.LJJIIZ(c992170boi3);
                            } else {
                                zLJJIIZ = false;
                            }
                            final long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                            if (!zLJJIIZ) {
                                final int iHashCode2 = c986360bfL.LIZIZ.hashCode();
                                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1002310c54.LIZJ("feeds_prerender_lynx_action", MapsKt__MapsKt.mapOf(TuplesKt.to("result", String.valueOf(z ? 1 : 0)), TuplesKt.to("big_scene", feedPrerenderManager.LIZ.LIZ), TuplesKt.to("session_id", String.valueOf(iHashCode2)), TuplesKt.to("template", c986250bfA.LIZIZ.toString()), TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, scene2.name()), TuplesKt.to("position", String.valueOf(i3)), TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis4))));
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
                            Intrinsics.checkNotNull(viewHolder2, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.BaseViewHolder");
                            ((AbstractC991550bni) viewHolder2).g = null;
                            c986250bfA.LIZLLL = NearbyC2FeedPrerenderPoolManager.State.RENDERED;
                            c986250bfA.LIZ = i3;
                            C986140bez c986140bez = feedPrerenderManager.LIZJ;
                            if (c986140bez != null) {
                                c986140bez.LIZ(c986290bfE, c986360bfL, c986250bfA);
                            }
                            final boolean z2 = true;
                            final int iHashCode3 = c986360bfL.LIZIZ.hashCode();
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1002310c54.LIZJ("feeds_prerender_lynx_action", MapsKt__MapsKt.mapOf(TuplesKt.to("result", String.valueOf(z2 ? 1 : 0)), TuplesKt.to("big_scene", feedPrerenderManager.LIZ.LIZ), TuplesKt.to("session_id", String.valueOf(iHashCode3)), TuplesKt.to("template", c986250bfA.LIZIZ.toString()), TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, scene2.name()), TuplesKt.to("position", String.valueOf(i3)), TuplesKt.to("cost", String.valueOf(jCurrentTimeMillis4))));
                                }
                            });
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("卡片[position=");
                            sb10.append(i3);
                            sb10.append("][数据为");
                            sb10.append(c992170boi3.hashCode());
                            sb10.append("]完成预渲染");
                            C986020ben.LIZ(StringBuilderCache.release(sb10));
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0beN, android.content.ComponentCallbacks] */
    public FeedPrerenderManager(LifeMallPreRenderExp config, final RecyclerView recyclerView, final C986140bez c986140bez, List<C992170boi> list) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = recyclerView;
        this.LIZJ = c986140bez;
        this.LIZLLL = list;
        this.LJFF = !config.LJIIJ;
        this.LJIIIZ = !((Boolean) config.LJII.getValue()).booleanValue();
        this.LJIIJJI = Direction.DOWN;
        this.LJIILJJIL = new ALambdaS907S0100000_23(this, 168);
        final ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 142);
        this.LJIILL = aLambdaS854S0100000_23;
        this.LJIILLIIL = new LinkedHashMap();
        this.LJIIZILJ = ((Number) config.LIZLLL.getValue()).intValue();
        ArrayList arrayList = new ArrayList();
        this.LJIJ = arrayList;
        ?? r3 = new ComponentCallbacks() { // from class: X.0beN
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                C986140bez c986140bez2 = this.a.LIZJ;
                if (c986140bez2 != null) {
                    c986140bez2.LIZIZ();
                }
            }
        };
        this.LJIJI = r3;
        if (c986140bez != null) {
            InterfaceC986300bfF<C992170boi> interfaceC986300bfF = new InterfaceC986300bfF<C992170boi>(c986140bez) { // from class: X.0bf8
                public final C986140bez LIZ;

                {
                    Intrinsics.checkNotNullParameter(c986140bez, "nearbyC2FeedPrerenderPoolManager");
                    this.LIZ = c986140bez;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x003f A[DONT_GENERATE] */
                @Override // X.InterfaceC986300bfF
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C986260bfB LIZ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene r7, int r8, X.C986290bfE r9, X.C986360bfL<X.C992170boi> r10) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "scene"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "templateKey"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "dataKey"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        X.0bez r1 = r6.LIZ
                        r1.getClass()
                        monitor-enter(r1)
                        java.util.Map<X.0bfE, X.0bf5> r0 = r1.LIZJ     // Catch: java.lang.Throwable -> L49
                        java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L49
                        java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L49
                        X.0bf5 r0 = (X.C986200bf5) r0     // Catch: java.lang.Throwable -> L49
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
                    throw new UnsupportedOperationException("Method not decompiled: X.C986230bf8.LIZ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene, int, X.0bfE, X.0bfL):X.0bfB");
                }
            };
            RecyclerViewPoolProvider recyclerViewPoolProvider = new RecyclerViewPoolProvider(recyclerView, aLambdaS854S0100000_23);
            InterfaceC986300bfF<C992170boi> interfaceC986300bfF2 = new InterfaceC986300bfF<C992170boi>(recyclerView, aLambdaS854S0100000_23) { // from class: X.0bfJ
                public final RecyclerView LIZ;
                public final Function0<RecyclerView.Recycler> LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS854S0100000_23, "recyclerGetInvoke");
                    this.LIZ = recyclerView;
                    this.LIZIZ = aLambdaS854S0100000_23;
                }

                @Override // X.InterfaceC986300bfF
                public final C986260bfB LIZ(Scene scene, int i, C986290bfE templateKey, C986360bfL<C992170boi> dataKey) {
                    RecyclerView.ViewHolder viewHolderCreateViewHolder;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(templateKey, "templateKey");
                    Intrinsics.checkNotNullParameter(dataKey, "dataKey");
                    RecyclerView recyclerView2 = this.LIZ;
                    if (recyclerView2 == null) {
                        return new C986260bfB("CreateViewHolder", false, -1, null);
                    }
                    if (scene == Scene.FEEDS_SCROLL_ING) {
                        return new C986260bfB("CreateViewHolder", false, -2, null);
                    }
                    RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                    if (adapter != null && (viewHolderCreateViewHolder = adapter.createViewHolder(this.LIZ, dataKey.LIZ)) != null && (viewHolderCreateViewHolder instanceof AbstractC991550bni)) {
                        AbstractC991550bni abstractC991550bni = (AbstractC991550bni) viewHolderCreateViewHolder;
                        if (AbstractC991550bni.j.contains(Integer.valueOf(abstractC991550bni.getItemViewType()))) {
                            int iLJ = UtilsKt.LJ(abstractC991550bni, this.LIZ, this.LIZIZ.invoke(), i);
                            if (iLJ != 1) {
                                return new C986260bfB("CreateViewHolder", false, iLJ, null);
                            }
                            if (!abstractC991550bni.i) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("卡片[position=");
                                sb.append(i);
                                sb.append("]创建的新ViewHolder尝试走bind失败");
                                C986020ben.LIZ(StringBuilderCache.release(sb));
                                return new C986260bfB("CreateViewHolder", false, -7, null);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("卡片[position=");
                            sb2.append(i);
                            sb2.append("]创建了一个新的ViewHolder用于预渲染");
                            C986020ben.LIZ(StringBuilderCache.release(sb2));
                            return new C986260bfB("CreateViewHolder", true, 1, new C986250bfA(templateKey, new C986370bfM(viewHolderCreateViewHolder), NearbyC2FeedPrerenderPoolManager.State.INIT));
                        }
                    }
                    return new C986260bfB("CreateViewHolder", false, -4, null);
                }
            };
            arrayList.add(interfaceC986300bfF);
            arrayList.add(recyclerViewPoolProvider);
            arrayList.add(interfaceC986300bfF2);
        }
        AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(r3);
        if (config.LJIIJ) {
            Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.FpsRecyclerView");
            FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) recyclerView;
            fpsRecyclerView.LJJ(new InterfaceC986380bfN() { // from class: X.0bes
                @Override // X.InterfaceC986380bfN
                public final void onTouch(MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 2) {
                        this.LIZ.LJFF = true;
                    }
                }
            });
            fpsRecyclerView.addOnScrollListener(new ASListenerS14S0100000_23(this, 9));
        }
    }
}
