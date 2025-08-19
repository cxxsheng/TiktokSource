package com.bytedance.ies.ugc.aweme.hangout.service;

import X.C1123020fDl;
import X.C1270020j2r;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HangoutWidgetGuideLaunchInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        return HangoutWidgetGuideServiceImpl.a.LJIILL(routeIntent, null);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Bundle extras;
        Intent extra;
        Intent extra2;
        if (C1270020j2r.LIZ().LIZ) {
            if (routeIntent != null && (extra2 = routeIntent.getExtra()) != null) {
                extra2.putExtra("is_cold_launch", ProfileManager.VERSION);
            }
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZJ("onInterceptRoute is_cold_launch", "hangout_widget");
            if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                extras = extra.getExtras();
            } else {
                extras = null;
            }
            if (!C1123020fDl.LIZ && C1123020fDl.LIZJ == 0 && extras != null) {
                String string = extras.getString("is_cold_launch");
                String string2 = extras.getString("is_from_widget");
                String string3 = extras.getString("widget_type");
                LogLevel logLevel = LogLevel.VERBOSE;
                if (Intrinsics.areEqual(string, ProfileManager.VERSION) && Intrinsics.areEqual(string2, "true") && HangoutWidgetGuideServiceImpl.a.LIZJ(string3)) {
                    C1123020fDl.LIZIZ = string3;
                    C1123020fDl.LIZJ = System.currentTimeMillis();
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
