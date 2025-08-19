package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsMakePhoneCallApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MakePhoneApiHandler extends AbsMakePhoneCallApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MakePhoneApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsMakePhoneCallApiHandler
    public void handleApi(AbsMakePhoneCallApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ICallManager callManager = ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getCallManager();
        String str = paramParser.phoneNumber;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.phoneNumber");
        callManager.jumpPhoneCallPage(str, new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.device.MakePhoneApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                MakePhoneApiHandler.this.callbackOk();
            }

            {
                super(MakePhoneApiHandler.this);
            }
        });
    }
}
