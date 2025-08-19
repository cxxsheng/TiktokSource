package com.bytedance.minigame.merge.cpapi.impl.handler.pay;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.pay.contextservice.PayService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RequestPaymentApiHandler extends AbsGameAsyncApiHandler {
    public PayService.IPayNotificationHolder mPayNotification;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        PayService payService = (PayService) getContext().getService(PayService.class);
        this.mPayNotification = payService.createPayNotification();
        payService.aliPay(apiInvokeInfo.getJsonParams().toString(), new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestPaymentApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                PayService.IPayNotificationHolder iPayNotificationHolder = RequestPaymentApiHandler.this.mPayNotification;
                if (iPayNotificationHolder != null) {
                    iPayNotificationHolder.cancel();
                }
                RequestPaymentApiHandler.this.callbackOk();
            }

            {
                super(RequestPaymentApiHandler.this);
            }

            @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onCommonError(BaseOperateResult operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                PayService.IPayNotificationHolder iPayNotificationHolder = RequestPaymentApiHandler.this.mPayNotification;
                if (iPayNotificationHolder != null) {
                    iPayNotificationHolder.cancel();
                }
                super.onCommonError(operateResult);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestPaymentApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
