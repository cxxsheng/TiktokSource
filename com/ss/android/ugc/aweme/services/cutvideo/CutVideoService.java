package com.ss.android.ugc.aweme.services.cutvideo;

import X.C2181781AKf;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.cut.cover.DisplayVideoViewProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CutVideoService implements ICutVideoService {
    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideoService
    public CutVideoView getCutVideoView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CutVideoView cutVideoView = new CutVideoView(context);
        cutVideoView.setProxy(new C2181781AKf());
        return cutVideoView;
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.ICutVideoService
    public DisplayVideoView getDisplayVideoView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayVideoView displayVideoView = new DisplayVideoView(context);
        displayVideoView.setProxy(new DisplayVideoViewProxy());
        return displayVideoView;
    }
}
