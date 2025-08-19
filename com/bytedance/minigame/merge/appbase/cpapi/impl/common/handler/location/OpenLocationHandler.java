package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.location;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.location.contextservice.LocationService;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.OpenLocationEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsOpenLocationApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenLocationHandler extends AbsOpenLocationApiHandler {
    private final boolean isValidateLat(double d) {
        return d >= -90.0d && d <= 90.0d;
    }

    private final boolean isValidateLng(double d) {
        return d >= -180.0d && d <= 180.0d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLocationHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsOpenLocationApiHandler
    public void handleApi(AbsOpenLocationApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Double d = paramParser.latitude;
        Intrinsics.checkNotNullExpressionValue(d, "paramParser.latitude");
        double dDoubleValue = d.doubleValue();
        if (!isValidateLat(dDoubleValue)) {
            callbackInvalidLatitude();
            return;
        }
        Double d2 = paramParser.longitude;
        Intrinsics.checkNotNullExpressionValue(d2, "paramParser.longitude");
        double dDoubleValue2 = d2.doubleValue();
        if (!isValidateLng(dDoubleValue2)) {
            callbackInvalidLongitude();
            return;
        }
        LocationService locationService = (LocationService) getContext().getService(LocationService.class);
        String str = paramParser.name;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = paramParser.address;
        if (str3 != null) {
            str2 = str3;
        }
        Integer num = paramParser.scale;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.scale");
        int iIntValue = num.intValue();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(apiInvokeInfo.getJsonParams().toJson());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "apiInvokeInfo.getJsonParams().toJson().toString()");
        locationService.openLocation(new OpenLocationEntity(str, str2, dDoubleValue, dDoubleValue2, iIntValue, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.location.OpenLocationHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                OpenLocationHandler.this.callbackOk();
            }

            {
                super(OpenLocationHandler.this);
            }
        });
    }
}
