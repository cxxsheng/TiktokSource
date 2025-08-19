package com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud;

import X.C489900J2z;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ScCloudShowClientGame extends AbsAsyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        if (iBatManMangerLIZ != null) {
            iBatManMangerLIZ.LJIILLIIL("sc_client");
        }
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScCloudShowClientGame(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
