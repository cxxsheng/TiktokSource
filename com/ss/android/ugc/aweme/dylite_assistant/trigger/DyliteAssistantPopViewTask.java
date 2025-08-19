package com.ss.android.ugc.aweme.dylite_assistant.trigger;

import X.C0LNW;
import X.C112J;
import X.C1136690fZo;
import X.C1137930fbo;
import X.C856600XcF;
import X.InterfaceC1137960fbr;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.model.DyliteAssistantViewModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteAssistantPopViewTask extends SimpleCustomPopViewTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(221));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(222));

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        ALog.i("DyliteAssistantPopViewTask", "dismiss is called.");
        InterfaceC1137960fbr interfaceC1137960fbr = (InterfaceC1137960fbr) this.a.getValue();
        if (interfaceC1137960fbr != null) {
            interfaceC1137960fbr.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LJFF(FragmentActivity fragmentActivity, C1136690fZo c1136690fZo) {
        if (!Intrinsics.areEqual(c1136690fZo.LJIILJJIL(), Boolean.TRUE) && fragmentActivity != null) {
            DyliteAssistantViewModel dyliteAssistantViewModel = (DyliteAssistantViewModel) ViewModelProviders.of(fragmentActivity).get(DyliteAssistantViewModel.class);
            ((LiveData) dyliteAssistantViewModel.b.getValue()).setValue(Boolean.FALSE);
            dyliteAssistantViewModel.Yk1().setValue(c1136690fZo.LJIIJ());
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        boolean zLIZLLL;
        boolean zLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        DyliteAssistantPopViewTrigger dyliteAssistantPopViewTrigger = DyliteAssistantPopViewTrigger.LIZ;
        dyliteAssistantPopViewTrigger.getClass();
        C1136690fZo c1136690fZo = (C1136690fZo) PopViewManager.LIZLLL(C0LNW.LIZ(dyliteAssistantPopViewTrigger));
        if (c1136690fZo != null && context.LIZJ() != null) {
            InterfaceC1137960fbr interfaceC1137960fbr = (InterfaceC1137960fbr) this.a.getValue();
            if (interfaceC1137960fbr != null) {
                zLIZLLL = interfaceC1137960fbr.LIZLLL(c1136690fZo);
            } else {
                zLIZLLL = false;
            }
            InterfaceC1137960fbr interfaceC1137960fbr2 = (InterfaceC1137960fbr) this.a.getValue();
            if (interfaceC1137960fbr2 != null) {
                zLIZJ = interfaceC1137960fbr2.LIZJ(c1136690fZo);
            } else {
                zLIZJ = false;
            }
            if (!zLIZLLL && !zLIZJ) {
                wrapper.LIZJ();
                ALog.i("DyliteAssistantPopViewTask", "checkAssistantModelValid is invalid.");
                LJFF(context.LIZJ(), c1136690fZo);
                C1137930fbo.LIZJ(false, "checkAssistantModelValid is invalid.", c1136690fZo);
                return;
            }
            InterfaceC1137960fbr interfaceC1137960fbr3 = (InterfaceC1137960fbr) this.a.getValue();
            if (interfaceC1137960fbr3 != null && interfaceC1137960fbr3.isShowingAssistantTips()) {
                wrapper.LIZJ();
                ALog.i("DyliteAssistantPopViewTask", "isShowingAssistantTips.");
                LJFF(context.LIZJ(), c1136690fZo);
                C1137930fbo.LIZJ(false, "isShowingAssistantTips.", c1136690fZo);
                return;
            }
            InterfaceC1137960fbr interfaceC1137960fbr4 = (InterfaceC1137960fbr) this.a.getValue();
            if (interfaceC1137960fbr4 != null) {
                interfaceC1137960fbr4.LIZIZ(context.LIZJ(), c1136690fZo, new ALambdaS299S0300000_25(wrapper, this, c1136690fZo, 6), new ALambdaS144S0400000_25(wrapper, this, context, c1136690fZo, 2), new ALambdaS103S0400000_25(wrapper, this, context, c1136690fZo, 2));
                return;
            }
            return;
        }
        wrapper.LIZJ();
        ALog.i("DyliteAssistantPopViewTask", "assistantModel or activity is null");
        C1137930fbo.LIZJ(false, "assistantModel or activity is null", c1136690fZo);
    }
}
