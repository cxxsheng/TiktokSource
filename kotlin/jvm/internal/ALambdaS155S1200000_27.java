package kotlin.jvm.internal;

import X.AbstractC1294860jgv;
import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class ALambdaS155S1200000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS155S1200000_27 aLambdaS155S1200000_27) {
        ((LinkedHashMap) aLambdaS155S1200000_27.l1).put(aLambdaS155S1200000_27.s0, (AbstractC1294860jgv) aLambdaS155S1200000_27.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS155S1200000_27 aLambdaS155S1200000_27) {
        ((LinkedHashMap) aLambdaS155S1200000_27.l1).put(aLambdaS155S1200000_27.s0, (AbstractC1294860jgv) aLambdaS155S1200000_27.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS155S1200000_27 aLambdaS155S1200000_27) {
        DelayWorkManager delayWorkManager = (DelayWorkManager) aLambdaS155S1200000_27.l2;
        HashMap<String, DelayWorkManager.GroupWork> map = delayWorkManager.LIZ;
        String str = aLambdaS155S1200000_27.s0;
        DelayWorkManager.GroupWork groupWork = (DelayWorkManager.GroupWork) aLambdaS155S1200000_27.l1;
        synchronized (map) {
            delayWorkManager.LIZ.put(str, groupWork);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S1200000_27(DelayWorkManager delayWorkManager, String str, DelayWorkManager.GroupWork groupWork, int i) {
        super(0);
        this.$t = i;
        this.l2 = delayWorkManager;
        this.s0 = str;
        this.l1 = groupWork;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS155S1200000_27(LinkedHashMap linkedHashMap, LinkedHashMap<String, AbstractC1294860jgv> linkedHashMap2, String str, AbstractC1294860jgv abstractC1294860jgv) {
        super(0);
        this.$t = abstractC1294860jgv;
        this.l1 = linkedHashMap;
        this.s0 = linkedHashMap2;
        this.l2 = str;
    }
}
