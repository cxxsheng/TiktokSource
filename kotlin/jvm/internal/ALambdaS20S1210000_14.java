package kotlin.jvm.internal;

import X.C5643021u;
import X.C595080NFn;
import X.C595100NFp;
import X.C603620NfB;
import X.C603900Nfd;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS20S1210000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1210000_14 aLambdaS20S1210000_14) {
        String str;
        TabHybridComponent tabHybridComponent = (TabHybridComponent) aLambdaS20S1210000_14.l2;
        boolean z = aLambdaS20S1210000_14.z3;
        C603900Nfd c603900NfdLJFF = tabHybridComponent.LJFF();
        if (c603900NfdLJFF != null) {
            if (z) {
                str = "net_end";
            } else if (tabHybridComponent.LIZLLL) {
                str = "load_success";
            } else {
                str = "runtime_ready";
            }
            c603900NfdLJFF.LJ = str;
        }
        ((LynxView) aLambdaS20S1210000_14.l1).updateData(TemplateData.fromString(aLambdaS20S1210000_14.s0));
        C603620NfB c603620NfB = ((TabHybridComponent) aLambdaS20S1210000_14.l2).LIZ.h;
        if (c603620NfB != null) {
            c603620NfB.LIZJ("t_tab_update_end_time", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1210000_14 aLambdaS20S1210000_14) throws JSONException {
        Map map = (Map) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS20S1210000_14.l2).LIZ).get(aLambdaS20S1210000_14.s0);
        if (map != null) {
            JSONObject jSONObject = (JSONObject) aLambdaS20S1210000_14.l1;
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
        }
        ((JSONObject) aLambdaS20S1210000_14.l1).putOpt("is_success", Integer.valueOf(aLambdaS20S1210000_14.z3 ? 1 : 0));
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_delivery", (JSONObject) aLambdaS20S1210000_14.l1, "com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor", "com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor$reportDeliveryEvent$1", "invoke", "()V", "0");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C595100NFp.LIZIZ, "report ec_mall_delivery, isSuccess = " + aLambdaS20S1210000_14.z3 + ", json = " + ((JSONObject) aLambdaS20S1210000_14.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S1210000_14 aLambdaS20S1210000_14) {
        String str;
        TabHybridComponent tabHybridComponent = (TabHybridComponent) aLambdaS20S1210000_14.l2;
        boolean z = aLambdaS20S1210000_14.z3;
        C603900Nfd c603900NfdLJFF = tabHybridComponent.LJFF();
        if (c603900NfdLJFF != null) {
            if (z) {
                str = "net_end";
            } else if (tabHybridComponent.LIZLLL) {
                str = "load_success";
            } else {
                str = "runtime_ready";
            }
            c603900NfdLJFF.LJ = str;
        }
        ((LynxView) aLambdaS20S1210000_14.l1).updateData(MapsKt__MapsKt.mapOf(TuplesKt.to("na_prefetch_inject_raw", new JSONObject(aLambdaS20S1210000_14.s0)), TuplesKt.to("na_prefetch_inject_info", ((TabHybridComponent) aLambdaS20S1210000_14.l2).LIZJ())));
        C603620NfB c603620NfB = ((TabHybridComponent) aLambdaS20S1210000_14.l2).LIZ.h;
        if (c603620NfB != null) {
            c603620NfB.LIZJ("t_tab_update_end_time", null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1210000_14 aLambdaS20S1210000_14) throws JSONException {
        int iIntValue;
        Map linkedHashMap = (Map) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS20S1210000_14.l2).LIZIZ).get(aLambdaS20S1210000_14.s0);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            MallDeliveryMonitor mallDeliveryMonitor = (MallDeliveryMonitor) aLambdaS20S1210000_14.l2;
            mallDeliveryMonitor.LIZIZ.put(aLambdaS20S1210000_14.s0, linkedHashMap);
        }
        linkedHashMap.put("delivery_end_time", Long.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("is_success", Integer.valueOf(aLambdaS20S1210000_14.z3 ? 1 : 0));
        Integer num = (Integer) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS20S1210000_14.l2).LIZLLL).get(aLambdaS20S1210000_14.s0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("is_success_when_leave_mall", Integer.valueOf(iIntValue));
        JSONObject jSONObject = new JSONObject();
        MallDeliveryMonitor mallDeliveryMonitor2 = (MallDeliveryMonitor) aLambdaS20S1210000_14.l2;
        String str = aLambdaS20S1210000_14.s0;
        Map map = (Map) aLambdaS20S1210000_14.l1;
        mallDeliveryMonitor2.getClass();
        C5643021u.LIZIZ(new ALambdaS38S2200000_14(jSONObject, str, (String) null, mallDeliveryMonitor2, 3));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    linkedHashMap.put(key, value);
                }
            }
        }
        ((MallDeliveryMonitor) aLambdaS20S1210000_14.l2).LJIIIIZZ(new C595080NFn("delivery_end", aLambdaS20S1210000_14.s0));
        MallDeliveryMonitor mallDeliveryMonitor3 = (MallDeliveryMonitor) aLambdaS20S1210000_14.l2;
        String str2 = aLambdaS20S1210000_14.s0;
        boolean z = aLambdaS20S1210000_14.z3;
        mallDeliveryMonitor3.getClass();
        C5643021u.LIZIZ(new ALambdaS20S1210000_14(mallDeliveryMonitor3, str2, jSONObject, z, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1210000_14(TabHybridComponent tabHybridComponent, boolean z, LynxView lynxView, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = tabHybridComponent;
        this.z3 = z;
        this.l1 = lynxView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1210000_14(MallDeliveryMonitor mallDeliveryMonitor, String str, JSONObject jSONObject, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = mallDeliveryMonitor;
        this.s0 = str;
        this.l1 = jSONObject;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S1210000_14(MallDeliveryMonitor mallDeliveryMonitor, MallDeliveryMonitor mallDeliveryMonitor2, String str, boolean z, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l2 = mallDeliveryMonitor;
        this.s0 = mallDeliveryMonitor2;
        this.z3 = str;
        this.l1 = z;
    }
}
