package kotlin.jvm.internal;

import X.AbstractC1294700jgf;
import X.C1294670jgc;
import X.C1838840xqJ;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.memories.cloudalbum.datasource.EcVideoInfoStatus;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS228S1100000_8 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS228S1100000_8(Function1 function1, Function1<? super AbstractC1294700jgf, Unit> function12, String str) {
        super(2);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS228S1100000_8(Function0 function0, Function0<Unit> function02, String str) {
        super(2);
        this.$t = str;
        this.l1 = function0;
        this.s0 = function02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS228S1100000_8 aLambdaS228S1100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Function0 function0 = (Function0) aLambdaS228S1100000_8.l1;
        if (function0 != null) {
            function0.invoke();
        }
        C1838840xqJ.LIZIZ.quit().LIZ(aLambdaS228S1100000_8.s0, true, false, true, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS228S1100000_8 aLambdaS228S1100000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Function0 function0 = (Function0) aLambdaS228S1100000_8.l1;
        if (function0 != null) {
            function0.invoke();
        }
        C1838840xqJ.LIZIZ.quit().LIZJ(aLambdaS228S1100000_8.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS228S1100000_8 aLambdaS228S1100000_8, Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        if (list2 != null && !list2.isEmpty()) {
            ((Function1) aLambdaS228S1100000_8.l1).invoke(list2.get(0));
        } else if (list != null && !list.isEmpty()) {
            ((Function1) aLambdaS228S1100000_8.l1).invoke(list.get(0));
        } else {
            ((Function1) aLambdaS228S1100000_8.l1).invoke(new C1294670jgc(EcVideoInfoStatus.FETCH_FAILED, aLambdaS228S1100000_8.s0));
        }
        return Unit.INSTANCE;
    }
}
