package kotlin.jvm.internal;

import X.C1ICO;
import X.C761100Tmb;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS39S2000000_9 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S2000000_9 aLambdaS39S2000000_9) {
        return new C1ICO(aLambdaS39S2000000_9.s1, null, CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS39S2000000_9.s0, "aigc_save", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S2000000_9 aLambdaS39S2000000_9) {
        return new C1ICO(aLambdaS39S2000000_9.s1, null, CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS39S2000000_9.s0, "aigc_save", null)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2000000_9(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
