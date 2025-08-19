package com.ss.android.ugc.aweme.proxy.service;

import X.C0ZU1;
import X.C937250aO8;
import X.InterfaceC937240aO7;
import X.InterfaceC937260aO9;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSDKService implements ILiveSDKService {
    public static final C937250aO8 Companion = new Object() { // from class: X.0aO8
    };
    public static volatile boolean isLiveInitSuccess;
    public boolean init;

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService, X.InterfaceC925630a5O
    public boolean getInit() {
        return this.init;
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService
    public ILiveService getLiveService() {
        return TTLiveService.getLiveService();
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService
    public boolean isLiveValid() {
        if (TTLiveService.getLiveService() != null && isLiveInitSuccess) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService, X.InterfaceC925630a5O
    public void setInit(boolean z) {
        this.init = z;
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService, X.InterfaceC925630a5O
    public void withLiveInit(boolean z) {
        if (z) {
            ((InterfaceC937240aO7) C0ZU1.LIZ(InterfaceC937240aO7.class)).initLive("SCENES_WITH_INIT");
        }
        setInit(z);
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService
    public <T extends IService> T getService(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t2 = (T) ServiceManager.LIZ(clz);
        if (t2 != null) {
            return t2;
        }
        if (!((InterfaceC937240aO7) C0ZU1.LIZ(InterfaceC937240aO7.class)).isLiveLegoTaskOpt() && !((InterfaceC937240aO7) C0ZU1.LIZ(InterfaceC937240aO7.class)).hasPluginInstalled()) {
            return null;
        }
        return (T) ServiceManager.getService(clz);
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService
    public <T extends IService> T getServiceWithLookup(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t2 = (T) ServiceManager.LIZ(clz);
        if (t2 != null) {
            return t2;
        }
        if (!((InterfaceC937240aO7) C0ZU1.LIZ(InterfaceC937240aO7.class)).hasPluginInstalled()) {
            return null;
        }
        return (T) ServiceManager.LJ(clz, true);
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService
    public <T extends IService> void registerService(Class<T> cls, T t2) {
        ServiceManager.registerService(cls, t2);
    }

    @Override // com.ss.android.ugc.aweme.proxy.service.ILiveSDKService
    public <T> void registerLazyService(Class<T> cls, InterfaceC937260aO9<T> interfaceC937260aO9) {
        ServiceManager.LIZIZ.put(cls, interfaceC937260aO9);
    }
}
