package com.ss.android.ugc.aweme.effect;

import X.C1I0N;
import X.InterfaceC841810WtU;

/* loaded from: classes49.dex */
public final class EditEffectPreferences_CukaieClosetFactory implements InterfaceC841810WtU {
    @Override // X.InterfaceC841810WtU
    public String closetName() {
        return "EditEffectConfig";
    }

    @Override // X.InterfaceC841810WtU
    public Object createCloset(C1I0N c1i0n) {
        return new EditEffectPreferences_CukaieClosetAdapter(c1i0n);
    }
}
