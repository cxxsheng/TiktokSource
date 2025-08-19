package com.bytedance.bdp.serviceapi.hostimpl.loader;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpLoaderService extends IBdpService {

    /* loaded from: classes47.dex */
    public interface LoadCallback {
        void complete(boolean z, String str);
    }

    void loadSoInHost(String str, LoadCallback loadCallback);

    boolean loadSoInHost(String str);
}
