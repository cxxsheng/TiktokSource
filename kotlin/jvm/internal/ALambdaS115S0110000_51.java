package kotlin.jvm.internal;

import X.C2347831Goc;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp.WebpAnimatedWidget;
import com.bytedance.scene.Scene;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS115S0110000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S0110000_51 aLambdaS115S0110000_51, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS115S0110000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            cartCardLinkedAnimController.LJIIIIZZ(iIntValue, aLambdaS115S0110000_51.z1, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S0110000_51 aLambdaS115S0110000_51, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS115S0110000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            cartCardLinkedAnimController.LJIIIIZZ(iIntValue, aLambdaS115S0110000_51.z1, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S0110000_51 aLambdaS115S0110000_51, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS115S0110000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            cartCardLinkedAnimController.LJIIIIZZ(iIntValue, aLambdaS115S0110000_51.z1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS115S0110000_51 aLambdaS115S0110000_51, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS115S0110000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            cartCardLinkedAnimController.LJIIIIZZ(iIntValue, aLambdaS115S0110000_51.z1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS115S0110000_51 aLambdaS115S0110000_51, Object obj) {
        IECMonitorService monitor = (IECMonitorService) obj;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        monitor.customErrorMonitor("event_mall_lynx_template_loaded", MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, ((C2347831Goc) aLambdaS115S0110000_51.l0).LIZ), TuplesKt.to("url", ((C2347831Goc) aLambdaS115S0110000_51.l0).LIZIZ), TuplesKt.to("isOffline", String.valueOf(aLambdaS115S0110000_51.z1))));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0110000_51(C2347831Goc c2347831Goc, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2347831Goc;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0110000_51(WebpAnimatedWidget webpAnimatedWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = webpAnimatedWidget;
        this.z1 = z;
    }
}
