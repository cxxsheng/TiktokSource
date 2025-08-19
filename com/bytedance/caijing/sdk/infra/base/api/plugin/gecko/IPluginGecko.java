package com.bytedance.caijing.sdk.infra.base.api.plugin.gecko;

import android.webkit.WebResourceResponse;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.List;

/* loaded from: classes26.dex */
public interface IPluginGecko extends ICJService {
    ICJGeckoConfig getGeckoConfig();

    WebResourceResponse loadCustomRes(String str);

    void preloadCustomRes(List<String> list);
}
