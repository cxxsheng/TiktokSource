package com.bytedance.creativex.camerakit.camera.session.builder;

import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeSessionRatioStrategyKey;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import java.lang.Enum;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public interface IStrategicalContextBuilder<KEY extends Enum<KEY>> extends ITransparentContextBuilder<KEY> {
    void LIZ(AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey, boolean z, boolean z2, Function1 function1);

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder
    /* synthetic */ void fitMode(VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode);

    /* synthetic */ void fpsRange(Integer num, Integer num2);

    /* synthetic */ void initCameraFacing(Integer num);

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder
    /* synthetic */ void outputSize(int i, int i2);

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder
    /* synthetic */ void previewRatio(PreviewRatio previewRatio);

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder
    /* synthetic */ void previewSize(int i, int i2);

    /* synthetic */ void previewStrategy(VECameraSettings.PREVIEW_SIZE_STRATEGY preview_size_strategy);

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ITransparentContextBuilder
    /* synthetic */ void renderSize(int i, int i2);
}
