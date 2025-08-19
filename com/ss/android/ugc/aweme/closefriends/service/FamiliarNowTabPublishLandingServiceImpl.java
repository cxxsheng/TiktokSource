package com.ss.android.ugc.aweme.closefriends.service;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarNowTabPublishLandingService;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FamiliarNowTabPublishLandingServiceImpl implements IFamiliarNowTabPublishLandingService {
    public static volatile FamiliarNowTabPublishLandingServiceImpl LIZ;

    public static FamiliarNowTabPublishLandingServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FamiliarNowTabPublishLandingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarNowTabPublishLandingServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarNowTabPublishLandingService
    public final void LIZ(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, MainPageServiceImpl.LIZJ().getMainActivityClass());
        if (ActivityStack.getMainActivity() != null) {
            z = true;
        } else {
            z = false;
        }
        intent.addFlags(603979776);
        intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "FAMILIAR");
        intent.putExtra("route_cid", "FamiliarNowTabPublishLandingServiceImpl_landing2FriendTab");
        intent.putExtra("is_moment_publish_landing", false);
        intent.putExtra("has_main", z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
