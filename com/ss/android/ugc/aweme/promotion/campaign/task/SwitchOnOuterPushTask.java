package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C0HDD;
import X.C1105660ell;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class SwitchOnOuterPushTask {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_campaign_switch_on_outer_push_task_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZ() {
        boolean z = LIZIZ().getBoolean("jumped_to_notification_setting_flag", false);
        String string = LIZIZ().getString("activity_id", "");
        String string2 = LIZIZ().getString("task_token", "");
        if (z && string != null && !StringsKt__StringsKt.isBlank(string) && string2 != null && !StringsKt__StringsKt.isBlank(string2)) {
            if (C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
                C1105660ell c1105660ell = new C1105660ell();
                c1105660ell.LIZ = string;
                c1105660ell.LIZIZ = "switch_on_outer_push";
                c1105660ell.LIZJ = string2;
                c1105660ell.LJII = false;
                AbsSocialCampaignTask.Companion.LIZ(c1105660ell.LIZ(), AFLambdaS323S0000000_25.get$arr$(404), AFLambdaS438S0000000_25.get$arr$(14), null, true);
                return;
            }
            LIZIZ().clear();
        }
    }
}
