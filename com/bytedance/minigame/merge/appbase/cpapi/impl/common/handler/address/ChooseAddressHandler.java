package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.address;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService;
import com.bytedance.minigame.merge.appbase.address.conetextservice.entity.ChooseAddressEntity;
import com.bytedance.minigame.merge.appbase.address.conetextservice.entity.ChooseAddressError;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsChooseAddressApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ChooseAddressHandler extends AbsChooseAddressApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseAddressHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsChooseAddressApiHandler
    public void handleApi(AbsChooseAddressApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AddressService addressService = (AddressService) getContext().getService(AddressService.class);
        String str = paramParser.addressId;
        if (str == null) {
            str = "";
        }
        addressService.chooseAddress(str, new ExtendDataFetchListenerWrapper<ChooseAddressEntity, ChooseAddressError>() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.address.ChooseAddressHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.address.ChooseAddressHandler$handleApi$1$WhenMappings */
            /* loaded from: classes42.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ChooseAddressError.values().length];
                    try {
                        iArr[ChooseAddressError.NOT_LOGIN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.cp.im.com.ha.add.ChooseAddressHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ChooseAddressError.EMPTY_ADDRESS_INFO.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.cp.im.com.ha.add.ChooseAddressHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(ChooseAddressHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public void onSuccess(ChooseAddressEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                AbsChooseAddressApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsChooseAddressApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.userName(data.userName);
                callbackParamBuilderCreate.postalCode(data.postalCode);
                callbackParamBuilderCreate.provinceName(data.provinceName);
                callbackParamBuilderCreate.cityName(data.cityName);
                callbackParamBuilderCreate.countyName(data.countyName);
                callbackParamBuilderCreate.detailInfo(data.detailInfo);
                callbackParamBuilderCreate.nationalCode(data.nationalCode);
                callbackParamBuilderCreate.telNumber(data.telNumber);
                SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().userName(data.u…r(data.telNumber).build()");
                ChooseAddressHandler.this.callbackOk(sandboxJsonObjectBuild);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                onBusinessError((ChooseAddressError) r1, (ExtendDataFetchResult<ChooseAddressEntity, ChooseAddressError>) extendDataFetchResult);
            }

            public void onBusinessError(ChooseAddressError failType, ExtendDataFetchResult<ChooseAddressEntity, ChooseAddressError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                int i = WhenMappings.$EnumSwitchMapping$0[failType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ChooseAddressHandler.this.callbackEmptyAddressInfo();
                        return;
                    }
                    return;
                }
                ChooseAddressHandler.this.callbackHostNotLogin();
            }
        });
    }
}
