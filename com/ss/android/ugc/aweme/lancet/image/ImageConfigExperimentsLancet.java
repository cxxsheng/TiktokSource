package com.ss.android.ugc.aweme.lancet.image;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import com.ss.android.ugc.aweme.image.experiment.ABImageConfigExperimentsOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import me.ele.lancet.base.Origin;

/* loaded from: classes32.dex */
public class ImageConfigExperimentsLancet {
    public static ImagePipelineExperiments sCustomImageConfigExperiment;

    public ImagePipelineExperiments getExperiments() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (ImagePipelineExperiments) Origin.call();
        }
        if (((Boolean) ABImageConfigExperimentsOpt.LIZ.getValue()).booleanValue() || (((Boolean) ABImageConfigExperimentsOpt.LIZIZ.getValue()).booleanValue() && !Lego.INSTANCE.isBootFinish())) {
            if (sCustomImageConfigExperiment == null) {
                ImagePipelineExperiments.Builder builderNewBuilder = ImagePipelineExperiments.newBuilder(ImagePipelineConfig.newBuilder(AppContextManager.INSTANCE.getApplicationContext()));
                builderNewBuilder.setBitmapPrepareToDraw(true, 0, 10485760, true);
                sCustomImageConfigExperiment = builderNewBuilder.build();
            }
            return sCustomImageConfigExperiment;
        }
        return (ImagePipelineExperiments) Origin.call();
    }
}
