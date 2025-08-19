package com.bytedance.badger;

import com.bytedance.news.common.service.manager.IServiceProxy;
import java.util.Map;

/* loaded from: classes48.dex */
public class IBadger__ServiceProxy implements IServiceProxy {
    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public void collectService(Map map) {
        map.put("com.bytedance.badger.IBadger", "com.bytedance.badger.BadgerCore");
    }

    @Override // com.bytedance.news.common.service.manager.IServiceProxy
    public IBadger newInstance() {
        return new BadgerCore();
    }
}
