package kotlin.jvm.internal;

import X.C03RQ;
import X.C1697090u9g;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SequenceItemProviderWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS133S1200000_1 extends Lambda implements Function0 {
    public final int $t;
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        C1697090u9g.LJIILJJIL("", aLambdaS133S1200000_1.s0, (Map) aLambdaS133S1200000_1.l2, (Aweme) aLambdaS133S1200000_1.l1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        DuxToastV2.INSTANCE.LJFF((FragmentActivity) aLambdaS133S1200000_1.l1, new DuxToastContent.DuxToastTextContent(aLambdaS133S1200000_1.s0), null, (DuxToastLocation) aLambdaS133S1200000_1.l2, 3000, false, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS133S1200000_1.l1, aLambdaS133S1200000_1.s0, null, (BitmapDrawable) aLambdaS133S1200000_1.l2, 0, false, null, false, 244, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        return ((SequenceItemProviderWrapper) aLambdaS133S1200000_1.l2).LIZ.LIZIZ((Aweme) aLambdaS133S1200000_1.l1, aLambdaS133S1200000_1.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        ((C03RQ) aLambdaS133S1200000_1.l2).LJ.put(aLambdaS133S1200000_1.s0, (JSONObject) aLambdaS133S1200000_1.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        Map map = (Map) ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS133S1200000_1.l2).LIZIZ).get(aLambdaS133S1200000_1.s0);
        if (map != null) {
            for (Map.Entry entry : ((Map) aLambdaS133S1200000_1.l1).entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    map.put(entry.getKey(), value);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S1200000_1 aLambdaS133S1200000_1) {
        if (!((Map) aLambdaS133S1200000_1.l1).isEmpty()) {
            Object linkedHashMap = ((LinkedHashMap) ((MallDeliveryMonitor) aLambdaS133S1200000_1.l2).LIZIZ).get(aLambdaS133S1200000_1.s0);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                ((MallDeliveryMonitor) aLambdaS133S1200000_1.l2).LIZIZ.put(aLambdaS133S1200000_1.s0, linkedHashMap);
            }
            for (Map.Entry entry : ((Map) aLambdaS133S1200000_1.l1).entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    ((Map) linkedHashMap).put(entry.getKey(), value);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1200000_1(Context context, String str, BitmapDrawable bitmapDrawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = bitmapDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1200000_1(SequenceItemProviderWrapper sequenceItemProviderWrapper, String str, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = sequenceItemProviderWrapper;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S1200000_1(Map map, Map<String, ? extends Object> map2, MallDeliveryMonitor mallDeliveryMonitor, String str) {
        super(0);
        this.$t = str;
        this.l1 = map;
        this.l2 = map2;
        this.s0 = mallDeliveryMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S1200000_1(String str, String str2, Map<String, String> map, Aweme aweme) {
        super(0);
        this.$t = aweme;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1200000_1(C03RQ c03rq, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = c03rq;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1200000_1(FragmentActivity fragmentActivity, String str, DuxToastLocation duxToastLocation, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.s0 = str;
        this.l2 = duxToastLocation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S1200000_1(MallDeliveryMonitor mallDeliveryMonitor, MallDeliveryMonitor mallDeliveryMonitor2, String str, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l2 = mallDeliveryMonitor;
        this.s0 = mallDeliveryMonitor2;
        this.l1 = str;
    }
}
