package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("text_mv_template_loading_resources")
/* loaded from: classes13.dex */
public final class TextMVTemplateLoadingSettings {

    @Group(isDefault = true, value = "default")
    public static final TextMVTemplateLoadingResources DEFAULT;
    public static final TextMVTemplateLoadingSettings INSTANCE = new TextMVTemplateLoadingSettings();
    public static final TextMVTemplateLoadingResources configResources;

    public final TextMVTemplateLoadingResources getConfigResources() {
        return configResources;
    }

    public final TextMVTemplateLoadingResources getDEFAULT() {
        return DEFAULT;
    }

    static {
        TextMVTemplateLoadingResources textMVTemplateLoadingResources = new TextMVTemplateLoadingResources(null, null, null);
        DEFAULT = textMVTemplateLoadingResources;
        configResources = (TextMVTemplateLoadingResources) SettingsManager.getInstance().getValueSafely("text_mv_template_loading_resources", TextMVTemplateLoadingResources.class, textMVTemplateLoadingResources);
    }
}
