package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC19824012aZ;
import X.C0JX2;
import X.C0JX3;
import X.C112J;
import X.C549160LYx;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.ComplianceProtectionBusinessServiceProvider;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AIGCDraftRestoreTask extends AbstractC19824012aZ<Dialog> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19824012aZ, X.InterfaceC549150LYw
    public final long getTimeout() {
        return 60000L;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin() || ComplianceProtectionBusinessServiceProvider.LIZ.getTeenModeBusinessService().isTeenModeOn()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        C0JX2 c0jx2AigcStickerService;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && !fragmentActivityLIZJ.isFinishing()) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (c0jx2AigcStickerService = orNull.aigcStickerService()) != null) {
                String currentAIGCTaskId = c0jx2AigcStickerService.getCurrentAIGCTaskId();
                if (currentAIGCTaskId == null) {
                    C549160LYx.LIZ(this, false);
                    return;
                } else {
                    c0jx2AigcStickerService.queryAIGCTask(currentAIGCTaskId, new ALambdaS922S0100000_38(this, 560));
                    return;
                }
            }
            C549160LYx.LIZ(this, false);
            return;
        }
        C549160LYx.LIZ(this, false);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        IExternalService.Companion companion;
        IExternalService orNull;
        C0JX2 c0jx2AigcStickerService;
        String currentAIGCTaskId;
        String aIGCDraftId;
        IExternalService orNull2;
        IAVDraftService iAVDraftServiceDraftService;
        AwemeDraft awemeDraftQueryDraft;
        IExternalService orNull3;
        C0JX3 c0jx3AigcDraftService;
        IExternalService orNull4;
        C0JX2 c0jx2AigcStickerService2;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null || fragmentActivityLIZJ.isFinishing() || (orNull = (companion = IExternalService.Companion).getOrNull()) == null || (c0jx2AigcStickerService = orNull.aigcStickerService()) == null || (currentAIGCTaskId = c0jx2AigcStickerService.getCurrentAIGCTaskId()) == null || (aIGCDraftId = c0jx2AigcStickerService.getAIGCDraftId(currentAIGCTaskId)) == null || (orNull2 = companion.getOrNull()) == null || (iAVDraftServiceDraftService = orNull2.draftService()) == null || (awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, aIGCDraftId)) == null || (orNull3 = companion.getOrNull()) == null || (c0jx3AigcDraftService = orNull3.aigcDraftService()) == null || (orNull4 = companion.getOrNull()) == null || (c0jx2AigcStickerService2 = orNull4.aigcStickerService()) == null) {
            return null;
        }
        c0jx3AigcDraftService.updateConsumed(aIGCDraftId);
        c0jx2AigcStickerService2.setAIGCTaskStatus(currentAIGCTaskId, 4);
        c0jx2AigcStickerService2.getAigcStickerMobService().LIZLLL(awemeDraftQueryDraft);
        return c0jx3AigcDraftService.createRestoreDialog(fragmentActivityLIZJ, aIGCDraftId);
    }
}
