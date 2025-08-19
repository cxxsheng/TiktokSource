package kotlin.jvm.internal;

import X.C0T2Q;
import X.C693630R2o;
import X.C734710Sl8;
import X.C734720Sl9;
import X.C736890Soe;
import X.C744450T2a;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS6S0002000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        InterfaceC730710Seg editStickerApiV2 = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(editStickerApiV2, "editStickerApiV2");
        editStickerApiV2.hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS6S0002000_17(aLambdaS6S0002000_17.i1, aLambdaS6S0002000_17.i0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        C736890Soe setState = (C736890Soe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C736890Soe.LIZ(setState, TuplesKt.to(Integer.valueOf(aLambdaS6S0002000_17.i1), Integer.valueOf(aLambdaS6S0002000_17.i0)), null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(Integer.valueOf(aLambdaS6S0002000_17.i0), Integer.valueOf(aLambdaS6S0002000_17.i1))), null, null, null, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(Integer.valueOf(aLambdaS6S0002000_17.i0), Integer.valueOf(aLambdaS6S0002000_17.i1))), null, null, null, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, new C693630R2o(C744450T2a.LIZIZ[aLambdaS6S0002000_17.i0]), new C693630R2o(Integer.valueOf(aLambdaS6S0002000_17.i1)), null, null, null, new C693630R2o(Boolean.TRUE), null, null, null, null, 7911);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(Integer.valueOf(aLambdaS6S0002000_17.i0), Integer.valueOf(aLambdaS6S0002000_17.i1))), null, null, null, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(Integer.valueOf(aLambdaS6S0002000_17.i0), Integer.valueOf(aLambdaS6S0002000_17.i1))), null, null, null, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0002000_17 aLambdaS6S0002000_17, Object obj) {
        InterfaceC732660Shp editStickerServiceApi = (InterfaceC732660Shp) obj;
        Intrinsics.checkNotNullParameter(editStickerServiceApi, "editStickerServiceApi");
        C734710Sl8 c734710Sl8LJJIIZI = editStickerServiceApi.Xw0().LJJIIZI();
        int i = aLambdaS6S0002000_17.i1;
        int i2 = aLambdaS6S0002000_17.i0;
        C734720Sl9 c734720Sl9 = c734710Sl8LJJIIZI.LIZIZ;
        if (c734720Sl9 != null) {
            float f = i;
            float f2 = (c734720Sl9.LJIILL - f) - i2;
            float f3 = c734720Sl9.LIZJ;
            float f4 = c734720Sl9.LIZLLL;
            float f5 = (f3 / f4) * f2;
            c734710Sl8LJJIIZI.LIZIZ = new C734720Sl9(c734720Sl9.LIZ, c734720Sl9.LIZIZ, f3, f4, c734720Sl9.LJ, c734720Sl9.LJFF, c734720Sl9.LJI + ((c734720Sl9.LJIILJJIL - f5) / 2), c734720Sl9.LJII + f, c734720Sl9.LJIIIIZZ, c734720Sl9.LJIIIZ, c734720Sl9.LJIIJ, c734720Sl9.LJIIJJI, c734720Sl9.LJIIL, c734720Sl9.LJIILIIL, f5, f2);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS6S0002000_17(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 7: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS6S0002000_17.<init>(int, int, int):void");
    }
}
