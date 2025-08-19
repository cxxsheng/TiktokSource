package com.ss.android.ugc.aweme.external.ui;

import X.InterfaceC417670GJe;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aicreation.AICreationQueryTaskColdStartSwitch;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.ComplianceProtectionBusinessServiceProvider;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueQueryTask extends AVLegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        InterfaceC417670GJe pushManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AICreationQueryTaskColdStartSwitch.INSTANCE.getEnable() || !a.compareAndSet(false, true) || !AccountProxyService.userService().isLogin() || ComplianceProtectionBusinessServiceProvider.LIZ.getTeenModeBusinessService().isTeenModeOn() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && validTopActivity != null && !validTopActivity.isFinishing() && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (pushManager = iAICreationQueueServiceAiCreationQueueService.getPushManager()) != null) {
            pushManager.LIZIZ(0, context);
        }
    }
}
