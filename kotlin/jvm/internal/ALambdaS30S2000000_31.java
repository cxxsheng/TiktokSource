package kotlin.jvm.internal;

import X.C1560330qb6;
import X.InterfaceC1544980qCL;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.geckox.policy.meta.MetaDataItemNew;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS30S2000000_31 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S2000000_31 aLambdaS30S2000000_31, Object obj) {
        Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map = C1560330qb6.LIZ;
        C1560330qb6.LJII(aLambdaS30S2000000_31.s0, aLambdaS30S2000000_31.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S2000000_31 aLambdaS30S2000000_31, Object obj) {
        RequestParams it = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setChannel(aLambdaS30S2000000_31.s1);
        it.setBundle(aLambdaS30S2000000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S2000000_31 aLambdaS30S2000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Wl(aLambdaS30S2000000_31.s0, aLambdaS30S2000000_31.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S2000000_31 aLambdaS30S2000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Wl(aLambdaS30S2000000_31.s0, aLambdaS30S2000000_31.s1);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS30S2000000_31(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS30S2000000_31.<init>(java.lang.String, java.lang.String, int):void");
    }
}
