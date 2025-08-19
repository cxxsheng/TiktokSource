package com.ss.android.ugc.aweme.flowfeed.utils;

import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class a implements IHittingArea {
    public final View a;
    public final boolean b;
    public final Lazy c;
    public final Rect d;
    public final Rect e;
    public int f;
    public final Lazy g;

    /* renamed from: com.ss.android.ugc.aweme.flowfeed.utils.a$a, reason: collision with other inner class name */
    public static final class C0254a {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final int getOrientation() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LIZJ() {
        return IHittingArea.DefaultImpls.canImmediatelyPlay(this);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void setOrientation(int i) {
        this.f = i;
    }

    public final boolean LJ(Rect rect) {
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
        if (!LJ(other)) {
            return false;
        }
        if (this.f == 0) {
            f = other.top + ((other.bottom - r1) / 2.0f);
            Rect rect = this.d;
            i = rect.top;
            i2 = rect.bottom;
        } else {
            f = other.left + ((other.right - r1) / 2.0f);
            Rect rect2 = this.d;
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
        if (!LJ(other)) {
            return false;
        }
        if (this.f == 0) {
            f = this.d.top + ((r0.bottom - r1) / 2.0f);
            i = other.top;
            i2 = other.bottom;
        } else {
            f = this.d.left + ((r0.right - r1) / 2.0f);
            i = other.left;
            i2 = other.right;
        }
        if (f < i || f > i2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x020c  */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r15) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flowfeed.utils.a.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    public final boolean LIZIZ(int i, ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver == null || scrollStateObserver.a == i) {
            return false;
        }
        scrollStateObserver.LJJIIJ(i);
        return true;
    }

    public a(NestedScrollingRecyclerView view, a0 manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = view;
        this.b = true;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(368));
        this.d = new Rect(0, 0, 0, 0);
        this.e = new Rect(0, 0, 0, 0);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(367));
    }

    public final float LIZ(Rect rect, float f) {
        int i;
        int i2;
        if (this.f == 0) {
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
}
