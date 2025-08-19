package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateSocketTaskApiHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class OperateSocketTaskApiHandler extends AbsOperateSocketTaskApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateSocketTaskApiHandler, com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public void preHandleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        byte[] dataFromArrayBuffer;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AbsOperateSocketTaskApiHandler.ParamParser paramParser = new AbsOperateSocketTaskApiHandler.ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        String str = paramParser.operationType;
        int iHashCode = str.hashCode();
        if (iHashCode != 3526536) {
            if (iHashCode == 94756344 && str.equals("close")) {
                NetRequestService netRequestService = (NetRequestService) getContext().getService(NetRequestService.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close socket, taskId: ");
                sb.append(paramParser.socketTaskId.intValue());
                sb.append(", code: ");
                sb.append(paramParser.code);
                sb.append(", reason: ");
                sb.append(paramParser.reason);
                BdpLogger.i("OperateSocketTaskApiHandler", StringBuilderCache.release(sb));
                Integer num = paramParser.socketTaskId;
                Intrinsics.checkNotNullExpressionValue(num, "paramParser.socketTaskId");
                netRequestService.closeSocket(num.intValue(), new SocketRequest.OperateTask.Close(paramParser.code, paramParser.reason), new SocketRequest.OperateTask.Callback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateSocketTaskApiHandler.preHandleApiInvoke.3
                    @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                    public void onOperateSuccess() {
                        OperateSocketTaskApiHandler.this.callbackOk();
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                    public void onOperateFail(SocketRequest.OperateTask.OperationFailType operationFailType) {
                        SocketRequest.OperateTask.Callback.DefaultImpls.onOperateFail(this, operationFailType);
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                    public void onOperateFail(SocketRequest.OperateTask.OperationFailType failType, String str2) {
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        OperateSocketTaskApiHandler.this.callbackCloseFail(str2);
                    }
                });
                return;
            }
        } else if (str.equals("send")) {
            Integer num2 = paramParser.socketTaskId;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.socketTaskId");
            int iIntValue = num2.intValue();
            JSONArray jSONArray = paramParser.__nativeBuffers__;
            if (jSONArray != null) {
                dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
            } else {
                dataFromArrayBuffer = null;
            }
            if (TextUtils.isEmpty(paramParser.data) && dataFromArrayBuffer == null) {
                callbackDataIsRequiredWhenSend();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("socketId: ");
            sb2.append(iIntValue);
            sb2.append('}');
            BdpLogger.d("OperateSocketTaskApiHandler", StringBuilderCache.release(sb2));
            ((NetRequestService) getContext().getService(NetRequestService.class)).sendSocketData(iIntValue, new SocketRequest.OperateTask.Send(paramParser.data, dataFromArrayBuffer), new SocketRequest.OperateTask.Callback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateSocketTaskApiHandler.preHandleApiInvoke.2
                @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                public void onOperateSuccess() {
                    OperateSocketTaskApiHandler.this.callbackOk();
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                public void onOperateFail(SocketRequest.OperateTask.OperationFailType operationFailType) {
                    SocketRequest.OperateTask.Callback.DefaultImpls.onOperateFail(this, operationFailType);
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.OperateTask.Callback
                public void onOperateFail(SocketRequest.OperateTask.OperationFailType failType, String str2) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    if (failType == SocketRequest.OperateTask.OperationFailType.WsNotConnect) {
                        OperateSocketTaskApiHandler.this.callbackSocketNotConnect();
                        return;
                    }
                    OperateSocketTaskApiHandler operateSocketTaskApiHandler = OperateSocketTaskApiHandler.this;
                    if (str2 == null || !(!StringsKt__StringsKt.isBlank(str2))) {
                        str2 = "operation fail";
                    }
                    operateSocketTaskApiHandler.callbackSendFail(str2);
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unknown operationType: ");
        sb3.append(paramParser.operationType);
        callbackInternalError(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateSocketTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
