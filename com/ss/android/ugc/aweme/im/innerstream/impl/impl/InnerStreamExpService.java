package com.ss.android.ugc.aweme.im.innerstream.impl.impl;

import com.ss.android.ugc.aweme.im.innerstream.api.IInnerStreamExpService;

/* loaded from: classes12.dex */
public final class InnerStreamExpService implements IInnerStreamExpService {
    public static volatile InnerStreamExpService LIZ;

    public static InnerStreamExpService LIZ() {
        if (LIZ == null) {
            synchronized (InnerStreamExpService.class) {
                if (LIZ == null) {
                    LIZ = new InnerStreamExpService();
                }
            }
        }
        return LIZ;
    }
}
