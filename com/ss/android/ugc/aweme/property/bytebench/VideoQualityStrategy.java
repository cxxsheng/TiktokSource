package com.ss.android.ugc.aweme.property.bytebench;

import X.InterfaceC1778310wGg;
import X.InterfaceC1787470wVS;

/* loaded from: classes9.dex */
public interface VideoQualityStrategy extends InterfaceC1787470wVS {
    String avtools1080pMvPhotoVeSynthesisSettings();

    boolean enable1080pPhotoMv();

    boolean enableDefaultOpenHdVideo();

    boolean enableHdRecordResolution();

    boolean enableHighQualityVideo();

    int getVideoSizeIndex();

    int highQualityBitrateOfRecodeThreshold();

    int highQualityCompileVideoSizeIndex();

    String highQualityVeSynthesisSettings();

    String importCompileExternalSettings();

    boolean importHigherBenchmarkEnable();

    boolean importLowerBenchmarkEnable();

    String jingxuanAvtools1080pMvPhotoVeSynthesisSettings();

    boolean jingxuanEnable1080pPhotoMv();

    boolean jingxuanEnableDefaultOpenHdVideo();

    boolean jingxuanEnableDefaultOpenHdVideoV2();

    boolean jingxuanEnableHdRecordResolution();

    boolean jingxuanEnableHighQualityVideo();

    int jingxuanGetVideoSizeIndex();

    int jingxuanHighQualityBitrateOfRecodeThreshold();

    int jingxuanHighQualityCompileVideoSizeIndex();

    int jingxuanHighQualityCompileVideoSizeIndexV2();

    String jingxuanHighQualityVeSynthesisSettings();

    String jingxuanImportCompileExternalSettings();

    int jingxuanUploadVideoSizeIndex();

    float jingxuanVideoBitrate();

    int jingxuanVideoBitrateCategoryIndex();

    String jingxuanVideoQualityCompileParam();

    String livePhotoImageVESynthesisSettings();

    @Override // X.InterfaceC1787470wVS
    /* synthetic */ void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg);

    /* synthetic */ void updateValue();

    int uploadVideoSizeIndex();

    float videoBitrate();

    int videoBitrateCategoryIndex();

    String videoQualityCompileParam();
}
