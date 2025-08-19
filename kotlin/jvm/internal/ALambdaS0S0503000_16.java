package kotlin.jvm.internal;

import X.C0R8G;
import X.C0R93;
import X.C418540GMn;
import X.C697930RJc;
import X.C697940RJd;
import X.C698080RJr;
import X.InterfaceC688630Qt0;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS0S0503000_16 extends Lambda implements Function2 {
    public final int $t;
    public int i5;
    public int i6;
    public int i7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0R8G] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0503000_16 aLambdaS0S0503000_16, Object obj, Object obj2) {
        Bitmap bitmap;
        boolean z;
        String effectId;
        String strLJIIJ;
        Effect currentEffect;
        Effect currentEffect2;
        VEFrame vEFrame = (VEFrame) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (vEFrame != null) {
            bitmap = vEFrame.toBitmap();
        } else {
            bitmap = null;
        }
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS0S0503000_16.l2;
        C697930RJc c697930RJc = (C697930RJc) aLambdaS0S0503000_16.l3;
        objectRef.element = new C0R8G(aLambdaS0S0503000_16.i7, aLambdaS0S0503000_16.i6, c697930RJc.LJII, bitmap, null, iIntValue, c697930RJc.LJIIIIZZ, "two_frame", null, null, 784);
        if (bitmap != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Integer numValueOf = Integer.valueOf(iIntValue);
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = ((C697940RJd) aLambdaS0S0503000_16.l4).c.invoke();
        if (interfaceC688630Qt0Invoke != null && (currentEffect2 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
            effectId = currentEffect2.getEffectId();
        } else {
            effectId = null;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = ((C697940RJd) aLambdaS0S0503000_16.l4).c.invoke();
        if (interfaceC688630Qt0Invoke2 != null && (currentEffect = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
            strLJIIJ = C418540GMn.LJIIJ(currentEffect);
        } else {
            strLJIIJ = null;
        }
        C698080RJr.LIZIZ("two_frame", boolValueOf, numValueOf, effectId, strLJIIJ, true, false, false, "infini_two_frame_origin");
        if (bitmap != null) {
            IPM.LIZ.LIZLLL("tool_perf_start_record", "ve_callback", null, AFLambdaS371S0000000_16.get$arr$(130));
        } else {
            IPM ipm = IPM.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("client_ve_callback_error: ");
            sb.append(iIntValue);
            ipm.LIZJ(1L, null, "tool_perf_start_record", StringBuilderCache.release(sb), null);
        }
        ((C697940RJd) aLambdaS0S0503000_16.l4).LIZLLL(aLambdaS0S0503000_16.i5, (C0R93) aLambdaS0S0503000_16.l1, (C0R8G) ((Ref.ObjectRef) aLambdaS0S0503000_16.l0).element, (C0R8G) ((Ref.ObjectRef) aLambdaS0S0503000_16.l2).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0R8G] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0503000_16 aLambdaS0S0503000_16, Object obj, Object obj2) {
        boolean z;
        Effect currentEffect;
        Effect currentEffect2;
        Bitmap bitmap = (Bitmap) obj;
        int iIntValue = ((Number) obj2).intValue();
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS0S0503000_16.l0;
        C697930RJc c697930RJc = (C697930RJc) aLambdaS0S0503000_16.l3;
        String effectId = null;
        objectRef.element = new C0R8G(aLambdaS0S0503000_16.i7, aLambdaS0S0503000_16.i6, c697930RJc.LJI, bitmap, null, iIntValue, c697930RJc.LJIIIIZZ, "two_frame", null, null, 784);
        if (bitmap != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Integer numValueOf = Integer.valueOf(iIntValue);
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = ((C697940RJd) aLambdaS0S0503000_16.l4).c.invoke();
        String strLJIIJ = null;
        if (interfaceC688630Qt0Invoke != null && (currentEffect2 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
            effectId = currentEffect2.getEffectId();
        }
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = ((C697940RJd) aLambdaS0S0503000_16.l4).c.invoke();
        if (interfaceC688630Qt0Invoke2 != null && (currentEffect = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
            strLJIIJ = C418540GMn.LJIIJ(currentEffect);
        }
        C698080RJr.LIZIZ("two_frame", boolValueOf, numValueOf, effectId, strLJIIJ, true, true, false, "infini_two_frame_effect");
        C0R8G c0r8g = (C0R8G) ((Ref.ObjectRef) aLambdaS0S0503000_16.l0).element;
        if (c0r8g != null) {
            c0r8g.LJII = "two_frame";
        }
        ((C697940RJd) aLambdaS0S0503000_16.l4).LIZLLL(aLambdaS0S0503000_16.i5, (C0R93) aLambdaS0S0503000_16.l1, (C0R8G) ((Ref.ObjectRef) aLambdaS0S0503000_16.l0).element, (C0R8G) ((Ref.ObjectRef) aLambdaS0S0503000_16.l2).element);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S0503000_16(kotlin.jvm.internal.Ref.ObjectRef r3, kotlin.jvm.internal.Ref.ObjectRef<X.C0R8G> r4, X.C697930RJc r5, int r6, int r7, X.C697940RJd r8, int r9, X.C0R93 r10, kotlin.jvm.internal.Ref.ObjectRef<X.C0R8G> r11) {
        /*
            r2 = this;
            r2.$t = r11
            if (r11 == 0) goto L1a
            r1 = r2
            r1.l0 = r3
            r1.l3 = r4
            r1.i7 = r5
            r1.i6 = r6
            r1.l4 = r7
            r1.i5 = r8
            r1.l1 = r9
            r1.l2 = r10
            r0 = 2
        L16:
            r1.<init>(r0)
            return
        L1a:
            r1 = r2
            r1.l2 = r3
            r1.l3 = r4
            r1.i7 = r5
            r1.i6 = r6
            r1.l4 = r7
            r1.i5 = r8
            r1.l1 = r9
            r1.l0 = r10
            r0 = 2
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0503000_16.<init>(kotlin.jvm.internal.Ref$ObjectRef, X.0RJc, int, int, X.0RJd, int, X.0R93, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
