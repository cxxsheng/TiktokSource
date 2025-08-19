package kotlin.jvm.internal;

import X.C0N3M;
import X.C0OUA;
import X.C1365450lWm;
import X.C19871112iA;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveLayoutConfig;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS232S1100000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S1100000_14(ECMallFeedComponent eCMallFeedComponent, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = eCMallFeedComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S1100000_14(Map map, Map<String, AbsECLiveSkinBaseUIConfig> map2, String str) {
        super(2);
        this.$t = str;
        this.l1 = map;
        this.s0 = map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS232S1100000_14 aLambdaS232S1100000_14, Object obj, Object dto) {
        String originRes = (String) obj;
        Intrinsics.checkNotNullParameter(originRes, "originRes");
        Intrinsics.checkNotNullParameter(dto, "dto");
        C0N3M.LIZJ(new ALambdaS38S2200000_14((ECMallFeedComponent) aLambdaS232S1100000_14.l1, dto, originRes, aLambdaS232S1100000_14.s0, 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S1100000_14(String str, C0OUA c0oua, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0oua;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS232S1100000_14 aLambdaS232S1100000_14, Object obj, Object obj2) {
        JSONObject uiConfig = (JSONObject) obj;
        KClass elementConvertClass = (KClass) obj2;
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(elementConvertClass, "elementConvertClass");
        Object objFromJson = GsonProtectorUtils.fromJson(C19871112iA.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(uiConfig), (Class<Object>) JvmClassMappingKt.getJavaClass(elementConvertClass));
        if (!(objFromJson instanceof AbsECLiveSkinBaseUIConfig) || objFromJson == null) {
            return null;
        }
        ((Map) aLambdaS232S1100000_14.l1).put(aLambdaS232S1100000_14.s0, objFromJson);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS232S1100000_14 aLambdaS232S1100000_14, Object obj, Object obj2) {
        JSONObject layoutConfig = (JSONObject) obj;
        Class convertClass = (Class) obj2;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(convertClass, "convertClass");
        ECLiveLayoutConfig eCLiveLayoutConfig = (ECLiveLayoutConfig) GsonProtectorUtils.fromJson(C19871112iA.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(layoutConfig), convertClass);
        if (eCLiveLayoutConfig != null) {
            ((Map) aLambdaS232S1100000_14.l1).put(aLambdaS232S1100000_14.s0, eCLiveLayoutConfig);
            return eCLiveLayoutConfig;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS232S1100000_14 aLambdaS232S1100000_14, Object obj, Object obj2) {
        IStrategyService strategyService;
        final View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (aLambdaS232S1100000_14.s0 == null) {
            onAnimEnd.invoke();
        } else {
            final C0OUA c0oua = (C0OUA) aLambdaS232S1100000_14.l1;
            if (c0oua.LIZIZ == 0) {
                Runnable runnable = new Runnable() { // from class: X.0OWv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c0oua.LIZIZ()) {
                            onAnimEnd.invoke();
                        } else {
                            C1365450lWm.LIZ(view, c0oua.LIZLLL, onAnimEnd);
                        }
                    }
                };
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
                    strategyService.getDecision("ecom_disable_explain_card_anim", -1, new ALambdaS92S0400000_14(onAnimEnd, (Function0<Unit>) aLambdaS232S1100000_14.l1, (C0OUA) view, (View) runnable, (Runnable) 5), new ALambdaS845S0100000_14(runnable, 194));
                } else {
                    runnable.run();
                }
            } else {
                C1365450lWm.LIZIZ(view, onAnimEnd);
            }
        }
        return Unit.INSTANCE;
    }
}
