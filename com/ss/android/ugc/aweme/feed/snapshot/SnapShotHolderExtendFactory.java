package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1384410m1M;
import X.InterfaceC1652660t01;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SnapShotHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile SnapShotHolderExtendFactory LIZ;

    public static SnapShotHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (SnapShotHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new SnapShotHolderExtendFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final InterfaceC1652660t01 LIZIZ(final VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new C1384410m1M(param) { // from class: X.0t0I
            public int a;

            {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = -1;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIJJLI(View view) {
                if (this.a == 0 && SurfaceSnapShotService.INSTANCE.isV3Enable()) {
                    return true;
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIIIZ(int i, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.a = i;
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final boolean LIZ(int i, VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (SurfaceSnapShotService.INSTANCE.isV3Enable() && i == 0 && Intrinsics.areEqual(param.LJIIIIZZ, "homepage_hot")) {
            return true;
        }
        return false;
    }
}
