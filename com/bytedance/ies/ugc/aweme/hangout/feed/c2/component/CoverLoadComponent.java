package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C0ME3;
import X.C1006900cCT;
import X.C14MB;
import X.C1B8J;
import X.C20295714Mu;
import X.C20296014Mx;
import X.C20296114My;
import X.C20296214Mz;
import X.C979103lS;
import X.C996940bwP;
import Y.AObjectS177S0100000_40;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.aweme.category.utils.LRULinkedHashMap;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes36.dex */
public final class CoverLoadComponent extends C1B8J {
    public final FeedScene b = new C14MB(FeedScene.ID.HOMEPAGE_HANGOUT).LIZ();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 9));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 47));
    public final LRULinkedHashMap<String, Integer> e = new LRULinkedHashMap<>(100);

    public final C20295714Mu LJJIIJZLJL() {
        return (C20295714Mu) this.c.getValue();
    }

    public final int LJJIJ() {
        return ((Number) this.d.getValue()).intValue();
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C979103lS.LIZ(LJJIIJZLJL().d, LJIILIIL().getFragment(), new AObjectS177S0100000_40(this, 11));
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C20296214Mz.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 8));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C20296114My.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 9));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C20296014Mx.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 7));
    }

    public final int LJJIIZI(Aweme aweme, C1006900cCT c1006900cCT) {
        String aid;
        float f;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            LRULinkedHashMap<String, Integer> lRULinkedHashMap = this.e;
            Integer numValueOf = lRULinkedHashMap.get(aid);
            if (numValueOf == null) {
                if (c1006900cCT == null) {
                    c1006900cCT = C996940bwP.LIZIZ(aweme);
                }
                int i = c1006900cCT.LIZIZ;
                if (i == 0) {
                    f = 1.0f;
                } else {
                    f = c1006900cCT.LIZJ / i;
                }
                numValueOf = Integer.valueOf((int) (RangesKt___RangesKt.coerceIn(f, 0.75f, 1.3333334f) * LJJIJ()));
                lRULinkedHashMap.put(aid, numValueOf);
            }
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(int r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, boolean r6) {
        /*
            r3 = this;
            kotlin.jvm.internal.ALambdaS13S0111000_40 r1 = new kotlin.jvm.internal.ALambdaS13S0111000_40
            r0 = 0
            r1.<init>(r4, r5, r6, r0)
            X.C105Y.LIZIZ(r3, r1)
            X.14L9 r2 = X.C14L6.LIZIZ()
            if (r2 == 0) goto L27
            if (r5 == 0) goto L27
            int r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LJFF(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L33
        L22:
            if (r6 == 0) goto L2f
            r2.LJ(r4, r1)
        L27:
            X.1BUW r1 = X.C1BUW.LIZIZ
            java.lang.String r0 = "homepage_hangout"
            r1.LIZLLL(r0)
            return
        L2f:
            r2.LIZIZ(r4, r1)
            goto L27
        L33:
            r1 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.CoverLoadComponent.LJJIJIIJI(int, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }
}
