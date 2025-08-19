package kotlin.jvm.internal;

import X.AbstractC2285991ETa;
import X.C1EGP;
import X.C1EGT;
import X.C1ETU;
import X.C1ETX;
import com.bytedance.android.blender.base.core.reload.BlenderReloadUtil;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS123S0400000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS123S0400000_49 aLambdaS123S0400000_49, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1ETU.al1((C1ETX) aLambdaS123S0400000_49.l2, (C1ETU) aLambdaS123S0400000_49.l3, (C1ETX) aLambdaS123S0400000_49.l0, (AbstractC2285991ETa) aLambdaS123S0400000_49.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS123S0400000_49 aLambdaS123S0400000_49, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || baseResponse.status_code != 0) {
            C1ETU.al1((C1ETX) aLambdaS123S0400000_49.l2, (C1ETU) aLambdaS123S0400000_49.l3, (C1ETX) aLambdaS123S0400000_49.l0, (AbstractC2285991ETa) aLambdaS123S0400000_49.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS123S0400000_49 aLambdaS123S0400000_49, Object obj) {
        ((Map) aLambdaS123S0400000_49.l3).putAll(BlenderReloadUtil.LIZ((Pair) obj, null, (C1EGT) aLambdaS123S0400000_49.l2, (C1EGP) aLambdaS123S0400000_49.l0));
        ((Function1) aLambdaS123S0400000_49.l1).invoke((Map) aLambdaS123S0400000_49.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS123S0400000_49 aLambdaS123S0400000_49, Object obj) {
        ((Map) aLambdaS123S0400000_49.l3).putAll(BlenderReloadUtil.LIZ(null, (Throwable) obj, (C1EGT) aLambdaS123S0400000_49.l2, (C1EGP) aLambdaS123S0400000_49.l0));
        ((Function1) aLambdaS123S0400000_49.l1).invoke((Map) aLambdaS123S0400000_49.l3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S0400000_49(C1ETX c1etx, C1ETU c1etu, C1ETX c1etx2, AbstractC2285991ETa abstractC2285991ETa, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1etx;
        this.l3 = c1etu;
        this.l0 = c1etx2;
        this.l1 = abstractC2285991ETa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S0400000_49(C1EGT c1egt, C1EGT c1egt2, C1EGP c1egp, Map<String, Object> map, Function1<? super Map<String, ? extends Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c1egt;
        this.l0 = c1egt2;
        this.l3 = c1egp;
        this.l1 = map;
    }
}
