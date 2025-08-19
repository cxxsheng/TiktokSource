package com.ss.android.ugc.aweme.choosemusic;

import X.C2259971DQy;
import X.C2260181DRt;
import android.content.Context;
import com.ss.android.ugc.aweme.ktv.download.KtvResourceFetcher;
import com.ss.android.ugc.aweme.music.service.IKtvMusicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class KtvMusicService implements IKtvMusicService {
    public static volatile KtvMusicService LIZ;

    public static KtvMusicService LIZIZ() {
        if (LIZ == null) {
            synchronized (KtvMusicService.class) {
                if (LIZ == null) {
                    LIZ = new KtvMusicService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IKtvMusicService
    public final void LIZ(Context context, C2259971DQy request, C2260181DRt listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new KtvResourceFetcher(context).LIZIZ(request, listener);
    }
}
