package com.ss.android.ugc.aweme.search.adapter.mutilcolumn;

import X.C1165780gKj;
import X.C515040K1r;
import X.C870870XzG;
import X.InterfaceC867120XtD;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchMultiColumnTouchHittingArea extends SearchHittingArea implements InterfaceC867120XtD, ByteXGenericLifecycleObserver {
    public final RecyclerView j;
    public final a0 k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<ScrollStateObserver> f11994m;
    public Integer n;
    public boolean o;
    public int p;
    public MotionEvent q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f11995t;
    public int u;
    public final Lazy v;
    public final Lazy w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final boolean LJIIZILJ() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final a0 LJIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final View LJIJJ() {
        return this.j;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        FragmentActivity fragmentActivity;
        Context context = this.j.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C870870XzG.LIZ(fragmentActivity, this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        FragmentActivity fragmentActivity;
        Context context = this.j.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C870870XzG.LIZIZ(fragmentActivity, this);
        }
    }

    @Override // X.InterfaceC867120XtD
    public final void LJIIJ(int i) {
        this.r = false;
        TimonTransmit.android_view_View_postDelayed(this.j, new Runnable() { // from class: X.0Yer
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.r = true;
            }
        }, 600L);
        this.p = i;
        this.s = this.j.computeVerticalScrollOffset();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0162 A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r10) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.SearchMultiColumnTouchHittingArea.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMultiColumnTouchHittingArea(RecyclerView view, a0 manager) {
        LiveData liveData;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = view;
        this.k = manager;
        this.l = true;
        this.p = -1;
        this.r = true;
        this.s = -1;
        this.f11995t = C1165780gKj.LIZIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 820));
        this.v = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 821));
        this.w = lazy2;
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        NextLiveData<Integer> nextLiveDataTl1 = ((SearchIntermediateViewModel) lazy2.getValue()).tl1();
        Object context2 = view.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nextLiveDataTl1.observe((LifecycleOwner) context2, new C515040K1r(new ALambdaS905S0100000_21(this, 149)));
        NextLiveData<Integer> nextLiveDataYl1 = ((SearchIntermediateViewModel) lazy2.getValue()).yl1();
        Object context3 = view.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nextLiveDataYl1.observe((LifecycleOwner) context3, new AObjectS159S0100000_21(this, 319));
        InterceptTouchEventViewModel interceptTouchEventViewModel = (InterceptTouchEventViewModel) lazy.getValue();
        if (interceptTouchEventViewModel != null && (liveData = (LiveData) interceptTouchEventViewModel.a.getValue()) != null) {
            Object context4 = view.getContext();
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveData.observe((LifecycleOwner) context4, new AObjectS159S0100000_21(this, 320));
        }
    }
}
