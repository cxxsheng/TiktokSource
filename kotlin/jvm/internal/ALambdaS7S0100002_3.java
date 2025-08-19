package kotlin.jvm.internal;

import X.C0BPZ;
import android.view.View;
import com.bytedance.android.livesdk.utils.AnAnimator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS7S0100002_3 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public float f2;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0100002_3 aLambdaS7S0100002_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS7S0100002_3.l0));
        play.scale(new float[]{aLambdaS7S0100002_3.f1, aLambdaS7S0100002_3.f2}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0100002_3 aLambdaS7S0100002_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setInterpolator(new C0BPZ(0.0f, 0.0f, 0.58f, 1.0f));
        play.setDuration(300L);
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS7S0100002_3.l0));
        play.scale(new float[]{aLambdaS7S0100002_3.f2, aLambdaS7S0100002_3.f1}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0100002_3 aLambdaS7S0100002_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setInterpolator(new C0BPZ(0.42f, 0.0f, 1.0f, 1.0f));
        play.setDuration(300L);
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS7S0100002_3.l0));
        play.scale(new float[]{aLambdaS7S0100002_3.f1, aLambdaS7S0100002_3.f2}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0100002_3 aLambdaS7S0100002_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setInterpolator(new C0BPZ(0.0f, 0.0f, 0.58f, 1.0f));
        play.setDuration(300L);
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS7S0100002_3.l0));
        play.scale(new float[]{aLambdaS7S0100002_3.f2, aLambdaS7S0100002_3.f1}, null);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS7S0100002_3(android.view.View r3, float r4, float r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L11;
                case 1: goto L5;
                case 2: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.f2 = r4
            r1.f1 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l0 = r3
            r1.f1 = r4
            r1.f2 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0100002_3.<init>(android.view.View, float, float, int):void");
    }
}
