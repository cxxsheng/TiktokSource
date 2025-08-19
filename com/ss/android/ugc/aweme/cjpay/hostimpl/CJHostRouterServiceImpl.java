package com.ss.android.ugc.aweme.cjpay.hostimpl;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface;
import com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;

/* loaded from: classes35.dex */
public final class CJHostRouterServiceImpl implements CJHostRouterService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 474));

    @Override // com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterService
    public final TTCJPayOpenSchemeWithContextInterface getOpenSchemeWithContextInterface() {
        return (TTCJPayOpenSchemeWithContextInterface) this.a.getValue();
    }
}
