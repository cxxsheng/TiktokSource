package com.ss.android.ugc.aweme.closefriends.moment3.container.route;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;

/* loaded from: classes24.dex */
public final class MomentFeedRouterDefaultServiceImpl implements IMomentFeedRouterService {
    public static volatile MomentFeedRouterDefaultServiceImpl LIZ;

    public static MomentFeedRouterDefaultServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MomentFeedRouterDefaultServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MomentFeedRouterDefaultServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.container.route.IMomentFeedRouterService
    public final boolean LIZ(Context context, RouteIntent routeIntent) {
        Intent extra;
        if (AppContextManager.INSTANCE.isPreinstall()) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/closefriends/moments_plugin_adapter");
            Bundle animationBundle = null;
            if (routeIntent != null) {
                extra = routeIntent.getExtra();
            } else {
                extra = null;
            }
            smartRouteBuildRoute.withParam(extra);
            if (routeIntent != null) {
                animationBundle = routeIntent.getAnimationBundle();
            }
            smartRouteBuildRoute.withBundleAnimation(animationBundle);
            smartRouteBuildRoute.open();
            return true;
        }
        return false;
    }
}
