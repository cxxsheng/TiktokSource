package kotlin.jvm.internal;

import X.C589660Mxl;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS17S1200100_14 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1200100_14 aLambdaS17S1200100_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridMainApiPreferredCallback#onResult()@");
        sb.append(((C589660Mxl) aLambdaS17S1200100_14.l2).hashCode());
        sb.append(", apiKey = ");
        sb.append(aLambdaS17S1200100_14.s0);
        sb.append(", timestamp = ");
        sb.append(aLambdaS17S1200100_14.j3);
        sb.append(", dispatch Callback#onResult(), requestVO = ");
        sb.append((ECHybridNetworkVO) aLambdaS17S1200100_14.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1200100_14 aLambdaS17S1200100_14) {
        LinkedHashMap linkedHashMap;
        ECWindowViewModel eCWindowViewModel = (ECWindowViewModel) aLambdaS17S1200100_14.l2;
        Map map = (Map) aLambdaS17S1200100_14.l1;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), ECHybridGsonUtilKt.toJSONString(entry.getValue()));
            }
        } else {
            linkedHashMap = null;
        }
        eCWindowViewModel.doEventAction("ec_shop_float_info", linkedHashMap, TuplesKt.to("window_open_time", String.valueOf(aLambdaS17S1200100_14.j3)), TuplesKt.to("schema", aLambdaS17S1200100_14.s0), TuplesKt.to("error_code", "0"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1200100_14(C589660Mxl c589660Mxl, String str, long j, ECHybridNetworkVO eCHybridNetworkVO, int i) {
        super(0);
        this.$t = i;
        this.l2 = c589660Mxl;
        this.s0 = str;
        this.j3 = j;
        this.l1 = eCHybridNetworkVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS17S1200100_14) (LINE:84082697) kotlin.jvm.internal.ALambdaS17S1200100_14.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS17S1200100_14(ECWindowViewModel eCWindowViewModel, ECWindowViewModel eCWindowViewModel2, Map<String, Object> map, long j, String str) {
        String str2;
        super(0);
        this.$t = str;
        this.l2 = eCWindowViewModel;
        this.l1 = eCWindowViewModel2;
        this.j3 = map;
        this.s0 = str2;
    }
}
