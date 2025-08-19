package com.ss.android.ugc.aweme.backflow.luckyfissonreflow;

import X.C1255670ifi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LuckyFissonReflowRouter extends BaseDeeplinkRouter {
    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Intent intent = new Intent(context, (Class<?>) LuckyFissonReflowActivity.class);
        intent.putExtra("activity_intent_url", str);
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            CrashlyticsWrapper.log(5, "LuckyFissonReflow", "LuckyFissonReflowRouter#open() url is null");
            return super.open(context, str, bundle);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyFissonReflowRouter#open() url begin url = [");
        sb.append(str);
        sb.append(']');
        CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(str);
        C1255670ifi.LIZ(str, null);
        CrashlyticsWrapper.log("LuckyFissonReflow", "LuckyFissonReflowRouter#open() url end");
        return Unit.INSTANCE;
    }
}
