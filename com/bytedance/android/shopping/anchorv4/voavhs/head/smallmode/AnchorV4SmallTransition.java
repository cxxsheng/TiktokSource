package com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode;

import X.C1057903yA;
import X.C322230CdO;
import X.InterfaceC322090CdA;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4SmallTransition {
    public final InterfaceC322090CdA LIZ;
    public final List<C322230CdO> LIZIZ;
    public final List<C322230CdO> LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final Lazy LJIIIZ;
    public float LJIIJ;

    public final List<View> LIZ() {
        return this.LIZ.LJJLIIIJLLLLLLLZ();
    }

    public final int LIZIZ() {
        return ((Number) this.LJIIIZ.getValue()).intValue();
    }

    public AnchorV4SmallTransition(InterfaceC322090CdA transformViewPager) {
        Intrinsics.checkNotNullParameter(transformViewPager, "transformViewPager");
        this.LIZ = transformViewPager;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(310));
        this.LJIIJ = -1.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0CdP] */
    public final void LIZJ(final boolean z) {
        int i;
        float fLIZIZ;
        List<C322230CdO> list = this.LIZIZ;
        int iLJJLIL = 0;
        if (list != null && !((ArrayList) list).isEmpty()) {
            this.LIZ.LJJLJ();
            C1057903yA c1057903yALJJLJLI = this.LIZ.LJJLJLI();
            Intrinsics.checkNotNull(c1057903yALJJLJLI, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.detail.widget.ECAnchorHeaderFrameLayout");
            if (z) {
                i = this.LJIIIIZZ;
            } else {
                i = this.LJFF;
            }
            c1057903yALJJLJLI.setFixedWidth(Integer.valueOf(i));
            if (this.LIZ.LJJLIIJ()) {
                iLJJLIL = this.LIZ.LJJLIL();
                C322230CdO c322230CdO = (C322230CdO) ((ArrayList) this.LIZIZ).get(iLJJLIL);
                if (c322230CdO.LIZ + c322230CdO.LIZJ > LIZIZ()) {
                    fLIZIZ = (c322230CdO.LIZ + c322230CdO.LIZJ) - LIZIZ();
                } else {
                    fLIZIZ = 0.0f;
                }
                this.LIZLLL = (int) fLIZIZ;
            } else {
                int scrollX = this.LIZ.LJJLIIIJJIZ().getScrollX();
                Iterator<T> it = LIZ().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i3 = i2 + 1;
                    if (scrollX <= ((View) it.next()).getX()) {
                        iLJJLIL = i2;
                        break;
                    }
                    i2 = i3;
                }
                this.LIZLLL = this.LIZ.LJJLIIIJJIZ().getScrollX();
            }
            this.LJ = iLJJLIL * LIZIZ();
            return;
        }
        this.LIZ.LJJLIIIJLJLI(new Runnable() { // from class: X.0CdP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ(z);
            }
        });
    }
}
