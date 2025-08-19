package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.hubble.module;

import X.C03E0;
import X.C0ZHL;
import X.C1201970hH6;
import X.C888020Ylp;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AiDoubleSkeletonCardHideModule extends BaseModule {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        NextLiveData<C1201970hH6> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) != null && (nextLiveData = searchAiStreamControlManageVMLIZ.a) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C03E0(new ALambdaS905S0100000_21(this, 157)));
        }
    }
}
