package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C1AU1;
import X.C1AUY;
import X.C1AUZ;
import X.C2183651ARk;
import X.C2184331AUa;
import X.C903520ZPv;
import X.InterfaceC2183661ARl;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import androidx.core.os.TraceCompat;
import androidx.recyclerview.widget.AvatarLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AvatarComposeLayoutManager extends AvatarLayoutManager implements InterfaceC2183661ARl {
    public final Context b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public final float h;
    public final float i;
    public final float j;
    public final int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final SparseArray<Point> f10935m;
    public C2183651ARk n;
    public int o;
    public int p;
    public C1AU1 q;
    public final C1AUZ r;
    public final Rect s;

    @Override // X.InterfaceC2183661ARl
    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isMeasurementCacheEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-1, -1);
    }

    public final Point LJIJJLI() {
        C2183651ARk c2183651ARk = this.n;
        if (c2183651ARk != null) {
            return C903520ZPv.LIZ(c2183651ARk);
        }
        return new Point(UIUtils.getScreenWidth(this.b) / 2, UIUtils.getScreenHeight(this.b) / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutCompleted(state);
    }

    @Override // androidx.recyclerview.widget.AvatarLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void setRecyclerView(RecyclerView recyclerView) {
        C2183651ARk c2183651ARk;
        super.setRecyclerView(recyclerView);
        if (recyclerView instanceof C2183651ARk) {
            c2183651ARk = (C2183651ARk) recyclerView;
        } else {
            c2183651ARk = null;
        }
        this.n = c2183651ARk;
        if (c2183651ARk != null) {
            c2183651ARk.setOnDrawListener(this);
        }
    }

    public final void LJIL(RecyclerView.Recycler recycler) {
        List<RecyclerView.ViewHolder> scrapList = recycler.getScrapList();
        Intrinsics.checkNotNullExpressionValue(scrapList, "getScrapList(...)");
        Iterator it = CollectionsKt___CollectionsKt.toList(scrapList).iterator();
        while (it.hasNext()) {
            removeAndRecycleView(((RecyclerView.ViewHolder) it.next()).itemView, recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        View viewFindViewByPosition = findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            return;
        }
        Point pointLIZ = C2184331AUa.LIZ(viewFindViewByPosition);
        int i2 = this.e - pointLIZ.x;
        int i3 = this.f - pointLIZ.y;
        C1AUZ c1auz = this.r;
        c1auz.LIZ -= i2;
        c1auz.LIZIZ -= i3;
        postOnAnimation(new Runnable() { // from class: X.1AUc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.requestLayout();
            }
        });
    }

    public AvatarComposeLayoutManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        float f = C1AUY.LIZ;
        int i = (int) C1AUY.LIZ;
        this.g = i;
        this.h = 2.0666666f;
        this.i = 1.4166666f;
        this.j = C1AUY.LIZIZ;
        int i2 = i * 2;
        this.k = i2;
        this.l = i2;
        this.f10935m = new SparseArray<>(CameraPositionSearchWaitTime.DEFAULT);
        this.p = -1;
        this.r = new C1AUZ(this);
        this.s = new Rect();
        Paint paint = new Paint(1);
        paint.setColor(-16711681);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5.0f);
    }

    public final void LJIJ(RecyclerView.State state) {
        if (state.getItemCount() == 1) {
            int i = this.g;
            this.o = i;
            int i2 = i * 2;
            int i3 = (this.c - i2) / 2;
            int i4 = (this.d - i2) / 2;
            this.s.set(i3, i4, i2 + i3, i2 + i4);
        } else {
            Rect rect = this.s;
            Rect rect2 = new Rect();
            int size = this.f10935m.size();
            for (int i5 = 0; i5 < size; i5++) {
                Point pointValueAt = this.f10935m.valueAt(i5);
                int i6 = pointValueAt.x;
                int i7 = rect2.left;
                if (i6 < i7 || i7 == 0) {
                    rect2.left = i6;
                }
                int i8 = rect2.right;
                if (i6 > i8 || i8 == 0) {
                    rect2.right = i6;
                }
                int i9 = pointValueAt.y;
                int i10 = rect2.top;
                if (i9 < i10 || i10 == 0) {
                    rect2.top = i9;
                }
                int i11 = rect2.bottom;
                if (i9 > i11 || i11 == 0) {
                    rect2.bottom = i9;
                }
            }
            rect.set(rect2);
            Point pointLJIJJLI = LJIJJLI();
            this.o = (int) ((Math.max(this.s.width(), this.s.height()) / 2) + LJIIZILJ((int) Math.abs(this.s.exactCenterX() - pointLJIJJLI.x), (int) Math.abs(this.s.exactCenterY() - pointLJIJJLI.y)));
        }
        TraceCompat.endSection();
    }

    public static float LJIIZILJ(int i, int i2) {
        double d = 2;
        return (float) Math.sqrt(Math.pow(Math.abs(i), d) + Math.pow(Math.abs(i2), d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        this.r.LIZ();
        detachAndScrapAttachedViews(recycler);
        state.getItemCount();
        this.f10935m.clear();
        LJIJI(recycler, state, true);
        LJIL(recycler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(androidx.recyclerview.widget.RecyclerView.Recycler r22, androidx.recyclerview.widget.RecyclerView.State r23) throws java.lang.IllegalAccessException {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.clonex.compose.AvatarComposeLayoutManager.LJIJJ(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        C2183651ARk c2183651ARk = this.n;
        if (c2183651ARk != null) {
            c2183651ARk.LJIJJLI(i);
        }
    }

    public final void LJIJI(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) throws IllegalAccessException {
        LJIJJ(recycler, state);
        if (state.getItemCount() > 0 && getChildCount() == 0 && z) {
            C1AUZ c1auz = this.r;
            c1auz.LIZ = 0;
            c1auz.LIZIZ = 0;
            c1auz.LIZLLL = 0.0f;
            c1auz.LIZ();
            LJIJJ(recycler, state);
            LJIJ(state);
        } else {
            LJIJ(state);
            if (!z) {
                return;
            }
        }
        C1AUZ c1auz2 = this.r;
        if ((c1auz2.LIZIZ != 0 || c1auz2.LIZ != 0) && c1auz2.LIZLLL != 0.0f) {
            scrollToPosition(this.p);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        this.c = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.d = size;
        setMeasuredDimension(this.c, size);
        this.e = this.c / 2;
        this.f = this.d / 2;
        double d = 2;
        this.l = ((int) (Math.cos(0.5235987755982988d) * d * this.g)) + ((this.k - ((int) ((d * Math.cos(0.5235987755982988d)) * this.g))) / 6);
        this.r.LIZ();
    }

    @Override // androidx.recyclerview.widget.AvatarLayoutManager
    public final Pair LJIILLIIL(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) throws IllegalAccessException {
        Pair pairCreate;
        Integer num;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (i == 0 && i2 == 0) {
            return new Pair(0, 0);
        }
        C1AUZ c1auz = this.r;
        if (LJIIZILJ(c1auz.LIZ + i, c1auz.LIZIZ + i2) <= this.o + FunctoolsKt.LIZJ(100)) {
            pairCreate = Pair.create(Integer.valueOf(i), Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
        } else {
            pairCreate = Pair.create(0, 0);
            Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
        }
        Integer num2 = (Integer) pairCreate.first;
        if (num2 != null && num2.intValue() == 0 && (num = (Integer) pairCreate.second) != null && num.intValue() == 0) {
            return new Pair(0, 0);
        }
        C1AUZ c1auz2 = this.r;
        int i3 = c1auz2.LIZ;
        Object first = pairCreate.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        c1auz2.LIZ = i3 + ((Number) first).intValue();
        C1AUZ c1auz3 = this.r;
        int i4 = c1auz3.LIZIZ;
        Object second = pairCreate.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        c1auz3.LIZIZ = i4 + ((Number) second).intValue();
        this.r.LIZ();
        detachAndScrapAttachedViews(recycler);
        LJIJI(recycler, state, false);
        LJIL(recycler);
        return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
