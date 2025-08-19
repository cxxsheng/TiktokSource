package com.bytedance.caijing.sdk.infra.base.api.plugin.settings;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IPluginSettingsService extends ICJService {
    boolean enableDefaultWebGlobalConfig();

    boolean enableFontScale(String str);

    boolean enableGeckoCache(boolean z);

    JSONObject getRedirectJsWorkerConfig();

    Map<String, String> getSchemaAppendCommonParams(String str);

    Map<String, String> getUrlAppendCommonParams(String str);

    boolean isFontScaleUrl(String str);
}
