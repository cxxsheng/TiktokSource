package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetClipboardDataApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetClipboardDataApiHandler extends AbsSetClipboardDataApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetClipboardDataApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetClipboardDataApiHandler
    public void handleApi(final AbsSetClipboardDataApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((DeviceServiceCn) getContext().getService(DeviceServiceCn.class)).getClipboardManager().setClipboardData(paramParser.data, new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.SetClipboardDataApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                SetClipboardDataApiHandler setClipboardDataApiHandler = SetClipboardDataApiHandler.this;
                AbsSetClipboardDataApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsSetClipboardDataApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data(paramParser.data);
                setClipboardDataApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(SetClipboardDataApiHandler.this);
            }
        });
    }
}
