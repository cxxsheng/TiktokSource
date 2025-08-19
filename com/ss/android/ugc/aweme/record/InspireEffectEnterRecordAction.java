package com.ss.android.ugc.aweme.record;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireEffectEnterRecordAction {
    public final Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final ShortVideoContext LIZLLL;

    public final void LIZ() {
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 301));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.record.InspireEffectEnterRecordAction$toRecord$1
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
                    Activity activity = this.LIZ.LIZ;
                    CameraComposer camera = creation.getCamera();
                    if (camera == null) {
                        camera = new CameraComposer(null, null, null, null, null, null, null, null);
                    }
                    iComposerServiceComposerService.startCamera(activity, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), (AlbumComposer) null, CreationDslKt.callback(new ALambdaS896S0100000_12(service, 736)));
                }
            });
        }
    }

    public InspireEffectEnterRecordAction(FragmentActivity context, String shootWay, String enterFrom, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = shootWay;
        this.LIZJ = enterFrom;
        this.LIZLLL = shortVideoContext;
    }
}
