package com.bytedance.minigame.merge.cpapi.impl.handler.pay;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.pay.contextservice.PayService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestWXH5PaymentApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RequestWXH5PaymentApiHandler extends AbsRequestWXH5PaymentApiHandler {
    public PayService.IPayNotificationHolder mPayNotification;
    public PayService mPayService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestWXH5PaymentApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.mPayService = (PayService) getContext().getService(PayService.class);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestWXH5PaymentApiHandler
    public void handleApi(AbsRequestWXH5PaymentApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Integer num = paramParser.x;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.x");
        int iIntValue = num.intValue();
        Integer num2 = paramParser.y;
        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.y");
        int iIntValue2 = num2.intValue();
        Integer num3 = paramParser.width;
        Intrinsics.checkNotNullExpressionValue(num3, "paramParser.width");
        int iIntValue3 = num3.intValue();
        Integer num4 = paramParser.height;
        Intrinsics.checkNotNullExpressionValue(num4, "paramParser.height");
        PayService.H5PayViewLocation h5PayViewLocation = new PayService.H5PayViewLocation(iIntValue, iIntValue2, iIntValue3, num4.intValue());
        PayService payService = this.mPayService;
        String str = paramParser.url;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
        String str2 = paramParser.referer;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.referer");
        payService.payOnH5(str, str2, h5PayViewLocation, new PayService.H5PayListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestWXH5PaymentApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService.H5PayListener
            public void onClientNotInstalled() {
                RequestWXH5PaymentApiHandler.this.callbackClientNoInstall();
            }

            @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService.H5PayListener
            public void onPayOk() {
                PayService.IPayNotificationHolder iPayNotificationHolder = RequestWXH5PaymentApiHandler.this.mPayNotification;
                if (iPayNotificationHolder != null) {
                    iPayNotificationHolder.cancel();
                }
                RequestWXH5PaymentApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService.H5PayListener
            public void onTriggerClientPay() {
                RequestWXH5PaymentApiHandler requestWXH5PaymentApiHandler = RequestWXH5PaymentApiHandler.this;
                requestWXH5PaymentApiHandler.mPayNotification = requestWXH5PaymentApiHandler.mPayService.createPayNotification();
            }

            @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService.H5PayListener
            public void onPayFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                PayService.IPayNotificationHolder iPayNotificationHolder = RequestWXH5PaymentApiHandler.this.mPayNotification;
                if (iPayNotificationHolder != null) {
                    iPayNotificationHolder.cancel();
                }
                RequestWXH5PaymentApiHandler.this.callbackPayFail(failMessage);
            }
        });
    }
}
