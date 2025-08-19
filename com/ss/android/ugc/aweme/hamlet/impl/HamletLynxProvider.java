package com.ss.android.ugc.aweme.hamlet.impl;

import com.ss.android.ugc.aweme.hamlet.api.IHamletLynxProvider;

/* loaded from: classes12.dex */
public final class HamletLynxProvider implements IHamletLynxProvider {
    public static volatile HamletLynxProvider LIZ;

    public static HamletLynxProvider LIZ() {
        if (LIZ == null) {
            synchronized (HamletLynxProvider.class) {
                if (LIZ == null) {
                    LIZ = new HamletLynxProvider();
                }
            }
        }
        return LIZ;
    }
}
