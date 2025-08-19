package kotlin.jvm.internal;

import X.C1595140rVF;
import X.C1595300rVV;
import X.C1635570sYS;
import X.C1637570sbg;
import X.C267290ASu;
import X.C945080aal;
import X.InterfaceC1595400rVf;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.livesdk.livecommerce.view.countdown.ScreenshotCountDownDialog;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS60S0500000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0500000_32 aLambdaS60S0500000_32) {
        DialogFragment dialogFragmentLJJJJL = ((FlashController) aLambdaS60S0500000_32.l4).LJJJJL((Context) aLambdaS60S0500000_32.l2, (Bundle) aLambdaS60S0500000_32.l0, (Long) aLambdaS60S0500000_32.l3);
        Function1 function1 = (Function1) aLambdaS60S0500000_32.l1;
        if (function1 != null) {
            function1.invoke(dialogFragmentLJJJJL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0500000_32 aLambdaS60S0500000_32) {
        C1635570sYS c1635570sYS = ScreenshotCountDownDialog.Companion;
        Context context = (Context) aLambdaS60S0500000_32.l2;
        ALambdaS60S0500000_32 aLambdaS60S0500000_322 = new ALambdaS60S0500000_32((FlashController) aLambdaS60S0500000_32.l4, (FlashController) context, (Context) aLambdaS60S0500000_32.l0, (Bundle) aLambdaS60S0500000_32.l3, (Long) aLambdaS60S0500000_32.l1, (Function1<? super DialogFragment, Unit>) 1);
        c1635570sYS.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ScreenshotCountDownDialog screenshotCountDownDialog = new ScreenshotCountDownDialog(context);
        screenshotCountDownDialog.setCountdown(3);
        screenshotCountDownDialog.countDownListener = aLambdaS60S0500000_322;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(screenshotCountDownDialog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S0500000_32 aLambdaS60S0500000_32) {
        Disposable disposableSubscribe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unpin. pinTyp=");
        sb.append((PinType) aLambdaS60S0500000_32.l2);
        sb.append(" msgId=");
        sb.append(((C1595140rVF) aLambdaS60S0500000_32.l0).LIZJ);
        C267290ASu.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C1595300rVV> observableLJIIIIZZ = ((InterfaceC1595400rVf) aLambdaS60S0500000_32.l3).LJIIIIZZ((C1595140rVF) aLambdaS60S0500000_32.l0);
        if (observableLJIIIIZZ != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableLJIIIIZZ.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS8S0400100_32((PinType) aLambdaS60S0500000_32.l2, (PinType) aLambdaS60S0500000_32.l4, (PinContainerHighlightProcessor) aLambdaS60S0500000_32.l1, (HighlightItem) aLambdaS60S0500000_32.l0, (C1595140rVF<?>) jCurrentTimeMillis, 5L), 363), new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32((PinContainerHighlightProcessor) aLambdaS60S0500000_32.l4, (PinContainerHighlightProcessor) aLambdaS60S0500000_32.l0, (C1595140rVF<?>) jCurrentTimeMillis, 10L), 363))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, ((PinContainerHighlightProcessor) aLambdaS60S0500000_32.l4).e);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0500000_32(FlashController flashController, FlashController flashController2, Context context, Bundle bundle, Long l, Function1<? super DialogFragment, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = flashController;
        this.l2 = flashController2;
        this.l0 = context;
        this.l3 = bundle;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0500000_32(PinType pinType, PinType pinType2, C1595140rVF<?> c1595140rVF, InterfaceC1595400rVf interfaceC1595400rVf, PinContainerHighlightProcessor pinContainerHighlightProcessor, HighlightItem highlightItem) {
        super(0);
        this.$t = highlightItem;
        this.l2 = pinType;
        this.l0 = pinType2;
        this.l3 = c1595140rVF;
        this.l4 = interfaceC1595400rVf;
        this.l1 = pinContainerHighlightProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0500000_32(Context context, Context context2, FlashController flashController, Bundle bundle, Long l, Function1<? super DialogFragment, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = context;
        this.l4 = context2;
        this.l0 = flashController;
        this.l3 = bundle;
        this.l1 = l;
    }
}
