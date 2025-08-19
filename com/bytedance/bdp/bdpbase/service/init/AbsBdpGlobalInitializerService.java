package com.bytedance.bdp.bdpbase.service.init;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public abstract class AbsBdpGlobalInitializerService implements BdpGlobalInitializerService {
    public final AtomicBoolean a = new AtomicBoolean(false);

    public abstract void onInit();

    @Override // com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService
    public void init() {
        if (!this.a.getAndSet(true)) {
            onInit();
        }
    }
}
