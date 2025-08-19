package com.ss.android.ugc.aweme.im.sdk.notification.trigger;

import X.AbstractC1022380cbR;
import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C783350UhO;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.WaitShowAndBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "xr_inner_push")
@PopViewDescription(description = "音视频站内横幅-低优")
/* loaded from: classes33.dex */
public final class XrLowPopViewRegistry implements IPizzaPopViewRegistry {
    public final WaitShowAndBlock LIZ = WaitShowAndBlock.INSTANCE;

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_inner_push_forpupup";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 1000;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return XrLowTrigger.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return C783350UhO.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new AbstractC1022380cbR() { // from class: X.15Ol
            @Override // X.InterfaceC1022390cbS
            public final boolean canShowByAppEnvironment(C112J context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return true;
            }

            @Override // X.InterfaceC1022400cbT
            public final boolean canShowBySync(C112J context) {
                Intrinsics.checkNotNullParameter(context, "context");
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "XrLowPopViewTask canShowBySync", null);
                return true;
            }

            @Override // X.InterfaceC549150LYw
            public final void runAsyncTask(C112J context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C549160LYx.LIZ(this, true);
            }

            @Override // X.InterfaceC19820312Zy
            public final void showPopView(C112J context, final C856600XcF wrapper) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "XrLowPopViewTask showPopView", null);
                C2246621Cpl.LIZ = false;
                C2246621Cpl.LIZ(false, "", new InterfaceC2246661Cpp() { // from class: X.15Om
                    @Override // X.InterfaceC2246661Cpp
                    public final void LIZ() {
                        wrapper.LIZJ();
                    }

                    @Override // X.InterfaceC2246661Cpp
                    public final void onWindowDismiss() {
                        wrapper.LIZIZ();
                    }

                    @Override // X.InterfaceC2246661Cpp
                    public final void onWindowShow() {
                        wrapper.LJ();
                    }
                });
            }

            @Override // X.AbstractC856610XcG
            public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                super.onPopViewStateChanged(fromState, toState);
                if (toState == PopViewState.ON_FAILED || toState == PopViewState.ON_IGNORED) {
                    C2246621Cpl.LIZ = false;
                    IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "XrLowPopViewTask onPopViewStateChanged failed", null);
                }
            }
        };
    }
}
