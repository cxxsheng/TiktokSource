package com.ss.android.ugc.aweme.aggregation.presenter.widget;

import X.C1025120cfr;
import X.C1655810t56;
import X.InterfaceC1655340t4L;
import X.InterfaceC1655650t4q;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseAggregatedPresenter implements InterfaceC1655650t4q {
    public final InterfaceC1655340t4L LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public FeedItemFragmentVM LJI;
    public C1655810t56 LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC1655650t4q
    public boolean LIZ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1655650t4q
    public final void LIZIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    @Override // X.InterfaceC1655650t4q
    public void init() {
    }

    @Override // X.InterfaceC1655650t4q
    public boolean needShow() {
        return true;
    }

    @Override // X.InterfaceC1655650t4q
    public void notifyDataSetChanged() {
    }

    @Override // X.InterfaceC1655650t4q
    public void onDestroyView() {
    }

    @Override // X.InterfaceC1655650t4q
    public void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1655650t4q
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1655650t4q
    public void onPageSelected(int i) {
    }

    public final int LJFF() {
        return this.LIZ.getCurrentPosition();
    }

    public final String LJI() {
        return this.LIZ.getEventType();
    }

    public final Aweme LJIIIIZZ() {
        return this.LIZ.LLILIL();
    }

    public final FragmentActivity LIZJ() {
        return (FragmentActivity) this.LIZLLL.getValue();
    }

    public final FamiliarStoryListAdapter LIZLLL() {
        return (FamiliarStoryListAdapter) this.LJ.getValue();
    }

    public final StoryFeedViewModel LJII() {
        return (StoryFeedViewModel) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC1655650t4q
    public final void unbind() {
        if (this.LIZIZ) {
            LJIIJJI();
            this.LIZIZ = false;
        }
    }

    public final Aweme LJ() {
        FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = LIZLLL();
        if (familiarStoryListAdapterLIZLLL != null) {
            return familiarStoryListAdapterLIZLLL.getItem(LJFF());
        }
        return null;
    }

    @Override // X.InterfaceC1655650t4q
    public final void bind() {
        if (!needShow()) {
            return;
        }
        Fragment fragment = this.LIZ.getFragment();
        if (!this.LIZJ && fragment != null && fragment.isAdded()) {
            LJIIIZ(fragment);
            this.LIZJ = true;
        }
        LJIIJ();
        this.LIZIZ = true;
    }

    public BaseAggregatedPresenter(InterfaceC1655340t4L aggregationContext) {
        Intrinsics.checkNotNullParameter(aggregationContext, "aggregationContext");
        this.LIZ = aggregationContext;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 143));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 144));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 146));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 145));
    }

    public void LJIIIZ(Fragment wrappedHolderFragment) {
        C1025120cfr c1025120cfr;
        Intrinsics.checkNotNullParameter(wrappedHolderFragment, "wrappedHolderFragment");
        if ((wrappedHolderFragment instanceof C1025120cfr) && (c1025120cfr = (C1025120cfr) wrappedHolderFragment) != null) {
            ViewModelProvider.Factory factory = c1025120cfr.getFactory();
            Intrinsics.checkNotNullExpressionValue(factory, "<get-factory>(...)");
            this.LJI = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, factory).get(FeedItemFragmentVM.class);
            ViewModelProvider.Factory factory2 = c1025120cfr.getFactory();
            Intrinsics.checkNotNullExpressionValue(factory2, "<get-factory>(...)");
            this.LJII = (C1655810t56) new ViewModelProvider(c1025120cfr, factory2).get(C1655810t56.class);
        }
    }
}
