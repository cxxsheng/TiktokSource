package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.toptaglist;

import X.C047S;
import X.C0XNL;
import X.C1033250csy;
import X.C1033300ct3;
import X.C1033340ct7;
import X.C1033360ct9;
import X.InterfaceC1033280ct1;
import X.InterfaceC1033310ct4;
import Y.ASListenerS15S0100000_24;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AggregatedTerm;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.toptaglist.TopTagListView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class TopTagListView extends FrameLayout {
    public final RecyclerView a;
    public final Lazy b;
    public InterfaceC1033280ct1 c;
    public List<AggregatedTerm> d;
    public Long e;
    public final C1033300ct3 f;
    public final Lazy g;
    public final Lazy h;

    private final C1033340ct7 getAdapter() {
        return (C1033340ct7) this.b.getValue();
    }

    private final LinearLayoutManager getLinearLayoutManager() {
        return (LinearLayoutManager) this.g.getValue();
    }

    public final StaggeredGridLayoutManager getStaggeredGridLayoutManager() {
        return (StaggeredGridLayoutManager) this.h.getValue();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.v.toptaglist.TopTagListView", "com_ss_android_ugc_aweme_commerce_sdk_markanchor_page_cmtpage_view_toptaglist_TopTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ct3] */
    public TopTagListView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(258));
        this.f = new InterfaceC1033310ct4() { // from class: X.0ct3
            @Override // X.InterfaceC1033310ct4
            public final void LIZ(final AggregatedTerm aggregatedTerm, final boolean z, final int i) {
                Intrinsics.checkNotNullParameter(aggregatedTerm, "aggregatedTerm");
                this.LIZ.LIZIZ(aggregatedTerm, z);
                final TopTagListView topTagListView = this.LIZ;
                TimonTransmit.android_view_View_post(topTagListView.a, new Runnable() { // from class: X.0ct2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1033280ct1 interfaceC1033280ct1 = topTagListView.c;
                        if (interfaceC1033280ct1 != null) {
                            interfaceC1033280ct1.LIZ(aggregatedTerm, z, i);
                        }
                    }
                });
            }
        };
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(context, 433));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(259));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0799, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qh3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        recyclerView.setAdapter(getAdapter());
        final int iLIZ = C047S.LIZ(8);
        final int iLIZ2 = C047S.LIZ(8);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ, iLIZ2) { // from class: X.05V2
            public final int a;
            public final int b;

            {
                this.a = iLIZ;
                this.b = iLIZ2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = this.a;
                outRect.bottom = this.b;
            }
        });
        recyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 5));
    }

    public final void LIZIZ(AggregatedTerm aggregatedTerm, boolean z) {
        boolean z2;
        final List list = CollectionsKt___CollectionsKt.toList(getAdapter().a);
        final ArrayList arrayList = new ArrayList();
        List<AggregatedTerm> list2 = this.d;
        if (list2 != null) {
            for (AggregatedTerm aggregatedTerm2 : list2) {
                if (aggregatedTerm != null && z && Intrinsics.areEqual(aggregatedTerm.getId(), aggregatedTerm2.getId())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList.add(new C1033360ct9(aggregatedTerm2, z2, this.f));
            }
        }
        C1033340ct7 adapter = getAdapter();
        adapter.getClass();
        ((ArrayList) adapter.a).clear();
        ((ArrayList) adapter.a).addAll(arrayList);
        DiffUtil.calculateDiff(new DiffUtil.Callback(list, arrayList) { // from class: X.0ct8
            public final List<C1033360ct9> a;
            public final List<C1033360ct9> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list, "oldDataList");
                Intrinsics.checkNotNullParameter(arrayList, "newDataList");
                this.a = list;
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Boolean boolValueOf;
                C1033360ct9 c1033360ct9 = (C1033360ct9) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                Boolean boolValueOf2 = null;
                if (c1033360ct9 != null) {
                    boolValueOf = Boolean.valueOf(c1033360ct9.LIZIZ);
                } else {
                    boolValueOf = null;
                }
                C1033360ct9 c1033360ct92 = (C1033360ct9) CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                if (c1033360ct92 != null) {
                    boolValueOf2 = Boolean.valueOf(c1033360ct92.LIZIZ);
                }
                return Intrinsics.areEqual(boolValueOf, boolValueOf2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Long id;
                AggregatedTerm aggregatedTerm3;
                AggregatedTerm aggregatedTerm4;
                C1033360ct9 c1033360ct9 = (C1033360ct9) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                Long id2 = null;
                if (c1033360ct9 != null && (aggregatedTerm4 = c1033360ct9.LIZ) != null) {
                    id = aggregatedTerm4.getId();
                } else {
                    id = null;
                }
                C1033360ct9 c1033360ct92 = (C1033360ct9) CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                if (c1033360ct92 != null && (aggregatedTerm3 = c1033360ct92.LIZ) != null) {
                    id2 = aggregatedTerm3.getId();
                }
                return Intrinsics.areEqual(id, id2);
            }
        }).dispatchUpdatesTo(getAdapter());
    }

    public final void LIZ(List aggregatedTerms, C1033250csy c1033250csy, Long l) {
        AggregatedTerm aggregatedTerm;
        List<AggregatedTerm> list;
        final Integer numValueOf;
        Object objCreateFailure;
        Object next;
        Intrinsics.checkNotNullParameter(aggregatedTerms, "aggregatedTerms");
        this.d = aggregatedTerms;
        this.c = c1033250csy;
        this.e = l;
        if (aggregatedTerms.size() <= 5) {
            this.a.getLayoutParams().height = -2;
            this.a.setLayoutManager(getLinearLayoutManager());
        } else {
            this.a.getLayoutParams().height = C047S.LIZ(96);
            this.a.setLayoutManager(getStaggeredGridLayoutManager());
        }
        List<AggregatedTerm> list2 = this.d;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    AggregatedTerm aggregatedTerm2 = (AggregatedTerm) next;
                    if (this.e != null && Intrinsics.areEqual(aggregatedTerm2.getId(), this.e)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            aggregatedTerm = (AggregatedTerm) next;
        } else {
            aggregatedTerm = null;
        }
        LIZIZ(aggregatedTerm, true);
        if (aggregatedTerm != null && (list = this.d) != null && (numValueOf = Integer.valueOf(list.indexOf(aggregatedTerm))) != null && numValueOf.intValue() != -1) {
            try {
                this.a.setVisibility(4);
                objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0ct5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.scrollToPosition(numValueOf.intValue());
                        final TopTagListView topTagListView = this.a;
                        TimonTransmit.android_view_View_post(topTagListView.a, new Runnable() { // from class: X.0ct6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                topTagListView.getStaggeredGridLayoutManager().invalidateSpanAssignments();
                                topTagListView.a.setVisibility(0);
                            }
                        });
                    }
                }));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.v.toptaglist.TopTagListView", "anchorSelectedAggregated", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                this.a.setVisibility(0);
            }
        }
        c1033250csy.LIZJ();
    }
}
