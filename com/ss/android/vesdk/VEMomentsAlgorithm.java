package com.ss.android.vesdk;

import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMomentsAimResult;
import com.ss.android.ttve.model.VEMomentsAimTimInput;
import com.ss.android.ttve.model.VEMomentsBimInputImage;
import com.ss.android.ttve.model.VEMomentsBimInputVideo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ttve.model.VEMomentsCimInput;
import com.ss.android.ttve.model.VEMomentsCimResult;
import com.ss.android.ttve.model.VEMomentsSuperParams;
import com.ss.android.ttve.model.VEMomentsTimResult;
import com.ss.android.ttve.model.refactor.VEAlgorithmInitParams;
import com.ss.android.ttve.model.refactor.VEAlgorithmInput;
import com.ss.android.ttve.model.refactor.VEAlgorithmOutput;
import com.ss.android.ttve.model.refactor.VEAlgorithmRuntimeParams;
import com.ss.android.ttve.model.refactor.VEAlgorithmSuperParams;
import com.ss.android.ttve.nativePort.TEMomentsAlgorithmInternal;

/* loaded from: classes32.dex */
public class VEMomentsAlgorithm {
    public final TEMomentsAlgorithmInternal teExecutor = new TEMomentsAlgorithmInternal();

    public VEMomentsAimResult getAimInfo(VEMomentsAimTimInput vEMomentsAimTimInput) {
        return null;
    }

    public VEMomentsTimResult getTimInfo(VEMomentsAimTimInput vEMomentsAimTimInput) {
        return null;
    }

    public int destroy() {
        return destroyAlgorithm();
    }

    public int destroyAlgorithm() {
        C1765120vvP.LJI("VEMomentsAlgorithm", "destroyAlgorithm...");
        return this.teExecutor.LIZ();
    }

    public VEMomentsCimResult getCimInfo(VEMomentsCimInput vEMomentsCimInput) {
        return this.teExecutor.LJ(vEMomentsCimInput);
    }

    public VEMomentsBimResult getBimImageInfo(VEMomentsBimInputImage vEMomentsBimInputImage, int i) {
        return this.teExecutor.LIZJ(vEMomentsBimInputImage, i);
    }

    public VEMomentsBimResult getBimVideoInfo(VEMomentsBimInputVideo vEMomentsBimInputVideo, int i) {
        return this.teExecutor.LIZLLL(vEMomentsBimInputVideo, i);
    }

    public int initAlgorithm(VEAlgorithmInitParams vEAlgorithmInitParams, VEAlgorithmSuperParams vEAlgorithmSuperParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAlgorithm... type = ");
        sb.append(vEAlgorithmInitParams.initType);
        C1765120vvP.LJI("VEMomentsAlgorithm", StringBuilderCache.release(sb));
        return this.teExecutor.LJII(vEAlgorithmInitParams, vEAlgorithmSuperParams);
    }

    public int initIntelligentTemplate(int i, VEMomentsSuperParams vEMomentsSuperParams) {
        VEAlgorithmInitParams vEAlgorithmInitParams = new VEAlgorithmInitParams();
        vEAlgorithmInitParams.initType = VEAlgorithmInitParams.VE_ALGORITHM_INIT_TYPE.TYPE_AI_TEMPLATE;
        vEAlgorithmInitParams.serviceCount = i;
        vEAlgorithmInitParams.momentConfigPath = null;
        vEAlgorithmInitParams.tempRecPath = null;
        VEAlgorithmSuperParams vEAlgorithmSuperParams = new VEAlgorithmSuperParams();
        if (vEMomentsSuperParams != null) {
            vEAlgorithmSuperParams.initModelConfig = vEMomentsSuperParams.initModelConfig;
        }
        return initAlgorithm(vEAlgorithmInitParams, vEAlgorithmSuperParams);
    }

    public VEAlgorithmOutput getAlgorithmResult(VEAlgorithmInput vEAlgorithmInput, VEAlgorithmRuntimeParams vEAlgorithmRuntimeParams) {
        VEAlgorithmOutput vEAlgorithmOutputLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAlgorithmResult... config = ");
        sb.append(vEAlgorithmRuntimeParams.algorithmConfig);
        C1765120vvP.LJI("VEMomentsAlgorithm", StringBuilderCache.release(sb));
        synchronized (this.teExecutor) {
            vEAlgorithmOutputLIZIZ = this.teExecutor.LIZIZ(vEAlgorithmInput, vEAlgorithmRuntimeParams);
        }
        return vEAlgorithmOutputLIZIZ;
    }

    public VEMomentsBimResult getIntelligentTemplateBimImageInfo(VEMomentsBimInputImage vEMomentsBimInputImage, int i, boolean z) {
        return this.teExecutor.LJFF(vEMomentsBimInputImage, i, z);
    }

    public VEMomentsBimResult getIntelligentTemplateBimVideoInfo(VEMomentsBimInputVideo vEMomentsBimInputVideo, int i, boolean z) {
        return this.teExecutor.LJI(vEMomentsBimInputVideo, i, z);
    }

    public int init(int i, String str, String str2, VEMomentsSuperParams vEMomentsSuperParams) {
        VEAlgorithmInitParams vEAlgorithmInitParams = new VEAlgorithmInitParams();
        vEAlgorithmInitParams.initType = VEAlgorithmInitParams.VE_ALGORITHM_INIT_TYPE.TYPE_MOMENT;
        vEAlgorithmInitParams.serviceCount = i;
        vEAlgorithmInitParams.momentConfigPath = str;
        vEAlgorithmInitParams.tempRecPath = str2;
        VEAlgorithmSuperParams vEAlgorithmSuperParams = new VEAlgorithmSuperParams();
        if (vEMomentsSuperParams != null) {
            vEAlgorithmSuperParams.initModelConfig = vEMomentsSuperParams.initModelConfig;
        }
        return initAlgorithm(vEAlgorithmInitParams, vEAlgorithmSuperParams);
    }
}
