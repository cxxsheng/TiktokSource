package com.bytedance.minigame.merge.cpapi.impl.handler.media.video;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSaveVideoToPhotosAlbumApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SaveVideoToAlbumApiHandler extends AbsSaveVideoToPhotosAlbumApiHandler {
    public final String TAG;

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveVideoToAlbumApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "SaveVideoToAlbumApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSaveVideoToPhotosAlbumApiHandler
    public void handleApi(final AbsSaveVideoToPhotosAlbumApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        VideoService videoService = (VideoService) getContext().getService(VideoService.class);
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        videoService.saveVideoToAlbum(str, false, new VideoService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.video.SaveVideoToAlbumApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.ResultLessCallback
            public void onSucceed() {
                SaveVideoToAlbumApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.ResultLessCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                VideoService.Companion companion = VideoService.Companion;
                if (i == companion.getCAUSE_NO_SUCH_FILE()) {
                    SaveVideoToAlbumApiHandler.this.callbackNoSuchFile(paramParser.filePath);
                    return;
                }
                if (i == companion.getCAUSE_FILE_PERMISSION_DENIED()) {
                    SaveVideoToAlbumApiHandler.this.callbackNoFilePermission("read", paramParser.filePath);
                } else if (i == companion.getCAUSE_FORMAT_NOT_SUPPORT()) {
                    SaveVideoToAlbumApiHandler.this.callbackFormatNotSupport();
                } else {
                    SaveVideoToAlbumApiHandler.this.callbackUnknownError("saveVideoToAlbum");
                }
            }
        });
    }
}
