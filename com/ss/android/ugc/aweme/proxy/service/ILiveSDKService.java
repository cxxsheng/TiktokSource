package com.ss.android.ugc.aweme.proxy.service;

import X.InterfaceC925640a5P;
import X.InterfaceC937260aO9;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.base.common.ServiceImpl;

@ServiceImpl("com.ss.android.ugc.aweme.proxy.service.LiveSDKService")
/* loaded from: classes16.dex */
public interface ILiveSDKService extends InterfaceC925640a5P {
    @Override // X.InterfaceC925630a5O
    /* synthetic */ boolean getInit();

    ILiveService getLiveService();

    <T extends IService> T getService(Class<T> cls);

    <T extends IService> T getServiceWithLookup(Class<T> cls);

    boolean isLiveValid();

    <T> void registerLazyService(Class<T> cls, InterfaceC937260aO9<T> interfaceC937260aO9);

    <T extends IService> void registerService(Class<T> cls, T t2);

    @Override // X.InterfaceC925630a5O
    /* synthetic */ void setInit(boolean z);

    @Override // X.InterfaceC925630a5O
    /* synthetic */ void withLiveInit(boolean z);
}
