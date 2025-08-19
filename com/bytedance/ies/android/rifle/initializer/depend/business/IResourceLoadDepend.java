package com.bytedance.ies.android.rifle.initializer.depend.business;

import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import java.util.List;

/* loaded from: classes26.dex */
public interface IResourceLoadDepend {
    String getGeckoAccessKey();

    String getGeckoHost();

    String getGeckoLocalInfo();

    List<String> getOfflineHostPrefix();

    String getOfflineRootDir();

    IResourceLoadStrategy getResourceLoadStrategy();
}
