package com.ss.android.ugc.aweme.teen.search.general.autoplay.mob;

import X.C1310290k5o;
import X.C1310310k5q;
import X.InterfaceC1310170k5c;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class GeneralSearchMobShowController extends RecyclerView.OnScrollListener {
    public boolean e;
    public boolean a = true;
    public final C1310290k5o<C1310310k5q> b = new C1310290k5o<>(AFLambdaS326S0000000_28.get$arr$(640));
    public final C1310290k5o<Rect> c = new C1310290k5o<>(AFLambdaS326S0000000_28.get$arr$(641));
    public final List<C1310310k5q> d = new ArrayList();
    public final List<C1310310k5q> f = new ArrayList();
    public final List<C1310310k5q> g = new ArrayList();
    public final List<C1310310k5q> h = new ArrayList();

    public final void LLJJIJIL(List<C1310310k5q> list) {
        if (this.a) {
            return;
        }
        int i = 0;
        for (C1310310k5q c1310310k5q : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1310170k5c interfaceC1310170k5c = c1310310k5q.LIZJ;
            if (interfaceC1310170k5c != null) {
                interfaceC1310170k5c.a0();
            }
            i = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x013d, code lost:
    
        ((java.util.ArrayList) r19.d).add(new X.C1310310k5q(r6.LIZ, r6.LIZIZ, r6.LIZJ));
        ((java.util.ArrayList) r19.f).add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018f, code lost:
    
        r8.remove();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(androidx.recyclerview.widget.RecyclerView r20) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.autoplay.mob.GeneralSearchMobShowController.LLJJJIL(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.a) {
            return;
        }
        LLJJJIL(recyclerView);
    }
}
