package com.ss.android.ugc.aweme.search.vision.result.v1.ext;

import X.C0Y11;
import X.C0Y1C;
import X.C0Y1L;
import X.C0YVV;
import X.C21629419e5;
import X.C877770YOu;
import X.C881910Yby;
import X.C891160Yqt;
import X.C896440YzP;
import X.InterfaceC872300Y3t;
import X.InterfaceC896490YzU;
import X.InterfaceC896520YzX;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import Y.ASListenerS12S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class ECSearchListExtAutoPlay implements InterfaceC896520YzX, C0Y11, InterfaceC896490YzU, ByteXGenericLifecycleObserver {
    public Fragment a;
    public boolean b;
    public RecyclerView c;
    public RecyclerView.Adapter<RecyclerView.ViewHolder> d;
    public C896440YzP e;
    public IHittingArea f;
    public a0 g;

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
    }

    @Override // X.InterfaceC896520YzX
    public final boolean enable() {
        return true;
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LIZLLL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LIZLLL();
    }

    @Override // X.InterfaceC896490YzU
    public final void LIZIZ() {
        LJ(this.g, true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        this.b = false;
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b = true;
        EventBusWrapper.unregister(this);
    }

    public final boolean LIZJ() {
        Lifecycle.State currentState;
        Fragment fragment;
        Lifecycle lifecycle;
        Fragment fragment2 = this.a;
        if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.RESUMED || (fragment = this.a) == null || !fragment.getUserVisibleHint()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        if (LIZJ()) {
            if (this.d != null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YzQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        a0 a0Var = this.a.g;
                        if (a0Var != null) {
                            a0Var.LJIILL();
                        }
                    }
                });
            }
        } else {
            if (this.d == null) {
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YzR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var = this.a.g;
                    if (a0Var != null) {
                        a0Var.LJIILJJIL();
                    }
                }
            });
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Subscribe
    public final void onEvent(C21629419e5 event) {
        BaseAdapter baseAdapter;
        Collection collection;
        String aid;
        int top;
        int bottom;
        int childCount;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        String str;
        int i;
        C0YVV c0yvv;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        RecyclerView recyclerView2;
        RecyclerView.ViewHolder childViewHolder;
        RecyclerView.LayoutManager layoutManager3;
        List<Aweme> awemeList;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme2 = (Aweme) obj;
                Object obj2 = event.LIZIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme3 = (Aweme) obj2;
                Intrinsics.checkNotNullParameter(aweme3, "aweme");
                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.d;
                RecyclerView.LayoutManager layoutManager4 = null;
                if ((adapter instanceof C891160Yqt) && (baseAdapter = (BaseAdapter) adapter) != null && (collection = baseAdapter.mItems) != null) {
                    int i2 = 0;
                    for (Object obj3 : collection) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj3;
                        Integer resultType = searchAggregateCommodity.getResultType();
                        if (resultType != null && resultType.intValue() == 99) {
                            SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
                            if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0)) != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            if (TextUtils.equals(aid, aweme3.getAid())) {
                                if (i2 != -1) {
                                    RecyclerView recyclerView3 = this.c;
                                    if (recyclerView3 != null) {
                                        top = recyclerView3.getTop();
                                    } else {
                                        top = 0;
                                    }
                                    RecyclerView recyclerView4 = this.c;
                                    if (recyclerView4 != null) {
                                        bottom = recyclerView4.getBottom();
                                    } else {
                                        bottom = 0;
                                    }
                                    RecyclerView recyclerView5 = this.c;
                                    if (recyclerView5 != null && (layoutManager3 = recyclerView5.getLayoutManager()) != null) {
                                        childCount = layoutManager3.getChildCount();
                                    } else {
                                        childCount = 0;
                                    }
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < childCount) {
                                            RecyclerView recyclerView6 = this.c;
                                            if (recyclerView6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView6, i4)) != null && (recyclerView = this.c) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                                                int decoratedTop = layoutManager.getDecoratedTop(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                                RecyclerView recyclerView7 = this.c;
                                                if (recyclerView7 != null && (layoutManager2 = recyclerView7.getLayoutManager()) != null) {
                                                    int decoratedBottom = layoutManager2.getDecoratedBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                                    if (decoratedTop >= top && decoratedBottom <= bottom && (recyclerView2 = this.c) != null && (childViewHolder = recyclerView2.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && childViewHolder.getAdapterPosition() == i2) {
                                                        break;
                                                    }
                                                }
                                            }
                                            i4++;
                                        } else {
                                            RecyclerView recyclerView8 = this.c;
                                            if (recyclerView8 != null) {
                                                layoutManager4 = recyclerView8.getLayoutManager();
                                            }
                                            if ((layoutManager4 instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager4) != null) {
                                                staggeredGridLayoutManager.scrollToPositionWithOffset(i2, 0);
                                            }
                                        }
                                    }
                                    IHittingArea iHittingArea = this.f;
                                    if ((iHittingArea instanceof C0YVV) && (c0yvv = (C0YVV) iHittingArea) != null) {
                                        c0yvv.LIZ(i2, aweme2);
                                    }
                                    boolean z = !event.LJIIIZ;
                                    long j = event.LJFF;
                                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                    String str2 = "";
                                    if (this.e == null) {
                                        str = "";
                                    } else {
                                        str = "key_container_search_live";
                                    }
                                    String aid2 = aweme2.getAid();
                                    if (aid2 != null) {
                                        str2 = aid2;
                                    }
                                    String strLIZ = p.LIZ(str, str2);
                                    q qVar = q.a.LIZ;
                                    p pVarLIZJ = qVar.LIZJ(strLIZ);
                                    if (pVarLIZJ == null) {
                                        pVarLIZJ = new p(aweme2, new C0Y1C(1), strLIZ);
                                    }
                                    pVarLIZJ.LJI = C0Y1L.LIZIZ().LIZ();
                                    if (z) {
                                        i = 3;
                                    } else {
                                        i = 4;
                                    }
                                    pVarLIZJ.LIZIZ = i;
                                    pVarLIZJ.LIZLLL = j;
                                    qVar.LIZLLL(pVarLIZJ, strLIZ);
                                    return;
                                }
                                return;
                            }
                        }
                        i2 = i3;
                    }
                }
            }
        }
    }

    public final void LJ(a0 a0Var, final boolean z) {
        Fragment fragment;
        C881910Yby c881910YbyLJIILLIIL;
        FragmentActivity activity;
        if (a0Var != null && (fragment = this.a) != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            C881910Yby c881910Yby = null;
            if (iCommodityBusinessServiceLIZ != null) {
                Fragment fragment2 = this.a;
                if (fragment2 != null) {
                    activity = fragment2.getActivity();
                } else {
                    activity = null;
                }
                c881910YbyLJIILLIIL = iCommodityBusinessServiceLIZ.LJIILLIIL(this.c, fragment, activity, a0Var, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.vision.result.v1.ext.ECSearchListExtAutoPlay$updateHittingArea$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Boolean invoke() {
                        return Boolean.valueOf(z);
                    }
                });
            } else {
                c881910YbyLJIILLIIL = null;
            }
            if (c881910YbyLJIILLIIL instanceof IHittingArea) {
                c881910Yby = c881910YbyLJIILLIIL;
            }
            this.f = c881910Yby;
            a0Var.LJII = c881910Yby;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Y3t, X.0YzP] */
    @Override // X.InterfaceC896520YzX
    public final void LIZ(final Fragment fragment, ECSearchRecyclerView eCSearchRecyclerView, C891160Yqt c891160Yqt) {
        RecyclerView recyclerView;
        Lifecycle lifecycle;
        final Context context;
        this.a = fragment;
        this.c = eCSearchRecyclerView;
        this.d = c891160Yqt;
        if (fragment != null && (context = fragment.getContext()) != null) {
            new LinearSmoothScroller(context) { // from class: X.0YzS
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
                    return i3 - i;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                }
            };
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS12S0100000_21(this, 13));
        }
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        a0 a0Var = new a0(this.c, (t) null, (a0.c) null);
        this.g = a0Var;
        LJ(a0Var, false);
        ?? r3 = new InterfaceC872300Y3t() { // from class: X.0YzP
            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                return "key_container_search_live";
            }

            @Override // X.InterfaceC872300Y3t
            public final Fragment getContainerFragment() {
                return fragment;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                return this.a.LIZJ();
            }

            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return this.a.d;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                return !this.a.b;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                Fragment fragment2 = fragment;
                if (fragment2 != null) {
                    return fragment2.getActivity();
                }
                return null;
            }
        };
        this.e = r3;
        a0 a0Var2 = this.g;
        if (a0Var2 != null && (recyclerView = this.c) != null) {
            recyclerView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK(recyclerView, r3, this, a0Var2));
        }
    }
}
