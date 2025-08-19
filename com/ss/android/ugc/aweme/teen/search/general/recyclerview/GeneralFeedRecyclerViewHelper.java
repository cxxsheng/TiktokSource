package com.ss.android.ugc.aweme.teen.search.general.recyclerview;

import X.AbstractC1310120k5X;
import X.C1295300jhd;
import X.C1310040k5P;
import X.C1310130k5Y;
import X.C1310150k5a;
import X.C1310450k64;
import X.InterfaceC1310020k5N;
import X.InterfaceC1310030k5O;
import X.ViewOnLayoutChangeListenerC1310270k5m;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.GeneralSearchAutoPlayController;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.mob.GeneralSearchMobShowController;
import com.ss.android.ugc.aweme.teen.search.general.ui.util.RecyclerViewExKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS5S0402000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class GeneralFeedRecyclerViewHelper implements InterfaceC1310020k5N {
    public static final /* synthetic */ int LJII = 0;
    public C1310130k5Y LIZ;
    public GeneralSearchAutoPlayController LIZJ;
    public GeneralSearchMobShowController LIZLLL;
    public final List<InterfaceC1310030k5O> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(646));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(644));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(645));

    @Override // X.InterfaceC1310020k5N
    public final List<InterfaceC1310030k5O> LIZ() {
        List<InterfaceC1310030k5O> list;
        C1310130k5Y c1310130k5Y = this.LIZ;
        if (c1310130k5Y == null || (list = c1310130k5Y.x) == null) {
            return this.LIZIZ;
        }
        return list;
    }

    public final void LJFF(RecyclerView rv, Function0<Unit> block) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(block, "block");
        ((ViewOnLayoutChangeListenerC1310270k5m) this.LJ.getValue()).LIZIZ();
        RecyclerView.LayoutManager layoutManager = rv.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            if (!rv.canScrollVertically(-1) && !rv.hasPendingAdapterUpdates()) {
                C1310040k5P.LIZ("GeneralFeedRecyclerViewHelper", "scrollTop no scroll");
                block.invoke();
            } else {
                ((ViewOnLayoutChangeListenerC1310270k5m) this.LJ.getValue()).LIZ(rv, new ALambdaS302S0300000_28((Function0) block, (Function0<Unit>) rv, (RecyclerView) this, (GeneralFeedRecyclerViewHelper) 14));
                linearLayoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
    }

    public final void LIZJ(final RecyclerView recyclerView, final int i, final Function0 function0) {
        LinearLayoutManager linearLayoutManager;
        if (recyclerView == null) {
            function0.invoke();
            return;
        }
        int iDp2px = 0;
        if (!recyclerView.hasPendingAdapterUpdates() && LIZLLL(recyclerView, false, i)) {
            function0.invoke();
            return;
        }
        ((ViewOnLayoutChangeListenerC1310270k5m) this.LJI.getValue()).LIZ(recyclerView, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper$checkSubRVPosition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                if (recyclerView.hasPendingAdapterUpdates()) {
                    C1310040k5P.LIZIZ("GeneralFeedRecyclerViewHelper", "scrollToPosition hasPendingAdapterUpdates in ChildScrollToPositionLayoutChangeListener");
                    return Boolean.FALSE;
                }
                GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper = this;
                RecyclerView recyclerView2 = recyclerView;
                int i2 = i;
                generalFeedRecyclerViewHelper.getClass();
                if (!GeneralFeedRecyclerViewHelper.LIZLLL(recyclerView2, false, i2)) {
                    C1310040k5P.LIZIZ("GeneralFeedRecyclerViewHelper", "scrollToPosition stop at wrong position in ChildScrollToPositionLayoutChangeListener");
                    return Boolean.TRUE;
                }
                function0.invoke();
                return Boolean.TRUE;
            }
        });
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            if (i != 0) {
                iDp2px = UnitUtils.dp2px(8);
            }
            linearLayoutManager.scrollToPositionWithOffset(i, iDp2px);
        }
    }

    public static boolean LIZLLL(RecyclerView recyclerView, boolean z, int i) {
        View viewFindViewByPosition;
        boolean zCanScrollHorizontally;
        RecyclerView.LayoutParams layoutParams;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            layoutManager = null;
        }
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return false;
        }
        if (z) {
            zCanScrollHorizontally = recyclerView.canScrollVertically(1);
        } else {
            zCanScrollHorizontally = recyclerView.canScrollHorizontally(1);
        }
        if (!zCanScrollHorizontally) {
            int i2 = 0;
            for (Object obj : RecyclerViewExKt.LIZ(recyclerView)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ViewGroup.LayoutParams layoutParams2 = ((View) obj).getLayoutParams();
                if ((layoutParams2 instanceof RecyclerView.LayoutParams) && (layoutParams = (RecyclerView.LayoutParams) layoutParams2) != null && layoutParams.getViewAdapterPosition() == i) {
                    return true;
                }
                i2 = i3;
            }
            return false;
        }
        if (z) {
            if (viewFindViewByPosition.getTop() != 0) {
                return false;
            }
        } else if (viewFindViewByPosition.getLeft() != UnitUtils.dp2px(16)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(final NestedScrollingRecyclerView rv, C1310450k64 c1310450k64, Function0 init) {
        final Drawable drawable;
        TeenAmeBaseFragment teenAmeBaseFragment;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(init, "init");
        if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && (lifecycle = teenAmeBaseFragment.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0YYi
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        rv.stopScroll();
                    }
                }
            });
        }
        C1310150k5a c1310150k5a = new C1310150k5a();
        List<AbstractC1310120k5X<?>> creators = (List) init.invoke();
        Intrinsics.checkNotNullParameter(creators, "creators");
        for (AbstractC1310120k5X<?> abstractC1310120k5X : creators) {
            c1310150k5a.LIZ.put(Integer.valueOf(abstractC1310120k5X.LIZLLL()), abstractC1310120k5X);
        }
        C1310130k5Y c1310130k5Y = new C1310130k5Y(c1310150k5a, c1310450k64);
        this.LIZ = c1310130k5Y;
        rv.setAdapter(c1310130k5Y);
        if (C1295300jhd.LIZ()) {
            drawable = ContextCompat.getDrawable(rv.getContext(), R.drawable.__res_0x7f085e94);
        } else {
            drawable = ContextCompat.getDrawable(rv.getContext(), R.drawable.__res_0x7f085e93);
        }
        if (drawable != null) {
            final ALambdaS965S0100000_28 aLambdaS965S0100000_28 = new ALambdaS965S0100000_28(this, 51);
            rv.addItemDecoration(new RecyclerView.ItemDecoration(drawable, aLambdaS965S0100000_28) { // from class: X.08lV
                public final Drawable a;
                public final Function2<View, RecyclerView, Boolean> b;
                public final Rect c;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(drawable, "divider");
                    Intrinsics.checkNotNullParameter(aLambdaS965S0100000_28, "selector");
                    this.a = drawable;
                    this.b = aLambdaS965S0100000_28;
                    this.c = new Rect();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    int width;
                    int paddingLeft;
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    c.save();
                    if (parent.getClipToPadding()) {
                        paddingLeft = parent.getPaddingLeft();
                        width = parent.getWidth() - parent.getPaddingRight();
                        c.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
                    } else {
                        width = parent.getWidth();
                        paddingLeft = 0;
                    }
                    int childCount = parent.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                        Function2<View, RecyclerView, Boolean> function2 = this.b;
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (function2.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, parent).booleanValue()) {
                            parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
                            int iRoundToInt = this.c.bottom + MathKt__MathJVMKt.roundToInt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY());
                            this.a.setBounds(paddingLeft, iRoundToInt - this.a.getIntrinsicHeight(), width, iRoundToInt);
                            this.a.draw(c);
                        } else {
                            return;
                        }
                    }
                    c.restore();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (!this.b.invoke(view, parent).booleanValue()) {
                        outRect.bottom = 0;
                    } else {
                        outRect.bottom = this.a.getIntrinsicHeight();
                    }
                }
            });
        }
        if (c1310450k64 != null) {
            GeneralSearchAutoPlayController generalSearchAutoPlayController = new GeneralSearchAutoPlayController(this, rv, ViewConfiguration.get(rv.getContext()).getScaledTouchSlop());
            rv.addOnScrollListener(generalSearchAutoPlayController.LIZIZ());
            this.LIZJ = generalSearchAutoPlayController;
            c1310450k64.LIZLLL.put(GeneralSearchAutoPlayController.class, generalSearchAutoPlayController);
            GeneralSearchMobShowController generalSearchMobShowController = new GeneralSearchMobShowController();
            rv.addOnScrollListener(generalSearchMobShowController);
            this.LIZLLL = generalSearchMobShowController;
            c1310450k64.LIZLLL.put(GeneralSearchMobShowController.class, generalSearchMobShowController);
            c1310450k64.LIZLLL.put(TeenSearchGeneralFeedOpenHelper.class, new TeenSearchGeneralFeedOpenHelper(c1310450k64, this));
        }
    }

    public final void LJ(NestedScrollingRecyclerView rv, int i, int i2, Function0 block) {
        LinearLayoutManager linearLayoutManager;
        Object tag;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(block, "block");
        ((ViewOnLayoutChangeListenerC1310270k5m) this.LJFF.getValue()).LIZIZ();
        ((ViewOnLayoutChangeListenerC1310270k5m) this.LJI.getValue()).LIZIZ();
        RecyclerView.LayoutManager layoutManager = rv.getLayoutManager();
        RecyclerView recyclerView = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            if (!rv.hasPendingAdapterUpdates() && LIZLLL(rv, true, i)) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i);
                if (viewFindViewByPosition != null) {
                    tag = viewFindViewByPosition.getTag(R.id.z92);
                } else {
                    tag = null;
                }
                if (tag instanceof RecyclerView) {
                    recyclerView = (RecyclerView) tag;
                }
                LIZJ(recyclerView, i2, block);
                return;
            }
            ((ViewOnLayoutChangeListenerC1310270k5m) this.LJFF.getValue()).LIZ(rv, new ALambdaS5S0402000_28((RecyclerView) rv, (RecyclerView) this, (GeneralFeedRecyclerViewHelper) i, (int) linearLayoutManager, (LinearLayoutManager) i2, (int) block, (Function0<Unit>) 1));
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
        }
    }
}
