package com.ss.android.ugc.aweme.feed.controller;

import X.C1690680tzL;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManagerProvider;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayerManagerProvider implements IPlayerManagerProvider {
    public static volatile PlayerManagerProvider LIZ;

    public static PlayerManagerProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (PlayerManagerProvider.class) {
                if (LIZ == null) {
                    LIZ = new PlayerManagerProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManagerProvider
    public final FeedPlayerWrapperV3 LIZ() {
        Lazy<FeedPlayerWrapperV3> lazy = FeedPlayerWrapperV3.LIZIZ;
        C1690680tzL c1690680tzL = lazy.getValue().LIZ;
        ISimPlayer player = DPlayerFeedUtilsKt.LJI();
        c1690680tzL.getClass();
        Intrinsics.checkNotNullParameter(player, "player");
        c1690680tzL.LIZ = player;
        return lazy.getValue();
    }
}
