package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C419480GQd;
import X.C419490GQe;
import X.InterfaceC419650GQu;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptInfo;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptRespJson;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$8(Object obj) {
        super(0, obj, AIGCUgcFusionToolsUIComponent.class, "onClickEditorHelper", "onClickEditorHelper()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        String str2;
        List<AIAutoPromptInfo> listEmptyList;
        AIAutoPromptRespJson aIAutoPromptRespJson;
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        InterfaceC419650GQu interfaceC419650GQu = aIGCUgcFusionToolsUIComponent.getState().LIZ;
        if (interfaceC419650GQu != null) {
            EditorHelperStatus editorHelperStatus = aIGCUgcFusionToolsUIComponent.getState().LJFF;
            int[] iArr = C419490GQe.LIZIZ;
            int i = iArr[editorHelperStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot = (AIGCUgcFusionToolsPageSnapshot) aIGCUgcFusionToolsUIComponent.u0().MD0().getValue();
                        if (aIGCUgcFusionToolsPageSnapshot == null || (aIAutoPromptRespJson = aIGCUgcFusionToolsPageSnapshot.LJI) == null || (listEmptyList = aIAutoPromptRespJson.getAiAutoPromptInfoList()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (!listEmptyList.isEmpty()) {
                            int size = (aIGCUgcFusionToolsUIComponent.s.get() + 1) % listEmptyList.size();
                            aIGCUgcFusionToolsUIComponent.setState(new ALambdaS114S0101000_9(listEmptyList, (List<AIAutoPromptInfo>) size, 10));
                            aIGCUgcFusionToolsUIComponent.s.set(size);
                        }
                    }
                } else {
                    aIGCUgcFusionToolsUIComponent.setState(AFLambdaS362S0000000_9.get$arr$(225));
                    aIGCUgcFusionToolsUIComponent.s0(interfaceC419650GQu, "ai_prompt_continue");
                }
            } else {
                aIGCUgcFusionToolsUIComponent.setState(AFLambdaS362S0000000_9.get$arr$(224));
                aIGCUgcFusionToolsUIComponent.s0(interfaceC419650GQu, "ai_prompt_generate");
            }
            String str3 = aIGCUgcFusionToolsUIComponent.z0().LIZIZ;
            String str4 = aIGCUgcFusionToolsUIComponent.z0().LIZJ;
            if (interfaceC419650GQu instanceof C419480GQd) {
                str = "aigc_role";
            } else {
                str = "album_pic";
            }
            int i2 = iArr[aIGCUgcFusionToolsUIComponent.getState().LJFF.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str2 = "write";
                        }
                        str2 = "optimize";
                    } else {
                        str2 = "change";
                    }
                } else {
                    str2 = "optimize";
                }
            } else {
                str2 = "write";
            }
            AIGCMobUtils.LJJIIJZLJL(str3, str4, str, str2);
        }
    }
}
