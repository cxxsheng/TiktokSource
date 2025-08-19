package com.bytedance.router;

import android.content.Context;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.plugin.SupportPluginCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class SmartRouterConfigDefault implements ISmartRouterConfig {
    @Override // com.bytedance.router.ISmartRouterConfig
    public Context getContext() {
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public IEventAbility getEventAbility() {
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public ExperimentConfig getExpConfig() {
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public ILogAbility getLogAbility() {
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public RoutesConfig getRoutesConfig() {
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public SupportPluginCallback getSupportPluginCallback() {
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public void injectInitInterceptors() {
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public List<IInterceptor> getCommonInterceptor() {
        return new ArrayList();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public List<IInterceptor> getCommonListenInterceptor() {
        return new ArrayList();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public List<IInterceptor> getBizInterceptorByHostPath(String str) {
        return new ArrayList();
    }
}
