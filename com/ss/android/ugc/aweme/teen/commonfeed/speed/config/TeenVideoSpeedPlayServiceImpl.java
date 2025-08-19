package com.ss.android.ugc.aweme.teen.commonfeed.speed.config;

import com.ss.android.ugc.aweme.teen.commonfeed.api.speed.ITeenVideoSpeedPlayService;
import com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenVideoSpeedPlayServiceImpl implements ITeenVideoSpeedPlayService {
    public static volatile TeenVideoSpeedPlayServiceImpl LIZIZ;
    public TeenVideoSpeedPlayModel LIZ;

    public static TeenVideoSpeedPlayServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (TeenVideoSpeedPlayServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TeenVideoSpeedPlayServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.speed.ITeenVideoSpeedPlayService
    public final void onVideoSpeedChange(TeenVideoSpeedPlayModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String aid = data.getAid();
        if (aid != null && aid.length() != 0) {
            this.LIZ = data;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0170  */
    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.speed.ITeenVideoSpeedPlayService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModel getVideoSpeed(com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModel r21) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.speed.config.TeenVideoSpeedPlayServiceImpl.getVideoSpeed(com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModel):com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModel");
    }
}
