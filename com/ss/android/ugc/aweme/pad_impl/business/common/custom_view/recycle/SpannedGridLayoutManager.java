package com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle;

import X.C0UH2;
import X.C109X;
import X.C19249110Cg;
import X.C1B7H;
import X.C2208011BNc;
import X.C2290031Eda;
import X.C2290051Edc;
import X.InterfaceC2208021BNd;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SpannedGridLayoutManager<T> extends LinearLayoutManager implements C0UH2 {
    public final Context a;
    public final InterfaceC2208021BNd<T> b;
    public final C19249110Cg<T> c;
    public Function1<? super C19249110Cg<?>, Unit> d;
    public int e;
    public int[] f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public SparseArray<C2290051Edc> l;

    /* renamed from: m, reason: collision with root package name */
    public SparseArray<C2208011BNc> f11484m;
    public List<Integer> n;
    public int o;
    public final Rect p;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new C2290031Eda();
    }

    public final int LJIIZILJ() {
        return this.c.LIZ.LIZIZ.LIZ;
    }

    public final int LJIJJLI() {
        List<Integer> list = this.n;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final int LJIJJ() {
        return (int) ((((getWidth() - (this.c.LIZ.LIZIZ.LIZJ + getPaddingLeft())) - (this.c.LIZ.LIZIZ.LIZJ + getPaddingRight())) - ((LJIIZILJ() - 1) * this.c.LIZ.LIZIZ.LIZIZ)) / LJIIZILJ());
    }

    public final void LJJIII() {
        int iLJIL;
        int iCeil = ((int) Math.ceil(getHeight() / this.e)) + 1;
        int i = this.o;
        if (i < iCeil) {
            iLJIL = 0;
        } else {
            iLJIL = LJIL(LJIJ(i - iCeil));
        }
        if (this.i > iLJIL) {
            this.i = iLJIL;
        }
        int iLJIJ = LJIJ(this.i);
        this.g = iLJIJ;
        this.j = this.i;
        this.h = iLJIJ;
    }

    @Override // X.C0UH2
    public final void LIZJ(Function1<? super C19249110Cg<?>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.d = action;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        return lp instanceof C2290031Eda;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View findViewByPosition(int i) {
        int i2 = this.g;
        if (i >= i2 && i <= this.h) {
            return getChildAt(i - i2);
        }
        return null;
    }

    public final int LJIL(int i) {
        C2290051Edc c2290051Edc;
        SparseArray<C2290051Edc> sparseArray = this.l;
        if (sparseArray == null || i >= sparseArray.size() || (c2290051Edc = sparseArray.get(i)) == null) {
            return 0;
        }
        return c2290051Edc.LIZ;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return (LJIJJLI() * this.e) + getPaddingTop() + getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            return new C2290031Eda((ViewGroup.MarginLayoutParams) lp);
        }
        return new C2290031Eda(lp);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        if (i >= getItemCount()) {
            i = getItemCount() - 1;
        }
        this.i = LJIL(i);
        LJJIII();
        this.k = true;
        removeAllViews();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int decoratedTop = 0;
        if (getChildCount() == 0) {
            return 0;
        }
        int paddingTop = getPaddingTop() + (this.i * this.e);
        View childAt = getChildAt(0);
        if (childAt != null) {
            decoratedTop = getDecoratedTop(childAt);
        }
        return paddingTop - decoratedTop;
    }

    public final int LJIJ(int i) {
        Integer numCreateFailure;
        int size;
        Object obj = null;
        try {
            List<Integer> list = this.n;
            if (list != null) {
                int iMax = Math.max(i, 0);
                List<Integer> list2 = this.n;
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = UserPublishActiveness.INVALID_VALUE;
                }
                numCreateFailure = list.get(Math.min(iMax, size));
            } else {
                numCreateFailure = null;
            }
            Result.m1866constructorimpl(numCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.bu.com.cus5.rec68.spa5", "gfirposinspa3row2", "java/lang/Throwable", ProfileManager.VERSION);
            numCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(numCreateFailure);
        }
        if (!Result.m1872isFailureimpl(numCreateFailure)) {
            obj = numCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final Pair<Integer, Integer> LJJ(int i) {
        int i2;
        SparseArray<C2290051Edc> sparseArray = this.l;
        int iIntValue = -1;
        if (sparseArray != null) {
            if (i < sparseArray.size()) {
                i2 = (sparseArray.get(i).LIZ + sparseArray.get(i).LIZIZ) - 1;
            } else {
                i2 = -1;
            }
            List<Integer> list = this.n;
            if (list != null) {
                iIntValue = list.get(i2).intValue();
            }
            if (iIntValue < i && (sparseArray.get(iIntValue).LIZ + sparseArray.get(iIntValue).LIZIZ) - 1 > i2) {
                return LJJ(i - 1);
            }
            iIntValue = i2;
        }
        return new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context c, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new C2290031Eda(c, attrs);
    }

    public final void LJJIFFI(int i, int i2) {
        List<Integer> list;
        if (LJIJJLI() < i + 1 && (list = this.n) != null) {
            list.add(Integer.valueOf(i2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        removeAllViews();
        this.f11484m = null;
        this.l = null;
        this.n = null;
        this.g = 0;
        this.i = 0;
        this.h = 0;
        this.j = 0;
        this.e = 0;
        this.k = false;
    }

    public final int LJIJI(int i, RecyclerView.State state) {
        int itemCount;
        int iLJIJ = LJIJ(i);
        do {
            i++;
            if (i >= LJIJJLI()) {
                break;
            }
        } while (LJIJ(i) == iLJIJ);
        if (i != LJIJJLI()) {
            itemCount = LJIJ(i);
        } else {
            itemCount = state.getItemCount();
        }
        return itemCount - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe A[LOOP:3: B:47:0x00fc->B:48:0x00fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ca -> B:31:0x00be). Please report as a decompilation issue!!! */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r14, androidx.recyclerview.widget.RecyclerView.State r15) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpannedGridLayoutManager(Context context, C1B7H spanLookup, C19249110Cg breakGridInfo) {
        super(context);
        Intrinsics.checkNotNullParameter(spanLookup, "spanLookup");
        Intrinsics.checkNotNullParameter(breakGridInfo, "breakGridInfo");
        this.a = context;
        this.b = spanLookup;
        this.c = breakGridInfo;
        this.p = new Rect();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.bu.com.cus5.rec68.spa5", "com_ss_android_ugc_aweme_pad_impl_business_common_custom_view_recycle_SpannedGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int updateSpecWithExtra(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - i2) - i3, mode);
    }

    public final void LJJII(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iLJIJ = LJIJ(i);
        int iLJIJI = LJIJI(i, state);
        for (int i2 = iLJIJI; i2 >= iLJIJ; i2--) {
            removeAndRecycleViewAt(i2 - this.g, recycler);
        }
        if (i == this.i) {
            int i3 = iLJIJI + 1;
            this.g = i3;
            this.i = LJIL(i3);
        }
        if (i == this.j) {
            int i4 = iLJIJ - 1;
            this.h = i4;
            this.j = LJJ(i4).getFirst().intValue();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        if (i >= getItemCount()) {
            i = getItemCount() - 1;
        }
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(this, context) { // from class: X.1Edb
            public final /* synthetic */ SpannedGridLayoutManager<T> LIZ;

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return new PointF(0.0f, (this.LIZ.LJIL(i2) - this.LIZ.i) * this.LIZ.e);
            }

            {
                this.LIZ = this;
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v5 int, still in use, count: 1, list:
          (r2v5 int) from 0x0039: ARITH (r2v5 int) * (wrap:int:0x0037: IGET 
          (r5v0 'this' com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager<T> A[IMMUTABLE_TYPE, THIS])
         A[WRAPPED] (LINE:50724919) com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager.e int) A[WRAPPED] (LINE:50724921)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    public final int LJIILLIIL(int r6, androidx.recyclerview.widget.RecyclerView.Recycler r7, androidx.recyclerview.widget.RecyclerView.State r8) {
        /*
            r5 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r5.getChildCount()
            r3 = 0
            if (r0 == 0) goto Lcc
            if (r6 == 0) goto Lcc
            android.view.View r0 = r5.getChildAt(r3)
            if (r0 == 0) goto Lc9
            int r4 = r5.getDecoratedTop(r0)
        L1d:
            if (r6 >= 0) goto L64
            int r0 = r5.i
            if (r0 != 0) goto L2d
            int r0 = r5.getPaddingTop()
            int r0 = r0 - r4
            int r0 = -r0
            int r6 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r0)
        L2d:
            int r0 = r4 - r6
            if (r0 < 0) goto L3e
            int r2 = r5.i
            int r1 = r2 + (-1)
            if (r1 < 0) goto L3e
            int r0 = r5.e
            int r2 = r2 * r0
            int r4 = r4 - r2
            r5.LJJI(r7, r8, r1, r4)
        L3e:
            int r0 = r5.j
            int r1 = r5.LJIJ(r0)
            int r0 = r5.g
            if (r1 <= r0) goto L5f
            int r1 = r1 - r0
            android.view.View r0 = r5.getChildAt(r1)
            if (r0 == 0) goto L53
            int r3 = r5.getDecoratedTop(r0)
        L53:
            int r3 = r3 - r6
            int r0 = r5.getHeight()
            if (r3 <= r0) goto L5f
            int r0 = r5.j
            r5.LJJII(r0, r7, r8)
        L5f:
            int r0 = -r6
            r5.offsetChildrenVertical(r0)
            return r6
        L64:
            int r0 = r5.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r0 = r5.getChildAt(r0)
            if (r0 == 0) goto Lc7
            int r2 = r5.getDecoratedBottom(r0)
        L74:
            int r1 = r5.h
            int r0 = r5.getItemCount()
            int r0 = r0 + (-1)
            if (r1 != r0) goto L91
            int r0 = r5.getHeight()
            int r1 = r2 - r0
            int r0 = r5.getPaddingBottom()
            int r1 = r1 + r0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
            int r6 = kotlin.ranges.RangesKt.coerceAtMost(r6, r0)
        L91:
            int r2 = r2 - r6
            int r0 = r5.getHeight()
            if (r2 >= r0) goto Lab
            int r0 = r5.j
            int r2 = r0 + 1
            int r0 = r5.LJIJJLI()
            if (r2 >= r0) goto Lab
            int r1 = r5.i
            int r0 = r5.e
            int r1 = r1 * r0
            int r4 = r4 - r1
            r5.LJJI(r7, r8, r2, r4)
        Lab:
            int r0 = r5.i
            int r1 = r5.LJIJI(r0, r8)
            int r0 = r5.g
            int r1 = r1 - r0
            android.view.View r0 = r5.getChildAt(r1)
            if (r0 == 0) goto Lbe
            int r3 = r5.getDecoratedBottom(r0)
        Lbe:
            int r3 = r3 - r6
            if (r3 >= 0) goto L5f
            int r0 = r5.i
            r5.LJJII(r0, r7, r8)
            goto L5f
        Lc7:
            r2 = 0
            goto L74
        Lc9:
            r4 = 0
            goto L1d
        Lcc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager.LJIILLIIL(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    public final int LJJI(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        int childCount;
        C2290051Edc c2290051Edc;
        int i3;
        int i4;
        C2290051Edc c2290051Edc2;
        C2290051Edc c2290051Edc3;
        int i5;
        int i6;
        int iLJIJ = LJIJ(i);
        int iLJIJI = LJIJI(i, state);
        if (i < this.i) {
            childCount = 0;
        } else {
            childCount = getChildCount();
        }
        Pair<Integer, Integer> pairLJJ = LJJ(state.getItemCount() - 1);
        boolean zIsItemRemoved = false;
        for (int i7 = iLJIJ; i7 <= iLJIJI; i7++) {
            View viewForPosition = recycler.getViewForPosition(i7);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            ViewGroup.LayoutParams layoutParams = viewForPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager.LayoutParams");
            C2290031Eda c2290031Eda = (C2290031Eda) layoutParams;
            zIsItemRemoved |= c2290031Eda.isItemRemoved();
            if (viewForPosition.isAttachedToWindow()) {
                detachView(viewForPosition);
            }
            try {
                addView(viewForPosition, childCount);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.bu.com.cus5.rec68.spa5", "layrow2", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addView error:");
                sb.append(e.getMessage());
                C109X.LIZIZ("SpannedGridLayoutManager", StringBuilderCache.release(sb));
            }
            SparseArray<C2290051Edc> sparseArray = this.l;
            if (sparseArray != null && (c2290051Edc3 = sparseArray.get(i7)) != null) {
                if (c2290051Edc3.LIZJ + c2290051Edc3.LIZLLL < LJIIZILJ()) {
                    i5 = this.c.LIZ.LIZIZ.LIZIZ;
                } else {
                    i5 = 0;
                }
                if (c2290051Edc3.LIZ + c2290051Edc3.LIZIZ <= this.o) {
                    i6 = this.c.LIZJ;
                } else {
                    i6 = 0;
                }
                int[] iArr = this.f;
                if (iArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                    iArr = null;
                }
                int i8 = iArr[c2290051Edc3.LIZJ + c2290051Edc3.LIZLLL];
                int[] iArr2 = this.f;
                if (iArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                    iArr2 = null;
                }
                int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec((i8 - iArr2[c2290051Edc3.LIZJ]) - i5, 1073741824, 0, ((ViewGroup.MarginLayoutParams) c2290031Eda).width, false);
                int childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec((c2290051Edc3.LIZIZ * this.e) - i6, 1073741824, 0, ((ViewGroup.MarginLayoutParams) c2290031Eda).height, true);
                calculateItemDecorationsForChild(viewForPosition, this.p);
                ViewGroup.LayoutParams layoutParams2 = viewForPosition.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                int i9 = marginLayoutParams.leftMargin;
                Rect rect = this.p;
                int iUpdateSpecWithExtra = updateSpecWithExtra(childMeasureSpec, i9 + rect.left, marginLayoutParams.rightMargin + rect.right);
                int i10 = marginLayoutParams.topMargin;
                Rect rect2 = this.p;
                viewForPosition.measure(iUpdateSpecWithExtra, updateSpecWithExtra(childMeasureSpec2, i10 + rect2.top, marginLayoutParams.bottomMargin + rect2.bottom));
                int[] iArr3 = this.f;
                if (iArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                    iArr3 = null;
                }
                int i11 = ((ViewGroup.MarginLayoutParams) c2290031Eda).leftMargin + iArr3[c2290051Edc3.LIZJ];
                int i12 = ((ViewGroup.MarginLayoutParams) c2290031Eda).topMargin + i2 + (c2290051Edc3.LIZ * this.e);
                layoutDecorated(viewForPosition, i11, i12, i11 + getDecoratedMeasuredWidth(viewForPosition), i12 + getDecoratedMeasuredHeight(viewForPosition));
                c2290031Eda.a = c2290051Edc3.LIZLLL;
                c2290031Eda.b = c2290051Edc3.LIZIZ;
            }
            if (i7 < pairLJJ.getSecond().intValue() || i == pairLJJ.getFirst().intValue()) {
                childCount++;
            }
        }
        if (iLJIJ < this.g) {
            this.g = iLJIJ;
            this.i = LJIL(iLJIJ);
        }
        if (iLJIJI > this.h) {
            this.h = iLJIJI;
            Pair<Integer, Integer> pairLJJ2 = LJJ(iLJIJI);
            int iIntValue = pairLJJ2.getFirst().intValue();
            this.j = iIntValue;
            if (iIntValue > i) {
                iLJIJI = pairLJJ2.getSecond().intValue();
            }
        }
        if (zIsItemRemoved) {
            return 0;
        }
        int i13 = 0;
        SparseArray<C2290051Edc> sparseArray2 = this.l;
        if (sparseArray2 != null) {
            c2290051Edc = sparseArray2.get(iLJIJ);
        } else {
            c2290051Edc = null;
        }
        SparseArray<C2290051Edc> sparseArray3 = this.l;
        if (sparseArray3 != null && (c2290051Edc2 = sparseArray3.get(iLJIJI)) != null) {
            i3 = c2290051Edc2.LIZ;
            i4 = c2290051Edc2.LIZIZ;
        } else {
            i3 = 0;
            i4 = 0;
        }
        int i14 = i3 + i4;
        if (c2290051Edc != null) {
            i13 = c2290051Edc.LIZ;
        }
        return (i14 - i13) * this.e;
    }
}
