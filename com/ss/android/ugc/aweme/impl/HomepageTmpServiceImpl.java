package com.ss.android.ugc.aweme.impl;

import com.ss.android.ugc.aweme.api.IHomepageTmpService;

/* loaded from: classes12.dex */
public final class HomepageTmpServiceImpl implements IHomepageTmpService {
    public static volatile HomepageTmpServiceImpl LIZ;

    public static HomepageTmpServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (HomepageTmpServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomepageTmpServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
