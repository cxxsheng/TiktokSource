package com.ss.android.ugc.aweme.launcher.config.impl;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.ExperimentConfig;
import com.bytedance.router.IEventAbility;
import com.bytedance.router.ILogAbility;
import com.bytedance.router.ISmartRouterConfig;
import com.bytedance.router.RoutesConfig;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.plugin.SupportPluginCallback;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.IInitAllService;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import java.util.List;

/* loaded from: classes21.dex */
public class SmartRouterConfigImpl implements ISmartRouterConfig {
    public static SmartRouterConfigImpl LIZIZ() {
        return new SmartRouterConfigImpl();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final List<IInterceptor> getCommonInterceptor() {
        return DeepLinkServiceImpl.LIZ().getSmartRouterCommonInterceptor();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final List<IInterceptor> getCommonListenInterceptor() {
        return DeepLinkServiceImpl.LIZ().getSmartRouterCommonListenInterceptor();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final IEventAbility getEventAbility() {
        return DeepLinkServiceImpl.LIZ().getSmartRouterEventAbility();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final ExperimentConfig getExpConfig() {
        return DeepLinkServiceImpl.LIZ().getSmartRouterExperimentConfig();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final ILogAbility getLogAbility() {
        return DeepLinkServiceImpl.LIZ().getSmartRouterLogAbility();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final RoutesConfig getRoutesConfig() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            return iInitAllServiceLJJI.getRoutesConfig();
        }
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final SupportPluginCallback getSupportPluginCallback() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            return iInitAllServiceLJJI.getSupportPluginCallback();
        }
        return null;
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final void injectInitInterceptors() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            iInitAllServiceLJJI.LJIL();
        }
    }

    public static ISmartRouterConfig LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartRouterConfig.class, false);
        if (serviceFromMap != null) {
            return (ISmartRouterConfig) serviceFromMap;
        }
        return new SmartRouterConfigImpl();
    }

    @Override // com.bytedance.router.ISmartRouterConfig
    public final List<IInterceptor> getBizInterceptorByHostPath(String str) {
        return DeepLinkServiceImpl.LIZ().getSmartRouterBizInterceptor(str);
    }
}
