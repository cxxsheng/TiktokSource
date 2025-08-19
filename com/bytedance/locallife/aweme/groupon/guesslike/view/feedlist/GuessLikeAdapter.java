package com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist;

import O.O;
import X.AbstractC991550bni;
import X.C991430bnW;
import X.C991440bnX;
import X.C991540bnh;
import X.C991560bnj;
import X.C991890boG;
import X.C992170boi;
import X.InterfaceC975440bNj;
import X.InterfaceC991690bnw;
import Y.ASListenerS14S0100000_23;
import android.util.Range;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.bytedance.locallife.aweme.groupon.guesslike.exp.LifeGuessLikeUpdateMonitorExp;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GuessLikeAdapter extends RecyclerView.Adapter<AbstractC991550bni> {
    public final C991430bnW a;
    public boolean b;
    public final CopyOnWriteArrayList<C992170boi> c;
    public C992170boi d;
    public RecyclerView e;
    public int f;
    public int g;
    public boolean h;
    public long i;
    public C991560bnj j;
    public final Object k;
    public final ArrayList<InterfaceC991690bnw> l;

    /* renamed from: m, reason: collision with root package name */
    public final ASListenerS14S0100000_23 f7964m;

    public final void LLLLJI() {
        if (this.e == null) {
            C991560bnj c991560bnj = this.j;
            if (c991560bnj != null) {
                c991560bnj.LIZIZ();
                ((ArrayList) c991560bnj.LIZLLL).clear();
                return;
            }
            return;
        }
        C991560bnj c991560bnj2 = this.j;
        if (c991560bnj2 != null) {
            c991560bnj2.LIZ();
        }
    }

    public final void LLLLL() {
        Iterator<C992170boi> it = this.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            C992170boi next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            next.LIZLLL = i2;
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.b) {
            return this.c.size() + 1;
        }
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
        recyclerView.addOnScrollListener(this.f7964m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.f7964m);
        }
        this.e = null;
        this.l.clear();
    }

    public GuessLikeAdapter(C991430bnW guessLikeContext) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.a = guessLikeContext;
        this.c = new CopyOnWriteArrayList<>();
        this.f = -1;
        this.g = -1;
        this.k = new Object();
        this.l = new ArrayList<>();
        this.f7964m = new ASListenerS14S0100000_23(this, 11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC991550bni holder = (AbstractC991550bni) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        BaseComponentView<? extends C992170boi> baseComponentView = holder.d;
        if (baseComponentView != null) {
            baseComponentView.LJJIIJZLJL();
        }
        Iterator<InterfaceC991690bnw> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LJ(holder);
        }
        C991560bnj c991560bnj = this.j;
        if (c991560bnj != null) {
            Float fValueOf = Float.valueOf(0.0f);
            C991560bnj.LIZJ(holder, new Range(fValueOf, fValueOf));
            ((ArrayList) c991560bnj.LIZLLL).remove(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC991550bni holder = (AbstractC991550bni) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.f = null;
        holder.b = Boolean.FALSE;
        BaseComponentView<? extends C992170boi> baseComponentView = holder.d;
        if (baseComponentView != null && baseComponentView.w) {
            baseComponentView.LJJIJL();
        }
        Iterator<InterfaceC991690bnw> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b && i == this.c.size()) {
            return Integer.MIN_VALUE;
        }
        int iLJJIIJ = 0;
        if (this.c.size() <= i) {
            return 0;
        }
        C991440bnX c991440bnX = this.a.b;
        C992170boi c992170boi = this.c.get(i);
        if (c992170boi == null) {
            c991440bnX.getClass();
        } else {
            C991540bnh c991540bnh = c991440bnX.LIZIZ;
            c991540bnh.getClass();
            iLJJIIJ = c992170boi.LJJIIJ();
            if (c992170boi.LJJIII(c992170boi.LIZIZ) == GrouponColumn.FULL.getValue()) {
                if (!((ArrayList) c991540bnh.LIZIZ).contains(Integer.valueOf(iLJJIIJ))) {
                    ((ArrayList) c991540bnh.LIZIZ).add(Integer.valueOf(iLJJIIJ));
                    return iLJJIIJ;
                }
            }
        }
        return iLJJIIJ;
    }

    public final void LLLLLIL(List<? extends InterfaceC975440bNj> removeCondition) {
        Intrinsics.checkNotNullParameter(removeCondition, "removeCondition");
        synchronized (this.k) {
            final ArrayList arrayList = new ArrayList(this.c);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C992170boi c992170boi = (C992170boi) next;
                ALambdaS246S0300000_23 aLambdaS246S0300000_23 = new ALambdaS246S0300000_23(c992170boi, booleanRef, this, 17);
                c992170boi.getClass();
                Iterator<T> it2 = removeCondition.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    RemoveType removeTypeLIZ = ((InterfaceC975440bNj) it2.next()).LIZ(c992170boi);
                    if (removeTypeLIZ != RemoveType.NOT_REMOVE) {
                        aLambdaS246S0300000_23.invoke(removeTypeLIZ);
                        break;
                    }
                }
                i = i2;
            }
            if (booleanRef.element) {
                try {
                    final CopyOnWriteArrayList<C992170boi> copyOnWriteArrayList = this.c;
                    DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, copyOnWriteArrayList) { // from class: X.0bnm
                        public final List<C992170boi> a;
                        public final List<C992170boi> b;

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getNewListSize() {
                            return this.b.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getOldListSize() {
                            return this.a.size();
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(arrayList, "oldList");
                            Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "newList");
                            this.a = arrayList;
                            this.b = copyOnWriteArrayList;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areItemsTheSame(int i3, int i4) {
                            return Intrinsics.areEqual(this.a.get(i3).LIZIZ.LJIIIIZZ, this.b.get(i4).LIZIZ.LJIIIIZZ);
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areContentsTheSame(int i3, int i4) {
                            if (Intrinsics.areEqual(this.a.get(i3).LIZIZ.LJIIIIZZ, this.b.get(i4).LIZIZ.LJIIIIZZ) && !this.b.get(i4).LJIIJ) {
                                return true;
                            }
                            return false;
                        }
                    }, true);
                    Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                    diffResultCalculateDiff.dispatchUpdatesTo(this);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.fee279.gue22", "triremvmod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                LLLLL();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView.ViewHolder r13) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public final void setData(final List<? extends C992170boi> dataList) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        synchronized (this.k) {
            try {
                RecyclerView recyclerView = this.e;
                if (recyclerView != null) {
                    if (!recyclerView.isComputingLayout() && recyclerView.getScrollState() == 0) {
                        this.c.clear();
                        this.c.addAll(dataList);
                        String strRelease = "";
                        for (C992170boi c992170boi : dataList) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(c992170boi.LIZIZ.LJIIIIZZ);
                            sb.append(" : ");
                            strRelease = StringBuilderCache.release(sb);
                        }
                        notifyDataSetChanged();
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bNp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Object objCreateFailure2;
                                GuessLikeAdapter guessLikeAdapter = this.a;
                                List<C992170boi> list = dataList;
                                try {
                                    guessLikeAdapter.c.clear();
                                    guessLikeAdapter.c.addAll(list);
                                    String strC = "";
                                    for (C992170boi c992170boi2 : list) {
                                        new StringBuilder();
                                        strC = O.C(strC, c992170boi2.LIZIZ.LJIIIIZZ, " : ");
                                    }
                                    guessLikeAdapter.notifyDataSetChanged();
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.fee279.GuessLikeAdapter$setData$1$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                if (thM1869exceptionOrNullimpl != null) {
                                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                                }
                            }
                        }));
                    }
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.fee279.gue22", "sed", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC991550bni holder = (AbstractC991550bni) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder, i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0bnW r0 = r7.a
            X.0bnX r0 = r0.b
            r0.getClass()
            X.0bnh r2 = r0.LIZIZ
            r2.getClass()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r0) goto L72
            r5 = -1
            if (r9 == r5) goto L72
            r0 = 4
            if (r9 == r0) goto L72
            r6 = 6
            if (r9 == r6) goto L72
            java.util.List<java.lang.Integer> r1 = r2.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L4a
            int r0 = X.C991660bnt.k
            X.0bnW r0 = r2.LIZ
            X.0bnt r2 = X.C991570bnk.LIZ(r8, r0)
        L34:
            java.util.ArrayList<X.0bnw> r0 = r7.l
            java.util.Iterator r1 = r0.iterator()
        L3a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r1.next()
            X.0bnw r0 = (X.InterfaceC991690bnw) r0
            r0.LIZLLL(r2)
            goto L3a
        L4a:
            int r0 = X.C991680bnv.k
            X.0bnW r4 = r2.LIZ
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout r3 = new com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout
            android.content.Context r2 = r8.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 0
            r0 = 0
            r3.<init>(r2, r1, r6, r0)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
            r0 = -2
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r1)
            X.0bnv r2 = new X.0bnv
            r2.<init>(r3, r4)
            goto L34
        L72:
            int r0 = X.C991660bnt.k
            X.0bnW r0 = r2.LIZ
            X.0bnt r2 = X.C991570bnk.LIZ(r8, r0)
            goto L34
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC991550bni holder = (AbstractC991550bni) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            LLLLIL(holder, i, null);
        } else {
            LLLLIL(holder, i, payloads);
        }
    }

    public final void LLLLIL(AbstractC991550bni abstractC991550bni, int i, List<Object> list) {
        C992170boi c992170boi;
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            C992170boi c992170boi2 = this.d;
            if (c992170boi2 != null) {
                abstractC991550bni.i2(c992170boi2, i, list);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getItemCount() <= i || (c992170boi = this.c.get(i)) == null) {
            return;
        }
        abstractC991550bni.i2(c992170boi, i, list);
        Iterator<InterfaceC991690bnw> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(abstractC991550bni, c992170boi);
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (((Number) LifeGuessLikeUpdateMonitorExp.LIZ.getValue()).intValue() != 1) {
            return;
        }
        final Integer numLJJII = c992170boi.LJJII();
        if (C991890boG.LIZ >= 6 || numLJJII == null || numLJJII.intValue() <= 0) {
            return;
        }
        C991890boG.LIZ++;
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01gq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1002310c54.LIZJ("life_guess_like_data_bind_event", MapsKt__MapsKt.mapOf(TuplesKt.to("card_type", numLJJII.toString()), TuplesKt.to("time", String.valueOf(jCurrentTimeMillis2))));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.mon.GuessLikeDataUpdateMonitorEvent$sendAdapterBindEvent$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}
