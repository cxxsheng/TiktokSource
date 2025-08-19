package com.ss.android.ugc.aweme.playlet.service;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.FeedPlayletInnerEntranceModule;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdMaskModule;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletSeriesICPModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletModulesService implements IPlayletModulesService {
    public static volatile PlayletModulesService LIZ;

    public static PlayletModulesService LIZLLL() {
        if (LIZ == null) {
            synchronized (PlayletModulesService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletModulesService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletModulesService
    public final PlayletSeriesICPModule LIZIZ() {
        return new PlayletSeriesICPModule(R.id.sm7, true);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletModulesService
    public final PlayletAdMaskModule LIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new PlayletAdMaskModule(container);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletModulesService
    public final FeedPlayletInnerEntranceModule LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new FeedPlayletInnerEntranceModule(container);
    }
}
