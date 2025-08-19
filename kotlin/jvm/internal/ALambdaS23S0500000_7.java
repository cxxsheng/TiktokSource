package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.C0D0M;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuSceneType;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.sku.SkuDataCollection;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.Tuple5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public class ALambdaS23S0500000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0500000_7 aLambdaS23S0500000_7, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Tuple5(((KProperty1) aLambdaS23S0500000_7.l0).invoke(it), ((KProperty1) aLambdaS23S0500000_7.l1).invoke(it), ((KProperty1) aLambdaS23S0500000_7.l2).invoke(it), ((KProperty1) aLambdaS23S0500000_7.l3).invoke(it), ((KProperty1) aLambdaS23S0500000_7.l4).invoke(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0500000_7 aLambdaS23S0500000_7, Object obj) {
        SkuRestoreState restoreState;
        Function0 function0;
        SkuShowAndDismissState state = (SkuShowAndDismissState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.isShow()) {
            Function1 function1 = (Function1) aLambdaS23S0500000_7.l3;
            if (function1 != null) {
                function1.invoke(state.getRestoreState());
            }
            Function0 function02 = (Function0) aLambdaS23S0500000_7.l1;
            if (function02 != null) {
                function02.invoke();
            }
            if (SkuSceneType.tag2SceneType$default(SkuSceneType.INSTANCE, 0L, ((SkuDataCollection) aLambdaS23S0500000_7.l0).getActionType(), false, null, false, 28, null) != 102 && (((restoreState = state.getRestoreState()) == null || restoreState.getBackType() != 1) && (function0 = (Function0) aLambdaS23S0500000_7.l4) != null)) {
                function0.invoke();
            }
        } else {
            Function0 function03 = (Function0) aLambdaS23S0500000_7.l2;
            if (function03 != null) {
                function03.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0500000_7 aLambdaS23S0500000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ExecuteContext executeContext = (ExecuteContext) aLambdaS23S0500000_7.l3;
            if (executeContext != null) {
                ((C0D0M) aLambdaS23S0500000_7.l4).getClass();
                AbstractC327660Cm9.LIZIZ(executeContext, null);
            }
        } else {
            ExecuteContext executeContext2 = (ExecuteContext) aLambdaS23S0500000_7.l3;
            if (executeContext2 != null) {
                AbstractC327660Cm9.LIZ((C0D0M) aLambdaS23S0500000_7.l4, executeContext2);
            }
            CommonActionHandler.reportActionError$default((C0D0M) aLambdaS23S0500000_7.l4, "jump failed", (ActionContext) aLambdaS23S0500000_7.l1, (SlcCommonAction) aLambdaS23S0500000_7.l0, (ActionUIContext) aLambdaS23S0500000_7.l2, (ExecuteContext) aLambdaS23S0500000_7.l3, "1004", null, 64, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0500000_7(KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, KProperty1 kProperty15, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l1 = kProperty12;
        this.l2 = kProperty13;
        this.l3 = kProperty14;
        this.l4 = kProperty15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S0500000_7(Function1 function1, Function1<? super SkuRestoreState, Unit> function12, Function0<Unit> function0, SkuDataCollection skuDataCollection, Function0<Unit> function02, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l3 = function1;
        this.l1 = function12;
        this.l0 = function0;
        this.l4 = skuDataCollection;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0500000_7(ExecuteContext executeContext, C0D0M c0d0m, ActionContext actionContext, SlcCommonAction slcCommonAction, ActionUIContext actionUIContext, int i) {
        super(1);
        this.$t = i;
        this.l3 = executeContext;
        this.l4 = c0d0m;
        this.l1 = actionContext;
        this.l0 = slcCommonAction;
        this.l2 = actionUIContext;
    }
}
