package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IScreenManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetKeepScreenOnApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetKeepScreenOnApiHandler extends AbsSetKeepScreenOnApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetKeepScreenOnApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetKeepScreenOnApiHandler
    public void handleApi(AbsSetKeepScreenOnApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IScreenManager screenManager = ((DeviceService) getContext().getService(DeviceService.class)).getScreenManager();
        Boolean bool = paramParser.keepScreenOn;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.keepScreenOn");
        screenManager.setKeepScreenOnState(bool.booleanValue(), new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.SetKeepScreenOnApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                SetKeepScreenOnApiHandler.this.callbackOk();
            }

            {
                super(SetKeepScreenOnApiHandler.this);
            }
        });
    }
}
