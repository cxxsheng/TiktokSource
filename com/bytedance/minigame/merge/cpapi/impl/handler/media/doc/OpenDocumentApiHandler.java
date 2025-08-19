package com.bytedance.minigame.merge.cpapi.impl.handler.media.doc;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenDocumentApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OpenDocumentApiHandler extends AbsOpenDocumentApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenDocumentApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenDocumentApiHandler
    public void handleApi(final AbsOpenDocumentApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        DocumentService documentService = (DocumentService) getContext().getService(DocumentService.class);
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        documentService.openDocument(str, paramParser.fileName, paramParser.fileType, new DocumentService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.doc.OpenDocumentApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService.ResultLessCallback
            public void onSucceed() {
                OpenDocumentApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService.ResultLessCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                DocumentService.Companion companion = DocumentService.Companion;
                if (i == companion.getCAUSE_FORMAT_NOT_SUPPORT()) {
                    OpenDocumentApiHandler.this.callbackFormatNotSupport();
                    return;
                }
                if (i == companion.getCAUSE_INTERNAL_ERROR()) {
                    OpenDocumentApiHandler.this.callbackInternalError(extraMsg);
                    return;
                }
                if (i == companion.getCAUSE_FEATURE_NOT_SUPPORT()) {
                    OpenDocumentApiHandler.this.callbackFeatureNotSupport();
                    return;
                }
                if (i == companion.getCAUSE_NO_SUCH_FILE()) {
                    OpenDocumentApiHandler.this.callbackNoSuchFile(paramParser.filePath);
                } else if (i == companion.getCAUSE_FILE_PERMISSION_DENIED()) {
                    OpenDocumentApiHandler.this.callbackNoFilePermission("read", paramParser.filePath);
                } else {
                    OpenDocumentApiHandler.this.callbackUnknownError("openDocument");
                }
            }
        });
    }
}
