package com.ss.android.ugc.aweme.playlet.playfailed;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletPlayFailedService implements IPlayletPlayFailedService {
    public static volatile PlayletPlayFailedService LIZ;

    public static PlayletPlayFailedService LIZLLL() {
        if (LIZ == null) {
            synchronized (PlayletPlayFailedService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletPlayFailedService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService
    public final boolean LIZJ(long j) {
        if (j == 0) {
            return true;
        }
        return PlayletPlayFailedUtils.LIZJ(j, null, "adapter_oldUrl");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService
    public final boolean LIZIZ(Aweme aweme, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (PlayletPlayFailedUtils.LIZIZ(aweme) && PlayletPlayFailedUtils.LIZLLL(aweme, from)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPlayFailedService
    public final boolean LIZ(long j, String sourceId, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (sourceId == null || sourceId.length() == 0 || j == 0) {
            return true;
        }
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(sourceId);
        if (awemeById == null || !PlayletPlayFailedUtils.LIZIZ(awemeById)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(from);
        sb.append('_');
        sb.append(sourceId);
        return PlayletPlayFailedUtils.LIZJ(j, null, StringBuilderCache.release(sb));
    }
}
