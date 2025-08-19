package kotlin.jvm.internal;

import X.C0F45;
import X.C0FCX;
import X.C386400Eyh;
import X.C387380F0r;
import androidx.collection.MutableObjectIntMap;
import androidx.compose.animation.AnimatedContentMeasurePolicy;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS6S0202000_8 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0202000_8 aLambdaS6S0202000_8, Object obj) {
        C0F45 c0f45 = (C0F45) obj;
        C0FCX[] c0fcxArr = (C0FCX[]) aLambdaS6S0202000_8.l0;
        AnimatedContentMeasurePolicy animatedContentMeasurePolicy = (AnimatedContentMeasurePolicy) aLambdaS6S0202000_8.l1;
        int i = aLambdaS6S0202000_8.i3;
        int i2 = aLambdaS6S0202000_8.i2;
        for (C0FCX c0fcx : c0fcxArr) {
            if (c0fcx != null) {
                long jLIZ = animatedContentMeasurePolicy.LIZ.LIZIZ.LIZ(C386400Eyh.LIZ(c0fcx.a, c0fcx.b), C386400Eyh.LIZ(i, i2), LayoutDirection.Ltr);
                int iLIZJ = C387380F0r.LIZJ(jLIZ);
                c0f45.getClass();
                C0F45.LIZJ(c0fcx, (int) (jLIZ >> 32), iLIZJ, 0.0f);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b A[LOOP:0: B:4:0x0021->B:10:0x004b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[EDGE_INSN: B:13:0x004e->B:11:0x004e BREAK  A[LOOP:0: B:4:0x0021->B:10:0x004b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS6S0202000_8 r6, java.lang.Object r7) {
        /*
            X.0F1w r7 = (X.C387690F1w) r7
            T r0 = r7.LIZJ
            X.0F21 r0 = (X.C0F21) r0
            kotlin.jvm.functions.Function1 r5 = r0.getKey()
            int r1 = r6.i2
            int r0 = r7.LIZ
            int r4 = java.lang.Math.max(r1, r0)
            int r2 = r6.i3
            int r1 = r7.LIZ
            int r0 = r7.LIZIZ
            int r1 = r1 + r0
            int r0 = r1 + (-1)
            int r3 = java.lang.Math.min(r2, r0)
            if (r4 > r3) goto L4e
        L21:
            if (r5 == 0) goto L31
            int r0 = r7.LIZ
            int r0 = r4 - r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r5.invoke(r0)
            if (r2 != 0) goto L36
        L31:
            androidx.compose.foundation.lazy.layout.DefaultLazyKey r2 = new androidx.compose.foundation.lazy.layout.DefaultLazyKey
            r2.<init>(r4)
        L36:
            java.lang.Object r0 = r6.l0
            androidx.collection.MutableObjectIntMap r0 = (androidx.collection.MutableObjectIntMap) r0
            r0.set(r2, r4)
            java.lang.Object r0 = r6.l1
            androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap r0 = (androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap) r0
            java.lang.Object[] r1 = r0.LIZJ
            int r0 = r0.LIZLLL
            int r0 = r4 - r0
            r1[r0] = r2
            if (r4 == r3) goto L4e
            int r4 = r4 + 1
            goto L21
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS6S0202000_8.invoke$1(kotlin.jvm.internal.ALambdaS6S0202000_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0202000_8(C0FCX[] c0fcxArr, AnimatedContentMeasurePolicy animatedContentMeasurePolicy, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = c0fcxArr;
        this.l1 = animatedContentMeasurePolicy;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0202000_8(int i, int i2, int i3, MutableObjectIntMap<Object> mutableObjectIntMap, NearestRangeKeyIndexMap nearestRangeKeyIndexMap) {
        super(1);
        this.$t = nearestRangeKeyIndexMap;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = i3;
        this.l1 = mutableObjectIntMap;
    }
}
