package com.bytedance.ies.bullet.core;

import X.InterfaceC1506120pBf;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IEngineGlobalConfig {
    void config(BulletContext bulletContext, List<String> list);

    void createOrMergeBridgeRegistry(IBridgeService iBridgeService, boolean z);

    InterfaceC1506120pBf getBridgeRegistry();

    BulletContext getBulletContext();

    List<IBulletLoadLifeCycle> getBulletLifeCycleListenerList();

    Map<String, Object> getGlobalProps();

    void reset();

    void setBridgeRegistry(InterfaceC1506120pBf interfaceC1506120pBf);

    void setBulletContext(BulletContext bulletContext);

    void setBulletLifeCycleListenerList(List<IBulletLoadLifeCycle> list);

    void setGlobalProps(Map<String, Object> map);

    void updateBridgeRegister(boolean z, KitType kitType);

    void updateGlobalProps();
}
