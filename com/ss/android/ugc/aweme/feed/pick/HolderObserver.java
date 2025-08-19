package com.ss.android.ugc.aweme.feed.pick;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HolderObserver implements IHolderObserver {
    public static volatile HolderObserver LIZ;

    public static HolderObserver LIZJ() {
        if (LIZ == null) {
            synchronized (HolderObserver.class) {
                if (LIZ == null) {
                    LIZ = new HolderObserver();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.pick.IHolderObserver
    public final void LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    @Override // com.ss.android.ugc.aweme.feed.pick.IHolderObserver
    public final void LIZIZ(View rootView, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    @Override // com.ss.android.ugc.aweme.feed.pick.IHolderObserver
    public final void onDestroy() {
    }
}
