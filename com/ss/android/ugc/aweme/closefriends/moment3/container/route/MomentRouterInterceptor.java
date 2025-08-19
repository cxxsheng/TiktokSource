package com.ss.android.ugc.aweme.closefriends.moment3.container.route;

import X.C1404970mYW;
import X.C1406090maK;
import X.C1406180maT;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.StoryFeedRouterWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentRouterInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "MomentRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String path;
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        } else {
            path = null;
        }
        return Intrinsics.areEqual(path, "/closefriends/moments");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String stringExtra;
        Intent extra;
        Intent extra2;
        IMomentFeedRouterService iMomentFeedRouterServiceLIZIZ;
        Intent extra3;
        Intent extra4 = null;
        if (routeIntent != null && (extra3 = routeIntent.getExtra()) != null) {
            stringExtra = extra3.getStringExtra("enter_type");
        } else {
            stringExtra = null;
        }
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && !Intrinsics.areEqual(stringExtra, "camera")) {
            MomentPageEnterParamsBuilder momentPageEnterParamsBuilder = new MomentPageEnterParamsBuilder(AFLambdaS387S0000000_29.get$arr$(46));
            if (routeIntent != null) {
                extra4 = routeIntent.getExtra();
            }
            C1406090maK.LIZ(extra4, new ALambdaS860S0100000_29(momentPageEnterParamsBuilder, 165));
            C1406180maT.LIZIZ.LJFF(context, StoryFeedRouterWrapper.LIZ(momentPageEnterParamsBuilder));
            return true;
        }
        if (routeIntent != null && (extra2 = routeIntent.getExtra()) != null && extra2.getBooleanExtra("route_from_moment_feed_router", false)) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentFeedRouterService.class, false);
            if (serviceFromMap != null) {
                iMomentFeedRouterServiceLIZIZ = (IMomentFeedRouterService) serviceFromMap;
            } else {
                iMomentFeedRouterServiceLIZIZ = MomentFeedRouterDefaultServiceImpl.LIZIZ();
            }
            return iMomentFeedRouterServiceLIZIZ.LIZ(context, routeIntent);
        }
        MomentPageEnterParamsBuilder momentPageEnterParamsBuilder2 = new MomentPageEnterParamsBuilder(AFLambdaS387S0000000_29.get$arr$(47));
        if (routeIntent != null) {
            extra = routeIntent.getExtra();
        } else {
            extra = null;
        }
        C1406090maK.LIZ(extra, new ALambdaS860S0100000_29(momentPageEnterParamsBuilder2, 166));
        C1404970mYW.LIZIZ(context, momentPageEnterParamsBuilder2, null);
        return true;
    }
}
