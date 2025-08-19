package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.merge.base.service.protocol.media.entity.ImageInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetImageInfoApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetImageInfoApiHandler extends AbsGetImageInfoApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetImageInfoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetImageInfoApiHandler
    public void handleApi(final AbsGetImageInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ImageService imageService = (ImageService) getContext().getService(ImageService.class);
        String str = paramParser.src;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.src");
        imageService.getImageInfo(str, new ImageService.ResultCallback<ImageInfo>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.GetImageInfoApiHandler.handleApi.1
            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
            public void onSucceed(ImageInfo result) {
                Intrinsics.checkNotNullParameter(result, "result");
                GetImageInfoApiHandler getImageInfoApiHandler = GetImageInfoApiHandler.this;
                AbsGetImageInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetImageInfoApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.width(Integer.valueOf(result.getWidth()));
                callbackParamBuilderCreate.height(Integer.valueOf(result.getHeight()));
                callbackParamBuilderCreate.path(result.getPath());
                callbackParamBuilderCreate.type(result.getType());
                getImageInfoApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                GetImageInfoApiHandler getImageInfoApiHandler = GetImageInfoApiHandler.this;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("cause: ");
                                sb.append(i);
                                sb.append(", errMsg: ");
                                sb.append(extraMsg);
                                getImageInfoApiHandler.callbackInternalError(StringBuilderCache.release(sb));
                                return;
                            }
                            GetImageInfoApiHandler.this.callbackDecodeFail();
                            return;
                        }
                        GetImageInfoApiHandler.this.callbackInternalError(extraMsg);
                        return;
                    }
                    GetImageInfoApiHandler.this.callbackNoFilePermission("read", paramParser.src);
                    return;
                }
                GetImageInfoApiHandler.this.callbackNoSuchFile(paramParser.src);
            }
        });
    }
}
