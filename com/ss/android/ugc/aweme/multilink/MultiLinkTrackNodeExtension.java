package com.ss.android.ugc.aweme.multilink;

import X.C03B7;
import X.C787702vg;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MultiLinkTrackNodeExtension implements TrackNodeExtension {
    public static volatile MultiLinkTrackNodeExtension a;

    public static MultiLinkTrackNodeExtension LJJIIJ() {
        if (a == null) {
            synchronized (MultiLinkTrackNodeExtension.class) {
                if (a == null) {
                    a = new MultiLinkTrackNodeExtension();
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
        String liveFloatWindowTypeForLog;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveFloatWindowTypeForLog = liveService.getLiveFloatWindowTypeForLog()) == null) {
            liveFloatWindowTypeForLog = "";
        }
        if (liveFloatWindowTypeForLog.length() > 0) {
            params.LIZJ(liveFloatWindowTypeForLog, "live_mini_window_type", false, "default");
        }
    }
}
