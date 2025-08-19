package com.ss.android.ugc.aweme.live;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveFilterTopLiveDefault implements ILiveFilterTopLive {
    @Override // com.ss.android.ugc.aweme.live.ILiveFilterTopLive
    public final void LIZ(List<Aweme> list) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveFilterTopLive
    public final void LIZIZ(Aweme aweme, String dropExtra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(dropExtra, "dropExtra");
    }
}
