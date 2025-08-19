package com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl;

import X.C1146260fpF;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteMiniGameDependServiceImpl extends MiniGameDependServiceImpl {
    public IMergeMiniGameGardenTaskDepend mGardenTaskDepend;

    @Override // com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl, com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService
    public IMergeMiniGameGardenTaskDepend getGardenTaskDepend() {
        if (this.mGardenTaskDepend == null) {
            this.mGardenTaskDepend = new C1146260fpF();
        }
        IMergeMiniGameGardenTaskDepend iMergeMiniGameGardenTaskDepend = this.mGardenTaskDepend;
        if (iMergeMiniGameGardenTaskDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGardenTaskDepend");
            return null;
        }
        return iMergeMiniGameGardenTaskDepend;
    }
}
