package com.ss.android.ugc.aweme.cjpay.hostimpl;

import com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService;
import com.ss.android.ugc.aweme.local_test.services.cj.ICJAwemeLocalTestService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJLocalTestServiceImpl implements CJLocalTestService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(384));

    @Override // com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService
    public final boolean isAlogDebugEnv() {
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService
    public final void showCJH5DeprecatedTip() {
        ICJAwemeLocalTestService iCJAwemeLocalTestService = (ICJAwemeLocalTestService) this.a.getValue();
        if (iCJAwemeLocalTestService != null) {
            iCJAwemeLocalTestService.showCJH5DeprecatedTip();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService
    public final void showCJH5JSBRegisterFailMsg() {
        ICJAwemeLocalTestService iCJAwemeLocalTestService = (ICJAwemeLocalTestService) this.a.getValue();
        if (iCJAwemeLocalTestService != null) {
            iCJAwemeLocalTestService.showCJH5JSBRegisterFailMsg();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService
    public final void showCJH5OverrideFailMsg() {
        ICJAwemeLocalTestService iCJAwemeLocalTestService = (ICJAwemeLocalTestService) this.a.getValue();
        if (iCJAwemeLocalTestService != null) {
            iCJAwemeLocalTestService.showCJH5OverrideFailMsg();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService
    public final void showPluginNotReadyEnvTip() {
        ICJAwemeLocalTestService iCJAwemeLocalTestService = (ICJAwemeLocalTestService) this.a.getValue();
        if (iCJAwemeLocalTestService != null) {
            iCJAwemeLocalTestService.showPluginNotReadyEnvTip();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService
    public final void showCJAnnieXToast(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ICJAwemeLocalTestService iCJAwemeLocalTestService = (ICJAwemeLocalTestService) this.a.getValue();
        if (iCJAwemeLocalTestService != null) {
            iCJAwemeLocalTestService.showCJAnnieXToast(pageType);
        }
    }
}
