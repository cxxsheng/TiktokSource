package kotlin.jvm.internal;

import X.C1ICL;
import X.C761100Tmb;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS68S2100000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S2100000_18 aLambdaS68S2100000_18) {
        ((CoverTemplateComponent) aLambdaS68S2100000_18.l2).s0(aLambdaS68S2100000_18.s0, aLambdaS68S2100000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S2100000_18 aLambdaS68S2100000_18) {
        return new C1ICL(aLambdaS68S2100000_18.s0, null, CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS68S2100000_18.s1, "copy", ((InfiniClipOriginalData) aLambdaS68S2100000_18.l2).getOriginResourcePath())));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S2100000_18(String str, String str2, InfiniClipOriginalData infiniClipOriginalData, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = infiniClipOriginalData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S2100000_18(CoverTemplateComponent coverTemplateComponent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = coverTemplateComponent;
        this.s0 = str;
        this.s1 = str2;
    }
}
