package com.ss.android.ugc.aweme.search.components.media;

import X.C1102804Cx;
import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchHittingArea implements IHittingArea {
    public final View a;
    public final a0 b;
    public final Lazy c;
    public final Lazy d;
    public final Rect e;
    public final Rect f;
    public boolean g;
    public int h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public void LIZLLL() {
    }

    public boolean LJIIZILJ() {
        return true;
    }

    public a0 LJIJ() {
        return this.b;
    }

    public View LJIJJ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public int getOrientation() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LIZJ() {
        return IHittingArea.DefaultImpls.canImmediatelyPlay(this);
    }

    public final int[] LJIJJLI() {
        return (int[]) this.d.getValue();
    }

    public int LJIJI() {
        return C1102804Cx.LIZ(LJIJJ().getContext(), ((SearchAutoPlayConfig) this.i.getValue()).getMinSize());
    }

    public void LJIILLIIL() {
        LJIJJ().getGlobalVisibleRect(this.f);
        float fHeight = this.f.height();
        this.e.set(this.f.left, (int) (r0.top + (((SearchAutoPlayConfig) this.i.getValue()).getRegionTop() * fHeight)), this.f.right, (int) (r0.top + (((SearchAutoPlayConfig) this.i.getValue()).getRegionBottom() * fHeight)));
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public void setOrientation(int i) {
        this.h = i;
    }

    public static boolean LJJ(Rect rect) {
        if (rect.right > rect.left && rect.bottom > rect.top) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public boolean LJIIIIZZ(Rect other) {
        float f;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!LJJ(other)) {
            return false;
        }
        if (getOrientation() == 0) {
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
    public boolean LJIILIIL(Rect other) {
        float f;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!LJJ(other)) {
            return false;
        }
        if (getOrientation() == 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ef, code lost:
    
        if (LJIJ().LIZ.computeVerticalScrollOffset() < LJIJI()) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01f1, code lost:
    
        r1 = r18.e.top + LJIJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x023c, code lost:
    
        if (((androidx.recyclerview.widget.RecyclerView) r1).computeVerticalScrollOffset() < LJIJI()) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0262  */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r19) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.media.SearchHittingArea.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    public final boolean LJIL(int i, ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver == null || scrollStateObserver.a == i) {
            return false;
        }
        scrollStateObserver.LJJIIJ(i);
        return true;
    }

    private final float LJIILL(Rect rect, float f) {
        int i;
        int i2;
        if (getOrientation() == 0) {
            i = rect.top;
        } else {
            i = rect.left;
        }
        if (getOrientation() == 0) {
            i2 = rect.bottom;
        } else {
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

    public SearchHittingArea(View view, a0 manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = view;
        this.b = manager;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(488));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(489));
        this.e = new Rect(0, 0, 0, 0);
        this.f = new Rect(0, 0, 0, 0);
        this.g = true;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(487));
    }
}
