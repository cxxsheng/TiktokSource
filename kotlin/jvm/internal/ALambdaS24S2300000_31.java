package kotlin.jvm.internal;

import X.C1022980ccP;
import X.C1022990ccQ;
import X.C1501890p4q;
import X.C1501910p4s;
import X.C1526890pjA;
import X.C1528640plz;
import X.C1529640pnb;
import X.C167H;
import X.C16MT;
import X.C16PI;
import X.C16PJ;
import X.C16PK;
import X.C16VJ;
import X.C16VK;
import X.C966860b9t;
import X.C966870b9u;
import X.InterfaceC1492840oqF;
import X.InterfaceC20802916Lw;
import android.net.Uri;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.trade.goods.collectguide.GuideFrequencyHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS24S2300000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S2300000_31 aLambdaS24S2300000_31) {
        Forest forest = (Forest) aLambdaS24S2300000_31.l3;
        String str = aLambdaS24S2300000_31.s1;
        RequestOperation requestOperationFetchResourceAsync = forest.fetchResourceAsync(str, ((C1526890pjA) aLambdaS24S2300000_31.l4).LIZLLL, new ALambdaS46S2100000_31(aLambdaS24S2300000_31.s0, str, (String) aLambdaS24S2300000_31.l2, (Function1<? super Response, Unit>) 0));
        if (requestOperationFetchResourceAsync != null) {
            String str2 = aLambdaS24S2300000_31.s0;
            ForestLoader.LIZ.LIZJ(aLambdaS24S2300000_31.s1, requestOperationFetchResourceAsync, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S2300000_31 aLambdaS24S2300000_31) {
        Forest forest = (Forest) aLambdaS24S2300000_31.l3;
        String str = aLambdaS24S2300000_31.s1;
        RequestOperation requestOperationFetchAsyncWithProcessor = forest.fetchAsyncWithProcessor(str, (C1528640plz) aLambdaS24S2300000_31.l4, new ALambdaS46S2100000_31(aLambdaS24S2300000_31.s0, str, (String) aLambdaS24S2300000_31.l2, (Function1<? super Response, Unit>) 1));
        if (requestOperationFetchAsyncWithProcessor != null) {
            String str2 = aLambdaS24S2300000_31.s0;
            ForestLoader.LIZ.LIZJ(aLambdaS24S2300000_31.s1, requestOperationFetchAsyncWithProcessor, str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S2300000_31 aLambdaS24S2300000_31) {
        String string;
        JSONObject jSONObjectLIZJ;
        List<String> listLJJJJLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1022990ccQ.LIZJ("product_id", aLambdaS24S2300000_31.s0, linkedHashMap);
        C1022990ccQ.LIZJ("project_enter_id", aLambdaS24S2300000_31.s1, linkedHashMap);
        C1022990ccQ.LIZJ("source_id", (String) ((Pair) aLambdaS24S2300000_31.l3).getFirst(), linkedHashMap);
        Integer num = (Integer) ((Pair) aLambdaS24S2300000_31.l3).getSecond();
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1022990ccQ.LIZJ("source_type", string, linkedHashMap);
        C1022990ccQ.LIZJ("from_poi_id", ((Uri) aLambdaS24S2300000_31.l4).getQueryParameter("poi_id"), linkedHashMap);
        C1022990ccQ.LIZJ("order_id", ((Uri) aLambdaS24S2300000_31.l4).getQueryParameter("order_id"), linkedHashMap);
        C1022990ccQ.LIZJ("collect_new_user_guide", String.valueOf(C1501890p4q.LIZ()), linkedHashMap);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        linkedHashMap.putAll(((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZIZ());
        if (!C16PK.LIZJ() && C966860b9t.LIZ()) {
            C16VJ.LIZ(aLambdaS24S2300000_31.s1, linkedHashMap);
        }
        String queryParameter = ((Uri) aLambdaS24S2300000_31.l4).getQueryParameter("trace_session_id");
        if (queryParameter != null) {
            jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(queryParameter);
        } else {
            jSONObjectLIZJ = null;
        }
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (listLJJJJLL = c16pi.LJJJJLL()) == null) {
            listLJJJJLL = C16PK.LIZIZ;
        }
        Uri uri = (Uri) aLambdaS24S2300000_31.l4;
        for (String str : listLJJJJLL) {
            String queryParameter2 = uri.getQueryParameter(str);
            if (queryParameter2 == null) {
                if (jSONObjectLIZJ != null) {
                    queryParameter2 = jSONObjectLIZJ.optString(str);
                } else {
                    queryParameter2 = null;
                }
            }
            C1022990ccQ.LIZJ(str, queryParameter2, linkedHashMap);
        }
        ((Ref.ObjectRef) aLambdaS24S2300000_31.l2).element = HostServiceUtilsKt.LJJIJLIJ().LJIIJJI((Uri) aLambdaS24S2300000_31.l4);
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S2300000_31 aLambdaS24S2300000_31) {
        String string;
        JSONObject jSONObjectLJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1022980ccP.LIZIZ("product_id", aLambdaS24S2300000_31.s0, linkedHashMap);
        C1022980ccP.LIZIZ("project_enter_id", aLambdaS24S2300000_31.s1, linkedHashMap);
        C1022980ccP.LIZIZ("source_id", (String) ((Pair) aLambdaS24S2300000_31.l3).getFirst(), linkedHashMap);
        Integer num = (Integer) ((Pair) aLambdaS24S2300000_31.l3).getSecond();
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1022980ccP.LIZIZ("source_type", string, linkedHashMap);
        C1022980ccP.LIZIZ("from_poi_id", ((Uri) aLambdaS24S2300000_31.l4).getQueryParameter("poi_id"), linkedHashMap);
        C1022980ccP.LIZIZ("order_id", ((Uri) aLambdaS24S2300000_31.l4).getQueryParameter("order_id"), linkedHashMap);
        Lazy<InterfaceC20802916Lw> lazy = GuideFrequencyHelper.LIZ;
        C1022980ccP.LIZIZ("collect_new_user_guide", String.valueOf(C1501910p4s.LIZ()), linkedHashMap);
        if (!C16PJ.LIZJ() && C966870b9u.LIZ()) {
            C16VK.LIZ(aLambdaS24S2300000_31.s1, linkedHashMap);
        }
        String queryParameter = ((Uri) aLambdaS24S2300000_31.l4).getQueryParameter("trace_session_id");
        if (queryParameter != null) {
            jSONObjectLJ = C167H.LJ(queryParameter);
        } else {
            jSONObjectLJ = null;
        }
        List<String> listLJIIIIZZ = C16PJ.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            Uri uri = (Uri) aLambdaS24S2300000_31.l4;
            for (String str : listLJIIIIZZ) {
                String queryParameter2 = uri.getQueryParameter(str);
                if (queryParameter2 == null) {
                    if (jSONObjectLJ != null) {
                        queryParameter2 = jSONObjectLJ.optString(str);
                    } else {
                        queryParameter2 = null;
                    }
                }
                C1022980ccP.LIZIZ(str, queryParameter2, linkedHashMap);
            }
        }
        ((Ref.ObjectRef) aLambdaS24S2300000_31.l2).element = C16MT.LIZIZ((Uri) aLambdaS24S2300000_31.l4);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S2300000_31(Forest forest, Forest forest2, String str, C1526890pjA c1526890pjA, String str2, Function1<? super Response, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = forest;
        this.s1 = forest2;
        this.l4 = str;
        this.s0 = c1526890pjA;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S2300000_31(String str, String str2, String str3, Pair<String, Integer> pair, Uri uri, Ref.ObjectRef<Map<String, String>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = str3;
        this.l4 = pair;
        this.l2 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S2300000_31(Forest forest, Forest forest2, String str, C1528640plz<Object> c1528640plz, String str2, Function1<? super C1529640pnb<Object>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = forest;
        this.s1 = forest2;
        this.l4 = str;
        this.s0 = c1528640plz;
        this.l2 = str2;
    }
}
