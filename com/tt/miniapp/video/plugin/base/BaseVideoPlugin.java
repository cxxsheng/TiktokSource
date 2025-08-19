package com.tt.miniapp.video.plugin.base;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;

/* loaded from: classes43.dex */
public class BaseVideoPlugin implements IVideoPlugin {
    public IVideoPluginHost mPluginHost;

    @Override // com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return -1;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) {
        return false;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPlugin
    public IVideoPluginHost getHost() {
        return this.mPluginHost;
    }

    public VideoGestureSupportViewGroup getPluginMainContainer() {
        IVideoPluginHost host = getHost();
        if (host != null) {
            return host.getPluginMainContainer();
        }
        return null;
    }

    public Context getContext() {
        if (getHost() != null) {
            return getHost().getContext();
        }
        return null;
    }

    public MiniAppContext getHostMiniAppContext() {
        if (getHost() != null) {
            return getHost().getHostMiniAppContext();
        }
        return null;
    }

    public boolean isInSmallSize() {
        VideoGestureSupportViewGroup pluginMainContainer = getPluginMainContainer();
        if (pluginMainContainer != null) {
            if (pluginMainContainer.getWidth() <= 0 || pluginMainContainer.getWidth() >= DensityUtil.dip2px(getContext(), 250.0f)) {
                if (pluginMainContainer.getHeight() > 0 && pluginMainContainer.getHeight() < DensityUtil.dip2px(getContext(), 140.0f)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPlugin
    public void onRegister(IVideoPluginHost iVideoPluginHost) {
        setHost(iVideoPluginHost);
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPlugin
    public void setHost(IVideoPluginHost iVideoPluginHost) {
        this.mPluginHost = iVideoPluginHost;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPlugin
    public void onUnregister(IVideoPluginHost iVideoPluginHost) {
        setHost(null);
    }
}
