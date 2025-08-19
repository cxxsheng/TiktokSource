package kotlin.jvm.internal;

import X.AbstractC658040Pkl;
import X.InterfaceC658070Pko;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.ability.TuningEffectAbility;
import com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS43S0210000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S0210000_15 aLambdaS43S0210000_15, Object obj) {
        ((RelatedCardWidgetController) aLambdaS43S0210000_15.l1).LJI((ECUIPromotion) obj, aLambdaS43S0210000_15.z2, false, (Function1) aLambdaS43S0210000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0210000_15 aLambdaS43S0210000_15, Object obj) {
        ((TuningEffectAbility) aLambdaS43S0210000_15.l1).LJII((TuningEffectItem) aLambdaS43S0210000_15.l0);
        Disposable disposable = ((TuningEffectAbility) aLambdaS43S0210000_15.l1).LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0210000_15 aLambdaS43S0210000_15, Object obj) {
        InterfaceC658070Pko interfaceC658070Pko;
        AbstractC658040Pkl<?> playerClient;
        int iIntValue = ((Number) obj).intValue();
        if (Intrinsics.areEqual(((InteractiveSongMvManager) aLambdaS43S0210000_15.l1).LIZLLL(), Boolean.FALSE) && aLambdaS43S0210000_15.z2 && iIntValue > 500 && (interfaceC658070Pko = ((InteractiveSongMvManager) aLambdaS43S0210000_15.l1).LJIIJ) != null && (playerClient = interfaceC658070Pko.getPlayerClient()) != null) {
            playerClient.pause();
        }
        ((InteractiveSongMvManager) aLambdaS43S0210000_15.l1).LJIILL = iIntValue;
        Function1 function1 = (Function1) aLambdaS43S0210000_15.l0;
        if (function1 != null) {
            function1.invoke(Long.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0210000_15(TuningEffectAbility tuningEffectAbility, TuningEffectItem tuningEffectItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = tuningEffectAbility;
        this.l0 = tuningEffectItem;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0210000_15(RelatedCardWidgetController relatedCardWidgetController, RelatedCardWidgetController relatedCardWidgetController2, boolean z, Function1<? super ECUIPromotion, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = relatedCardWidgetController;
        this.z2 = relatedCardWidgetController2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0210000_15(InteractiveSongMvManager interactiveSongMvManager, InteractiveSongMvManager interactiveSongMvManager2, boolean z, Function1<? super Long, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = interactiveSongMvManager;
        this.z2 = interactiveSongMvManager2;
        this.l0 = z;
    }
}
