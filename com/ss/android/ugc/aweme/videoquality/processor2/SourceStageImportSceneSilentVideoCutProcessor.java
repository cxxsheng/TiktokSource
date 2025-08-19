package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1ANJ;
import X.C1ANV;
import X.C1I2A;
import X.C2382731I9c;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.List;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageImportSceneSilentVideoCutProcessor {
    public final C1ANV LIZ;
    public final String LIZIZ;

    public final C1ANJ LIZ() {
        C1I2A c1i2a = new C1I2A(new C2382731I9c(this.LIZIZ));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, BuildConfig.VERSION_CODE));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 191));
        VEVideoEncodeConfigParams vEVideoEncodeConfigParams = (VEVideoEncodeConfigParams) c1i2a.LIZ();
        C1ANV c1anv = this.LIZ;
        List<VideoSegment> list = c1anv.LIZ;
        String str = c1anv.LIZIZ;
        String str2 = c1anv.LIZJ;
        int width = c1anv.LIZLLL.getWidth();
        int height = this.LIZ.LIZLLL.getHeight();
        int fps = vEVideoEncodeConfigParams.getFps();
        boolean zIsSupportHWEncoder = vEVideoEncodeConfigParams.isSupportHWEncoder();
        VEVideoEncodeSettings.ENCODE_STANDARD encodeStandard = vEVideoEncodeConfigParams.getEncodeStandard();
        String externalSettingsJsonStr = vEVideoEncodeConfigParams.getExternalSettingsJsonStr();
        if (externalSettingsJsonStr == null) {
            externalSettingsJsonStr = "";
        }
        return new C1ANJ(list, str, str2, width, height, fps, zIsSupportHWEncoder, encodeStandard, vEVideoEncodeConfigParams.getResizeMode(), externalSettingsJsonStr, 14080);
    }

    public SourceStageImportSceneSilentVideoCutProcessor(C1ANV initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:ImportScene:SilentCut";
    }
}
