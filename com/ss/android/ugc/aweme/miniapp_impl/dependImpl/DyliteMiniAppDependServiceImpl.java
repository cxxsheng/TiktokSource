package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteMiniAppDependServiceImpl extends MiniAppDependServiceImpl {
    public IGardenTaskDepend mGardenTaskDepend;

    @Override // com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl, com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService
    public IGardenTaskDepend getGardenTaskDepend() {
        if (this.mGardenTaskDepend == null) {
            this.mGardenTaskDepend = new f();
        }
        IGardenTaskDepend iGardenTaskDepend = this.mGardenTaskDepend;
        if (iGardenTaskDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGardenTaskDepend");
            return null;
        }
        return iGardenTaskDepend;
    }
}
