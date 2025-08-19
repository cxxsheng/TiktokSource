package com.ss.android.ugc.aweme.memories.serviceimpl;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesMobService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS0S2020000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesMobServiceImpl implements IMemoriesMobService {
    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesMobService
    public final void mobFlashbackEntranceClick(String enterFrom, String title, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(title, "title");
        CreativeMonitorExperiment.LJII("flashback_entrance_click", new ALambdaS0S2020000_29(enterFrom, title, z, z2, 0));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesMobService
    public final void mobFlashbackEntranceShow(String enterFrom, String title, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(title, "title");
        CreativeMonitorExperiment.LJII("flashback_entrance_show", new ALambdaS0S2020000_29(enterFrom, title, z, z2, 1));
    }
}
