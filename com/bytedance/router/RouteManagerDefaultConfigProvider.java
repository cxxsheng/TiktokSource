package com.bytedance.router;

import android.content.Context;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.plugin.SupportPluginCallback;
import com.ss.android.ugc.aweme.launcher.config.impl.SmartRouterConfigImpl;
import java.util.List;

/* loaded from: classes44.dex */
public final class RouteManagerDefaultConfigProvider {
    public static void injectInitInterceptors() {
        SmartRouterConfigImpl.LIZ().injectInitInterceptors();
    }

    public static List<IInterceptor> getCommonInterceptor() {
        return SmartRouterConfigImpl.LIZ().getCommonInterceptor();
    }

    public static List<IInterceptor> getCommonListenInterceptor() {
        return SmartRouterConfigImpl.LIZ().getCommonListenInterceptor();
    }

    public static Context getContext() {
        return SmartRouterConfigImpl.LIZ().getContext();
    }

    public static IEventAbility getEventAbility() {
        return SmartRouterConfigImpl.LIZ().getEventAbility();
    }

    public static ExperimentConfig getExpConfig() {
        return SmartRouterConfigImpl.LIZ().getExpConfig();
    }

    public static ILogAbility getLogAbility() {
        return SmartRouterConfigImpl.LIZ().getLogAbility();
    }

    public static RoutesConfig getRoutesConfig() {
        return SmartRouterConfigImpl.LIZ().getRoutesConfig();
    }

    public static SupportPluginCallback getSupportPluginCallback() {
        return SmartRouterConfigImpl.LIZ().getSupportPluginCallback();
    }

    public static List<IInterceptor> getBizInterceptorByHostPath(String str) {
        return SmartRouterConfigImpl.LIZ().getBizInterceptorByHostPath(str);
    }
}
