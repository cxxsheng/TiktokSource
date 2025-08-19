package com.ss.android.ugc.aweme.legoImp.task.kmp.live;

import com.bytedance.kmp.live.service.ILiveEcomServiceApi;

/* loaded from: classes12.dex */
public final class LiveEcomServiceImpl implements ILiveEcomServiceApi {
    public static volatile LiveEcomServiceImpl LIZ;

    public static LiveEcomServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (LiveEcomServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveEcomServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
