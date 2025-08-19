package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C091V;
import X.C0GLL;
import X.C0GMP;
import X.C419480GQd;
import X.C419490GQe;
import X.InterfaceC419650GQu;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraCreatePortraitOnlyWithCheckJumper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, AIGCUgcFusionToolsUIComponent.class, "onClickCreateObject", "onClickCreateObject()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ComponentActivity componentActivity;
        final AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        int i = C419490GQe.LIZ[aIGCUgcFusionToolsUIComponent.getState().LJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    aIGCUgcFusionToolsUIComponent.U0("create_role_material_click", true);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC419650GQu interfaceC419650GQu = aIGCUgcFusionToolsUIComponent.getState().LIZ;
            if ((interfaceC419650GQu instanceof C419480GQd) && interfaceC419650GQu != null) {
                aIGCUgcFusionToolsUIComponent.V0();
                return;
            }
            Activity activity = aIGCUgcFusionToolsUIComponent.getActivity();
            if (!(activity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activity) == null) {
                return;
            }
            String strLIZIZ = C091V.LIZIZ(componentActivity, new IAIGCLoraService.ICreateModelCallback() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$onClickCreateObject$2$callbackKey$1
                @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                public void onFailed(Integer num) {
                }

                @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                public boolean onPause(String str, Function0<Unit> continuation) {
                    Intrinsics.checkNotNullParameter(continuation, "continuation");
                    continuation.invoke();
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                public void onSuccess(String str, AiPortraitModelListResponse aiPortraitModelListResponse) {
                    aIGCUgcFusionToolsUIComponent.setState(new ALambdaS135S1100000_9(aiPortraitModelListResponse, str, 17));
                }
            });
            Activity activity2 = aIGCUgcFusionToolsUIComponent.getActivity();
            AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) aIGCUgcFusionToolsUIComponent.u0().T3().getValue();
            if (aiPortraitModelListResponse == null) {
                AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) aIGCUgcFusionToolsUIComponent.u0().rA0().getValue();
                if (aIGCUgcFusionToolsPagePresetData != null) {
                    aiPortraitModelListResponse = aIGCUgcFusionToolsPagePresetData.LIZIZ;
                } else {
                    aiPortraitModelListResponse = null;
                }
            }
            new AIGCLoraCreatePortraitOnlyWithCheckJumper(C0GLL.LIZ(activity2, null, null, aiPortraitModelListResponse, 254), new C0GMP(new AICreationLoraCreatePortraitOnly(false, "", "", (String) null, strLIZIZ, (IAIGCLoraService.Business) (0 == true ? 1 : 0), 104), 0, "create_role", null, false, 26)).LIZ();
            return;
        }
        aIGCUgcFusionToolsUIComponent.U0("create_role_material_click", false);
    }
}
