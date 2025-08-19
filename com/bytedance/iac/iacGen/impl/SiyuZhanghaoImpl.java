package com.bytedance.iac.iacGen.impl;

import X.C0VXA;
import com.bytedance.iac.iacGen.api.SiyuZhanghaoApi;

/* loaded from: classes13.dex */
public final class SiyuZhanghaoImpl implements SiyuZhanghaoApi {
    public static volatile SiyuZhanghaoImpl LIZIZ;
    public final C0VXA LIZ;

    public static SiyuZhanghaoImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SiyuZhanghaoImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SiyuZhanghaoImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.SiyuZhanghaoApi
    public final C0VXA LIZ() {
        return this.LIZ;
    }

    public SiyuZhanghaoImpl() {
        new Object() { // from class: X.0VXE
        };
        this.LIZ = new C0VXA();
    }
}
