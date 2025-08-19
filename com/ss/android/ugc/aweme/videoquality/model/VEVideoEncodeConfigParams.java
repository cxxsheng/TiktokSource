package com.ss.android.ugc.aweme.videoquality.model;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes49.dex */
public final class VEVideoEncodeConfigParams extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty bitrateMode$delegate;
    public final ReadWriteProperty enableAvInterLeave$delegate;
    public final ReadWriteProperty enableHdr10BitEncode$delegate;
    public final ReadWriteProperty enableHwBufferEncode$delegate;
    public final ReadWriteProperty enableRemuxVideo$delegate;
    public final ReadWriteProperty enableRemuxVideoForRotation$delegate;
    public final ReadWriteProperty enableRemuxVideoForShoot$delegate;
    public final ReadWriteProperty enableRemuxVideoRes$delegate;
    public final ReadWriteProperty encodeProfile$delegate;
    public final ReadWriteProperty encodeStandard$delegate;
    public final ReadWriteProperty externalSettingsJsonStr$delegate;
    public final ReadWriteProperty fps$delegate;
    public final ReadWriteProperty gopSize$delegate;
    public final ReadWriteProperty hwBps$delegate;
    public final ReadWriteProperty isEditPageSaveLocal$delegate;
    public final ReadWriteProperty isSupportHWEncoder$delegate;
    public final ReadWriteProperty lowPublishFps$delegate;
    public final ReadWriteProperty lowWatermarkFps$delegate;
    public final ReadWriteProperty outputSize$delegate;
    public String processorName;
    public final ReadWriteProperty publishFps$delegate;
    public final ReadWriteProperty reduceVEFileExport$delegate;
    public final ReadWriteProperty remuxVideoBitrate$delegate;
    public final ReadWriteProperty resizeMode$delegate;
    public final ReadWriteProperty resizeX$delegate;
    public final ReadWriteProperty resizeY$delegate;
    public String strategyName;
    public final ReadWriteProperty swMaxRate$delegate;
    public final ReadWriteProperty swPreset$delegate;
    public final ReadWriteProperty useSoftwareDecode$delegate;
    public final ReadWriteProperty videoBitrate$delegate;
    public final ReadWriteProperty videoHWOptBitrateEnableHD$delegate;
    public final ReadWriteProperty videoHWOptBitrateInLength$delegate;
    public final ReadWriteProperty videoHWOptBitrateOptBitrate$delegate;
    public final ReadWriteProperty watermarkParam$delegate;
    public final ReadWriteProperty watermarkSize$delegate;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public String getProcessorName() {
        return this.processorName;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public String getStrategyName() {
        return this.strategyName;
    }

    public final VEVideoEncodeSettings.ENCODE_BITRATE_MODE getBitrateMode() {
        return (VEVideoEncodeSettings.ENCODE_BITRATE_MODE) this.bitrateMode$delegate.getValue(this, $$delegatedProperties[11]);
    }

    public final VEVideoEncodeSettings.ENCODE_PROFILE getEncodeProfile() {
        return (VEVideoEncodeSettings.ENCODE_PROFILE) this.encodeProfile$delegate.getValue(this, $$delegatedProperties[13]);
    }

    public final VEVideoEncodeSettings.ENCODE_STANDARD getEncodeStandard() {
        return (VEVideoEncodeSettings.ENCODE_STANDARD) this.encodeStandard$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final String getExternalSettingsJsonStr() {
        return (String) this.externalSettingsJsonStr$delegate.getValue(this, $$delegatedProperties[17]);
    }

    public final CompileConfigResolution getOutputSize() {
        return (CompileConfigResolution) this.outputSize$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final VEVideoEncodeSettings.ENCODE_PRESET getSwPreset() {
        return (VEVideoEncodeSettings.ENCODE_PRESET) this.swPreset$delegate.getValue(this, $$delegatedProperties[15]);
    }

    public final VEWatermarkParam getWatermarkParam() {
        return (VEWatermarkParam) this.watermarkParam$delegate.getValue(this, $$delegatedProperties[26]);
    }

    public final CompileConfigResolution getWatermarkSize() {
        return (CompileConfigResolution) this.watermarkSize$delegate.getValue(this, $$delegatedProperties[25]);
    }

    public final boolean getEnableAvInterLeave() {
        return ((Boolean) this.enableAvInterLeave$delegate.getValue(this, $$delegatedProperties[16])).booleanValue();
    }

    public final boolean getEnableHdr10BitEncode() {
        return ((Boolean) this.enableHdr10BitEncode$delegate.getValue(this, $$delegatedProperties[32])).booleanValue();
    }

    public final boolean getEnableHwBufferEncode() {
        return ((Boolean) this.enableHwBufferEncode$delegate.getValue(this, $$delegatedProperties[9])).booleanValue();
    }

    public final boolean getEnableRemuxVideo() {
        return ((Boolean) this.enableRemuxVideo$delegate.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    public final boolean getEnableRemuxVideoForRotation() {
        return ((Boolean) this.enableRemuxVideoForRotation$delegate.getValue(this, $$delegatedProperties[5])).booleanValue();
    }

    public final boolean getEnableRemuxVideoForShoot() {
        return ((Boolean) this.enableRemuxVideoForShoot$delegate.getValue(this, $$delegatedProperties[6])).booleanValue();
    }

    public final int getEnableRemuxVideoRes() {
        return ((Number) this.enableRemuxVideoRes$delegate.getValue(this, $$delegatedProperties[7])).intValue();
    }

    public final int getFps() {
        return ((Number) this.fps$delegate.getValue(this, $$delegatedProperties[21])).intValue();
    }

    public final int getGopSize() {
        return ((Number) this.gopSize$delegate.getValue(this, $$delegatedProperties[23])).intValue();
    }

    public final int getHwBps() {
        return ((Number) this.hwBps$delegate.getValue(this, $$delegatedProperties[29])).intValue();
    }

    public final int getLowPublishFps() {
        return ((Number) this.lowPublishFps$delegate.getValue(this, $$delegatedProperties[27])).intValue();
    }

    public final int getLowWatermarkFps() {
        return ((Number) this.lowWatermarkFps$delegate.getValue(this, $$delegatedProperties[28])).intValue();
    }

    public final int getPublishFps() {
        return ((Number) this.publishFps$delegate.getValue(this, $$delegatedProperties[22])).intValue();
    }

    public final boolean getReduceVEFileExport() {
        return ((Boolean) this.reduceVEFileExport$delegate.getValue(this, $$delegatedProperties[33])).booleanValue();
    }

    public final int getRemuxVideoBitrate() {
        return ((Number) this.remuxVideoBitrate$delegate.getValue(this, $$delegatedProperties[24])).intValue();
    }

    public final int getResizeMode() {
        return ((Number) this.resizeMode$delegate.getValue(this, $$delegatedProperties[1])).intValue();
    }

    public final float getResizeX() {
        return ((Number) this.resizeX$delegate.getValue(this, $$delegatedProperties[2])).floatValue();
    }

    public final float getResizeY() {
        return ((Number) this.resizeY$delegate.getValue(this, $$delegatedProperties[3])).floatValue();
    }

    public final long getSwMaxRate() {
        return ((Number) this.swMaxRate$delegate.getValue(this, $$delegatedProperties[14])).longValue();
    }

    public final boolean getUseSoftwareDecode() {
        return ((Boolean) this.useSoftwareDecode$delegate.getValue(this, $$delegatedProperties[30])).booleanValue();
    }

    public final int getVideoBitrate() {
        return ((Number) this.videoBitrate$delegate.getValue(this, $$delegatedProperties[12])).intValue();
    }

    public final boolean getVideoHWOptBitrateEnableHD() {
        return ((Boolean) this.videoHWOptBitrateEnableHD$delegate.getValue(this, $$delegatedProperties[20])).booleanValue();
    }

    public final int getVideoHWOptBitrateInLength() {
        return ((Number) this.videoHWOptBitrateInLength$delegate.getValue(this, $$delegatedProperties[18])).intValue();
    }

    public final float getVideoHWOptBitrateOptBitrate() {
        return ((Number) this.videoHWOptBitrateOptBitrate$delegate.getValue(this, $$delegatedProperties[19])).floatValue();
    }

    public final boolean isEditPageSaveLocal() {
        return ((Boolean) this.isEditPageSaveLocal$delegate.getValue(this, $$delegatedProperties[31])).booleanValue();
    }

    public final boolean isSupportHWEncoder() {
        return ((Boolean) this.isSupportHWEncoder$delegate.getValue(this, $$delegatedProperties[8])).booleanValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "outputSize", "getOutputSize()Lcom/ss/android/ugc/aweme/videoquality/model/CompileConfigResolution;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "resizeMode", "getResizeMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "resizeX", "getResizeX()F", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "resizeY", "getResizeY()F", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableRemuxVideo", "getEnableRemuxVideo()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableRemuxVideoForRotation", "getEnableRemuxVideoForRotation()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableRemuxVideoForShoot", "getEnableRemuxVideoForShoot()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableRemuxVideoRes", "getEnableRemuxVideoRes()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "isSupportHWEncoder", "isSupportHWEncoder()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableHwBufferEncode", "getEnableHwBufferEncode()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "encodeStandard", "getEncodeStandard()Lcom/ss/android/vesdk/VEVideoEncodeSettings$ENCODE_STANDARD;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "bitrateMode", "getBitrateMode()Lcom/ss/android/vesdk/VEVideoEncodeSettings$ENCODE_BITRATE_MODE;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "videoBitrate", "getVideoBitrate()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "encodeProfile", "getEncodeProfile()Lcom/ss/android/vesdk/VEVideoEncodeSettings$ENCODE_PROFILE;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "swMaxRate", "getSwMaxRate()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "swPreset", "getSwPreset()Lcom/ss/android/vesdk/VEVideoEncodeSettings$ENCODE_PRESET;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableAvInterLeave", "getEnableAvInterLeave()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "externalSettingsJsonStr", "getExternalSettingsJsonStr()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "videoHWOptBitrateInLength", "getVideoHWOptBitrateInLength()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "videoHWOptBitrateOptBitrate", "getVideoHWOptBitrateOptBitrate()F", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "videoHWOptBitrateEnableHD", "getVideoHWOptBitrateEnableHD()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "fps", "getFps()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "publishFps", "getPublishFps()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "gopSize", "getGopSize()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        MutablePropertyReference1Impl mutablePropertyReference1Impl25 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "remuxVideoBitrate", "getRemuxVideoBitrate()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl25);
        MutablePropertyReference1Impl mutablePropertyReference1Impl26 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "watermarkSize", "getWatermarkSize()Lcom/ss/android/ugc/aweme/videoquality/model/CompileConfigResolution;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl26);
        MutablePropertyReference1Impl mutablePropertyReference1Impl27 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "watermarkParam", "getWatermarkParam()Lcom/ss/android/vesdk/VEWatermarkParam;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl27);
        MutablePropertyReference1Impl mutablePropertyReference1Impl28 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "lowPublishFps", "getLowPublishFps()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl28);
        MutablePropertyReference1Impl mutablePropertyReference1Impl29 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "lowWatermarkFps", "getLowWatermarkFps()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl29);
        MutablePropertyReference1Impl mutablePropertyReference1Impl30 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "hwBps", "getHwBps()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl30);
        MutablePropertyReference1Impl mutablePropertyReference1Impl31 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "useSoftwareDecode", "getUseSoftwareDecode()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl31);
        MutablePropertyReference1Impl mutablePropertyReference1Impl32 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "isEditPageSaveLocal", "isEditPageSaveLocal()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl32);
        MutablePropertyReference1Impl mutablePropertyReference1Impl33 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "enableHdr10BitEncode", "getEnableHdr10BitEncode()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl33);
        MutablePropertyReference1Impl mutablePropertyReference1Impl34 = new MutablePropertyReference1Impl(VEVideoEncodeConfigParams.class, "reduceVEFileExport", "getReduceVEFileExport()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl34);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24, mutablePropertyReference1Impl25, mutablePropertyReference1Impl26, mutablePropertyReference1Impl27, mutablePropertyReference1Impl28, mutablePropertyReference1Impl29, mutablePropertyReference1Impl30, mutablePropertyReference1Impl31, mutablePropertyReference1Impl32, mutablePropertyReference1Impl33, mutablePropertyReference1Impl34};
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public void setProcessorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.processorName = str;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public void setStrategyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.strategyName = str;
    }

    public final void setEditPageSaveLocal(boolean z) {
        this.isEditPageSaveLocal$delegate.setValue(this, $$delegatedProperties[31], Boolean.valueOf(z));
    }

    public final void setEnableAvInterLeave(boolean z) {
        this.enableAvInterLeave$delegate.setValue(this, $$delegatedProperties[16], Boolean.valueOf(z));
    }

    public final void setEnableHdr10BitEncode(boolean z) {
        this.enableHdr10BitEncode$delegate.setValue(this, $$delegatedProperties[32], Boolean.valueOf(z));
    }

    public final void setEnableHwBufferEncode(boolean z) {
        this.enableHwBufferEncode$delegate.setValue(this, $$delegatedProperties[9], Boolean.valueOf(z));
    }

    public final void setEnableRemuxVideo(boolean z) {
        this.enableRemuxVideo$delegate.setValue(this, $$delegatedProperties[4], Boolean.valueOf(z));
    }

    public final void setEnableRemuxVideoForRotation(boolean z) {
        this.enableRemuxVideoForRotation$delegate.setValue(this, $$delegatedProperties[5], Boolean.valueOf(z));
    }

    public final void setEnableRemuxVideoForShoot(boolean z) {
        this.enableRemuxVideoForShoot$delegate.setValue(this, $$delegatedProperties[6], Boolean.valueOf(z));
    }

    public final void setEnableRemuxVideoRes(int i) {
        this.enableRemuxVideoRes$delegate.setValue(this, $$delegatedProperties[7], Integer.valueOf(i));
    }

    public final void setExternalSettingsJsonStr(String str) {
        this.externalSettingsJsonStr$delegate.setValue(this, $$delegatedProperties[17], str);
    }

    public final void setFps(int i) {
        this.fps$delegate.setValue(this, $$delegatedProperties[21], Integer.valueOf(i));
    }

    public final void setGopSize(int i) {
        this.gopSize$delegate.setValue(this, $$delegatedProperties[23], Integer.valueOf(i));
    }

    public final void setHwBps(int i) {
        this.hwBps$delegate.setValue(this, $$delegatedProperties[29], Integer.valueOf(i));
    }

    public final void setLowPublishFps(int i) {
        this.lowPublishFps$delegate.setValue(this, $$delegatedProperties[27], Integer.valueOf(i));
    }

    public final void setLowWatermarkFps(int i) {
        this.lowWatermarkFps$delegate.setValue(this, $$delegatedProperties[28], Integer.valueOf(i));
    }

    public final void setOutputSize(CompileConfigResolution compileConfigResolution) {
        Intrinsics.checkNotNullParameter(compileConfigResolution, "<set-?>");
        this.outputSize$delegate.setValue(this, $$delegatedProperties[0], compileConfigResolution);
    }

    public final void setPublishFps(int i) {
        this.publishFps$delegate.setValue(this, $$delegatedProperties[22], Integer.valueOf(i));
    }

    public final void setReduceVEFileExport(boolean z) {
        this.reduceVEFileExport$delegate.setValue(this, $$delegatedProperties[33], Boolean.valueOf(z));
    }

    public final void setRemuxVideoBitrate(int i) {
        this.remuxVideoBitrate$delegate.setValue(this, $$delegatedProperties[24], Integer.valueOf(i));
    }

    public final void setResizeMode(int i) {
        this.resizeMode$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    public final void setResizeX(float f) {
        this.resizeX$delegate.setValue(this, $$delegatedProperties[2], Float.valueOf(f));
    }

    public final void setResizeY(float f) {
        this.resizeY$delegate.setValue(this, $$delegatedProperties[3], Float.valueOf(f));
    }

    public final void setSupportHWEncoder(boolean z) {
        this.isSupportHWEncoder$delegate.setValue(this, $$delegatedProperties[8], Boolean.valueOf(z));
    }

    public final void setSwMaxRate(long j) {
        this.swMaxRate$delegate.setValue(this, $$delegatedProperties[14], Long.valueOf(j));
    }

    public final void setUseSoftwareDecode(boolean z) {
        this.useSoftwareDecode$delegate.setValue(this, $$delegatedProperties[30], Boolean.valueOf(z));
    }

    public final void setVideoBitrate(int i) {
        this.videoBitrate$delegate.setValue(this, $$delegatedProperties[12], Integer.valueOf(i));
    }

    public final void setVideoHWOptBitrateEnableHD(boolean z) {
        this.videoHWOptBitrateEnableHD$delegate.setValue(this, $$delegatedProperties[20], Boolean.valueOf(z));
    }

    public final void setVideoHWOptBitrateInLength(int i) {
        this.videoHWOptBitrateInLength$delegate.setValue(this, $$delegatedProperties[18], Integer.valueOf(i));
    }

    public final void setVideoHWOptBitrateOptBitrate(float f) {
        this.videoHWOptBitrateOptBitrate$delegate.setValue(this, $$delegatedProperties[19], Float.valueOf(f));
    }

    public final void setWatermarkParam(VEWatermarkParam vEWatermarkParam) {
        this.watermarkParam$delegate.setValue(this, $$delegatedProperties[26], vEWatermarkParam);
    }

    public final void setBitrateMode(VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode) {
        Intrinsics.checkNotNullParameter(encode_bitrate_mode, "<set-?>");
        this.bitrateMode$delegate.setValue(this, $$delegatedProperties[11], encode_bitrate_mode);
    }

    public final void setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE encode_profile) {
        Intrinsics.checkNotNullParameter(encode_profile, "<set-?>");
        this.encodeProfile$delegate.setValue(this, $$delegatedProperties[13], encode_profile);
    }

    public final void setEncodeStandard(VEVideoEncodeSettings.ENCODE_STANDARD encode_standard) {
        Intrinsics.checkNotNullParameter(encode_standard, "<set-?>");
        this.encodeStandard$delegate.setValue(this, $$delegatedProperties[10], encode_standard);
    }

    public final void setSwPreset(VEVideoEncodeSettings.ENCODE_PRESET encode_preset) {
        Intrinsics.checkNotNullParameter(encode_preset, "<set-?>");
        this.swPreset$delegate.setValue(this, $$delegatedProperties[15], encode_preset);
    }

    public final void setWatermarkSize(CompileConfigResolution compileConfigResolution) {
        Intrinsics.checkNotNullParameter(compileConfigResolution, "<set-?>");
        this.watermarkSize$delegate.setValue(this, $$delegatedProperties[25], compileConfigResolution);
    }

    public VEVideoEncodeConfigParams(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.processorName = processorName;
        this.strategyName = strategyName;
        final CompileConfigResolution compileConfigResolution = new CompileConfigResolution(576, 1024);
        this.outputSize$delegate = new ObservableProperty<CompileConfigResolution>(compileConfigResolution) { // from class: X.1I8l
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, CompileConfigResolution compileConfigResolution2, CompileConfigResolution compileConfigResolution3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json = String.valueOf(compileConfigResolution2);
                    } else {
                        json = CukaieManifest.LJ().toJson(compileConfigResolution2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json2 = String.valueOf(compileConfigResolution3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(compileConfigResolution3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final int i = 2;
        this.resizeMode$delegate = new ObservableProperty<Integer>(i) { // from class: X.1I8u
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$2", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final Float fValueOf = Float.valueOf(0.0f);
        this.resizeX$delegate = new ObservableProperty<Float>(fValueOf) { // from class: X.1I8f
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Float f, Float f2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Float.class)) {
                        json = String.valueOf(f);
                    } else {
                        json = CukaieManifest.LJ().toJson(f);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$3", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Float.class)) {
                        json2 = String.valueOf(f2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(f2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$3", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.resizeY$delegate = new ObservableProperty<Float>(fValueOf) { // from class: X.1I8g
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Float f, Float f2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Float.class)) {
                        json = String.valueOf(f);
                    } else {
                        json = CukaieManifest.LJ().toJson(f);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$4", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Float.class)) {
                        json2 = String.valueOf(f2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(f2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$4", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final Boolean bool = Boolean.FALSE;
        this.enableRemuxVideo$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I8y
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$5", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$5", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.enableRemuxVideoForRotation$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I8z
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$6", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$6", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.enableRemuxVideoForShoot$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I90
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$7", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$7", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final int i2 = -1;
        this.enableRemuxVideoRes$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8j
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$8", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$8", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.isSupportHWEncoder$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I91
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$9", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$9", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.enableHwBufferEncode$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I8x
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$10", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$10", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final VEVideoEncodeSettings.ENCODE_STANDARD encode_standard = VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264;
        this.encodeStandard$delegate = new ObservableProperty<VEVideoEncodeSettings.ENCODE_STANDARD>(encode_standard) { // from class: X.1I95
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, VEVideoEncodeSettings.ENCODE_STANDARD encode_standard2, VEVideoEncodeSettings.ENCODE_STANDARD encode_standard3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_STANDARD.class)) {
                        json = String.valueOf(encode_standard2);
                    } else {
                        json = CukaieManifest.LJ().toJson(encode_standard2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$11", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_STANDARD.class)) {
                        json2 = String.valueOf(encode_standard3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(encode_standard3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$11", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode = VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
        this.bitrateMode$delegate = new ObservableProperty<VEVideoEncodeSettings.ENCODE_BITRATE_MODE>(encode_bitrate_mode) { // from class: X.1I96
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode2, VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.class)) {
                        json = String.valueOf(encode_bitrate_mode2);
                    } else {
                        json = CukaieManifest.LJ().toJson(encode_bitrate_mode2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$12", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.class)) {
                        json2 = String.valueOf(encode_bitrate_mode3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(encode_bitrate_mode3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$12", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final int i3 = 4194304;
        this.videoBitrate$delegate = new ObservableProperty<Integer>(i3) { // from class: X.1I8h
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$13", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$13", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final VEVideoEncodeSettings.ENCODE_PROFILE encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
        this.encodeProfile$delegate = new ObservableProperty<VEVideoEncodeSettings.ENCODE_PROFILE>(encode_profile) { // from class: X.1I97
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, VEVideoEncodeSettings.ENCODE_PROFILE encode_profile2, VEVideoEncodeSettings.ENCODE_PROFILE encode_profile3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_PROFILE.class)) {
                        json = String.valueOf(encode_profile2);
                    } else {
                        json = CukaieManifest.LJ().toJson(encode_profile2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$14", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_PROFILE.class)) {
                        json2 = String.valueOf(encode_profile3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(encode_profile3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$14", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final long j = 15000000L;
        this.swMaxRate$delegate = new ObservableProperty<Long>(j) { // from class: X.1I8i
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Long l, Long l2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Long.class)) {
                        json = String.valueOf(l);
                    } else {
                        json = CukaieManifest.LJ().toJson(l);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$15", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Long.class)) {
                        json2 = String.valueOf(l2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(l2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$15", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final VEVideoEncodeSettings.ENCODE_PRESET encode_preset = VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST;
        this.swPreset$delegate = new ObservableProperty<VEVideoEncodeSettings.ENCODE_PRESET>(encode_preset) { // from class: X.1I98
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, VEVideoEncodeSettings.ENCODE_PRESET encode_preset2, VEVideoEncodeSettings.ENCODE_PRESET encode_preset3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_PRESET.class)) {
                        json = String.valueOf(encode_preset2);
                    } else {
                        json = CukaieManifest.LJ().toJson(encode_preset2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$16", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(VEVideoEncodeSettings.ENCODE_PRESET.class)) {
                        json2 = String.valueOf(encode_preset3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(encode_preset3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$16", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.enableAvInterLeave$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I92
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$17", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$17", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.externalSettingsJsonStr$delegate = new ObservableProperty<String>() { // from class: X.1I93
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this.a;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(String.class)) {
                        json = String.valueOf(str);
                    } else {
                        json = CukaieManifest.LJ().toJson(str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$18", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(String.class)) {
                        json2 = String.valueOf(str2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(str2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$18", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final int i4 = 0;
        this.videoHWOptBitrateInLength$delegate = new ObservableProperty<Integer>(i4) { // from class: X.1I8k
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$19", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$19", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final Float fValueOf2 = Float.valueOf(-1.0f);
        this.videoHWOptBitrateOptBitrate$delegate = new ObservableProperty<Float>(fValueOf2) { // from class: X.1I8m
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Float f, Float f2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Float.class)) {
                        json = String.valueOf(f);
                    } else {
                        json = CukaieManifest.LJ().toJson(f);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$20", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Float.class)) {
                        json2 = String.valueOf(f2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(f2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$20", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.videoHWOptBitrateEnableHD$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I94
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$21", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$21", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.fps$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8n
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$22", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$22", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.publishFps$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8o
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$23", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$23", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final int i5 = 60;
        this.gopSize$delegate = new ObservableProperty<Integer>(i5) { // from class: X.1I8p
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$24", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$24", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.remuxVideoBitrate$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8q
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$25", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$25", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        final CompileConfigResolution compileConfigResolution2 = new CompileConfigResolution(-1, -1);
        this.watermarkSize$delegate = new ObservableProperty<CompileConfigResolution>(compileConfigResolution2) { // from class: X.1I8r
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, CompileConfigResolution compileConfigResolution3, CompileConfigResolution compileConfigResolution4) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json = String.valueOf(compileConfigResolution3);
                    } else {
                        json = CukaieManifest.LJ().toJson(compileConfigResolution3);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$26", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(CompileConfigResolution.class)) {
                        json2 = String.valueOf(compileConfigResolution4);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(compileConfigResolution4);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$26", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.watermarkParam$delegate = new ObservableProperty<VEWatermarkParam>() { // from class: X.1I99
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, VEWatermarkParam vEWatermarkParam, VEWatermarkParam vEWatermarkParam2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this.a;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(VEWatermarkParam.class)) {
                        json = String.valueOf(vEWatermarkParam);
                    } else {
                        json = CukaieManifest.LJ().toJson(vEWatermarkParam);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$27", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(VEWatermarkParam.class)) {
                        json2 = String.valueOf(vEWatermarkParam2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(vEWatermarkParam2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$27", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.lowPublishFps$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8s
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$28", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$28", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.lowWatermarkFps$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8t
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$29", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$29", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.hwBps$delegate = new ObservableProperty<Integer>(i2) { // from class: X.1I8v
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json = String.valueOf(num);
                    } else {
                        json = CukaieManifest.LJ().toJson(num);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$30", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Integer.class)) {
                        json2 = String.valueOf(num2);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(num2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$30", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.useSoftwareDecode$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I9A
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$31", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$31", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.isEditPageSaveLocal$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I9B
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$32", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$32", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.enableHdr10BitEncode$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I9C
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$33", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$33", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
        this.reduceVEFileExport$delegate = new ObservableProperty<Boolean>(bool) { // from class: X.1I8w
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                String json;
                String json2 = "";
                Intrinsics.checkNotNullParameter(property, "property");
                VEVideoEncodeConfigParams vEVideoEncodeConfigParams = this;
                String processorName2 = vEVideoEncodeConfigParams.getProcessorName();
                String strategyName2 = vEVideoEncodeConfigParams.getStrategyName();
                String name = property.getName();
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json = String.valueOf(bool2);
                    } else {
                        json = CukaieManifest.LJ().toJson(bool2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$34", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e.getMessage());
                    json = "";
                }
                try {
                    if (C622502Oe.LIZ(Boolean.class)) {
                        json2 = String.valueOf(bool3);
                    } else {
                        json2 = CukaieManifest.LJ().toJson(bool3);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.VEVideoEncodeConfigParams$special$$inlined$observable$34", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    C756600TfL.LIZJ(e2.getMessage());
                }
                C756600TfL.LIZLLL(O.C("[", processorName2, ':', strategyName2, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
            }
        };
    }
}
