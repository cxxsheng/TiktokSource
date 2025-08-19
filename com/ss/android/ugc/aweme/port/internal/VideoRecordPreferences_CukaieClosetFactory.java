package com.ss.android.ugc.aweme.port.internal;

import X.C1I0N;
import X.InterfaceC841810WtU;

/* loaded from: classes49.dex */
public final class VideoRecordPreferences_CukaieClosetFactory implements InterfaceC841810WtU {
    @Override // X.InterfaceC841810WtU
    public String closetName() {
        return "VideoRecord";
    }

    @Override // X.InterfaceC841810WtU
    public Object createCloset(C1I0N c1i0n) {
        return new VideoRecordPreferences_CukaieClosetAdapter(c1i0n);
    }
}
