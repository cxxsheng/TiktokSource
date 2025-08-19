package com.bytedance.minigame.merge.cpapi.impl.handler.location;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.location.contextservice.LocationService;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetLocationApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetLocationApiHandler extends AbsGetLocationApiHandler {
    public final AtomicBoolean hasCalledBack;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLocationApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.hasCalledBack = new AtomicBoolean(false);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetLocationApiHandler
    public void handleApi(AbsGetLocationApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LocationService locationService = (LocationService) getContext().getService(LocationService.class);
        String str = paramParser.type;
        if (str == null) {
            str = "wgs84";
        }
        locationService.getLocation(str, new ExtendDataFetchListenerWrapper<GetLocationEntity, GetLocationEntity.FailType>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.location.GetLocationApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.location.GetLocationApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[GetLocationEntity.FailType.values().length];
                    try {
                        iArr[GetLocationEntity.FailType.LOCATE_FAIL.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.loc2.GetLocationApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[GetLocationEntity.FailType.INVALID_LAT_LNG.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.loc2.GetLocationApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[GetLocationEntity.FailType.PERMISSION_DENIED.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.loc2.GetLocationApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(GetLocationApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public void onSuccess(GetLocationEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (GetLocationApiHandler.this.hasCalledBack.compareAndSet(false, true)) {
                    AbsGetLocationApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetLocationApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.latitude(Double.valueOf(data.latitude));
                    callbackParamBuilderCreate.longitude(Double.valueOf(data.longitude));
                    callbackParamBuilderCreate.altitude(Double.valueOf(data.altitude));
                    callbackParamBuilderCreate.accuracy(Double.valueOf(data.accuracy));
                    callbackParamBuilderCreate.verticalAccuracy(Double.valueOf(data.verticalAccuracy));
                    callbackParamBuilderCreate.horizontalAccuracy(Double.valueOf(data.horizontalAccuracy));
                    callbackParamBuilderCreate.speed(Double.valueOf(data.speed));
                    callbackParamBuilderCreate.city(data.city);
                    SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().latitude(data.l…).city(data.city).build()");
                    GetLocationApiHandler.this.callbackOk(sandboxJsonObjectBuild);
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                onBusinessError((GetLocationEntity.FailType) r1, (ExtendDataFetchResult<GetLocationEntity, GetLocationEntity.FailType>) extendDataFetchResult);
            }

            public void onBusinessError(GetLocationEntity.FailType failType, ExtendDataFetchResult<GetLocationEntity, GetLocationEntity.FailType> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (GetLocationApiHandler.this.hasCalledBack.compareAndSet(false, true)) {
                    int i = WhenMappings.$EnumSwitchMapping$0[failType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                GetLocationApiHandler.this.callbackUnknownError("getLocation");
                                return;
                            } else {
                                GetLocationApiHandler.this.callbackPermissionDenied("user permission denied");
                                return;
                            }
                        }
                        GetLocationApiHandler.this.callbackInValidLatLng("invalid lat lng");
                        return;
                    }
                    GetLocationApiHandler getLocationApiHandler = GetLocationApiHandler.this;
                    String errMsg = operateResult.getErrMsg();
                    if (errMsg == null) {
                        errMsg = "";
                    }
                    getLocationApiHandler.callbackLocateFail(errMsg);
                }
            }
        });
    }
}
