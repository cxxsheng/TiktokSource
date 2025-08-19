package com.bytedance.sdk.account.monitor.settings;

import com.bytedance.news.common.service.manager.IServiceProxy;
import com.bytedance.sdk.account.monitor.AccountMonitorDefaultConfigServiceImpl;
import java.util.Map;

/* loaded from: classes14.dex */
public class IAccountMonitorDefaultConfigService__ServiceProxy implements IServiceProxy<IAccountMonitorDefaultConfigService> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public IAccountMonitorDefaultConfigService newInstance() {
        return new AccountMonitorDefaultConfigServiceImpl();
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map<String, String> map) {
        map.put("com.bytedance.sdk.account.monitor.settings.IAccountMonitorDefaultConfigService", "com.bytedance.sdk.account.monitor.AccountMonitorDefaultConfigServiceImpl");
    }
}
