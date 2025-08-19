package com.ss.android.ugc.aweme.im.ecom.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcomMessageListRoute implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        EnterEcomMessageListParams enterEcomMessageListParams = new EnterEcomMessageListParams(topActivity);
        Intent intent = new Intent(enterEcomMessageListParams.getActivity(), (Class<?>) EcomMessageListActivity.class);
        Intrinsics.checkNotNullExpressionValue(intent.putExtra("params", enterEcomMessageListParams), "putExtra(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(enterEcomMessageListParams.getActivity(), intent);
        return Unit.INSTANCE;
    }
}
