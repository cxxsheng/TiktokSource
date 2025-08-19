package kotlin.jvm.internal;

import X.C2302161Ex9;
import X.C2302241ExH;
import X.C2323661Fqj;
import X.C2323721Fqp;
import X.C2323751Fqs;
import X.InterfaceC1101290eei;
import com.bytedance.android.livesdk.dslservice.slice.SliceViewUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.baseecom.models.ExprResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class ALambdaS28S1201000_50 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S1201000_50 aLambdaS28S1201000_50, Object obj) {
        C2323721Fqp it = (C2323721Fqp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2323661Fqj.LIZLLL.LIZLLL(new ALambdaS903S0100000_19((C2323751Fqs) aLambdaS28S1201000_50.l2, 35));
        SliceViewUtilsKt.LIZ(it.LIZJ, aLambdaS28S1201000_50.s0, (Map) aLambdaS28S1201000_50.l1, aLambdaS28S1201000_50.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S1201000_50 aLambdaS28S1201000_50, Object obj) {
        TipSugResponse response = (TipSugResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!((SystemMsgMiddleware) aLambdaS28S1201000_50.l2).LJFF(response, aLambdaS28S1201000_50.s0, aLambdaS28S1201000_50.i3, false, (Function1) aLambdaS28S1201000_50.l1)) {
            ((SystemMsgMiddleware) aLambdaS28S1201000_50.l2).LIZJ(aLambdaS28S1201000_50.i3, (Function1) aLambdaS28S1201000_50.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S1201000_50 aLambdaS28S1201000_50, Object obj) {
        ((C2302161Ex9) obj).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expr hash:");
        sb.append(aLambdaS28S1201000_50.s0.hashCode());
        sb.append(" response:");
        sb.append((ExprResponse) aLambdaS28S1201000_50.l1);
        sb.append(" cost:");
        long j = 1000;
        sb.append(((C2302241ExH) aLambdaS28S1201000_50.l2).LIZJ / j);
        sb.append("  identity_cost:");
        ((C2302241ExH) aLambdaS28S1201000_50.l2).getClass();
        sb.append(0 / j);
        sb.append(" isFromCache:");
        sb.append(aLambdaS28S1201000_50.i3);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S1201000_50(String str, String str2, Map<String, ? extends Object> map, int i, C2323751Fqs c2323751Fqs) {
        super(1);
        this.$t = c2323751Fqs;
        this.s0 = str;
        this.l1 = str2;
        this.i3 = map;
        this.l2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S1201000_50(SystemMsgMiddleware systemMsgMiddleware, SystemMsgMiddleware systemMsgMiddleware2, String str, int i, Function1<? super InterfaceC1101290eei, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = systemMsgMiddleware;
        this.s0 = systemMsgMiddleware2;
        this.i3 = str;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1201000_50(String str, ExprResponse exprResponse, C2302241ExH c2302241ExH, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = exprResponse;
        this.l2 = c2302241ExH;
        this.i3 = i;
    }
}
