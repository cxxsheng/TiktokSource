package com.bytedance.caijing.sdk.infra.base.api.plugin.settings;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface IPluginSettingsHelper extends ICJService {
    IReportConfig getReportConfig();

    boolean isVip();
}
