package com.ss.android.ugc.aweme.legoImp.task.kmp.live;

import com.bytedance.kmp.live.common.ILiveKMPPlayerService;

/* loaded from: classes12.dex */
public final class LiveKMPPlayerService implements ILiveKMPPlayerService {
    public static volatile LiveKMPPlayerService LIZ;

    public static LiveKMPPlayerService LJJLIIJ() {
        if (LIZ == null) {
            synchronized (LiveKMPPlayerService.class) {
                if (LIZ == null) {
                    LIZ = new LiveKMPPlayerService();
                }
            }
        }
        return LIZ;
    }
}
