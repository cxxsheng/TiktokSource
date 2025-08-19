package com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme;

import X.AbstractC2227311Bzi;
import X.C2227321Bzj;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.tt.miniapphost.bcauth.BCAuthHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CheckFollowAwemeStateApiHandler extends AbstractC2227311Bzi {
    public final Lazy LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckFollowAwemeStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 63));
    }

    @Override // X.AbstractC2227311Bzi
    public final void LIZ(final C2227321Bzj paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((AwemeService) this.LIZIZ.getValue()).hasAwemeDepend()) {
            callbackFeatureNotSupport();
            return;
        }
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new BCAuthHelper(context).checkBCAuthForUidWithSuffixBackup(getApiName(), paramParser.LIZ, new Function4<String, String, Boolean, String, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.CheckFollowAwemeStateApiHandler$handleApi$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Boolean bool, String str3) {
                String uid = str;
                String secUid = str2;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                BdpAppContext context2 = this.this$0.LIZ;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                new AwemeUserRequester(context2).LIZIZ(paramParser.LIZ, uid, secUid, new ALambdaS931S0100000_47(this.this$0, 41), new ALambdaS878S0100000_47(this.this$0, 59), new ALambdaS931S0100000_47(this.this$0, 42));
                return Unit.INSTANCE;
            }
        }, new ALambdaS878S0100000_47(this, 60), new ALambdaS931S0100000_47(this, 43), new ALambdaS878S0100000_47(this, 61), new ALambdaS878S0100000_47(this, 62), new ALambdaS842S0100000_11(this, 216), new ALambdaS931S0100000_47(this, 44));
    }
}
