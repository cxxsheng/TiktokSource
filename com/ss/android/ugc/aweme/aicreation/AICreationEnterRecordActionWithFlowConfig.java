package com.ss.android.ugc.aweme.aicreation;

import X.C739390Ssg;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationEnterRecordActionWithFlowConfig {
    public final Activity LIZ;
    public final AICreationModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final ShortVideoContext LJIIJJI;
    public final Intent LJIIL;

    public final void LIZ() {
        if (!AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            CreativeStyleToastFactory.LIZJ(this.LIZ, C739390Ssg.LIZJ(R.string.__res_0x7f112207));
            return;
        }
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 49));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.aicreation.AICreationEnterRecordActionWithFlowConfig$toRecord$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    service.uiService().recordService().setAllowCameraReopen(true);
                    IComposerService iComposerServiceComposerService = service.uiService().composerService();
                    AICreationEnterRecordActionWithFlowConfig aICreationEnterRecordActionWithFlowConfig = this.LIZ;
                    iComposerServiceComposerService.registerFlowControlCallback(new AigcUgcFusionAlbumCameraFlowResultCallBack(aICreationEnterRecordActionWithFlowConfig.LIZ, aICreationEnterRecordActionWithFlowConfig.LJIIL, iComposerServiceComposerService));
                    iComposerServiceComposerService.startCamera(this.LIZ.LIZ, new CameraComposer(null, null, null, null, null, null, null, null), CreationDslKt.infiniEditor(AFLambdaS362S0000000_9.get$arr$(53)), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), (AlbumComposer) null, CreationDslKt.callback(new ALambdaS896S0100000_12(service, 102)));
                }
            });
        }
    }

    public AICreationEnterRecordActionWithFlowConfig(FragmentActivity context, AICreationModel mAICreationModel, String shootWay, String str, String str2, String str3, String str4, String str5, String str6, String str7, ShortVideoContext shortVideoContext, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAICreationModel, "mAICreationModel");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = context;
        this.LIZIZ = mAICreationModel;
        this.LIZJ = "album_page";
        this.LIZLLL = shootWay;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = shortVideoContext;
        this.LJIIL = intent;
    }
}
