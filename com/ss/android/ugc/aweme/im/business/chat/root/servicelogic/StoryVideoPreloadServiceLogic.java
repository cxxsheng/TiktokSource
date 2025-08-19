package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0MXM;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StoryVideoPreloadServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
        C0MXM.LIZ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
        C0MXM.LIZ().LIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
        C0MXM.LIZ().LIZ = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryVideoPreloadServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
