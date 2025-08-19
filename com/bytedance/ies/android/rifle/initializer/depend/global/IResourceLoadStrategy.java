package com.bytedance.ies.android.rifle.initializer.depend.global;

import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import java.util.List;

/* loaded from: classes26.dex */
public interface IResourceLoadStrategy {
    void checkUpdate(IResourceLoadDepend iResourceLoadDepend, List<String> list, OnUpdateListener onUpdateListener);

    ILoaderDepender getDepender();

    ResourceLoadType getGeckoType();

    Object getNetworkImpl();

    String loadPrefetchConfig(IResourceLoadDepend iResourceLoadDepend);

    void updateHighPriority(IResourceLoadDepend iResourceLoadDepend, List<String> list);
}
