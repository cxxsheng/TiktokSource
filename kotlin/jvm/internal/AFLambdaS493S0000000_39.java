package kotlin.jvm.internal;

import X.AbstractC19652411nz;
import X.C19721611z9;
import X.C19722011zD;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes35.dex */
public class AFLambdaS493S0000000_39 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(2);
    public final int $t;

    public static AFLambdaS493S0000000_39 get$arr$(int i) {
        AFLambdaS493S0000000_39 aFLambdaS493S0000000_39 = (AFLambdaS493S0000000_39) arr$.get(i);
        if (aFLambdaS493S0000000_39 != null) {
            return aFLambdaS493S0000000_39;
        }
        arr$.compareAndSet(i, null, new AFLambdaS493S0000000_39(i));
        return (AFLambdaS493S0000000_39) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS493S0000000_39(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS493S0000000_39 aFLambdaS493S0000000_39, Object obj, Object obj2, Object obj3) {
        AbstractC19652411nz code = (AbstractC19652411nz) obj;
        Intrinsics.checkNotNullParameter(code, "code");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS493S0000000_39 aFLambdaS493S0000000_39, Object obj, Object obj2, Object obj3) {
        C19721611z9 c19721611z9 = (C19721611z9) obj;
        Map map = (Map) obj2;
        JsonObject extras = (JsonObject) obj3;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (c19721611z9 != null) {
            for (Map.Entry<String, String> entry : c19721611z9.LJII.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, C19722011zD> entry2 : c19721611z9.LJI.entrySet()) {
                String key = entry2.getKey();
                C19722011zD value = entry2.getValue();
                if (value.LIZLLL) {
                    extras.addProperty(key, String.valueOf(value.LIZ));
                    extras.addProperty(value.LIZIZ, String.valueOf(value.LIZJ));
                } else {
                    map.put(key, String.valueOf(value.LIZ));
                    map.put(value.LIZIZ, String.valueOf(value.LIZJ));
                }
            }
            for (Map.Entry<String, String> entry3 : c19721611z9.LJIIIIZZ.entrySet()) {
                extras.addProperty(entry3.getKey(), entry3.getValue());
            }
            return Unit.INSTANCE;
        }
        return null;
    }
}
