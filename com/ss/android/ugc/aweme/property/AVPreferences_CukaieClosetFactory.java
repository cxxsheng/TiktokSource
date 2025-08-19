package com.ss.android.ugc.aweme.property;

import X.C1I0N;
import X.InterfaceC841810WtU;

/* loaded from: classes13.dex */
public final class AVPreferences_CukaieClosetFactory implements InterfaceC841810WtU {
    @Override // X.InterfaceC841810WtU
    public String closetName() {
        return "av_settings.xml";
    }

    @Override // X.InterfaceC841810WtU
    public Object createCloset(C1I0N c1i0n) {
        return new AVPreferences_CukaieClosetAdapter(c1i0n);
    }
}
