package com.ss.android.ugc.aweme.minigame_api.merge.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGamePluginServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;

/* loaded from: classes48.dex */
public class MiniGameServiceProxy {
    public static final String TAG = "MiniGameServiceProxy";
    public MicroAppLifeCycleListener mMicroAppLifeCycleListener;

    public static class InstanceHolder {
        public static final MiniGameServiceProxy INSTANCE = new MiniGameServiceProxy();
    }

    public static MiniGameServiceProxy inst() {
        return InstanceHolder.INSTANCE;
    }

    public MicroAppLifeCycleListener getMicroAppLifeCycleListener() {
        return this.mMicroAppLifeCycleListener;
    }

    public MiniGameServiceProxy() {
    }

    public IMergeMiniGameService getService() {
        return MiniGameServiceDefaultImpl.LJFF();
    }

    public void onMiniGameLitePluginBeforeLoad() {
        IMergeMiniGamePluginService iMergeMiniGamePluginServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMergeMiniGamePluginService.class, false);
        if (serviceFromMap != null) {
            iMergeMiniGamePluginServiceLIZ = (IMergeMiniGamePluginService) serviceFromMap;
        } else {
            iMergeMiniGamePluginServiceLIZ = MiniGamePluginServiceImpl.LIZ();
        }
        iMergeMiniGamePluginServiceLIZ.onMiniGameLitePluginBeforeLoad();
    }

    public void onMiniGamePluginBeforeLoad() {
        IMergeMiniGamePluginService iMergeMiniGamePluginServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMergeMiniGamePluginService.class, false);
        if (serviceFromMap != null) {
            iMergeMiniGamePluginServiceLIZ = (IMergeMiniGamePluginService) serviceFromMap;
        } else {
            iMergeMiniGamePluginServiceLIZ = MiniGamePluginServiceImpl.LIZ();
        }
        iMergeMiniGamePluginServiceLIZ.onMiniGamePluginBeforeLoad();
    }

    public void setMicroAppLifeCycleListener(MicroAppLifeCycleListener microAppLifeCycleListener) {
        this.mMicroAppLifeCycleListener = microAppLifeCycleListener;
    }

    public void loadSoDepend(String str) {
        IMergeMiniGamePluginService iMergeMiniGamePluginServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMergeMiniGamePluginService.class, false);
        if (serviceFromMap != null) {
            iMergeMiniGamePluginServiceLIZ = (IMergeMiniGamePluginService) serviceFromMap;
        } else {
            iMergeMiniGamePluginServiceLIZ = MiniGamePluginServiceImpl.LIZ();
        }
        iMergeMiniGamePluginServiceLIZ.loadSoDepend(str);
    }
}
