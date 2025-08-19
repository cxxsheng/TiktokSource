package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout;

import X.C983060ba1;
import Y.ASListenerS14S0100000_23;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class DopSimpleScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {
    public int a;
    public float d;
    public RecyclerView g;
    public int h;
    public int i;
    public int j;
    public int p;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8686t;
    public boolean u;
    public final ASListenerS14S0100000_23 v;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(219));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(220));
    public final RectF e = new RectF();
    public final RectF f = new RectF();
    public boolean k = true;
    public int l = C983060ba1.LIZIZ(4);

    /* renamed from: m, reason: collision with root package name */
    public int f8685m = C983060ba1.LIZIZ(32);
    public int n = C983060ba1.LIZIZ(4);
    public int o = C983060ba1.LIZIZ(16);
    public int q = UserPublishActiveness.INVALID_VALUE;
    public boolean r = true;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public final Paint LIZLLL() {
        return (Paint) this.b.getValue();
    }

    public final Paint LJ() {
        return (Paint) this.c.getValue();
    }

    public DopSimpleScroller() {
        LIZLLL().setAntiAlias(true);
        LIZLLL().setDither(true);
        LIZLLL().setColor(-3355444);
        LIZLLL().setStyle(Paint.Style.FILL);
        LJ().setAntiAlias(true);
        LJ().setDither(true);
        LJ().setColor(-7829368);
        LJ().setStyle(Paint.Style.FILL);
        this.v = new ASListenerS14S0100000_23(this, 13);
    }

    public final void LJFF(int i) {
        RecyclerView recyclerView;
        if (i == 0 && !this.k && (recyclerView = this.g) != null) {
            recyclerView.invalidate();
        }
        this.a = i;
    }

    public final void LJII(int i) {
        boolean z;
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            return;
        }
        int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int i2 = this.i;
        int i3 = iComputeVerticalScrollRange - i2;
        if (i3 > 0 && i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        int i4 = this.f8685m;
        this.s = (int) (((i * (i4 - r1)) / i3) + (this.o / 2));
        int i5 = this.a;
        if (i5 == 0 || i5 == 1) {
            LJFF(1);
        }
    }

    public final void LJI(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        boolean z = false;
        if (this.j == 0) {
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            LJIIIIZZ(recyclerView.computeHorizontalScrollExtent(), recyclerView.computeHorizontalScrollRange());
            RecyclerView recyclerView2 = this.g;
            if (recyclerView2 != null) {
                int iComputeHorizontalScrollRange = recyclerView2.computeHorizontalScrollRange();
                int i = this.h;
                int i2 = iComputeHorizontalScrollRange - i;
                if (i2 > 0 && i > 0) {
                    z = true;
                }
                this.u = z;
                int i3 = this.f8685m;
                this.f8686t = (int) (((iComputeHorizontalScrollOffset * (i3 - r1)) / i2) + (this.o / 2));
                int i4 = this.a;
                if (i4 == 0 || i4 == 1) {
                    LJFF(1);
                    return;
                }
                return;
            }
            return;
        }
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        LJIIIIZZ(recyclerView.computeVerticalScrollExtent(), recyclerView.computeVerticalScrollRange());
        LJII(iComputeVerticalScrollOffset);
    }

    public final void LJIIIIZZ(int i, int i2) {
        if (this.r) {
            this.o = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((int) ((i / i2) * this.f8685m), this.p), this.q);
            this.r = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView rv, MotionEvent me2) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(me2, "me");
        if (this.a == 0) {
            return;
        }
        if (me2.getAction() == 0) {
            LJFF(2);
        } else if (me2.getAction() == 1 && this.a == 2) {
            LJFF(1);
        } else {
            me2.getAction();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            return;
        }
        if (this.h != recyclerView.getWidth() || this.i != recyclerView.getHeight()) {
            this.h = recyclerView.getWidth();
            this.i = recyclerView.getHeight();
            if (this.a != 0) {
                LJFF(0);
                return;
            }
            LJI(recyclerView);
        }
        if (this.u) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("draw scroll bar content range horizon ");
            sb.append(recyclerView.computeHorizontalScrollRange());
            sb.append(" vertical ");
            sb.append(recyclerView.computeVerticalScrollRange());
            StringBuilderCache.release(sb);
            if (this.j == 0) {
                int iLIZIZ = (this.i - this.n) - C983060ba1.LIZIZ(4);
                int i = (this.h - this.f8685m) / 2;
                int i2 = this.f8686t;
                int i3 = this.o;
                int i4 = i2 - (i3 / 2);
                this.f.set(0.0f, 0.0f, i3, this.n);
                this.e.set(0.0f, 0.0f, this.f8685m, this.l);
                float f = iLIZIZ;
                c.translate(i, f);
                RectF rectF = this.e;
                float f2 = this.d;
                c.drawRoundRect(rectF, f2, f2, LIZLLL());
                c.translate(i4, 0.0f);
                RectF rectF2 = this.f;
                float f3 = this.d;
                c.drawRoundRect(rectF2, f3, f3, LJ());
                c.translate((-i4) - i, -f);
                return;
            }
            int iLIZIZ2 = (this.h - this.n) - C983060ba1.LIZIZ(4);
            int i5 = this.i;
            int i6 = this.f8685m;
            int i7 = (i5 - i6) / 2;
            int i8 = this.s - (this.o / 2);
            this.e.set(0.0f, 0.0f, this.l, i6);
            this.f.set(0.0f, 0.0f, this.n, this.o);
            RecyclerView recyclerView2 = this.g;
            if (recyclerView2 != null && ViewCompat.getLayoutDirection(recyclerView2) == 1) {
                c.translate(0.0f, i7);
                RectF rectF3 = this.e;
                float f4 = this.d;
                c.drawRoundRect(rectF3, f4, f4, LIZLLL());
                c.translate(this.n, i8);
                c.scale(-1.0f, 1.0f);
                RectF rectF4 = this.f;
                float f5 = this.d;
                c.drawRoundRect(rectF4, f5, f5, LJ());
                c.scale(1.0f, 1.0f);
                c.translate(-this.n, (-i8) - i7);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("drawVerticalScrollbar() called ");
            sb2.append(this.e);
            sb2.append(' ');
            sb2.append(this.f);
            StringBuilderCache.release(sb2);
            float f6 = iLIZIZ2;
            c.translate(f6, i7);
            RectF rectF5 = this.e;
            float f7 = this.d;
            c.drawRoundRect(rectF5, f7, f7, LIZLLL());
            c.translate(0.0f, i8);
            RectF rectF6 = this.f;
            float f8 = this.d;
            c.drawRoundRect(rectF6, f8, f8, LJ());
            c.translate(-f6, (-i8) - i7);
        }
    }
}
