package com.bytedance.minigame.merge.cpapi.impl.handler.screenrecord;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.minigame.merge.appbase.screen.UserScreenService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OperateUserScreenRecordAbilityApiHandler extends AbsGameAsyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean zAreEqual = Intrinsics.areEqual(getApiName(), "enableUserScreenRecord");
        if (BdpLocalAB.ForceRecord.getValue()) {
            zAreEqual = true;
        }
        ((UserScreenService) getContext().getService(UserScreenService.class)).operateUserScreenAbility(zAreEqual, true);
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateUserScreenRecordAbilityApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
