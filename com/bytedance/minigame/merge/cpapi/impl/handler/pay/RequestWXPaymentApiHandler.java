package com.bytedance.minigame.merge.cpapi.impl.handler.pay;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.serviceapi.hostimpl.pay.model.WxMpPayParamEntity;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.pay.contextservice.PayService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestWXPaymentApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RequestWXPaymentApiHandler extends AbsRequestWXPaymentApiHandler {
    public PayService.IPayNotificationHolder mPayNotification;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestWXPaymentApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestWXPaymentApiHandler
    public void handleApi(AbsRequestWXPaymentApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        PayService payService = (PayService) getContext().getService(PayService.class);
        WxMpPayParamEntity wxMpPayParamEntity = new WxMpPayParamEntity();
        wxMpPayParamEntity.setUserName(paramParser.userName);
        wxMpPayParamEntity.setPath(paramParser.path);
        Integer num = paramParser.miniprogramType;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.miniprogramType");
        wxMpPayParamEntity.setMiniProgramType(num.intValue());
        wxMpPayParamEntity.setOriginArgs(apiInvokeInfo.getJsonParams().toString());
        this.mPayNotification = payService.createPayNotification();
        payService.wxPay(wxMpPayParamEntity, new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestWXPaymentApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                PayService.IPayNotificationHolder iPayNotificationHolder = RequestWXPaymentApiHandler.this.mPayNotification;
                if (iPayNotificationHolder != null) {
                    iPayNotificationHolder.cancel();
                }
                RequestWXPaymentApiHandler.this.callbackOk();
            }

            {
                super(RequestWXPaymentApiHandler.this);
            }

            @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onCommonError(BaseOperateResult operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                PayService.IPayNotificationHolder iPayNotificationHolder = RequestWXPaymentApiHandler.this.mPayNotification;
                if (iPayNotificationHolder != null) {
                    iPayNotificationHolder.cancel();
                }
                super.onCommonError(operateResult);
            }
        });
    }
}
