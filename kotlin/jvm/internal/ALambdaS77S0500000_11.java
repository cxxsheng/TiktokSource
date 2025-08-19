package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.minigame.preload.UnityGamePreloadTask;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS77S0500000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017f  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS77S0500000_11 r17, java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS77S0500000_11.invoke$1(kotlin.jvm.internal.ALambdaS77S0500000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a7  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS77S0500000_11 r22, java.lang.Object r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS77S0500000_11.invoke$0(kotlin.jvm.internal.ALambdaS77S0500000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0500000_11(Ref.LongRef longRef, Ref.LongRef longRef2, PreloadTask preloadTask, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<Long> objectRef2, Ref.BooleanRef booleanRef) {
        super(3);
        this.$t = booleanRef;
        this.l3 = longRef;
        this.l4 = longRef2;
        this.l0 = preloadTask;
        this.l2 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0500000_11(Ref.LongRef longRef, Ref.LongRef longRef2, UnityGamePreloadTask unityGamePreloadTask, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<Long> objectRef2, Ref.BooleanRef booleanRef) {
        super(3);
        this.$t = booleanRef;
        this.l3 = longRef;
        this.l4 = longRef2;
        this.l0 = unityGamePreloadTask;
        this.l2 = objectRef;
        this.l1 = objectRef2;
    }
}
