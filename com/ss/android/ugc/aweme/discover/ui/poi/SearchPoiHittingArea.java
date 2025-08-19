package com.ss.android.ugc.aweme.discover.ui.poi;

import X.C1102804Cx;
import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPoiHittingArea implements IHittingArea {
    public final View a;
    public final a0 b;
    public final boolean c;
    public final Lazy d;
    public final Rect e;
    public final Rect f;
    public final boolean g;
    public int h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final int getOrientation() {
        return this.h;
    }

    public final int LIZIZ() {
        return C1102804Cx.LIZ(this.a.getContext(), ((GroupBuySearchAutoPlayConfigModel) this.i.getValue()).getMinSize());
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void setOrientation(int i) {
        this.h = i;
    }

    public final boolean LJFF(Rect rect) {
        if (rect.right > rect.left && rect.bottom > rect.top) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIIIIZZ(Rect other) {
        float f;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!LJFF(other)) {
            return false;
        }
        if (this.h == 0) {
            f = other.top + ((other.bottom - r1) / 2.0f);
            Rect rect = this.e;
            i = rect.top;
            i2 = rect.bottom;
        } else {
            f = other.left + ((other.right - r1) / 2.0f);
            Rect rect2 = this.e;
            i = rect2.left;
            i2 = rect2.right;
        }
        if (f < i || f > i2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIILIIL(Rect other) {
        float f;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!LJFF(other)) {
            return false;
        }
        if (this.h == 0) {
            f = this.e.top + ((r0.bottom - r1) / 2.0f);
            i = other.top;
            i2 = other.bottom;
        } else {
            f = this.e.left + ((r0.right - r1) / 2.0f);
            i = other.left;
            i2 = other.right;
        }
        if (f < i || f > i2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0187, code lost:
    
        if (r14.b.LIZ.computeVerticalScrollOffset() < LIZIZ()) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0189, code lost:
    
        r1 = r14.e.top + LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ce, code lost:
    
        if (((androidx.recyclerview.widget.RecyclerView) r1).computeVerticalScrollOffset() < LIZIZ()) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f4  */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r15) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.poi.SearchPoiHittingArea.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    public final boolean LJ(int i, ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver == null || scrollStateObserver.a == i) {
            return false;
        }
        scrollStateObserver.LJJIIJ(i);
        return true;
    }

    public final float LIZ(Rect rect, float f) {
        int i;
        int i2;
        if (this.h == 0) {
            i = rect.top;
            i2 = rect.bottom;
        } else {
            i = rect.left;
            i2 = rect.right;
        }
        float f2 = i;
        if (f2 <= f && i2 >= f) {
            return 0.0f;
        }
        if (f2 > f) {
            return f2 - f;
        }
        return f - i2;
    }

    public SearchPoiHittingArea(View view, a0 manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = view;
        this.b = manager;
        this.c = true;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(345));
        this.e = new Rect(0, 0, 0, 0);
        this.f = new Rect(0, 0, 0, 0);
        this.g = true;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(344));
    }
}
