package com.tt.miniapp.rtc.apihandler;

import X.AbstractC1796170wjU;
import X.C1796160wjT;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.rtc.MiniAppRtcService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class CreateRtcRoomContextApiHandler extends AbstractC1796170wjU {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateRtcRoomContextApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1796170wjU
    public ApiCallbackData handleApi(C1796160wjT paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        if (StringsKt__StringsKt.isBlank(str)) {
            return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "appId");
        }
        BaseOperateResult baseOperateResultCreateRtcContext = ((MiniAppRtcService) getContext().getService(MiniAppRtcService.class)).createRtcContext(str);
        if (baseOperateResultCreateRtcContext.isSuccess()) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        if (baseOperateResultCreateRtcContext.isFeatureNotSupportedError()) {
            return buildFeatureNotSupport();
        }
        String errMsg = baseOperateResultCreateRtcContext.getErrMsg();
        String str2 = "unknown error";
        if (errMsg != null) {
            if (StringsKt__StringsKt.isBlank(errMsg)) {
                errMsg = "unknown error";
            }
            str2 = errMsg;
        }
        return buildInternalError(str2);
    }
}
