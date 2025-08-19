package com.bytedance.minigame.merge.cpapi.impl.handler.media.image;

import android.text.TextUtils;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPreviewImageApiHandler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PreviewImageApiHandler extends AbsPreviewImageApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewImageApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPreviewImageApiHandler
    public void handleApi(AbsPreviewImageApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ArrayList arrayList = new ArrayList(paramParser.urls.length());
        int length = paramParser.urls.length();
        for (int i = 0; i < length; i++) {
            String strOptString = paramParser.urls.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "paramParser.urls.optString(i)");
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        if (arrayList.isEmpty()) {
            callbackNoValidImages();
        } else {
            ((ImageService) getContext().getService(ImageService.class)).previewImage(apiInvokeInfo.getJsonParams().toString(), arrayList, null, paramParser.current, new ImageService.ResultLessCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.media.image.PreviewImageApiHandler.handleApi.1
                @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback
                public void onSucceed() {
                    PreviewImageApiHandler.this.callbackOk();
                }

                @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback
                public void onFailed(int i2, String extraMsg) {
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    if (i2 != 3) {
                        if (i2 != 5) {
                            PreviewImageApiHandler.this.callbackUnknownError("previewImage");
                            return;
                        } else {
                            PreviewImageApiHandler.this.callbackNoValidImages();
                            return;
                        }
                    }
                    PreviewImageApiHandler.this.callbackInternalError(extraMsg);
                }
            });
        }
    }
}
