package com.ss.ugc.live.sdk.msg.config;

import X.C1DI3;
import com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher;

/* loaded from: classes44.dex */
public abstract class NetworkConfigV2 implements C1DI3 {
    @Override // X.C1DI3
    public int LIZJ() {
        return 15;
    }

    @Override // X.C1DI3
    public String LJ() {
        return null;
    }

    @Override // X.C1DI3
    public boolean LJI() {
        return false;
    }

    @Override // X.C1DI3
    public boolean LJIIIZ() {
        return true;
    }

    public long LJIIJJI() {
        return 8000L;
    }

    public UrlSwitcher LJIIL() {
        return null;
    }

    public String getDefaultWSPrivateProtocolUrl() {
        return null;
    }
}
