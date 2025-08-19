package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSaveImageToPhotosAlbumApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SaveImageToAlbumApiHandler extends AbsSaveImageToPhotosAlbumApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveImageToAlbumApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSaveImageToPhotosAlbumApiHandler
    public void handleApi(final AbsSaveImageToPhotosAlbumApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ImageService imageService = (ImageService) getContext().getService(ImageService.class);
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        imageService.saveImageToAlbum(str, false, new ImageService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.SaveImageToAlbumApiHandler.handleApi.1
            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback
            public void onSucceed() {
                SaveImageToAlbumApiHandler.this.callbackOk();
            }

            @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                if (i != 1) {
                    if (i != 2) {
                        if (i != 6) {
                            SaveImageToAlbumApiHandler.this.callbackUnknownError("saveImageToAlbum");
                            return;
                        } else {
                            SaveImageToAlbumApiHandler.this.callbackFormatNotSupport();
                            return;
                        }
                    }
                    SaveImageToAlbumApiHandler.this.callbackNoFilePermission("read", paramParser.filePath);
                    return;
                }
                SaveImageToAlbumApiHandler.this.callbackNoSuchFile(paramParser.filePath);
            }
        });
    }
}
