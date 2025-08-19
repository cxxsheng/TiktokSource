package kotlin.jvm.internal;

import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes53.dex */
public class AFLambdaS471S0000000_7 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(2);
    public final int $t;

    public static AFLambdaS471S0000000_7 get$arr$(int i) {
        AFLambdaS471S0000000_7 aFLambdaS471S0000000_7 = (AFLambdaS471S0000000_7) arr$.get(i);
        if (aFLambdaS471S0000000_7 != null) {
            return aFLambdaS471S0000000_7;
        }
        arr$.compareAndSet(i, null, new AFLambdaS471S0000000_7(i));
        return (AFLambdaS471S0000000_7) arr$.get(i);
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
    public AFLambdaS471S0000000_7(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS471S0000000_7 aFLambdaS471S0000000_7, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        EventBusWrapper.post(new AddShopCartSuccessEvent((int) jLongValue, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS471S0000000_7 aFLambdaS471S0000000_7, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        EventBusWrapper.post(new AddShopCartSuccessEvent((int) jLongValue, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null));
        return Unit.INSTANCE;
    }
}
