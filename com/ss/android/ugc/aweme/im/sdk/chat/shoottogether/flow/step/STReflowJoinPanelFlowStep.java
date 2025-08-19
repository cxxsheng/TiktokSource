package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.AbstractC570130MHo;
import X.C0MHB;
import X.C0MHC;
import X.C1723450uqC;
import X.C569790MGg;
import X.C569910MGs;
import X.C569930MGu;
import X.InterfaceC570160MHr;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.PhotoDetailContentConfigModel;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class STReflowJoinPanelFlowStep extends AbstractC570130MHo {
    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.REFLOW_JOIN_PANEL;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(C0MHC flowContext, Object obj) {
        C569930MGu c569930MGu;
        int iIntValue;
        int iIntValue2;
        Long lSafeToLong;
        String modelId;
        boolean z;
        Long lValueOf;
        String ganDescription;
        String userId;
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        if ((flowContext instanceof C569930MGu) && (c569930MGu = (C569930MGu) flowContext) != null) {
            C569910MGs c569910MGs = c569930MGu.LJIJI;
            if (c569910MGs == null) {
                InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
                if (interfaceC570160MHr != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(FlowModuleTag.REFLOW_JOIN_PANEL.getValue());
                    sb.append("no shareTaskInfo");
                    interfaceC570160MHr.LIZIZ(this, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((C0MHB) flowContext).LJ);
            FragmentActivity fragmentActivityLIZ = c569930MGu.LIZ();
            if (fragmentActivityLIZ == null) {
                InterfaceC570160MHr interfaceC570160MHr2 = this.LIZ;
                if (interfaceC570160MHr2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(FlowModuleTag.REFLOW_JOIN_PANEL.getValue());
                    sb2.append(", no activity");
                    interfaceC570160MHr2.LIZIZ(this, StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            C569790MGg c569790MGg = IMNewShootTogetherDetailDialog.Companion;
            String str = c569930MGu.LIZIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = c569930MGu.LIZJ;
            if (str3 == null) {
                str3 = "";
            }
            String strLIZJ = c569910MGs.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZLLL = c569910MGs.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            Integer numLIZIZ = c569910MGs.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            String strLJFF = c569910MGs.LJFF();
            if (strLJFF != null) {
                str2 = strLJFF;
            }
            Integer numLJ = c569910MGs.LJ();
            if (numLJ != null) {
                iIntValue2 = numLJ.intValue();
            } else {
                iIntValue2 = 1;
            }
            IExternalSTService.AIPhotoEffectModel aIPhotoEffectModel = new IExternalSTService.AIPhotoEffectModel(strLIZJ, strLIZLLL, iIntValue, str2, iIntValue2, null);
            IExternalSTService.AIPhotoUserInfoModel aIPhotoUserInfoModel = new IExternalSTService.AIPhotoUserInfoModel();
            AiPortraitSlotDetailStruct aiPortraitSlotDetailStructLIZ = c569910MGs.LIZ();
            if (aiPortraitSlotDetailStructLIZ == null || (userId = aiPortraitSlotDetailStructLIZ.getUserId()) == null || (lSafeToLong = IMExtKt.safeToLong(userId)) == null) {
                String strLJI = c569910MGs.LJI();
                if (strLJI != null) {
                    lSafeToLong = IMExtKt.safeToLong(strLJI);
                } else {
                    lSafeToLong = null;
                }
            }
            aIPhotoUserInfoModel.setUid(lSafeToLong);
            AiPortraitSlotDetailStruct aiPortraitSlotDetailStructLIZ2 = c569910MGs.LIZ();
            if (aiPortraitSlotDetailStructLIZ2 != null) {
                modelId = aiPortraitSlotDetailStructLIZ2.getModelId();
            } else {
                modelId = null;
            }
            aIPhotoUserInfoModel.setModelId(modelId);
            aIPhotoUserInfoModel.setSponsor(true);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(aIPhotoUserInfoModel);
            Integer numLJ2 = c569910MGs.LJ();
            if (numLJ2 != null && numLJ2.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            IExternalSTService.AIPhotoDetailParticipateParams aIPhotoDetailParticipateParams = new IExternalSTService.AIPhotoDetailParticipateParams(str, str3, "AI 合照", aIPhotoEffectModel, listListOf, IExternalSTService.AIPhotoTaskStatus.REFLOW, null, false, z, "参与合照", true, new ALambdaS486S0200000_13(this, c569930MGu, 96), new ALambdaS486S0200000_13(this, c569930MGu, 97), null, null);
            if (conversationLJII != null) {
                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
            } else {
                lValueOf = null;
            }
            aIPhotoDetailParticipateParams.setConShortId(lValueOf);
            Integer numLJ3 = c569910MGs.LJ();
            if (numLJ3 != null && numLJ3.intValue() == 1) {
                ganDescription = null;
            } else {
                PhotoDetailContentConfigModel photoDetailContentConfigModelLIZLLL = ImShootTogetherSetting.LIZIZ().LIZLLL();
                if (photoDetailContentConfigModelLIZLLL == null || (ganDescription = photoDetailContentConfigModelLIZLLL.getGanDescription()) == null) {
                    ganDescription = "上传照片，与朋友一起合照";
                }
            }
            aIPhotoDetailParticipateParams.setDescription(ganDescription);
            c569790MGg.getClass();
            C569790MGg.LIZ(fragmentActivityLIZ, aIPhotoDetailParticipateParams);
            return;
        }
        InterfaceC570160MHr interfaceC570160MHr3 = this.LIZ;
        if (interfaceC570160MHr3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(FlowModuleTag.REFLOW_JOIN_PANEL.getValue());
            sb3.append("no reflowContext");
            interfaceC570160MHr3.LIZIZ(this, StringBuilderCache.release(sb3));
        }
    }
}
