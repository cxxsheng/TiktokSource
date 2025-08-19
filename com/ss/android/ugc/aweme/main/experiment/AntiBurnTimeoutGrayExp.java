package com.ss.android.ugc.aweme.main.experiment;

import X.AbstractC837770Wmy;
import X.C1918680zv5;
import X.C1918840zvL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("anti_burn_timeout_gray_config")
/* loaded from: classes33.dex */
public final class AntiBurnTimeoutGrayExp {

    @Group(isDefault = true, value = "默认色值")
    public static final C1918680zv5 LIZ = new C1918680zv5(false, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(410));

    public static C1918680zv5 LIZLLL() {
        return (C1918680zv5) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        AbstractC837770Wmy abstractC837770WmyLIZ;
        C1918680zv5 c1918680zv5LIZLLL = LIZLLL();
        if (c1918680zv5LIZLLL != null && c1918680zv5LIZLLL.LIZIZ() && ((abstractC837770WmyLIZ = C1918840zvL.LIZ()) == null || abstractC837770WmyLIZ.LIZIZ())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer LIZJ(java.lang.String r2) {
        /*
            java.lang.String r0 = "tabPosition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L16
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L16
        L12:
            r1 = 0
            if (r0 != 0) goto L18
            return r1
        L16:
            r0 = 0
            goto L12
        L18:
            java.lang.String r0 = "top"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L31
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L30
            X.0zv4 r0 = r0.LIZJ()
            if (r0 == 0) goto L30
            java.lang.Integer r1 = r0.LIZJ()
        L30:
            return r1
        L31:
            java.lang.String r0 = "bottom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L30
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L30
            X.0zv3 r0 = r0.LIZ()
            if (r0 == 0) goto L30
            java.lang.Integer r1 = r0.LIZLLL()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.experiment.AntiBurnTimeoutGrayExp.LIZJ(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(java.lang.String r5) {
        /*
            java.lang.String r0 = "tabPosition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L16
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L16
        L12:
            r3 = 0
            if (r0 != 0) goto L18
            return r3
        L16:
            r0 = 0
            goto L12
        L18:
            java.lang.String r4 = "top"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            java.lang.String r2 = "bottom"
            if (r0 == 0) goto L6b
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L82
            X.0zv4 r0 = r0.LIZJ()
            if (r0 == 0) goto L82
            java.lang.Integer r1 = r0.LIZIZ()
        L32:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r0 == 0) goto L52
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L69
            X.0zv4 r0 = r0.LIZJ()
            if (r0 == 0) goto L69
            java.lang.Integer r0 = r0.LIZ()
        L48:
            if (r1 == 0) goto L51
            if (r0 == 0) goto L51
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r0)
        L51:
            return r3
        L52:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 == 0) goto L69
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L69
            X.0zv3 r0 = r0.LIZ()
            if (r0 == 0) goto L69
            java.lang.Integer r0 = r0.LIZ()
            goto L48
        L69:
            r0 = r3
            goto L48
        L6b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 == 0) goto L82
            X.0zv5 r0 = LIZLLL()
            if (r0 == 0) goto L82
            X.0zv3 r0 = r0.LIZ()
            if (r0 == 0) goto L82
            java.lang.Integer r1 = r0.LIZIZ()
            goto L32
        L82:
            r1 = r3
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.experiment.AntiBurnTimeoutGrayExp.LIZIZ(java.lang.String):kotlin.Pair");
    }
}
