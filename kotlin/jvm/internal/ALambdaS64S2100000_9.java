package kotlin.jvm.internal;

import X.C0TQG;
import X.C1ICO;
import X.C417920GKd;
import X.C761100Tmb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public class ALambdaS64S2100000_9 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S2100000_9 aLambdaS64S2100000_9) {
        InfiniAICreationNewComponent infiniAICreationNewComponent = (InfiniAICreationNewComponent) aLambdaS64S2100000_9.l2;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(aLambdaS64S2100000_9.s0);
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(aLambdaS64S2100000_9.s1);
        KProperty<Object>[] kPropertyArr = InfiniAICreationNewComponent.L;
        infiniAICreationNewComponent.g1(null, listListOf, listListOf2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S2100000_9 aLambdaS64S2100000_9) {
        ((InfiniAILoraPostProcessComponent) aLambdaS64S2100000_9.l2).e.setValue(new Pair<>(aLambdaS64S2100000_9.s0, aLambdaS64S2100000_9.s1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S2100000_9 aLambdaS64S2100000_9) {
        C417920GKd.LJII("[lora pic] downloadUrl success");
        Function1 function1 = (Function1) aLambdaS64S2100000_9.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS64S2100000_9.s0);
        sb.append('/');
        sb.append(aLambdaS64S2100000_9.s1);
        function1.invoke(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS64S2100000_9 aLambdaS64S2100000_9) {
        String creationId = ((InfiniSlideAigcUgcFusionComponent) aLambdaS64S2100000_9.l2).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniSlideAigcUgcFusionComponent) aLambdaS64S2100000_9.l2).getCreationData()), CollectionsKt__CollectionsKt.listOf((Object[]) new C761100Tmb[]{new C761100Tmb(aLambdaS64S2100000_9.s0, "aigc_update", null), new C761100Tmb(aLambdaS64S2100000_9.s1, "aigc_update", null)}));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S2100000_9(InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniAILoraPostProcessComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S2100000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniAICreationNewComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS64S2100000_9(Function1 function1, Function1<? super String, Unit> function12, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l2 = function1;
        this.s0 = function12;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S2100000_9(InfiniSlideAigcUgcFusionComponent infiniSlideAigcUgcFusionComponent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniSlideAigcUgcFusionComponent;
        this.s0 = str;
        this.s1 = str2;
    }
}
