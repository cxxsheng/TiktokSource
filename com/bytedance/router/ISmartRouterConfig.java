package com.bytedance.router;

import android.content.Context;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.plugin.SupportPluginCallback;
import java.util.List;

/* loaded from: classes44.dex */
public interface ISmartRouterConfig {
    List<IInterceptor> getBizInterceptorByHostPath(String str);

    List<IInterceptor> getCommonInterceptor();

    List<IInterceptor> getCommonListenInterceptor();

    Context getContext();

    IEventAbility getEventAbility();

    ExperimentConfig getExpConfig();

    ILogAbility getLogAbility();

    RoutesConfig getRoutesConfig();

    SupportPluginCallback getSupportPluginCallback();

    void injectInitInterceptors();
}
