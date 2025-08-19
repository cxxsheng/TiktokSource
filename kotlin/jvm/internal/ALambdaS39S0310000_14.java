package kotlin.jvm.internal;

import X.C603900Nfd;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS39S0310000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0310000_14 aLambdaS39S0310000_14) {
        String str;
        ((TabKitHybridTabFragment) aLambdaS39S0310000_14.l2).getClass();
        TabKitHybridTabFragment.EV().i("prefetch success, update data");
        TabKitHybridTabFragment tabKitHybridTabFragment = (TabKitHybridTabFragment) aLambdaS39S0310000_14.l2;
        boolean z = aLambdaS39S0310000_14.z3;
        C603900Nfd c603900NfdZV = tabKitHybridTabFragment.zV();
        if (c603900NfdZV != null) {
            if (z) {
                str = "net_end";
            } else if (tabKitHybridTabFragment.q) {
                str = "load_success";
            } else {
                str = "runtime_ready";
            }
            c603900NfdZV.LJ = str;
        }
        ((LynxView) aLambdaS39S0310000_14.l0).updateData((TemplateData) aLambdaS39S0310000_14.l1);
        ((TabKitHybridTabFragment) aLambdaS39S0310000_14.l2).JV("t_tab_update_end_time", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0310000_14 aLambdaS39S0310000_14) {
        String str;
        ((TabKitHybridTabFragment) aLambdaS39S0310000_14.l2).getClass();
        TabKitHybridTabFragment.EV().i("prefetch success, update data");
        TabKitHybridTabFragment tabKitHybridTabFragment = (TabKitHybridTabFragment) aLambdaS39S0310000_14.l2;
        boolean z = aLambdaS39S0310000_14.z3;
        C603900Nfd c603900NfdZV = tabKitHybridTabFragment.zV();
        if (c603900NfdZV != null) {
            if (z) {
                str = "net_end";
            } else if (tabKitHybridTabFragment.q) {
                str = "load_success";
            } else {
                str = "runtime_ready";
            }
            c603900NfdZV.LJ = str;
        }
        ((LynxView) aLambdaS39S0310000_14.l0).updateData(MapsKt__MapsKt.mapOf(TuplesKt.to("na_prefetch_inject_raw", (JSONObject) aLambdaS39S0310000_14.l1), TuplesKt.to("na_prefetch_inject_info", ((TabKitHybridTabFragment) aLambdaS39S0310000_14.l2).GV())));
        ((TabKitHybridTabFragment) aLambdaS39S0310000_14.l2).JV("t_tab_update_end_time", null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0310000_14(TabKitHybridTabFragment tabKitHybridTabFragment, boolean z, LynxView lynxView, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = tabKitHybridTabFragment;
        this.z3 = z;
        this.l0 = lynxView;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0310000_14(TabKitHybridTabFragment tabKitHybridTabFragment, boolean z, LynxView lynxView, TemplateData templateData, int i) {
        super(0);
        this.$t = i;
        this.l2 = tabKitHybridTabFragment;
        this.z3 = z;
        this.l0 = lynxView;
        this.l1 = templateData;
    }
}
