package com.ss.android.excitingvideo.dynamicad;

import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.ad.lynx.api.ILynxEnv;
import com.ss.android.ad.lynx.api.ILynxViewCreator;
import com.ss.android.ad.lynx.api.ITemplateCreator;
import com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class DynamicAdManager implements DeviceRegisterManager.OnDeviceConfigUpdateListener {
    public static DynamicAdManager sInstance;
    public boolean mDebug;
    public volatile boolean mDynamicAdEnable;

    public boolean isDebug() {
        return this.mDebug;
    }

    public DynamicAdManager() {
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(this);
    }

    public String getGeckoAccessKey() {
        if (this.mDebug) {
            return "fcf08185b444066e937c620e1a0d7beb";
        }
        return "bcdd42d938cedc2f1ecff19aa408854b";
    }

    public void initGeckox() {
        IGeckoTemplateService iGeckoTemplateService = (IGeckoTemplateService) BDAServiceManager.getService(IGeckoTemplateService.class);
        if (iGeckoTemplateService != null) {
            iGeckoTemplateService.initGeckoClient();
        }
    }

    public static DynamicAdManager getInstance() {
        if (sInstance == null) {
            synchronized (DynamicAdManager.class) {
                if (sInstance == null) {
                    sInstance = new DynamicAdManager();
                }
            }
        }
        return sInstance;
    }

    public synchronized boolean isDynamicAdEnable() {
        boolean z;
        if (!this.mDynamicAdEnable) {
            ILynxEnv iLynxEnv = (ILynxEnv) BDAServiceManager.getService(ILynxEnv.class);
            ILynxViewCreator iLynxViewCreator = (ILynxViewCreator) BDAServiceManager.getService(ILynxViewCreator.class);
            ITemplateCreator iTemplateCreator = (ITemplateCreator) BDAServiceManager.getService(ITemplateCreator.class);
            if (iLynxEnv != null && iLynxEnv.hasInited() && iLynxViewCreator != null && iTemplateCreator != null) {
                z = true;
            } else {
                z = false;
            }
            this.mDynamicAdEnable = z;
        }
        return this.mDynamicAdEnable;
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public void onDidLoadLocally(boolean z) {
        initGeckox();
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public void setMemoryCacheSize(int i) {
        if (BDAServiceManager.getService(ITemplateCreator.class) != null) {
            ((ITemplateCreator) BDAServiceManager.getService(ITemplateCreator.class)).setMemoryCacheSize(i);
        }
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public void onDeviceRegistrationInfoChanged(String str, String str2) {
        initGeckox();
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public void onRemoteConfigUpdate(boolean z, boolean z2) {
        initGeckox();
    }

    public boolean isEnableDynamic(VideoAd videoAd, int i) throws JSONException {
        boolean z;
        if (videoAd != null && videoAd.getAdMeta() != null) {
            z = true;
        } else {
            z = false;
        }
        monitorFallback(videoAd, z, i);
        if (isDynamicAdEnable() && z) {
            return true;
        }
        return false;
    }

    private void monitorFallback(VideoAd videoAd, boolean z, int i) throws JSONException {
        int i2 = 1;
        if (isDynamicAdEnable() && z) {
            return;
        }
        if (!isDynamicAdEnable()) {
            if (!z) {
                i2 = 2;
            }
        } else {
            i2 = 3;
        }
        ExcitingSdkMonitorUtils.monitorDynamicFallback(videoAd, false, i2, null, i);
    }
}
