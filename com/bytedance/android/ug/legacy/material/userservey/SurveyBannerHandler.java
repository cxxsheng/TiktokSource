package com.bytedance.android.ug.legacy.material.userservey;

import X.C1920030zxG;
import android.app.Activity;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SurveyBannerHandler extends LocalBaseInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "UG";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "special_approval_requirements";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "temp_need";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 21164L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "launch_reason";
    }

    public final void LJIIIIZZ(C1920030zxG message, Function0<Unit> function0) {
        String strLJII;
        String strLJFF;
        String strLIZLLL;
        String strLIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        String strLIZJ = message.LIZJ();
        if (strLIZJ == null || (strLJII = message.LJII()) == null || (strLJFF = message.LJFF()) == null || (strLIZLLL = message.LIZLLL()) == null || (strLIZ = message.LIZ()) == null) {
            return;
        }
        SurveyResearchContent surveyResearchContent = new SurveyResearchContent(strLJII, strLJFF, strLIZJ, strLIZLLL, null, false, null, null, strLIZ, null, function0);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null || validTopActivity.isFinishing()) {
            return;
        }
        InnerPushRequest innerPushRequest = new InnerPushRequest("UG", InnerPushPriority.PriorityMax, new BannerWindowConfig(new SurveySearchBannerNB(this), surveyResearchContent, ""), KickInnerPushPolicy.None, null, new ALambdaS854S0100000_23(validTopActivity, 16));
        innerPushRequest.setIgnoreCheckNotLogin(message.LJ());
        addInnerPushRequest(innerPushRequest);
    }
}
