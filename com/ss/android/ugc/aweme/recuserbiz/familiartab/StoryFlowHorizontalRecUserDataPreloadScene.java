package com.ss.android.ugc.aweme.recuserbiz.familiartab;

import X.C104P;
import X.C105J;
import X.C19320010bT;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.recuser.service.IRecUserDataPreloadScene;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StoryFlowHorizontalRecUserDataPreloadScene implements IRecUserDataPreloadScene {
    public final String LIZ = "story_waterfall_insert_rec_uer_horizontal_list";

    public static StoryFlowHorizontalRecUserDataPreloadScene LIZIZ() {
        return new StoryFlowHorizontalRecUserDataPreloadScene();
    }

    @Override // com.ss.android.ugc.aweme.recuser.service.IRecUserDataPreloadScene
    public final String getSceneName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.recuser.service.IRecUserDataPreloadScene
    public final C104P LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Lazy<C105J> lazy = StoryListRecUserHorizontalHolder.n;
        return C19320010bT.LIZ(lifecycleOwner);
    }
}
