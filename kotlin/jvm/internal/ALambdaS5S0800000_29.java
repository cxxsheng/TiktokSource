package kotlin.jvm.internal;

import X.C1374070lkg;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS5S0800000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0800000_29 aLambdaS5S0800000_29) {
        Bitmap bitmap = (Bitmap) aLambdaS5S0800000_29.l0;
        if (bitmap != null && !bitmap.isRecycled()) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS5S0800000_29.l4;
            objectRef.element = Boolean.TRUE;
            ((C1374070lkg) aLambdaS5S0800000_29.l1).LIZIZ = (Bitmap) aLambdaS5S0800000_29.l0;
            DanmuEmojiUtil.LJIIJJI((Ref.ObjectRef) aLambdaS5S0800000_29.l2, (Ref.ObjectRef) aLambdaS5S0800000_29.l3, objectRef, (Ref.ObjectRef) aLambdaS5S0800000_29.l5, (Function0) aLambdaS5S0800000_29.l7);
        } else {
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS5S0800000_29.l4;
            objectRef2.element = Boolean.FALSE;
            DanmuEmojiUtil.LJIIJ((Ref.ObjectRef) aLambdaS5S0800000_29.l2, (Ref.ObjectRef) aLambdaS5S0800000_29.l3, objectRef2, (Ref.ObjectRef) aLambdaS5S0800000_29.l5, (Function0) aLambdaS5S0800000_29.l6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0800000_29 aLambdaS5S0800000_29) {
        Bitmap bitmap = (Bitmap) aLambdaS5S0800000_29.l0;
        if (bitmap != null && !bitmap.isRecycled()) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS5S0800000_29.l5;
            objectRef.element = Boolean.TRUE;
            ((C1374070lkg) aLambdaS5S0800000_29.l1).LIZLLL = (Bitmap) aLambdaS5S0800000_29.l0;
            DanmuEmojiUtil.LJIIJJI((Ref.ObjectRef) aLambdaS5S0800000_29.l2, (Ref.ObjectRef) aLambdaS5S0800000_29.l3, (Ref.ObjectRef) aLambdaS5S0800000_29.l4, objectRef, (Function0) aLambdaS5S0800000_29.l7);
        } else {
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS5S0800000_29.l5;
            objectRef2.element = Boolean.FALSE;
            DanmuEmojiUtil.LJIIJ((Ref.ObjectRef) aLambdaS5S0800000_29.l2, (Ref.ObjectRef) aLambdaS5S0800000_29.l3, (Ref.ObjectRef) aLambdaS5S0800000_29.l4, objectRef2, (Function0) aLambdaS5S0800000_29.l6);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS5S0800000_29(android.graphics.Bitmap r3, android.graphics.Bitmap r4, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Boolean> r5, X.C1374070lkg r6, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Boolean> r7, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Boolean> r8, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Boolean> r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11) {
        /*
            r2 = this;
            r2.$t = r11
            if (r11 == 0) goto L1a
            r1 = r2
            r1.l0 = r3
            r1.l5 = r4
            r1.l1 = r5
            r1.l2 = r6
            r1.l3 = r7
            r1.l4 = r8
            r1.l7 = r9
            r1.l6 = r10
            r0 = 0
        L16:
            r1.<init>(r0)
            return
        L1a:
            r1 = r2
            r1.l0 = r3
            r1.l4 = r4
            r1.l1 = r5
            r1.l2 = r6
            r1.l3 = r7
            r1.l5 = r8
            r1.l7 = r9
            r1.l6 = r10
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S0800000_29.<init>(android.graphics.Bitmap, kotlin.jvm.internal.Ref$ObjectRef, X.0lkg, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int):void");
    }
}
