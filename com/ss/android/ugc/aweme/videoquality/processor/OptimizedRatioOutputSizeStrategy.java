package com.ss.android.ugc.aweme.videoquality.processor;

import X.AbstractC756510TfC;
import X.C1I2B;
import X.C2268221DjV;
import X.C719740S4z;
import X.C756600TfL;
import X.C757090Tg8;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OptimizedRatioOutputSizeStrategy extends AbstractC756510TfC {
    public final String LIZJ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZJ;
    }

    @Override // X.AbstractC756510TfC
    public final boolean LIZJ(VideoPublishEditModel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source.isEnableOptimizedRatioMask();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizedRatioOutputSizeStrategy(C1I2B strategy, C719740S4z initParams) {
        super(strategy, initParams);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZJ = "OptimizedRatio";
    }

    @Override // X.AbstractC756510TfC
    public final CompileConfigResolution LIZIZ(VideoPublishEditModel source, C757090Tg8 baseParams) {
        int width;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        if (source.isCanvasPhoto()) {
            if (VideoPublishEditModelExtKt.LJIIJ(source) && !C2268221DjV.LIZ().LJIIZILJ().LJJJJ(source, false)) {
                C756600TfL.LIZ("OptimizedRatioOutputSizeStrategy canvasPhoto enableSinglePhotoWYSIWYG");
                width = baseParams.getOutputSize().getWidth();
            } else {
                C756600TfL.LIZ("OptimizedRatioOutputSizeStrategy canvasPhoto");
                if (baseParams.getOutputSize().getWidth() <= 1080 && baseParams.getOutputSize().getHeight() <= 1920) {
                    width = baseParams.getOutputSize().getWidth();
                } else {
                    width = 1080;
                }
            }
        } else {
            new ALambdaS543S0200000_18(this, baseParams, 97).invoke();
            width = baseParams.getOutputSize().getWidth();
        }
        return new CompileConfigResolution(width, (int) (width / 0.75f));
    }
}
