package kotlin.jvm.internal;

import X.C1717200ug7;
import X.C1733230v5y;
import X.C1848030y58;
import X.C1848990y6g;
import X.InterfaceC581950MlK;
import X.ViewOnTouchListenerC1728920uz1;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bd.im.model.IIMContact;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputExchangeImageBar;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS153S0400000_34 extends Lambda implements Function0 {
    public final int $t;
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS153S0400000_34 aLambdaS153S0400000_34) {
        ((InputLogic) aLambdaS153S0400000_34.l3).sendComponentInfoMessage((Context) aLambdaS153S0400000_34.l2, (C1717200ug7) aLambdaS153S0400000_34.l1);
        Function0 function0 = (Function0) aLambdaS153S0400000_34.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS153S0400000_34 aLambdaS153S0400000_34) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1848990y6g) aLambdaS153S0400000_34.l0);
        final View view = (View) aLambdaS153S0400000_34.l2;
        final InputExchangeImageBar inputExchangeImageBar = (InputExchangeImageBar) aLambdaS153S0400000_34.l3;
        final ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1 = (ViewOnTouchListenerC1728920uz1) aLambdaS153S0400000_34.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0uhh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                inputExchangeImageBar.LIZLLL(view, viewOnTouchListenerC1728920uz1);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS153S0400000_34 aLambdaS153S0400000_34) {
        C1733230v5y.LJ((FragmentActivity) aLambdaS153S0400000_34.l0, (IIMContact) aLambdaS153S0400000_34.l1, (C1848030y58) aLambdaS153S0400000_34.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS153S0400000_34 aLambdaS153S0400000_34) {
        Function0 function0 = (Function0) aLambdaS153S0400000_34.l1;
        if (function0 != null) {
            function0.invoke();
        }
        ((InputDrawerLogic) aLambdaS153S0400000_34.l3).setState(new ALambdaS918S0100000_34((Editable) aLambdaS153S0400000_34.l2, 251));
        Function0 function02 = (Function0) aLambdaS153S0400000_34.l0;
        if (function02 != null) {
            function02.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS153S0400000_34 aLambdaS153S0400000_34) {
        AbsContainerUI absContainerUI = (AbsContainerUI) aLambdaS153S0400000_34.l3;
        if (absContainerUI.checkCreate) {
            return absContainerUI.getMContainerView();
        }
        absContainerUI.checkCreate = true;
        absContainerUI.setHolderContext((InterfaceC581950MlK) aLambdaS153S0400000_34.l1);
        AbsContainerUI absContainerUI2 = (AbsContainerUI) aLambdaS153S0400000_34.l3;
        View viewOnCreateView = absContainerUI2.cacheView;
        if (viewOnCreateView == null) {
            viewOnCreateView = absContainerUI2.onCreateView((Context) aLambdaS153S0400000_34.l0, (ViewGroup) aLambdaS153S0400000_34.l2);
        }
        absContainerUI2.setMContainerView(viewOnCreateView);
        return ((AbsContainerUI) aLambdaS153S0400000_34.l3).getMContainerView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0400000_34(AbsContainerUI absContainerUI, InterfaceC581950MlK interfaceC581950MlK, Context context, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l3 = absContainerUI;
        this.l1 = interfaceC581950MlK;
        this.l0 = context;
        this.l2 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S0400000_34(InputLogic inputLogic, InputLogic inputLogic2, Context context, C1717200ug7 c1717200ug7, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = inputLogic;
        this.l2 = inputLogic2;
        this.l1 = context;
        this.l0 = c1717200ug7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0400000_34(FragmentActivity fragmentActivity, IIMContact iIMContact, C1848030y58 c1848030y58, IImShareCallback iImShareCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = iIMContact;
        this.l2 = c1848030y58;
        this.l3 = iImShareCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S0400000_34(C1848990y6g c1848990y6g, View view, InputExchangeImageBar inputExchangeImageBar, ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1848990y6g;
        this.l2 = view;
        this.l3 = inputExchangeImageBar;
        this.l1 = viewOnTouchListenerC1728920uz1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S0400000_34(Function0 function0, Function0<Unit> function02, InputDrawerLogic inputDrawerLogic, Function0<Unit> function03, Editable editable) {
        super(0);
        this.$t = editable;
        this.l1 = function0;
        this.l3 = function02;
        this.l0 = inputDrawerLogic;
        this.l2 = function03;
    }
}
