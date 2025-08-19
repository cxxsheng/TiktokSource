package kotlin.jvm.internal;

import X.C0N4C;
import X.C0N7A;
import X.C0N7L;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.monitor.HybridRecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.apm.ApmAgent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ALambdaS106S0201000_14 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS106S0201000_14 aLambdaS106S0201000_14) {
        String componentId;
        ToolVO toolVO = (ToolVO) aLambdaS106S0201000_14.l0;
        if (toolVO == null || (componentId = toolVO.getComponentId()) == null) {
            componentId = "";
        }
        if (componentId.length() > 0 && !((C0N4C) aLambdaS106S0201000_14.l1).LIZIZ.contains(componentId)) {
            ((C0N4C) aLambdaS106S0201000_14.l1).LIZIZ.add(componentId);
            ((C0N4C) aLambdaS106S0201000_14.l1).LIZIZ(aLambdaS106S0201000_14.i2, (ToolVO) aLambdaS106S0201000_14.l0, ((C0N4C) aLambdaS106S0201000_14.l1).LIZ.b.LIZIZ.getGlobalProps());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS106S0201000_14 aLambdaS106S0201000_14) {
        String string;
        ECWindowViewModel eCWindowViewModel = (ECWindowViewModel) aLambdaS106S0201000_14.l1;
        Pair<String, String>[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("error_status", String.valueOf(aLambdaS106S0201000_14.i2));
        CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) aLambdaS106S0201000_14.l0;
        String string2 = null;
        if (commerceBaseResponse != null) {
            string = Integer.valueOf(commerceBaseResponse.getStatusCode()).toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("error_code", string);
        CommerceBaseResponse commerceBaseResponse2 = (CommerceBaseResponse) aLambdaS106S0201000_14.l0;
        if (commerceBaseResponse2 != null) {
            string2 = Integer.valueOf(commerceBaseResponse2.getStatusCode()).toString();
        }
        pairArr[2] = TuplesKt.to(MiPushMessage.KEY_DESC, string2);
        eCWindowViewModel.doEventAction("ec_window_failed", pairArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS106S0201000_14 aLambdaS106S0201000_14) {
        super/*androidx.recyclerview.widget.RecyclerView.OnScrollListener*/.onScrollStateChanged((RecyclerView) aLambdaS106S0201000_14.l0, aLambdaS106S0201000_14.i2);
        int i = aLambdaS106S0201000_14.i2;
        if (i != 0) {
            if (i == 1 || i == 2) {
                HybridRecyclerViewPerformanceMonitor hybridRecyclerViewPerformanceMonitor = (HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1;
                if (!hybridRecyclerViewPerformanceMonitor.b) {
                    C0N7L c0n7l = C0N7L.LIZ;
                    String value = hybridRecyclerViewPerformanceMonitor.a.LIZ;
                    c0n7l.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    ApmAgent.addPerfTag("e_commerce", value);
                    String str = ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).a.LIZ;
                    if (str.length() > 0) {
                        ApmAgent.addPerfTag("e_commerce", str);
                    }
                    C0N7A c0n7a = (C0N7A) ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).c.getValue();
                    c0n7a.LIZ = ((RecyclerView) aLambdaS106S0201000_14.l0).computeVerticalScrollOffset();
                    c0n7a.LIZLLL.start();
                    ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).b = true;
                }
            }
        } else {
            C0N7L c0n7l2 = C0N7L.LIZ;
            String value2 = ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).a.LIZ;
            c0n7l2.getClass();
            Intrinsics.checkNotNullParameter(value2, "value");
            ApmAgent.removePerfTag("e_commerce", value2);
            String str2 = ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).a.LIZ;
            if (str2.length() > 0) {
                ApmAgent.removePerfTag("e_commerce", str2);
            }
            C0N7A c0n7a2 = (C0N7A) ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).c.getValue();
            c0n7a2.LIZIZ = Math.abs(((RecyclerView) aLambdaS106S0201000_14.l0).computeVerticalScrollOffset() - c0n7a2.LIZ);
            c0n7a2.LIZLLL.stop();
            ((HybridRecyclerViewPerformanceMonitor) aLambdaS106S0201000_14.l1).b = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0201000_14(ToolVO toolVO, C0N4C c0n4c, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = toolVO;
        this.l1 = c0n4c;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0201000_14(ECWindowViewModel eCWindowViewModel, int i, CommerceBaseResponse commerceBaseResponse, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = eCWindowViewModel;
        this.i2 = i;
        this.l0 = commerceBaseResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0201000_14(HybridRecyclerViewPerformanceMonitor hybridRecyclerViewPerformanceMonitor, RecyclerView recyclerView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = hybridRecyclerViewPerformanceMonitor;
        this.l0 = recyclerView;
        this.i2 = i;
    }
}
