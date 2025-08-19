package com.bytedance.minigame.merge.cpapi.impl.handler.open.verify;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStartPayFacialRecognitionVerifyApiHandler;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class StartPayFacialRecognitionVerifyApiHandler extends AbsStartPayFacialRecognitionVerifyApiHandler {
    public static final Companion Companion = new Companion();
    public static final Integer[] FAIL_ARRAY = {3001, 3200, 3999, 3100, 2200, 2201, 2203, 1800};

    public static final class Companion {
        public final Integer[] getFAIL_ARRAY() {
            return StartPayFacialRecognitionVerifyApiHandler.FAIL_ARRAY;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartPayFacialRecognitionVerifyApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStartPayFacialRecognitionVerifyApiHandler
    public void handleApi(AbsStartPayFacialRecognitionVerifyApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FacialVerifyService facialVerifyService = (FacialVerifyService) getContext().getService(FacialVerifyService.class);
        String str = paramParser.scene;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.scene");
        String str2 = paramParser.ticket;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.ticket");
        facialVerifyService.startPayFacialRecognitionVerify(str, str2, String.valueOf(paramParser.certAppId.intValue()), paramParser.payType, new FacialVerifyService.ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.verify.StartPayFacialRecognitionVerifyApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService.ResultCallback
            public void onResult(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pay verify code: ");
                sb.append(i);
                sb.append(" msg: ");
                sb.append(extraMsg);
                BdpLogger.i("StartPayFacialRecognitionVerifyApiHandler", StringBuilderCache.release(sb));
                if (ArraysKt___ArraysKt.contains(StartPayFacialRecognitionVerifyApiHandler.Companion.getFAIL_ARRAY(), Integer.valueOf(i))) {
                    StartPayFacialRecognitionVerifyApiHandler.this.callbackVerifyError(new SandboxJsonObject(extraMsg));
                } else {
                    StartPayFacialRecognitionVerifyApiHandler.this.callbackOk();
                }
            }
        });
    }
}
