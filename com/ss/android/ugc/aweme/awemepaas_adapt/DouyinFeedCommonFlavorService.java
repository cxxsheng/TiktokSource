package com.ss.android.ugc.aweme.awemepaas_adapt;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.WorkType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DouyinFeedCommonFlavorService implements IFeedCommonFlavorService {
    public static volatile DouyinFeedCommonFlavorService LIZ;

    public static DouyinFeedCommonFlavorService LIZJ() {
        if (LIZ == null) {
            synchronized (DouyinFeedCommonFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DouyinFeedCommonFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IFeedCommonFlavorService
    public final WorkType LIZ() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IFeedCommonFlavorService
    public final String LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isNormalVideo()) {
            return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/co_creation/fc8905e8-257f-471c-934a-89666c9469cb.html";
        }
        return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/81c30f58-02ac-4618-b9ea-dafed4593c3e.html";
    }
}
