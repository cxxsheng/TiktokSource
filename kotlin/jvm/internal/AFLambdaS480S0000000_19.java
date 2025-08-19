package kotlin.jvm.internal;

import X.C812910Vny;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes13.dex */
public class AFLambdaS480S0000000_19 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS480S0000000_19 get$arr$(int i) {
        AFLambdaS480S0000000_19 aFLambdaS480S0000000_19 = (AFLambdaS480S0000000_19) arr$.get(i);
        if (aFLambdaS480S0000000_19 != null) {
            return aFLambdaS480S0000000_19;
        }
        arr$.compareAndSet(i, null, new AFLambdaS480S0000000_19(i));
        return (AFLambdaS480S0000000_19) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS480S0000000_19(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS480S0000000_19 aFLambdaS480S0000000_19, Object obj, Object obj2, Object obj3) {
        LynxInitDataWrapper data = (LynxInitDataWrapper) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        data.put(key, obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS480S0000000_19 aFLambdaS480S0000000_19, Object obj, Object obj2, Object obj3) {
        LynxInitDataWrapper data = (LynxInitDataWrapper) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        data.put(key, obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS480S0000000_19 aFLambdaS480S0000000_19, Object obj, Object obj2, Object obj3) {
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInitKeyAttestation result: ");
        sb.append(Result.m1874toStringimpl(objM1875unboximpl));
        sb.append(", retryCount: ");
        sb.append(iIntValue);
        sb.append(", isLastAttempt: ");
        sb.append(zBooleanValue);
        C812910Vny.LIZIZ("MainTicketGuardManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS480S0000000_19 aFLambdaS480S0000000_19, Object obj, Object obj2, Object obj3) {
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInitKeyAttestation result: ");
        sb.append(Result.m1874toStringimpl(objM1875unboximpl));
        sb.append(", retryCount: ");
        sb.append(iIntValue);
        sb.append(", isLastAttempt: ");
        sb.append(zBooleanValue);
        C812910Vny.LIZIZ("TicketGuardManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
