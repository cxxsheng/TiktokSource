package com.ss.android.ugc.aweme.videoquality.processor;

import X.C0GHI;
import X.C1766710vxy;
import X.C1766720vxz;
import X.C1G59;
import X.C1I2A;
import X.C1I2B;
import X.C1IAC;
import X.C1IAF;
import X.C289190BFa;
import X.C756600TfL;
import X.C764670TsM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ABToolsCompileParamStrategyImpr;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.List;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PublishStageAllSceneVideoConfigProcessor {
    public final C1IAF LIZ;
    public final String LIZIZ;

    public final VEVideoEncodeSettings LIZ() {
        CompileProbeResult.ResultData data;
        List<C289190BFa> list;
        final String str = this.LIZIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<VEVideoEncodeConfigParams>(str) { // from class: X.1I9b
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                return new VEVideoEncodeConfigParams(this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 169));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 170));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 171));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 172));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 173));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 174));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 175));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 176));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 177));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 164));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 165));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 166));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 167));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 168));
        VEVideoEncodeConfigParams vEVideoEncodeConfigParams = (VEVideoEncodeConfigParams) c1i2a.LIZ();
        Intrinsics.checkNotNullParameter(vEVideoEncodeConfigParams, "<this>");
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setGopSize(vEVideoEncodeConfigParams.getGopSize());
        builder.setResizeMode(vEVideoEncodeConfigParams.getResizeMode());
        builder.setResizeX(vEVideoEncodeConfigParams.getResizeX());
        builder.setResizeY(vEVideoEncodeConfigParams.getResizeY());
        builder.setHwBufferEnc(vEVideoEncodeConfigParams.getEnableHwBufferEncode());
        builder.setVideoBitrate(vEVideoEncodeConfigParams.getBitrateMode(), vEVideoEncodeConfigParams.getVideoBitrate());
        builder.setEncodeProfile(vEVideoEncodeConfigParams.getEncodeProfile());
        builder.setSwMaxrate(vEVideoEncodeConfigParams.getSwMaxRate());
        builder.setEncodePreset(vEVideoEncodeConfigParams.getSwPreset());
        builder.setEnableAvInterLeave(vEVideoEncodeConfigParams.getEnableAvInterLeave());
        if (vEVideoEncodeConfigParams.getPublishFps() != -1) {
            builder.setFps(vEVideoEncodeConfigParams.getFps(), vEVideoEncodeConfigParams.getPublishFps());
        } else {
            builder.setFps(vEVideoEncodeConfigParams.getFps());
        }
        if (vEVideoEncodeConfigParams.getLowPublishFps() != -1) {
            builder.setMVStillFramesPublishFps(vEVideoEncodeConfigParams.getLowPublishFps());
        }
        if (vEVideoEncodeConfigParams.getLowWatermarkFps() != -1) {
            builder.setMVStillFramesWatermarkFps(vEVideoEncodeConfigParams.getLowWatermarkFps());
        }
        builder.setWatermarkVideoRes(vEVideoEncodeConfigParams.getWatermarkSize().getWidth(), vEVideoEncodeConfigParams.getWatermarkSize().getHeight());
        builder.setEnableRemuxVideo(vEVideoEncodeConfigParams.getEnableRemuxVideo(), vEVideoEncodeConfigParams.getEnableRemuxVideoForRotation());
        builder.setExternalSettings(vEVideoEncodeConfigParams.getExternalSettingsJsonStr());
        builder.setEnableRemuxVideoForShoot(vEVideoEncodeConfigParams.getEnableRemuxVideoForShoot());
        builder.setSupportHwEnc(vEVideoEncodeConfigParams.isSupportHWEncoder());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicCompileParam setSupportHwEnc(");
        sb.append(vEVideoEncodeConfigParams.isSupportHWEncoder());
        sb.append(')');
        C756600TfL.LIZ(StringBuilderCache.release(sb));
        builder.setVideoRes(vEVideoEncodeConfigParams.getOutputSize().getWidth(), vEVideoEncodeConfigParams.getOutputSize().getHeight());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DynamicCompileParam setVideoRes(");
        sb2.append(vEVideoEncodeConfigParams.getOutputSize().getWidth());
        sb2.append(", ");
        sb2.append(vEVideoEncodeConfigParams.getOutputSize().getHeight());
        sb2.append(')');
        C756600TfL.LIZ(StringBuilderCache.release(sb2));
        if (vEVideoEncodeConfigParams.getEnableRemuxVideoRes() > 0) {
            builder.setEnableRemuxVideoRes(vEVideoEncodeConfigParams.getEnableRemuxVideoRes());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DynamicCompileParam setEnableRemuxVideoRes(");
            sb3.append(vEVideoEncodeConfigParams.getEnableRemuxVideoRes());
            sb3.append(')');
            C756600TfL.LIZ(StringBuilderCache.release(sb3));
        }
        if (ABToolsCompileParamStrategyImpr.LIZ()) {
            if (vEVideoEncodeConfigParams.getHwBps() != -1) {
                builder.setHwBps(vEVideoEncodeConfigParams.getHwBps());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("DynamicCompileParam setHwBps(");
                sb4.append(vEVideoEncodeConfigParams.getHwBps());
                sb4.append(')');
                C756600TfL.LIZ(StringBuilderCache.release(sb4));
                builder.setIgnoreJsonBitrate(true);
                C756600TfL.LIZ("DynamicCompileParam setIgnoreJsonBitrate(true)");
            }
            builder.setUseSoftwareDecode(vEVideoEncodeConfigParams.getUseSoftwareDecode());
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("DynamicCompileParam setUseSoftwareDecode(");
            sb5.append(vEVideoEncodeConfigParams.getUseSoftwareDecode());
            sb5.append(')');
            C756600TfL.LIZ(StringBuilderCache.release(sb5));
            if (vEVideoEncodeConfigParams.getRemuxVideoBitrate() > 0) {
                builder.setEnableRemuxVideoBitrate(vEVideoEncodeConfigParams.getRemuxVideoBitrate());
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("DynamicCompileParam setEnableRemuxVideoBitrate(");
                sb6.append(vEVideoEncodeConfigParams.getRemuxVideoBitrate());
                sb6.append(')');
                C756600TfL.LIZ(StringBuilderCache.release(sb6));
            }
        }
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        vEVideoEncodeSettingsBuild.setWatermark(vEVideoEncodeConfigParams.getWatermarkParam());
        vEVideoEncodeSettingsBuild.setEnableHdr10BitEncode(vEVideoEncodeConfigParams.getEnableHdr10BitEncode());
        vEVideoEncodeSettingsBuild.setUploadingWithSynthesisCancelWritefile(vEVideoEncodeConfigParams.getReduceVEFileExport());
        vEVideoEncodeSettingsBuild.setWatermark(this.LIZ.LJFF);
        vEVideoEncodeSettingsBuild.setVideoInvisibleWatermarkSettings(this.LIZ.LJII);
        C1IAC c1iac = this.LIZ.LIZ;
        if ((C764670TsM.LIZ() == null && ((list = this.LIZ.LJI.smartCompileSettings) == null || list.isEmpty())) || this.LIZ.LIZLLL == null) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("SmartCompile_new final ==>: ");
            sb7.append(vEVideoEncodeSettingsBuild);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb7));
            if (this.LIZ.LJ != null) {
                vEVideoEncodeSettingsBuild.setVideoHwEnc(true);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append('[');
                sb8.append(this.LIZIZ);
                sb8.append(":modifySettings:smartCompile] smartCompileResult: OUTPUT_LABEL_HW, hardEncode: true");
                C756600TfL.LIZLLL(StringBuilderCache.release(sb8));
            }
        } else {
            CompileProbeResult compileProbeResultLJJII = c1iac.LJJII();
            if (compileProbeResultLJJII != null && (data = compileProbeResultLJJII.getData()) != null) {
                int iLJIILLIIL = c1iac.LJIILLIIL();
                int iLJIIL = c1iac.LJIIL();
                VESize vESize = new VESize(iLJIILLIIL, iLJIIL);
                int encoderType = data.getEncoderType();
                data.getPreset();
                C1766720vxz videoHWoptBitrate = vEVideoEncodeSettingsBuild.setVideoHWoptBitrate(vESize, new C1766710vxy(encoderType, data.getSettingCrf(), data.getMaxBitrate(), data.getResultBitrate(), data.getPsnr(), data.getBitrateStrategy(), c1iac.LJIJJ()), data.getBitrateRange());
                data.setSetHWOptBitrateResult(videoHWoptBitrate.LIZ);
                data.setPreBitrateStatus(videoHWoptBitrate.LIZIZ);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append('[');
                sb9.append(this.LIZIZ);
                sb9.append(":modifySettings:smartCompile] sourceSize: ");
                sb9.append(iLJIILLIIL);
                sb9.append(", ");
                sb9.append(iLJIIL);
                C756600TfL.LIZLLL(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append('[');
                sb10.append(this.LIZIZ);
                sb10.append(":modifySettings:smartCompile] probeResult: ");
                sb10.append(data.getEncoderType());
                sb10.append(", ");
                sb10.append(data.getPreset());
                sb10.append(", ");
                sb10.append(data.getSettingCrf());
                sb10.append(", ");
                sb10.append(data.getMaxBitrate());
                sb10.append(", ");
                sb10.append(data.getResultBitrate());
                sb10.append(", ");
                sb10.append(data.getPsnr());
                sb10.append(", ");
                sb10.append(data.getBitrateStrategy());
                sb10.append(", ");
                sb10.append(c1iac.LJIJJ());
                C756600TfL.LIZLLL(StringBuilderCache.release(sb10));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append('[');
                sb11.append(this.LIZIZ);
                sb11.append(":modifySettings:smartCompile] bitrateRange: ");
                sb11.append(data.getBitrateRange());
                C756600TfL.LIZLLL(StringBuilderCache.release(sb11));
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append('[');
                sb12.append(this.LIZIZ);
                sb12.append(":modifySettings:smartCompile] adaptResult: ");
                sb12.append(videoHWoptBitrate.LIZ);
                sb12.append(", ");
                sb12.append(videoHWoptBitrate.LIZIZ);
                C756600TfL.LIZLLL(StringBuilderCache.release(sb12));
                C0GHI c0ghi2 = C0GHI.LIZIZ;
                StringBuilder sb72 = StringBuilderCache.get();
                sb72.append("SmartCompile_new final ==>: ");
                sb72.append(vEVideoEncodeSettingsBuild);
                C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb72));
                if (this.LIZ.LJ != null && Intrinsics.areEqual((Object) null, "hw")) {
                    vEVideoEncodeSettingsBuild.setVideoHwEnc(true);
                    StringBuilder sb82 = StringBuilderCache.get();
                    sb82.append('[');
                    sb82.append(this.LIZIZ);
                    sb82.append(":modifySettings:smartCompile] smartCompileResult: OUTPUT_LABEL_HW, hardEncode: true");
                    C756600TfL.LIZLLL(StringBuilderCache.release(sb82));
                }
            }
        }
        return vEVideoEncodeSettingsBuild;
    }

    public PublishStageAllSceneVideoConfigProcessor(C1IAF initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "PublishStage:VideoConfig";
    }
}
