package kotlin.jvm.internal;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes12.dex */
public class ALambdaS579S0200000_1 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS579S0200000_1(List list, List<String> list2, Map<String, Object> map) {
        super(2);
        this.$t = map;
        this.l0 = list;
        this.l1 = list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS579S0200000_1 aLambdaS579S0200000_1, Object obj, Object obj2) {
        List keyList = (List) obj;
        Map paramsMap = (Map) obj2;
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        ((List) aLambdaS579S0200000_1.l0).addAll(keyList);
        ((Map) aLambdaS579S0200000_1.l1).putAll(paramsMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS579S0200000_1 aLambdaS579S0200000_1, Object obj, Object obj2) {
        List keyList = (List) obj;
        Map paramsMap = (Map) obj2;
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        ((List) aLambdaS579S0200000_1.l0).addAll(keyList);
        ((Map) aLambdaS579S0200000_1.l1).putAll(paramsMap);
        return Unit.INSTANCE;
    }
}
