package com.bytedance.sdk.account.monitor;

import com.bytedance.news.common.service.manager.IServiceProxy;
import java.util.Map;

/* loaded from: classes13.dex */
public class IAccountSdkMonitorService__ServiceProxy implements IServiceProxy<IAccountSdkMonitorService> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public IAccountSdkMonitorService newInstance() {
        return new AccountSdkMonitorServiceImpl();
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map<String, String> map) {
        map.put("com.bytedance.sdk.account.monitor.IAccountSdkMonitorService", "com.bytedance.sdk.account.monitor.AccountSdkMonitorServiceImpl");
    }
}
