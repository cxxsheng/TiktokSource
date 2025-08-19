package kotlin.jvm.internal;

import X.C1240910iHu;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes5.dex */
public class AFLambdaS474S0000000_12 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS474S0000000_12 get$arr$(int i) {
        AFLambdaS474S0000000_12 aFLambdaS474S0000000_12 = (AFLambdaS474S0000000_12) arr$.get(i);
        if (aFLambdaS474S0000000_12 != null) {
            return aFLambdaS474S0000000_12;
        }
        arr$.compareAndSet(i, null, new AFLambdaS474S0000000_12(i));
        return (AFLambdaS474S0000000_12) arr$.get(i);
    }

    public static final Object invoke$0(AFLambdaS474S0000000_12 aFLambdaS474S0000000_12, Object obj, Object obj2, Object obj3) {
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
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
    public AFLambdaS474S0000000_12(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS474S0000000_12 aFLambdaS474S0000000_12, Object obj, Object obj2, Object obj3) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS474S0000000_12 aFLambdaS474S0000000_12, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String tag = (String) obj2;
        String msg = (String) obj3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (iIntValue != 3) {
            C1240910iHu.LIZIZ.LIZ(msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS474S0000000_12 aFLambdaS474S0000000_12, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String tag = (String) obj2;
        String msg = (String) obj3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (iIntValue != 3) {
            C1240910iHu.LIZIZ.LIZ(msg);
        }
        return Unit.INSTANCE;
    }
}
