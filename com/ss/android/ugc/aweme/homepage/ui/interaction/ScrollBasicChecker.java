package com.ss.android.ugc.aweme.homepage.ui.interaction;

import X.AbstractC21647719h2;
import X.C21538219Ar;
import X.C565630M0g;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ScrollBasicChecker extends C21538219Ar {
    public final FragmentActivity LIZIZ;
    public AbstractC21647719h2 LIZJ;
    public final Lazy LIZLLL;

    public final AbstractC21647719h2 LIZLLL() {
        if (this.LIZJ == null) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivity = this.LIZIZ;
            c565630M0g.getClass();
            this.LIZJ = C565630M0g.LIZ(fragmentActivity);
        }
        return this.LIZJ;
    }

    public final boolean LJ() {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivity = this.LIZIZ;
        c565630M0g.getClass();
        return Intrinsics.areEqual(C565630M0g.LIZ(fragmentActivity).j, "FAMILIAR");
    }

    public ScrollBasicChecker(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ = activity;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(637));
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x019e, code lost:
    
        if (r1.j6() == 39) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    @Override // X.C21538219Ar, X.InterfaceC21538819Ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.ui.interaction.ScrollBasicChecker.LIZ(int, boolean):boolean");
    }
}
