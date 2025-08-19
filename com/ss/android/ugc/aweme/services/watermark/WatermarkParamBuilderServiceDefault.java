package com.ss.android.ugc.aweme.services.watermark;

import X.C0TIK;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class WatermarkParamBuilderServiceDefault implements IWaterMarkService.IWatermarkParamBuilderService {
    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParamBuilderService
    public IWaterMarkService.IWatermarkParam createAILivePhotoWatermark(String str, int[] videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        return new WatermarkParamDefault();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParamBuilderService
    public IWaterMarkService.IWatermarkParam createWatermark(String str, String usernumber, String nickname, int[] watermarkSize) {
        Intrinsics.checkNotNullParameter(usernumber, "usernumber");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(watermarkSize, "watermarkSize");
        return new WatermarkParamDefault();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParamBuilderService
    public IWaterMarkService.IWatermarkParam createWatermark(int i, String videoPath, C0TIK c0tik, int[] videoSize, boolean z, String extFile, boolean z2) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(extFile, "extFile");
        return new WatermarkParamDefault();
    }
}
