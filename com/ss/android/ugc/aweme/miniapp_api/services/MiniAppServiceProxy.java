package com.ss.android.ugc.aweme.miniapp_api.services;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPluginServiceImpl;

/* loaded from: classes48.dex */
public class MiniAppServiceProxy {
    public MicroAppLifeCycleListener mMicroAppLifeCycleListener;

    public static class InstanceHolder {
        public static final MiniAppServiceProxy INSTANCE = new MiniAppServiceProxy();
    }

    public static MiniAppServiceProxy inst() {
        return InstanceHolder.INSTANCE;
    }

    public MicroAppLifeCycleListener getMicroAppLifeCycleListener() {
        return this.mMicroAppLifeCycleListener;
    }

    public MiniAppServiceProxy() {
    }

    public IMiniAppService getService() {
        return LazyMiniAppService.Companion.get();
    }

    public void preloadService() {
        LazyMiniAppService.Companion.get().getRealService();
    }

    public void onMiniAppPluginAfterLoad() {
        IMiniAppPluginService iMiniAppPluginServiceLIZ;
        BdpManager inst = BdpManager.getInst();
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.COMMON;
        miniAppPluginSelector.getClass();
        inst.addPluginBdpRuntimeProvider(MiniAppPluginSelector.LIZ(bizType).LIZJ());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppPluginService.class, false);
        if (serviceFromMap != null) {
            iMiniAppPluginServiceLIZ = (IMiniAppPluginService) serviceFromMap;
        } else {
            iMiniAppPluginServiceLIZ = MiniAppPluginServiceImpl.LIZ();
        }
        iMiniAppPluginServiceLIZ.onMiniAppPluginAfterLoad();
    }

    public void setMicroAppLifeCycleListener(MicroAppLifeCycleListener microAppLifeCycleListener) {
        this.mMicroAppLifeCycleListener = microAppLifeCycleListener;
    }

    public void setInvokeHandler(IInvokeHandler iInvokeHandler) {
        LazyMiniAppService.Companion.setInvokeHandler(iInvokeHandler);
    }
}
