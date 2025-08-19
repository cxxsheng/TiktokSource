package com.bytedance.sdk.account.settings;

import com.bytedance.news.common.service.manager.IServiceProxy;
import java.util.Map;

/* loaded from: classes13.dex */
public class ISettingsGetter__ServiceProxy implements IServiceProxy<ISettingsGetter> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public ISettingsGetter newInstance() {
        return new SettingsGetterImpl();
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map<String, String> map) {
        map.put("com.bytedance.sdk.account.settings.ISettingsGetter", "com.bytedance.sdk.account.settings.SettingsGetterImpl");
    }
}
