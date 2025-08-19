package com.bytedance.minigame.merge.cpapi.impl.handler.location;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.location.contextservice.LocationService;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.ChooseLocationEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsChooseLocationApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ChooseLocationApiHandler extends AbsChooseLocationApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseLocationApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsChooseLocationApiHandler
    public void handleApi(AbsChooseLocationApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((LocationService) getContext().getService(LocationService.class)).chooseLocation(new ChooseLocationEntity(paramParser.latitude, paramParser.longitude, null, null), new SimpleDataFetchListenerWrapper<ChooseLocationEntity>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.location.ChooseLocationApiHandler.handleApi.1
            {
                super(ChooseLocationApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(ChooseLocationEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                AbsChooseLocationApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsChooseLocationApiHandler.CallbackParamBuilder.create();
                String str = data.name;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                callbackParamBuilderCreate.name(str);
                String str3 = data.address;
                if (str3 != null) {
                    str2 = str3;
                }
                callbackParamBuilderCreate.address(str2);
                Double d = data.latitude;
                Intrinsics.checkNotNull(d);
                callbackParamBuilderCreate.latitude(d);
                Double d2 = data.longitude;
                Intrinsics.checkNotNull(d2);
                callbackParamBuilderCreate.longitude(d2);
                SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().name(data.name.…data.longitude!!).build()");
                ChooseLocationApiHandler.this.callbackOk(sandboxJsonObjectBuild);
            }
        });
    }
}
