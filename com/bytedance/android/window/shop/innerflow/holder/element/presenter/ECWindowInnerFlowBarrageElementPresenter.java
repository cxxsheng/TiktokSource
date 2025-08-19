package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.AbstractC609060Nnx;
import X.C02M8;
import X.C357840Dtj;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C613010NuK;
import X.C613120NuV;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import Y.AConsumerS101S0100000_14;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.window.shop.innerflow.holder.element.barrage.BarrageRecycleView;
import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowBarrageElementPresenter extends AbstractC609060Nnx<C02M8> implements InterfaceC611420Nrl {
    public final C611380Nrh c;
    public final boolean d;
    public final Lazy e;
    public final Lazy f;
    public final C613120NuV g;
    public final Lazy h;
    public int i;
    public C02M8 j;
    public InterfaceC611610Ns4 k;
    public Disposable l;

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611440Nrn.LIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611440Nrn.LIZLLL(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611440Nrn.LIZIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611440Nrn.LIZJ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.k;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        X();
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        LLF();
        LJJIJIL();
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = null;
    }

    @Override // X.AbstractC609060Nnx
    public final void U() {
        this.j = null;
        C613120NuV c613120NuV = this.g;
        ((ArrayList) c613120NuV.a).clear();
        c613120NuV.notifyDataSetChanged();
    }

    public final BarrageRecycleView V() {
        return (BarrageRecycleView) this.h.getValue();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        Disposable disposable = this.l;
        if (disposable == null || disposable.isDisposed()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        if (((QLiveData) this.f.getValue()).getValue() == ControllerState.DISABLED) {
            return;
        }
        W();
        V().setVisibility(0);
        X();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        V().setVisibility(8);
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = null;
    }

    public final void W() {
        C02M8 c02m8 = this.j;
        if (c02m8 != null) {
            RecyclerView.Adapter adapter = V().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.window.shop.innerflow.holder.element.barrage.BarrageListAdapter");
            C613120NuV c613120NuV = (C613120NuV) adapter;
            c613120NuV.getClass();
            ((ArrayList) c613120NuV.a).clear();
            c613120NuV.notifyDataSetChanged();
            ((ArrayList) c613120NuV.a).addAll(c02m8.LIZ);
            c613120NuV.notifyItemRangeInserted(0, c02m8.LIZ.size());
        }
    }

    public final void X() {
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = ECObservable.interval(0L, 2000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 477), 96), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(227), 96), new Action() { // from class: X.0Nv1
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.k = c611450Nro;
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        if (this.d) {
            return CollectionsKt__CollectionsJVMKt.listOf(this);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC609060Nnx
    public final void T(C02M8 c02m8) {
        C02M8 c02m82 = c02m8;
        if (V().getAdapter() == null) {
            V().setAdapter(this.g);
            V().setLayoutManager(new StaggeredGridLayoutManager(2, 0));
            final int iLIZIZ = C357840Dtj.LIZIZ(42);
            final int iLIZIZ2 = C357840Dtj.LIZIZ(11);
            V().addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ, iLIZIZ2) { // from class: X.0NuW
                public final int a;
                public final int b;
                public final int c = 0;
                public final int d = 0;

                {
                    this.a = iLIZIZ;
                    this.b = iLIZIZ2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.left = this.a;
                    outRect.right = this.c;
                    outRect.bottom = this.d;
                    outRect.top = this.b;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    int viewLayoutPosition = ((RecyclerView.LayoutParams) layoutParams).getViewLayoutPosition();
                    if (viewLayoutPosition != 0) {
                        if (viewLayoutPosition != 1) {
                            outRect.left = this.a;
                            return;
                        } else {
                            outRect.left = this.e.i + C357840Dtj.LIZIZ(60);
                            return;
                        }
                    }
                    outRect.left = this.e.i;
                }
            });
        } else {
            RecyclerView.Adapter adapter = V().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.window.shop.innerflow.holder.element.barrage.BarrageListAdapter");
            C613120NuV c613120NuV = (C613120NuV) adapter;
            ((ArrayList) c613120NuV.a).clear();
            c613120NuV.notifyDataSetChanged();
        }
        this.j = c02m82;
        this.i = getQContext().context().getResources().getDisplayMetrics().widthPixels;
        this.c.a = this;
        W();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowBarrageElementPresenter(C611380Nrh barrageElementPlayerProxy, boolean z) {
        super(C613010NuK.LIZ);
        Intrinsics.checkNotNullParameter(barrageElementPlayerProxy, "barrageElementPlayerProxy");
        this.c = barrageElementPlayerProxy;
        this.d = z;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 762));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 760));
        this.g = new C613120NuV();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 761));
    }
}
