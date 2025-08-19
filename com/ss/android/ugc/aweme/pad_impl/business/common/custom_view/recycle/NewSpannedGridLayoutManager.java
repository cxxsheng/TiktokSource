package com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle;

import X.C109X;
import X.C10JS;
import X.C2289961EdT;
import X.C2289981EdV;
import X.C2290001EdX;
import X.InterfaceC2289991EdW;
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
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NewSpannedGridLayoutManager extends LinearLayoutManager {
    public final InterfaceC2289991EdW a;
    public int b;
    public int[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public SparseArray<C2289981EdV> j;
    public List<Integer> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f11483m;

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
        return new C2289961EdT();
    }

    public final int LJIJJLI() {
        List<Integer> list = this.k;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LJJIII() {
        int iLJIL;
        int iCeil = ((int) Math.ceil(getHeight() / this.b)) + 1;
        int i = this.l;
        if (i < iCeil) {
            iLJIL = 0;
        } else {
            iLJIL = LJIL(LJIJI(i - iCeil));
        }
        if (this.f > iLJIL) {
            this.f = iLJIL;
        }
        int iLJIJI = LJIJI(this.f);
        this.d = iLJIJI;
        this.h = this.f;
        this.e = iLJIJI;
    }

    public final void LJIIZILJ() {
        int i;
        this.b = this.a.LJ() + this.a.LIZIZ();
        int iLJFF = this.a.LJFF();
        this.c = new int[iLJFF + 1];
        int paddingLeft = getPaddingLeft();
        int[] iArr = this.c;
        if (iArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
            iArr = null;
        }
        iArr[0] = paddingLeft;
        int width = (int) ((((getWidth() - getPaddingLeft()) - getPaddingRight()) - ((this.a.LJFF() - 1) * this.a.LIZJ())) / this.a.LJFF());
        int iLIZJ = this.a.LIZJ() + width;
        int i2 = 1;
        if (1 > iLJFF) {
            return;
        }
        while (true) {
            if (i2 < iLJFF) {
                i = iLIZJ;
            } else {
                i = width;
            }
            paddingLeft += i;
            int[] iArr2 = this.c;
            if (iArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                iArr2 = null;
            }
            iArr2[i2] = paddingLeft;
            if (i2 != iLJFF) {
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        return lp instanceof C2289961EdT;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View findViewByPosition(int i) {
        int i2 = this.d;
        if (i >= i2 && i <= this.e) {
            return getChildAt(i - i2);
        }
        return null;
    }

    public final int LJIL(int i) {
        C2289981EdV c2289981EdV;
        SparseArray<C2289981EdV> sparseArray = this.j;
        if (sparseArray == null || i >= sparseArray.size() || (c2289981EdV = sparseArray.get(i)) == null) {
            return 0;
        }
        return c2289981EdV.LIZ;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return (LJIJJLI() * this.b) + getPaddingTop() + getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            return new C2289961EdT((ViewGroup.MarginLayoutParams) lp);
        }
        return new C2289961EdT(lp);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int decoratedTop = 0;
        if (getChildCount() == 0) {
            return 0;
        }
        int paddingTop = getPaddingTop() + (this.f * this.b);
        View childAt = getChildAt(0);
        if (childAt != null) {
            decoratedTop = getDecoratedTop(childAt);
        }
        return paddingTop - decoratedTop;
    }

    public final int LJIJI(int i) {
        Integer numCreateFailure;
        int size;
        Object obj = null;
        try {
            List<Integer> list = this.k;
            if (list != null) {
                int iMax = Math.max(i, 0);
                List<Integer> list2 = this.k;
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.bu.com.cus5.rec68.NewSpannedGridLayoutManager", "gfirposinspa3row2", "java/lang/Throwable", ProfileManager.VERSION);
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
        SparseArray<C2289981EdV> sparseArray = this.j;
        int iIntValue = -1;
        if (sparseArray != null) {
            if (i < sparseArray.size()) {
                i2 = (sparseArray.get(i).LIZ + sparseArray.get(i).LIZIZ) - 1;
            } else {
                i2 = -1;
            }
            List<Integer> list = this.k;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        int itemCount;
        int iLJIL;
        if (i >= getItemCount()) {
            itemCount = getItemCount() - 1;
        } else {
            itemCount = i;
        }
        if (this.j != null) {
            iLJIL = LJIL(itemCount);
        } else if (!IPadUIService.LIZ.getInstance().LJ().LJIIIIZZ()) {
            iLJIL = 0;
        } else {
            LJIIZILJ();
            LJIILLIIL((((int) Math.ceil(getHeight() / this.b)) * this.a.LJFF()) + i + 1, null);
            iLJIL = LJIL(i);
        }
        this.f = iLJIL;
        LJJIII();
        this.i = true;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void scrollToPositionWithOffset(int i, int i2) {
        this.g = i2;
        scrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context c, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new C2289961EdT(c, attrs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewSpannedGridLayoutManager(Context context, C10JS crInfoProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(crInfoProvider, "crInfoProvider");
        this.a = crInfoProvider;
        this.f11483m = new Rect();
    }

    public final void LJJIFFI(int i, int i2) {
        List<Integer> list;
        if (LJIJJLI() < i + 1 && (list = this.k) != null) {
            list.add(Integer.valueOf(i2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        removeAllViews();
        this.j = null;
        this.k = null;
        this.d = 0;
        this.f = 0;
        this.e = 0;
        this.h = 0;
        this.b = 0;
        this.i = false;
    }

    public final int LJIJJ(int i, RecyclerView.State state) {
        int itemCount;
        int iLJIJI = LJIJI(i);
        do {
            i++;
            if (i >= LJIJJLI()) {
                break;
            }
        } while (LJIJI(i) == iLJIJI);
        if (i != LJIJJLI()) {
            itemCount = LJIJI(i);
        } else {
            itemCount = state.getItemCount();
        }
        return itemCount - 1;
    }

    public final void LJIILLIIL(int i, RecyclerView.Recycler recycler) {
        int i2;
        int iConvertPreLayoutPositionToPostLayout;
        C2290001EdX c2290001EdX;
        this.j = new SparseArray<>(i);
        this.k = new ArrayList();
        LJJIFFI(0, 0);
        int iLJFF = this.a.LJFF();
        int[] iArr = new int[iLJFF];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = 1;
            if (i3 >= i) {
                break;
            }
            if (recycler != null) {
                iConvertPreLayoutPositionToPostLayout = recycler.convertPreLayoutPositionToPostLayout(i3);
            } else {
                iConvertPreLayoutPositionToPostLayout = i3;
            }
            int iLJFF2 = this.a.LJFF();
            if (iConvertPreLayoutPositionToPostLayout != -1) {
                c2290001EdX = new C2290001EdX(this.a.LIZLLL(iConvertPreLayoutPositionToPostLayout), this.a.LIZ(iConvertPreLayoutPositionToPostLayout));
            } else {
                int childCount = getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt != null) {
                            if (i3 == getPosition(childAt)) {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.NewSpannedGridLayoutManager.LayoutParams");
                                C2289961EdT c2289961EdT = (C2289961EdT) layoutParams;
                                c2290001EdX = new C2290001EdX(c2289961EdT.a, c2289961EdT.b);
                                break;
                            }
                            i6++;
                        } else {
                            c2290001EdX = C2290001EdX.LIZJ;
                            break;
                        }
                    } else {
                        c2290001EdX = C2290001EdX.LIZJ;
                        break;
                    }
                }
            }
            if (c2290001EdX.LIZ > iLJFF2) {
                c2290001EdX.LIZ = iLJFF2;
            }
            if (c2290001EdX.LIZ + i4 > iLJFF2) {
                i5++;
                LJJIFFI(i5, i3);
                i4 = 0;
            }
            while (iArr[i4] > i5) {
                i4++;
                if (c2290001EdX.LIZ + i4 > iLJFF2) {
                    i5++;
                    LJJIFFI(i5, i3);
                    i4 = 0;
                }
            }
            SparseArray<C2289981EdV> sparseArray = this.j;
            if (sparseArray != null) {
                sparseArray.put(i3, new C2289981EdV(i5, c2290001EdX.LIZIZ, i4, c2290001EdX.LIZ));
            }
            int i7 = c2290001EdX.LIZ;
            for (int i8 = 0; i8 < i7; i8++) {
                iArr[i4 + i8] = c2290001EdX.LIZIZ + i5;
            }
            if (c2290001EdX.LIZIZ > 1) {
                int iLJIJI = LJIJI(i5);
                int i9 = c2290001EdX.LIZIZ;
                while (i2 < i9) {
                    LJJIFFI(i5 + i2, iLJIJI);
                    i2++;
                }
            }
            i4 += c2290001EdX.LIZ;
            i3++;
        }
        this.l = iArr[0];
        while (i2 < iLJFF) {
            int i10 = iArr[i2];
            if (i10 > this.l) {
                this.l = i10;
            }
            i2++;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        LJIIZILJ();
        LJIILLIIL(state.getItemCount(), recycler);
        int decoratedTop = 0;
        if (state.getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            this.f = 0;
            LJJIII();
            return;
        }
        int paddingTop = getPaddingTop();
        if (this.i) {
            paddingTop = (-(this.f * this.b)) + this.g;
            this.i = false;
            this.g = 0;
        } else if (getChildCount() != 0) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                decoratedTop = getDecoratedTop(childAt);
                paddingTop = decoratedTop - (this.f * this.b);
            }
            LJJIII();
        }
        detachAndScrapAttachedViews(recycler);
        int i = this.f;
        int height = getHeight() - decoratedTop;
        int itemCount = state.getItemCount() - 1;
        while (height > 0 && this.e < itemCount) {
            height -= LJJI(recycler, state, i, paddingTop);
            int iLJIJI = LJIJI(i);
            do {
                i++;
                if (i < LJIJJLI()) {
                }
            } while (LJIJI(i) == iLJIJI);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.bu.com.cus5.rec68.NewSpannedGridLayoutManager", "com_ss_android_ugc_aweme_pad_impl_business_common_custom_view_recycle_NewSpannedGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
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
        int iLJIJI = LJIJI(i);
        int iLJIJJ = LJIJJ(i, state);
        for (int i2 = iLJIJJ; i2 >= iLJIJI; i2--) {
            removeAndRecycleViewAt(i2 - this.d, recycler);
        }
        if (i == this.f) {
            int i3 = iLJIJJ + 1;
            this.d = i3;
            this.f = LJIL(i3);
        }
        if (i == this.h) {
            int i4 = iLJIJI - 1;
            this.e = i4;
            this.h = LJJ(i4).getFirst().intValue();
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
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.1EdU
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return new PointF(0.0f, (this.LIZ.LJIL(i2) - this.LIZ.f) * this.LIZ.b);
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v5 int, still in use, count: 1, list:
          (r2v5 int) from 0x0039: ARITH (r2v5 int) * (wrap:int:0x0037: IGET 
          (r5v0 'this' com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.NewSpannedGridLayoutManager A[IMMUTABLE_TYPE, THIS])
         A[WRAPPED] (LINE:50724919) com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.NewSpannedGridLayoutManager.b int) A[WRAPPED] (LINE:50724921)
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
    public final int LJIJ(int r6, androidx.recyclerview.widget.RecyclerView.Recycler r7, androidx.recyclerview.widget.RecyclerView.State r8) {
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
            int r0 = r5.f
            if (r0 != 0) goto L2d
            int r0 = r5.getPaddingTop()
            int r0 = r0 - r4
            int r0 = -r0
            int r6 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r0)
        L2d:
            int r0 = r4 - r6
            if (r0 < 0) goto L3e
            int r2 = r5.f
            int r1 = r2 + (-1)
            if (r1 < 0) goto L3e
            int r0 = r5.b
            int r2 = r2 * r0
            int r4 = r4 - r2
            r5.LJJI(r7, r8, r1, r4)
        L3e:
            int r0 = r5.h
            int r1 = r5.LJIJI(r0)
            int r0 = r5.d
            if (r1 <= r0) goto L5f
            int r1 = r1 - r0
            android.view.View r0 = r5.getChildAt(r1)
            if (r0 == 0) goto L53
            int r3 = r5.getDecoratedTop(r0)
        L53:
            int r3 = r3 - r6
            int r0 = r5.getHeight()
            if (r3 <= r0) goto L5f
            int r0 = r5.h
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
            int r1 = r5.e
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
            int r0 = r5.h
            int r2 = r0 + 1
            int r0 = r5.LJIJJLI()
            if (r2 >= r0) goto Lab
            int r1 = r5.f
            int r0 = r5.b
            int r1 = r1 * r0
            int r4 = r4 - r1
            r5.LJJI(r7, r8, r2, r4)
        Lab:
            int r0 = r5.f
            int r1 = r5.LJIJJ(r0, r8)
            int r0 = r5.d
            int r1 = r1 - r0
            android.view.View r0 = r5.getChildAt(r1)
            if (r0 == 0) goto Lbe
            int r3 = r5.getDecoratedBottom(r0)
        Lbe:
            int r3 = r3 - r6
            if (r3 >= 0) goto L5f
            int r0 = r5.f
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.NewSpannedGridLayoutManager.LJIJ(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    public final int LJJI(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        int childCount;
        C2289981EdV c2289981EdV;
        int i3;
        int i4;
        C2289981EdV c2289981EdV2;
        C2289981EdV c2289981EdV3;
        int iLIZJ;
        int iLIZIZ;
        int iLJIJI = LJIJI(i);
        int iLJIJJ = LJIJJ(i, state);
        if (i < this.f) {
            childCount = 0;
        } else {
            childCount = getChildCount();
        }
        Pair<Integer, Integer> pairLJJ = LJJ(state.getItemCount() - 1);
        boolean zIsItemRemoved = false;
        for (int i5 = iLJIJI; i5 <= iLJIJJ; i5++) {
            View viewForPosition = recycler.getViewForPosition(i5);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            ViewGroup.LayoutParams layoutParams = viewForPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.NewSpannedGridLayoutManager.LayoutParams");
            C2289961EdT c2289961EdT = (C2289961EdT) layoutParams;
            zIsItemRemoved |= c2289961EdT.isItemRemoved();
            if (viewForPosition.isAttachedToWindow()) {
                detachView(viewForPosition);
            }
            try {
                addView(viewForPosition, childCount);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.bu.com.cus5.rec68.NewSpannedGridLayoutManager", "layrow2", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addView error:");
                sb.append(e.getMessage());
                C109X.LIZIZ("SpannedGridLayoutManager", StringBuilderCache.release(sb));
            }
            SparseArray<C2289981EdV> sparseArray = this.j;
            if (sparseArray != null && (c2289981EdV3 = sparseArray.get(i5)) != null) {
                if (c2289981EdV3.LIZJ + c2289981EdV3.LIZLLL < this.a.LJFF()) {
                    iLIZJ = this.a.LIZJ();
                } else {
                    iLIZJ = 0;
                }
                if (c2289981EdV3.LIZ + c2289981EdV3.LIZIZ <= this.l) {
                    iLIZIZ = this.a.LIZIZ();
                } else {
                    iLIZIZ = 0;
                }
                int[] iArr = this.c;
                if (iArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                    iArr = null;
                }
                int i6 = iArr[c2289981EdV3.LIZJ + c2289981EdV3.LIZLLL];
                int[] iArr2 = this.c;
                if (iArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                    iArr2 = null;
                }
                int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec((i6 - iArr2[c2289981EdV3.LIZJ]) - iLIZJ, 1073741824, 0, ((ViewGroup.MarginLayoutParams) c2289961EdT).width, false);
                int childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec((c2289981EdV3.LIZIZ * this.b) - iLIZIZ, 1073741824, 0, ((ViewGroup.MarginLayoutParams) c2289961EdT).height, true);
                calculateItemDecorationsForChild(viewForPosition, this.f11483m);
                ViewGroup.LayoutParams layoutParams2 = viewForPosition.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                int i7 = marginLayoutParams.leftMargin;
                Rect rect = this.f11483m;
                int iUpdateSpecWithExtra = updateSpecWithExtra(childMeasureSpec, i7 + rect.left, marginLayoutParams.rightMargin + rect.right);
                int i8 = marginLayoutParams.topMargin;
                Rect rect2 = this.f11483m;
                viewForPosition.measure(iUpdateSpecWithExtra, updateSpecWithExtra(childMeasureSpec2, i8 + rect2.top, marginLayoutParams.bottomMargin + rect2.bottom));
                int[] iArr3 = this.c;
                if (iArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellBorders");
                    iArr3 = null;
                }
                int i9 = ((ViewGroup.MarginLayoutParams) c2289961EdT).leftMargin + iArr3[c2289981EdV3.LIZJ];
                int i10 = ((ViewGroup.MarginLayoutParams) c2289961EdT).topMargin + i2 + (c2289981EdV3.LIZ * this.b);
                layoutDecorated(viewForPosition, i9, i10, i9 + getDecoratedMeasuredWidth(viewForPosition), i10 + getDecoratedMeasuredHeight(viewForPosition));
                c2289961EdT.a = c2289981EdV3.LIZLLL;
                c2289961EdT.b = c2289981EdV3.LIZIZ;
            }
            if (i5 < pairLJJ.getSecond().intValue() || i == pairLJJ.getFirst().intValue()) {
                childCount++;
            }
        }
        if (iLJIJI < this.d) {
            this.d = iLJIJI;
            this.f = LJIL(iLJIJI);
        }
        if (iLJIJJ > this.e) {
            this.e = iLJIJJ;
            Pair<Integer, Integer> pairLJJ2 = LJJ(iLJIJJ);
            int iIntValue = pairLJJ2.getFirst().intValue();
            this.h = iIntValue;
            if (iIntValue > i) {
                iLJIJJ = pairLJJ2.getSecond().intValue();
            }
        }
        if (zIsItemRemoved) {
            return 0;
        }
        int i11 = 0;
        SparseArray<C2289981EdV> sparseArray2 = this.j;
        if (sparseArray2 != null) {
            c2289981EdV = sparseArray2.get(iLJIJI);
        } else {
            c2289981EdV = null;
        }
        SparseArray<C2289981EdV> sparseArray3 = this.j;
        if (sparseArray3 != null && (c2289981EdV2 = sparseArray3.get(iLJIJJ)) != null) {
            i3 = c2289981EdV2.LIZ;
            i4 = c2289981EdV2.LIZIZ;
        } else {
            i3 = 0;
            i4 = 0;
        }
        int i12 = i3 + i4;
        if (c2289981EdV != null) {
            i11 = c2289981EdV.LIZ;
        }
        return (i12 - i11) * this.b;
    }
}
