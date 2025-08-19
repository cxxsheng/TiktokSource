package kotlin.jvm.internal;

import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes43.dex */
public class AFLambdaS499S0000000_47 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(3);
    public final int $t;

    public static AFLambdaS499S0000000_47 get$arr$(int i) {
        AFLambdaS499S0000000_47 aFLambdaS499S0000000_47 = (AFLambdaS499S0000000_47) arr$.get(i);
        if (aFLambdaS499S0000000_47 != null) {
            return aFLambdaS499S0000000_47;
        }
        arr$.compareAndSet(i, null, new AFLambdaS499S0000000_47(i));
        return (AFLambdaS499S0000000_47) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS499S0000000_47(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS499S0000000_47 aFLambdaS499S0000000_47, Object obj, Object obj2, Object obj3) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS499S0000000_47 aFLambdaS499S0000000_47, Object obj, Object obj2, Object obj3) {
        boolean z;
        IDragonLine iDragonLine = (IDragonLine) obj;
        ((Number) obj2).floatValue();
        ((Number) obj3).floatValue();
        if ((iDragonLine instanceof AbsMarkingLine) && ((AbsMarkingLine) iDragonLine).isValidTextLine()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS499S0000000_47 aFLambdaS499S0000000_47, Object obj, Object obj2, Object obj3) {
        BaseResponse resp1 = (BaseResponse) obj;
        BaseResponse resp2 = (BaseResponse) obj2;
        BaseResponse resp3 = (BaseResponse) obj3;
        Intrinsics.checkNotNullParameter(resp1, "resp1");
        Intrinsics.checkNotNullParameter(resp2, "resp2");
        Intrinsics.checkNotNullParameter(resp3, "resp3");
        if (resp1.status_code == 0 && resp2.status_code == 0 && resp3.status_code == 0) {
            return new BaseResponse();
        }
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.status_code = -1;
        return baseResponse;
    }
}
