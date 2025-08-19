package com.bytedance.iac.iacGen.impl;

import X.C2197951AtS;
import com.bytedance.iac.iacGen.api.MusicApi;

/* loaded from: classes42.dex */
public final class MusicImpl implements MusicApi {
    public static volatile MusicImpl LIZIZ;
    public final C2197951AtS LIZ = new C2197951AtS();

    public static MusicImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (MusicImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.MusicApi
    public final C2197951AtS LIZ() {
        return this.LIZ;
    }
}
