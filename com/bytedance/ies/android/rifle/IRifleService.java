package com.bytedance.ies.android.rifle;

import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import X.InterfaceC1540970q5s;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.OnUpdateListener;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import java.util.List;

/* loaded from: classes26.dex */
public interface IRifleService {
    void dispatchEvent(EventType eventType, InterfaceC1513470pNW interfaceC1513470pNW);

    void init(RifleBuilder rifleBuilder);

    void initAsync();

    IRifleContainerHandler load(RifleLoaderBuilder rifleLoaderBuilder);

    IRiflePreRenderHandler preRender(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s);

    void preload(List<String> list, IResourceLoadDepend iResourceLoadDepend, OnUpdateListener onUpdateListener);

    void registerBridgeEventObserver(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1);

    void unRegisterBridgeEventObserver(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1);
}
