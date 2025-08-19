package com.ss.android.ugc.aweme.feed.trackevent;

import X.C03B7;
import X.C787702vg;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TestTrackNodeExtensionImpl implements TrackNodeExtension {
    public static volatile TestTrackNodeExtensionImpl a;

    public static TestTrackNodeExtensionImpl LJJIIJ() {
        if (a == null) {
            synchronized (TestTrackNodeExtensionImpl.class) {
                if (a == null) {
                    a = new TestTrackNodeExtensionImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }
}
