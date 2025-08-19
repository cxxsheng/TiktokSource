package com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability;

import X.AbstractC1805030wxm;
import X.C1805040wxn;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.AwemeUserRequester;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerCheckFollowAwemeStateApiHandler extends AbstractC1805030wxm {
    public final Lazy LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerCheckFollowAwemeStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 103));
    }

    @Override // X.AbstractC1805030wxm
    public final void LIZ(C1805040wxn paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((AwemeService) this.LIZIZ.getValue()).hasAwemeDepend()) {
            callbackFeatureNotSupport();
            return;
        }
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new AwemeUserRequester(context).LIZIZ(paramParser.LIZ, paramParser.LIZIZ, paramParser.LIZJ, new ALambdaS919S0100000_35(this, 96), new ALambdaS866S0100000_35(this, 102), new ALambdaS895S0100000_11(this, 15));
    }
}
