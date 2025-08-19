package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class ALambdaS69S0010000_38 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0010000_38 aLambdaS69S0010000_38) {
        boolean z = aLambdaS69S0010000_38.z0;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS69S0010000_38 r2) {
        /*
            boolean r0 = r2.z0
            if (r0 != 0) goto Lf
            com.bytedance.keva.Keva r2 = X.C537970Kwa.LIZ
            java.lang.String r0 = "disable_launch_grant_uid_permission"
            r1 = 0
            boolean r0 = r2.getBoolean(r0, r1)
            if (r0 != 0) goto L10
        Lf:
            r1 = 1
        L10:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS69S0010000_38.invoke$1(kotlin.jvm.internal.ALambdaS69S0010000_38):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0010000_38(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
