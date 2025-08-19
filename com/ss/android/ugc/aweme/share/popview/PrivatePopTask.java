package com.ss.android.ugc.aweme.share.popview;

import X.C112J;
import X.C16EX;
import X.C856600XcF;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PrivatePopTask extends SimpleCustomPopViewTask {
    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Aweme awemeLIZJ;
        AbsActivity absActivityLIZIZ;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null || (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) == null || !PublishSuccessPopViewUtils.LJII(awemeLIZJ)) {
            return false;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
        if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
            boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.isNeedHidePublishDialog(c16exLIZLLL.LIZLLL));
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivatePopRegistry isQuickShareToStoryNeedHidePublishDialog: ");
        sb.append(boolValueOf);
        ALog.i("PrivatePopTask", StringBuilderCache.release(sb));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            return false;
        }
        IAvatarDecoHintManager iAvatarDecoHintManagerProvideAvatarDecoHintManager = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).legacyService().legacyMainService().provideAvatarDecoHintManager();
        iAvatarDecoHintManagerProvideAvatarDecoHintManager.reset();
        PublishSuccessPopViewUtils.LJI(iAvatarDecoHintManagerProvideAvatarDecoHintManager, c16exLIZLLL, awemeLIZJ);
        if (PublishSuccessPopViewUtils.LJIIIZ(absActivityLIZIZ, c16exLIZLLL, awemeLIZJ, Intrinsics.areEqual(PopViewManager.LIZLLL("PrivatePopRegistry"), bool)) || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().popViewTakenOverByReShootGuide(c16exLIZLLL.LIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL);
        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
        if (c16exLIZLLL != null && awemeLIZJ != null && absActivityLIZIZ != null) {
            Boolean boolValueOf = null;
            IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).modelService().videoPublishEditModelService();
            if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
                boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.needBlockPublishToast(c16exLIZLLL.LIZLLL));
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                wrapper.LIZJ();
                return;
            } else {
                ShareProxyService.shareService().sharePrivateAfterPublishDialog(absActivityLIZIZ, awemeLIZJ, 0, PublishSuccessPopViewUtils.LJFF().canShowAvatarPendant(c16exLIZLLL), new ALambdaS115S0400000_38(awemeLIZJ, absActivityLIZIZ, c16exLIZLLL, wrapper, 12), new ALambdaS922S0100000_38(wrapper, 858));
                return;
            }
        }
        wrapper.LIZJ();
    }
}
