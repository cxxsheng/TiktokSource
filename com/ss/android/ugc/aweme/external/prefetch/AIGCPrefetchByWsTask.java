package com.ss.android.ugc.aweme.external.prefetch;

import X.C1G59;
import X.C2268221DjV;
import X.C417650GJc;
import X.C417660GJd;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aicreation.AICreationPrefetchByWsEnable;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.ComplianceProtectionBusinessServiceProvider;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCPrefetchByWsTask extends AVLegoTask {
    @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "AIGCPrefetchWsService";
    }

    @Override // com.ss.android.ugc.aweme.lego.extensions.PluginLegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C1G59.LJIILIIL(C417660GJd.LIZIZ, "[AIGCPrefetchByWsTask] init ws request connection start");
        C2268221DjV.LIZ().LJJJI().LIZIZ().LIZ(new ALambdaS482S0200000_9(this, context, 27), new ALambdaS482S0200000_9(this, context, 28));
    }

    public final void LIZ(String str, Integer num, Context context) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C417660GJd c417660GJd = C417660GJd.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AIGCPrefetchByWsTask] processResponse: taskId=");
        sb.append(str);
        sb.append(", taskStatus=");
        sb.append(num);
        C1G59.LJIILIIL(c417660GJd, StringBuilderCache.release(sb));
        if (context == null) {
            C1G59.LJIILIIL(c417660GJd, "[AIGCPrefetchByWsTask] processResponse: context is null");
            return;
        }
        if (num != null && str != null) {
            if (!((Boolean) AICreationPrefetchByWsEnable.LIZ.getValue()).booleanValue()) {
                C1G59.LJIILIIL(c417660GJd, "[AIGCPrefetchByWsTask] processResponse: ab miss");
                return;
            }
            if (!AccountProxyService.userService().isLogin()) {
                C1G59.LJIILIIL(c417660GJd, "[AIGCPrefetchByWsTask] not login");
                return;
            }
            if (ComplianceProtectionBusinessServiceProvider.LIZ.getTeenModeBusinessService().isTeenModeOn()) {
                C1G59.LJIILIIL(c417660GJd, "[AIGCPrefetchByWsTask] is teen mode");
                return;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                C1G59.LJIILIIL(c417660GJd, "[AIGCPrefetchByWsTask] is guest mode");
                return;
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                C417650GJc c417650GJc = (C417650GJc) AIGCPrefetchWsQueryConfig.LIZIZ.getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[AIGCPrefetchByWsTask] query config, startDelay: ");
                sb2.append(c417650GJc.LIZJ());
                sb2.append(", totalDuration: ");
                sb2.append(c417650GJc.LIZLLL());
                sb2.append(", queryPeriod: ");
                sb2.append(c417650GJc.LIZIZ());
                C1G59.LJIILIIL(c417660GJd, StringBuilderCache.release(sb2));
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCPrefetchByWsTask$startQuery$1(c417650GJc, str, iAICreationQueueServiceAiCreationQueueService, this, context, null), 3, null);
            }
        }
    }
}
