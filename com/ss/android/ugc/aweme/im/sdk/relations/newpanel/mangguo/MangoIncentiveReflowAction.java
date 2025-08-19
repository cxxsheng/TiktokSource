package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C1123380fEL;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes19.dex */
public final class MangoIncentiveReflowAction implements IRouteAction {
    public static final C1123380fEL Companion = new Object() { // from class: X.0fEL
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MangoIncentiveReflowAction url: ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(bundle);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Intent intent = new Intent(validTopActivity, (Class<?>) MangoBackFlowActivity.class);
        intent.putExtra("open_incentive", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(validTopActivity, intent);
        return null;
    }
}
