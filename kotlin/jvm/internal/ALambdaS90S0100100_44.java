package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.bullet.bridge.ad.RegisterVideoPlayTimeMethod;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class ALambdaS90S0100100_44 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS90S0100100_44 r9) {
        /*
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.bullet.bridge.ad.RegisterVideoPlayTimeMethod r0 = (com.ss.android.ugc.aweme.bullet.bridge.ad.RegisterVideoPlayTimeMethod) r0
            boolean r0 = r0.a
            if (r0 == 0) goto L1a
            long r7 = r9.j1
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r7 - r5
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L1a
            long r7 = r7 - r5
        L15:
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            return r0
        L1a:
            long r7 = r9.j1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS90S0100100_44.invoke$0(kotlin.jvm.internal.ALambdaS90S0100100_44):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS90S0100100_44 r9) {
        /*
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.bullet.bridge.ad.RegisterVideoPlayTimeMethod r0 = (com.ss.android.ugc.aweme.bullet.bridge.ad.RegisterVideoPlayTimeMethod) r0
            boolean r0 = r0.a
            if (r0 == 0) goto L1a
            long r7 = r9.j1
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r7 - r5
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L1a
            long r7 = r7 - r5
        L15:
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            return r0
        L1a:
            long r7 = r9.j1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS90S0100100_44.invoke$1(kotlin.jvm.internal.ALambdaS90S0100100_44):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0100100_44(RegisterVideoPlayTimeMethod registerVideoPlayTimeMethod, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = registerVideoPlayTimeMethod;
        this.j1 = j;
    }
}
