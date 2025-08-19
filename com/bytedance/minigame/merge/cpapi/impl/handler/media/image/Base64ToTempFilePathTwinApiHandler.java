package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsBase64ToTempFilePathApiHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public final class Base64ToTempFilePathTwinApiHandler extends AbsBase64ToTempFilePathApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Base64ToTempFilePathTwinApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsBase64ToTempFilePathApiHandler
    public ApiCallbackData handleApi(AbsBase64ToTempFilePathApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ImageService imageService = (ImageService) getContext().getService(ImageService.class);
        String str = paramParser.base64Data;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.base64Data");
        String str2 = paramParser.fileType;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.fileType");
        imageService.base64ToTempFilePath(str, str2, new ImageService.ResultCallback<String>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.Base64ToTempFilePathTwinApiHandler.handleApi.1
            /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
            public void onSucceed(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                Base64ToTempFilePathTwinApiHandler base64ToTempFilePathTwinApiHandler = this;
                AbsBase64ToTempFilePathApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsBase64ToTempFilePathApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.tempFilePath(result);
                objectRef2.element = base64ToTempFilePathTwinApiHandler.buildOkResult(callbackParamBuilderCreate.build());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
            public void onFailed(int i, String extraMsg) {
                T tBuildDecodeFail;
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                if (i != 4) {
                    if (i != 5) {
                        if (i != 8) {
                            Base64ToTempFilePathTwinApiHandler base64ToTempFilePathTwinApiHandler = this;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cause: ");
                            sb.append(i);
                            sb.append(", errMsg: ");
                            sb.append(extraMsg);
                            tBuildDecodeFail = base64ToTempFilePathTwinApiHandler.buildInternalError(StringBuilderCache.release(sb));
                        } else {
                            tBuildDecodeFail = this.buildSaveFileFail();
                        }
                    } else {
                        tBuildDecodeFail = this.buildBase64Error();
                    }
                } else {
                    tBuildDecodeFail = this.buildDecodeFail();
                }
                objectRef2.element = tBuildDecodeFail;
            }
        });
        T t2 = objectRef.element;
        if (t2 == 0) {
            return AbsApiHandler.buildUnknownError$default(this, "base64ToTempFilePath", null, 2, null);
        }
        Intrinsics.checkNotNull(t2);
        return (ApiCallbackData) t2;
    }
}
