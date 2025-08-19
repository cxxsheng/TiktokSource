package com.tt.miniapp.component.nativeview.video;

import X.AbstractC1804200wwR;
import X.C1804210wwS;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SetMediaVolumeApiHandler extends AbstractC1804200wwR {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetMediaVolumeApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1804200wwR
    public void handleApi(C1804210wwS paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object obj = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(obj, "paramParser.data");
        if (!(obj instanceof JSONObject)) {
            callbackInternalError("invalid params");
            return;
        }
        float fOptDouble = (float) ((JSONObject) obj).optDouble("value");
        if (fOptDouble >= 0.0f && fOptDouble <= 1.0f) {
            ((DeviceService) getContext().getService(DeviceService.class)).setSystemVolume(fOptDouble);
            callbackOk();
        } else {
            callbackParamOutOfRange("value", 0, 1);
        }
    }
}
