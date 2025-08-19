package kotlin.jvm.internal;

import X.C1430550nDm;
import X.C1430570nDo;
import X.C1475110oNe;
import X.C1475130oNg;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.broadcast.api.interacttools.InteractToolStatus;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.android.live.broadcast.service.InteractPluginService;
import com.bytedance.android.live.broadcast.widget.InteractPluginWidget;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ALambdaS43S2200000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S2200000_30 aLambdaS43S2200000_30) throws JSONException {
        C1475110oNe c1475110oNe = (C1475110oNe) aLambdaS43S2200000_30.l3;
        ALambdaS43S2200000_30 aLambdaS43S2200000_302 = new ALambdaS43S2200000_30(c1475110oNe, (C1475130oNg) aLambdaS43S2200000_30.l2, aLambdaS43S2200000_30.s0, aLambdaS43S2200000_30.s1, 1);
        if (c1475110oNe.h.LIZJ()) {
            c1475110oNe.LJIILIIL(OpenApiErrorInfo.NET_REQUEST_CONCURRENCY_EXCEED_LIMIT, null);
        } else {
            aLambdaS43S2200000_302.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S2200000_30 aLambdaS43S2200000_30) {
        MiniAppPluginContext miniAppPluginContextLg;
        InteractPluginWidget interactPluginWidget = ((InteractPluginService) aLambdaS43S2200000_30.l3).interactToolsPluginWidget;
        if (interactPluginWidget != null && (miniAppPluginContextLg = interactPluginWidget.Lg()) != null) {
            miniAppPluginContextLg.h = (Map) aLambdaS43S2200000_30.l2;
        }
        if (QrCodeConfigHelper.LIZIZ(aLambdaS43S2200000_30.s1) && QrCodeConfigHelper.LIZIZ(aLambdaS43S2200000_30.s0)) {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            String str = aLambdaS43S2200000_30.s1;
            Intrinsics.checkNotNull(str);
            rxBusLIZJ.LIZ(new C1430550nDm(new C1430570nDo(str, aLambdaS43S2200000_30.s0), InteractToolStatus.START));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S2200000_30 aLambdaS43S2200000_30) {
        C1475110oNe c1475110oNe = (C1475110oNe) aLambdaS43S2200000_30.l3;
        C1475130oNg c1475130oNg = (C1475130oNg) aLambdaS43S2200000_30.l2;
        String str = aLambdaS43S2200000_30.s0;
        String str2 = aLambdaS43S2200000_30.s1;
        c1475110oNe.getClass();
        Disposable disposableSubscribe = Single.just(c1475130oNg).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS24S2200000_30(c1475130oNg, c1475110oNe, str, str2, 0), 15)).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(113), 282), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1475110oNe, 573), 282));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        c1475110oNe.LJIIIIZZ(disposableSubscribe);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S2200000_30(C1475110oNe c1475110oNe, C1475130oNg c1475130oNg, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = c1475110oNe;
        this.l2 = c1475130oNg;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S2200000_30(InteractPluginService interactPluginService, InteractPluginService interactPluginService2, Map<String, String> map, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l3 = interactPluginService;
        this.l2 = interactPluginService2;
        this.s1 = map;
        this.s0 = str;
    }
}
