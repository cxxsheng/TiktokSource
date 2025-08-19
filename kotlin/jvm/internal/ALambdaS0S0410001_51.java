package kotlin.jvm.internal;

import X.C0OV6;
import android.animation.TimeInterpolator;
import android.view.View;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS0S0410001_51 extends Lambda implements Function1 {
    public final int $t;
    public float f5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultAlpha = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultAlpha, "defaultAlpha");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS128S0400000_7((View) aLambdaS0S0410001_51.l3, defaultAlpha, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultRotation = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultRotation, "defaultRotation");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultRotation, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultY = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultY, "defaultY");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, null, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultY, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultZ = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultZ, "defaultZ");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, null, null, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultZ, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultRotationX = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultRotationX, "defaultRotationX");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultRotationX, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultRotationY = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultRotationY, "defaultRotationY");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultRotationY, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS1S0300002_51((View) aLambdaS0S0410001_51.l3, ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultScaleX = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultScaleX, "defaultScaleX");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultScaleX, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultScaleY = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultScaleY, "defaultScaleY");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultScaleY, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultTranslationX = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultTranslationX, "defaultTranslationX");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultTranslationX, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultTranslationY = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultTranslationY, "defaultTranslationY");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, null, null, null, null, null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultTranslationY, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS0S0410001_51 aLambdaS0S0410001_51, Object obj) {
        Float defaultX = (Float) obj;
        Intrinsics.checkNotNullParameter(defaultX, "defaultX");
        return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate((View) aLambdaS0S0410001_51.l3, null, null, null, null, null, null, null, null, Float.valueOf(aLambdaS0S0410001_51.f5), null, null, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, (Long) aLambdaS0S0410001_51.l2), aLambdaS0S0410001_51.z4, new ALambdaS167S0400000_51((View) aLambdaS0S0410001_51.l3, defaultX, (Long) aLambdaS0S0410001_51.l0, (TimeInterpolator) aLambdaS0S0410001_51.l1, 9));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS0S0410001_51 r9, java.lang.Object r10) {
        /*
            java.lang.Number r10 = (java.lang.Number) r10
            int r5 = r10.intValue()
            java.lang.Object r1 = r9.l3
            android.view.View r1 = (android.view.View) r1
            r0 = 0
            r1.setAlpha(r0)
            X.1GFF r3 = new X.1GFF
            java.lang.Object r4 = r9.l3
            android.view.View r4 = (android.view.View) r4
            float r6 = r9.f5
            java.lang.Object r7 = r9.l1
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r8 = r9.l2
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            r3.<init>(r4, r5, r6, r7, r8)
            boolean r0 = r9.z4
            if (r0 == 0) goto L2b
            r3.onAnimEnd()
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            java.lang.Object r0 = r9.l0
            X.0OV6 r0 = (X.C0OV6) r0
            boolean r0 = r0.LJIL()
            if (r0 == 0) goto L8d
            java.lang.Object r1 = r9.l0
            X.0OV6 r1 = (X.C0OV6) r1
        L39:
            X.1GmK r0 = r1.LJIILLIIL()
            if (r0 == 0) goto Lc8
            X.06eo r0 = r0.nl1()
            if (r0 == 0) goto Lc8
            java.lang.Object r5 = r0.getValue()
            com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController r5 = (com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController) r5
            if (r5 == 0) goto Lc8
            java.lang.Object r6 = r9.l3
            android.view.View r6 = (android.view.View) r6
            java.lang.String r0 = "cardView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1Gnk r0 = r5.LJFF
            if (r0 == 0) goto L89
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L89
            boolean r0 = r5.LIZJ
            if (r0 != 0) goto L89
            X.1Gnk r0 = r5.LJFF
            if (r0 == 0) goto L89
            boolean r1 = r5.LIZ
            int r0 = r5.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.1GmK r0 = X.C2346551GmY.LIZ(r0, r1)
            r2 = 1
            if (r0 == 0) goto L93
            X.04Zt r0 = r0.wl1()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L93
        L89:
            r3.onAnimEnd()
            goto L28
        L8d:
            r0 = 0
            X.0OV6 r1 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r0, r0)
            goto L39
        L93:
            X.1Gnk r1 = r5.LJFF
            if (r1 == 0) goto L9e
            X.15FM r0 = r5.LJ(r2)
            r1.LIZJ(r0, r2)
        L9e:
            X.1GFL r0 = r5.LJ
            if (r0 == 0) goto Lb1
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            boolean r0 = r0.getENABLE_KMP_POP_CARD()
            if (r0 == 0) goto Lb1
            X.1GFL r0 = r5.LJ
            if (r0 == 0) goto Lb1
            r0.onCanceled()
        Lb1:
            r5.LJ = r3
            kotlin.jvm.internal.ALambdaS166S0400000_50 r4 = new kotlin.jvm.internal.ALambdaS166S0400000_50
            r9 = 2
            r7 = r3
            r8 = r5
            r4.<init>(r5, r6, r7, r8, r9)
            r5.LJIIIIZZ = r4
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZIZ
            X.1GFN r2 = r5.LJII
            r0 = 1000(0x3e8, double:4.94E-321)
            r3.postDelayed(r2, r0)
            goto L28
        Lc8:
            boolean r2 = r1.LJIL()
            java.lang.Object r1 = r9.l3
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = r9.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            X.C1365450lWm.LIZLLL(r1, r2, r0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0410001_51.invoke$12(kotlin.jvm.internal.ALambdaS0S0410001_51, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0410001_51(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l3 = view;
        this.f5 = f;
        this.l0 = l;
        this.l1 = timeInterpolator;
        this.l2 = l2;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0410001_51(View view, View view2, boolean z, C0OV6 c0ov6, Function0<Unit> function0, float f, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l3 = view;
        this.z4 = view2;
        this.l0 = z;
        this.l1 = c0ov6;
        this.f5 = function0;
        this.l2 = f;
    }
}
