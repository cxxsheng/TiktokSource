package kotlin.jvm.internal;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS24S0401000_33 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0401000_33 aLambdaS24S0401000_33) {
        ((QGroupPresenter) aLambdaS24S0401000_33.l3).getPresenters().get(aLambdaS24S0401000_33.i4).bind((QModel) aLambdaS24S0401000_33.l0, (View) aLambdaS24S0401000_33.l2, (QUIManager) aLambdaS24S0401000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0401000_33 aLambdaS24S0401000_33) {
        QIPresenter qIPresenter = ((QGroupPresenter) aLambdaS24S0401000_33.l3).getPresenters().get(aLambdaS24S0401000_33.i4);
        QModel qModel = (QModel) aLambdaS24S0401000_33.l0;
        View view = (View) aLambdaS24S0401000_33.l2;
        Integer num = ((QGroupPresenter) aLambdaS24S0401000_33.l3).viewIds.get(aLambdaS24S0401000_33.i4);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, num.intValue());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.View");
        qIPresenter.bind(qModel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (QUIManager) aLambdaS24S0401000_33.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0401000_33(QGroupPresenter qGroupPresenter, int i, QModel qModel, View view, QUIManager qUIManager, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = qGroupPresenter;
        this.i4 = i;
        this.l0 = qModel;
        this.l2 = view;
        this.l1 = qUIManager;
    }
}
