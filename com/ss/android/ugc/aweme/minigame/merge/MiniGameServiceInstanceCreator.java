package com.ss.android.ugc.aweme.minigame.merge;

import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMiniGameServiceInstanceCreator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class MiniGameServiceInstanceCreator implements IMiniGameServiceInstanceCreator {
    public static volatile MiniGameServiceInstanceCreator LIZ;

    public static MiniGameServiceInstanceCreator LIZ() {
        if (LIZ == null) {
            synchronized (MiniGameServiceInstanceCreator.class) {
                if (LIZ == null) {
                    LIZ = new MiniGameServiceInstanceCreator();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.IServiceInstanceCreator
    public final IMergeMiniGameService getServiceInstance() {
        MiniGameService miniGameServiceInst = MiniGameService.inst();
        Intrinsics.checkNotNullExpressionValue(miniGameServiceInst, "inst(...)");
        return miniGameServiceInst;
    }
}
