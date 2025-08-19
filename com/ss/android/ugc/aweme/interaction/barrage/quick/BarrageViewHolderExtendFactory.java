package com.ss.android.ugc.aweme.interaction.barrage.quick;

import X.C8244033v;
import X.InterfaceC1652660t01;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BarrageViewHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile BarrageViewHolderExtendFactory LIZ;

    public static BarrageViewHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (BarrageViewHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new BarrageViewHolderExtendFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final InterfaceC1652660t01 LIZIZ(VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new BarrageViewHolderExtend(param);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final boolean LIZ(int i, VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return !C8244033v.LIZ();
    }
}
