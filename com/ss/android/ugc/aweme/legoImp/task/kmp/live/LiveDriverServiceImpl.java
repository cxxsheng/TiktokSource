package com.ss.android.ugc.aweme.legoImp.task.kmp.live;

import com.bytedance.kmp.live.util.ILiveDriverService;

/* loaded from: classes12.dex */
public final class LiveDriverServiceImpl implements ILiveDriverService {
    public static volatile LiveDriverServiceImpl LIZ;

    public static LiveDriverServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (LiveDriverServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveDriverServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
