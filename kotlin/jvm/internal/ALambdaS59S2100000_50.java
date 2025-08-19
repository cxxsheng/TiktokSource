package kotlin.jvm.internal;

import X.C01JY;
import X.C1FZQ;
import X.C1FZR;
import X.C1FZS;
import X.C2306751FAw;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS59S2100000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S2100000_50 aLambdaS59S2100000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("ab1", aLambdaS59S2100000_50.s0);
        jSONObject.put("ab2", aLambdaS59S2100000_50.s1);
        jSONObject.put("btm", ((BtmModel) aLambdaS59S2100000_50.l2).getBtm());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S2100000_50 aLambdaS59S2100000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("ab1", aLambdaS59S2100000_50.s0);
        jSONObject.put("ab2", aLambdaS59S2100000_50.s1);
        jSONObject.put("btm", ((BtmModel) ((IBtmModel) aLambdaS59S2100000_50.l2)).getBtm());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS59S2100000_50 aLambdaS59S2100000_50, Object obj) {
        Map<String, C1FZS> mapLIZ;
        C1FZS c1fzs;
        List<C1FZQ> listLIZ;
        C1FZR c1fzr = (C1FZR) obj;
        Integer numLIZIZ = c1fzr.LIZIZ();
        Object obj2 = null;
        if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
            C01JY c01jyLIZ = c1fzr.LIZ();
            if (c01jyLIZ != null && (mapLIZ = c01jyLIZ.LIZ()) != null && (c1fzs = mapLIZ.get(aLambdaS59S2100000_50.s0)) != null && (listLIZ = c1fzs.LIZ()) != null) {
                String str = aLambdaS59S2100000_50.s1;
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C1FZQ) next).LIZJ(), str)) {
                        obj2 = next;
                        break;
                    }
                }
            }
            IMGrowthAsyncExtKt.LJ((CancellableContinuation) aLambdaS59S2100000_50.l2, obj2);
        } else {
            IMGrowthAsyncExtKt.LJ((CancellableContinuation) aLambdaS59S2100000_50.l2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS59S2100000_50 r17, java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS59S2100000_50.invoke$2(kotlin.jvm.internal.ALambdaS59S2100000_50, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S2100000_50(String str, String str2, IBtmModel iBtmModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = iBtmModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S2100000_50(CancellableContinuation cancellableContinuation, CancellableContinuation<? super C1FZQ> cancellableContinuation2, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = cancellableContinuation;
        this.s0 = cancellableContinuation2;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S2100000_50(C2306751FAw c2306751FAw, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2306751FAw;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S2100000_50(String str, String str2, BtmModel btmModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = btmModel;
    }
}
