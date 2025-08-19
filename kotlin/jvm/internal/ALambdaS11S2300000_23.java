package kotlin.jvm.internal;

import X.AbstractC1021500ca1;
import X.C1021070cZK;
import X.C969690bES;
import X.C972810bJU;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS11S2300000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S2300000_23 aLambdaS11S2300000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS11S2300000_23.l3;
        AbstractC1021500ca1 abstractC1021500ca1 = (AbstractC1021500ca1) aLambdaS11S2300000_23.l4;
        MsgReachGlobalContext msgReachGlobalContext = (MsgReachGlobalContext) aLambdaS11S2300000_23.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prev=");
        sb.append(aLambdaS11S2300000_23.s0);
        sb.append(" now=");
        sb.append(aLambdaS11S2300000_23.s1);
        MsgReachFunnelChartMobExtKt.LIZ(list, abstractC1021500ca1, it, msgReachGlobalContext, 6, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS11S2300000_23 r5, java.lang.Object r6) {
        /*
            X.0bJf r6 = (X.C972920bJf) r6
            java.lang.String r0 = "resultObj"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l4
            com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier r0 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier) r0
            java.lang.Object r2 = r5.l3
            X.0ca1 r2 = (X.AbstractC1021500ca1) r2
            int r1 = r6.LIZ
            r0.getClass()
            java.lang.String r0 = "bubble"
            int r4 = com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier.LIZLLL(r2, r1, r0)
            X.0wb4 r3 = r6.LIZIZ
            X.0cb3 r2 = r6.LIZLLL
            java.lang.Object r0 = r5.l4
            com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier r0 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier) r0
            java.lang.String r1 = r5.s0
            r0.getClass()
            r0 = 2
            if (r4 != r0) goto L84
            if (r3 == 0) goto L9b
            java.lang.String r0 = r3.LIZLLL()
        L30:
            X.0bJU r2 = new X.0bJU
            r2.<init>(r1, r4, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "verifyBubble "
            r1.append(r0)
            java.lang.Object r0 = r5.l3
            X.0ca1 r0 = (X.AbstractC1021500ca1) r0
            r1.append(r0)
            java.lang.String r0 = " in "
            r1.append(r0)
            java.lang.String r0 = r5.s1
            r1.append(r0)
            java.lang.String r0 = " of "
            r1.append(r0)
            java.lang.String r0 = r5.s0
            r1.append(r0)
            java.lang.String r0 = " <<< result = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", detail:[originResult = "
            r1.append(r0)
            r1.append(r6)
            r0 = 93
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MsgReachVerifier"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            java.lang.Object r0 = r5.l2
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlin.Result.m1866constructorimpl(r2)
            r0.resumeWith(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L84:
            r0 = 3
            if (r4 != r0) goto L8e
            if (r3 == 0) goto L9b
            java.lang.String r0 = r3.LJ()
            goto L30
        L8e:
            r0 = 1
            if (r4 != r0) goto L94
            java.lang.String r0 = "bubble_verify_failed - registry_failed"
            goto L30
        L94:
            if (r2 == 0) goto L9b
            java.lang.String r0 = r2.toString()
            goto L30
        L9b:
            r0 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS11S2300000_23.invoke$0(kotlin.jvm.internal.ALambdaS11S2300000_23, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S2300000_23(MsgReachVerifier msgReachVerifier, MsgReachVerifier msgReachVerifier2, AbstractC1021500ca1 abstractC1021500ca1, String str, String str2, Continuation<? super C972810bJU> continuation) {
        super(1);
        this.$t = continuation;
        this.l4 = msgReachVerifier;
        this.l3 = msgReachVerifier2;
        this.s0 = abstractC1021500ca1;
        this.s1 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S2300000_23(List list, List<C1021070cZK> list2, AbstractC1021500ca1 abstractC1021500ca1, MsgReachGlobalContext msgReachGlobalContext, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = list;
        this.l4 = list2;
        this.l2 = abstractC1021500ca1;
        this.s0 = msgReachGlobalContext;
        this.s1 = str;
    }
}
