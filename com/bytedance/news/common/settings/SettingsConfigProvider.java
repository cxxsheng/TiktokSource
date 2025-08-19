package com.bytedance.news.common.settings;

import X.C205029154m;
import com.bytedance.news.common.service.manager.IService;

/* loaded from: classes37.dex */
public interface SettingsConfigProvider extends IService {
    SettingsConfig getConfig();

    C205029154m getLazyConfig();
}
