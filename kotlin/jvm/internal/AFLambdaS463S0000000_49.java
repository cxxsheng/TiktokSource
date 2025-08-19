package kotlin.jvm.internal;

import X.C19816012Yh;
import X.C1EMJ;
import X.C1ETO;
import X.C781090Udk;
import X.InterfaceC1903307Qu;
import com.bytedance.jedi.arch.State;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes46.dex */
public class AFLambdaS463S0000000_49 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(5);
    public final int $t;

    public static AFLambdaS463S0000000_49 get$arr$(int i) {
        AFLambdaS463S0000000_49 aFLambdaS463S0000000_49 = (AFLambdaS463S0000000_49) arr$.get(i);
        if (aFLambdaS463S0000000_49 != null) {
            return aFLambdaS463S0000000_49;
        }
        arr$.compareAndSet(i, null, new AFLambdaS463S0000000_49(i));
        return (AFLambdaS463S0000000_49) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS463S0000000_49(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS463S0000000_49 aFLambdaS463S0000000_49, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS463S0000000_49 aFLambdaS463S0000000_49, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C19816012Yh) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C781090Udk) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS463S0000000_49 aFLambdaS463S0000000_49, Object obj, Object obj2) {
        InterfaceC1903307Qu session = (InterfaceC1903307Qu) obj;
        C1EMJ request = (C1EMJ) obj2;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(request, "request");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS463S0000000_49 aFLambdaS463S0000000_49, Object obj, Object obj2) {
        int i;
        if (((C1ETO) obj).a.length() > ((C1ETO) obj2).a.length()) {
            i = 1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS463S0000000_49 aFLambdaS463S0000000_49, Object obj, Object obj2) {
        int i;
        if (((C1ETO) obj).a.length() > ((C1ETO) obj2).a.length()) {
            i = 1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }
}
