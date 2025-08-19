package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.NovelApi;

/* loaded from: classes12.dex */
public final class NovelImpl implements NovelApi {
    public static volatile NovelImpl LIZ;

    public static NovelImpl LIZ() {
        if (LIZ == null) {
            synchronized (NovelImpl.class) {
                if (LIZ == null) {
                    LIZ = new NovelImpl();
                }
            }
        }
        return LIZ;
    }

    public NovelImpl() {
        new Object() { // from class: X.02lr
        };
    }
}
