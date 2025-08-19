package com.bytedance.caijing.sdk.infra.base.api.plugin;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface PluginService extends ICJService {
    float getFontScale();

    String getGeckoXPath(Context context);

    String getLanguageTypeStr();

    String getRealVersion();

    int getStatusBarHeight(Context context);
}
