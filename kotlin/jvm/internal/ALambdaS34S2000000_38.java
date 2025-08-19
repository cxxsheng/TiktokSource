package kotlin.jvm.internal;

import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS34S2000000_38 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS34S2000000_38 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel r8 = (com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel) r8
            if (r8 == 0) goto L33
            java.lang.String r4 = r7.s1
            java.lang.String r5 = r7.s0
            com.ss.android.ugc.aweme.userservice.api.IUserService r2 = X.C556160Lkp.LIZ
            r2.LJJJJJ()
            com.ss.android.ugc.aweme.userservice.BasicUserService r0 = com.ss.android.ugc.aweme.userservice.BasicUserService.LIZ
            X.10f4 r0 = r0.LIZ(r4)
            if (r0 == 0) goto L36
            X.10f3<java.lang.Integer> r1 = r0.LJIIIZ
            boolean r0 = r1.LIZIZ
            if (r0 == 0) goto L36
            T r1 = r1.LIZ
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r7 = r1.intValue()
        L28:
            X.10aJ r3 = new X.10aJ
            r6 = 0
            r8 = 8
            r3.<init>(r4, r5, r6, r7, r8)
            r2.LJJ(r3)
        L33:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L36:
            r7 = -1
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS34S2000000_38.invoke$1(kotlin.jvm.internal.ALambdaS34S2000000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS34S2000000_38 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel r8 = (com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel) r8
            if (r8 == 0) goto L3c
            java.lang.String r4 = r7.s1
            java.lang.String r5 = r7.s0
            com.ss.android.ugc.aweme.userservice.api.IUserService r2 = X.C556160Lkp.LIZ
            r2.LJJJJJ()
            com.ss.android.ugc.aweme.userservice.BasicUserService r0 = com.ss.android.ugc.aweme.userservice.BasicUserService.LIZ
            X.10f4 r0 = r0.LIZ(r4)
            if (r0 == 0) goto L3f
            X.10f3<java.lang.Integer> r1 = r0.LJIIIZ
            boolean r0 = r1.LIZIZ
            if (r0 == 0) goto L3f
            T r1 = r1.LIZ
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r7 = r1.intValue()
        L28:
            X.10aJ r3 = new X.10aJ
            r6 = 0
            r8 = 8
            r3.<init>(r4, r5, r6, r7, r8)
            r2.LJJ(r3)
            X.1IlS r0 = X.C2396831IlS.LIZIZ
            X.10cc r0 = r0.LJFF()
            r0.LIZIZ(r4)
        L3c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            r7 = -1
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS34S2000000_38.invoke$0(kotlin.jvm.internal.ALambdaS34S2000000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2000000_38(String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
