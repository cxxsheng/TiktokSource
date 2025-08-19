package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.C0TAY;
import X.C0TJI;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$3(Object obj) {
        super(0, obj, InfiniMomentStyleBottomBarComponent.class, "settingClick", "settingClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C0TJI c0tji;
        final InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        if (infiniMomentStyleBottomBarComponent.i == null) {
            Activity activityRequireActivity = infiniMomentStyleBottomBarComponent.a.requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            infiniMomentStyleBottomBarComponent.i = new InfiniEditSettingsPanel((FragmentActivity) activityRequireActivity, ((InterfaceC756950Tfu) infiniMomentStyleBottomBarComponent.g.getValue(infiniMomentStyleBottomBarComponent, InfiniMomentStyleBottomBarComponent.u[1])).getData(), infiniMomentStyleBottomBarComponent.getCreationData(), false);
        }
        InfiniEditSettingsPanel infiniEditSettingsPanel = infiniMomentStyleBottomBarComponent.i;
        if (infiniEditSettingsPanel != null) {
            if (infiniMomentStyleBottomBarComponent.h.getValue(infiniMomentStyleBottomBarComponent, InfiniMomentStyleBottomBarComponent.u[2]) != null) {
                c0tji = new C0TJI() { // from class: X.0TnP
                    @Override // X.C0TJI
                    public final void Vf(Function0<Unit> onDismiss) {
                        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
                        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent2 = infiniMomentStyleBottomBarComponent;
                        InterfaceC761570TnM interfaceC761570TnM = (InterfaceC761570TnM) infiniMomentStyleBottomBarComponent2.h.getValue(infiniMomentStyleBottomBarComponent2, InfiniMomentStyleBottomBarComponent.u[2]);
                        if (interfaceC761570TnM != null) {
                            interfaceC761570TnM.Vf(onDismiss);
                        }
                    }
                };
            } else {
                c0tji = null;
            }
            InfiniEditSettingsPanel.LIZLLL(infiniEditSettingsPanel, new C0TAY() { // from class: X.0TnQ
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            }, c0tji, new ALambdaS849S0100000_18(infiniMomentStyleBottomBarComponent, 429), new ALambdaS902S0100000_18(infiniMomentStyleBottomBarComponent, 463));
        }
        CreativeMonitorExperiment.LJ("click_edit_page_bottom_setting");
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(infiniMomentStyleBottomBarComponent, 782));
    }
}
