package com.ss.android.ugc.aweme.social.flow;

import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class RecordWithoutTabNameFlowControlUICamera implements IFlowControlUICamera {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(452));

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera
    public final String getUITag() {
        return "RecordWithoutTabNameFlowUICamera";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUICamera
    public final Map<String, String> getBottomTabCustomNameMap() {
        return (Map) this.LIZ.getValue();
    }
}
