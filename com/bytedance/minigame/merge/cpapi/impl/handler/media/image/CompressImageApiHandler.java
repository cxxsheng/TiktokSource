package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCompressImageApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CompressImageApiHandler extends AbsCompressImageApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompressImageApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCompressImageApiHandler
    public void handleApi(AbsCompressImageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ImageService imageService = (ImageService) getContext().getService(ImageService.class);
        String str = paramParser.src;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.src");
        Integer num = paramParser.quality;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.quality");
        imageService.compressImage(str, num.intValue(), new ImageService.ResultCallback<String>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.CompressImageApiHandler.handleApi.1
            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
            public void onSucceed(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                CompressImageApiHandler compressImageApiHandler = CompressImageApiHandler.this;
                AbsCompressImageApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCompressImageApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.tempFilePath(result);
                compressImageApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            CompressImageApiHandler.this.callbackUnknownError("compressImage");
                            return;
                        } else {
                            CompressImageApiHandler.this.callbackDecodeFailed();
                            return;
                        }
                    }
                    CompressImageApiHandler.this.callbackNoFilePermission("read", extraMsg);
                    return;
                }
                CompressImageApiHandler.this.callbackNoSuchFile(extraMsg);
            }
        });
    }
}
