package com.ss.android.ugc.aweme.homepage.experiment;

import X.C964030b5K;
import X.C969530bEC;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("hp_ui_config")
/* loaded from: classes17.dex */
public final class HomePageUIConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(582));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(580));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(579));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(581));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(578));

    /* JADX WARN: Multi-variable type inference failed */
    public static C969530bEC LIZIZ(float f) {
        List<C969530bEC> listLIZJ;
        float fFloatValue;
        C969530bEC c969530bEC = null;
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            return null;
        }
        C964030b5K c964030b5K = (C964030b5K) LIZ.getValue();
        if (c964030b5K != null && (listLIZJ = c964030b5K.LIZJ()) != null && !listLIZJ.isEmpty()) {
            List<C969530bEC> listLIZJ2 = c964030b5K.LIZJ();
            Intrinsics.checkNotNull(listLIZJ2);
            Iterator<T> it = listLIZJ2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Float fLIZIZ = ((C969530bEC) next).LIZIZ();
                if (fLIZIZ != null) {
                    fFloatValue = fLIZIZ.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > f) {
                    c969530bEC = next;
                    break;
                }
            }
            c969530bEC = c969530bEC;
            if (c969530bEC == null) {
                List<C969530bEC> listLIZJ3 = c964030b5K.LIZJ();
                Intrinsics.checkNotNull(listLIZJ3);
                c969530bEC = (C969530bEC) CollectionsKt___CollectionsKt.last((List) listLIZJ3);
            }
            LIZ(c969530bEC, f);
        }
        return c969530bEC;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C969530bEC r4, float r5) {
        /*
            X.0bED r0 = r4.LIZJ()
            r3 = 0
            if (r0 == 0) goto Lf4
            java.lang.Float r0 = r0.LIZJ()
        Lb:
            r2 = 0
            if (r0 == 0) goto L24
            X.0bED r0 = r4.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Float r0 = r0.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L31
        L24:
            X.0bED r1 = r4.LIZJ()
            if (r1 == 0) goto L31
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            r1.LJIIIZ(r0)
        L31:
            X.0bED r0 = r4.LIZJ()
            if (r0 == 0) goto L53
            java.lang.Float r0 = r0.LIZIZ()
            if (r0 == 0) goto L53
            X.0bED r0 = r4.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Float r0 = r0.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L66
        L53:
            X.0bED r1 = r4.LIZJ()
            if (r1 == 0) goto L66
            X.0bED r0 = r4.LIZJ()
            if (r0 == 0) goto L63
            java.lang.Float r3 = r0.LIZJ()
        L63:
            r1.LJIIIIZZ(r3)
        L66:
            X.0bED r0 = r4.LIZJ()
            if (r0 == 0) goto L88
            java.lang.Float r0 = r0.LIZ()
            if (r0 == 0) goto L88
            X.0bED r0 = r4.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Float r0 = r0.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L95
        L88:
            X.0bED r1 = r4.LIZJ()
            if (r1 == 0) goto L95
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            r1.LJII(r0)
        L95:
            X.1FK9 r0 = r4.LIZ()
            if (r0 == 0) goto Lb7
            java.lang.Float r0 = r0.LJIJ()
            if (r0 == 0) goto Lb7
            X.1FK9 r0 = r4.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Float r0 = r0.LJIJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto Lc4
        Lb7:
            X.1FK9 r1 = r4.LIZ()
            if (r1 == 0) goto Lc4
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            r1.LJJIJ(r0)
        Lc4:
            X.1FK9 r0 = r4.LIZ()
            if (r0 == 0) goto Le6
            java.lang.Float r0 = r0.LJIIL()
            if (r0 == 0) goto Le6
            X.1FK9 r0 = r4.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Float r0 = r0.LJIIL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto Lf3
        Le6:
            X.1FK9 r1 = r4.LIZ()
            if (r1 == 0) goto Lf3
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            r1.LJJIIZI(r0)
        Lf3:
            return
        Lf4:
            r0 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.experiment.HomePageUIConfigExp.LIZ(X.0bEC, float):void");
    }
}
