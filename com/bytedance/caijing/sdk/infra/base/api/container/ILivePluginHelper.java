package com.bytedance.caijing.sdk.infra.base.api.container;

/* loaded from: classes47.dex */
public interface ILivePluginHelper {
    void checkLiveAvailableAndInstall(ILivePluginListener iLivePluginListener, SilentType silentType);

    boolean hasPluginInstalled();

    boolean hasPluginLoaded();
}
