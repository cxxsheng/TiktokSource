package com.minigame.merge.miniapp.base.activity;

import X.InterfaceC1809310x4g;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;

/* loaded from: classes30.dex */
public abstract class ActivityServiceInterface extends ContextService<BdpAppContext> {
    public abstract void registerActivityLifecycleCallbacks(InterfaceC1809310x4g interfaceC1809310x4g);

    public abstract void unregisterActivityLifecycleCallbacks(InterfaceC1809310x4g interfaceC1809310x4g);

    public ActivityServiceInterface(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
