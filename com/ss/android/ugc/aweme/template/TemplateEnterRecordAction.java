package com.ss.android.ugc.aweme.template;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.TemplateFollowupEditorFlowResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateEnterRecordAction {
    public final Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final ShortVideoContext LJII;
    public final PixelRequireMaterial LJIIIIZZ;
    public final Function1<TemplateFollowupEditorFlowResult, Unit> LJIIIZ;

    public final void LIZ() {
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 693));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.template.TemplateEnterRecordAction$toRecord$1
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
                    final TemplateEnterRecordAction templateEnterRecordAction = this.LIZ;
                    iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0GbI
                        @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                        public final String getCallbackTag() {
                            return "template_flow_config_tag";
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                        public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                            Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                            Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                            Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                            if (z && flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "TemplateFollowupEditorGoToAlbumFlowControl") && (iFlowResult instanceof TemplateFollowupEditorFlowResult)) {
                                templateEnterRecordAction.LJIIIZ.invoke(iFlowResult);
                            }
                        }
                    });
                    Activity activity = this.LIZ.LIZ;
                    CameraComposer camera = creation.getCamera();
                    if (camera == null) {
                        camera = new CameraComposer(null, null, null, null, null, null, null, null);
                    }
                    iComposerServiceComposerService.startCamera(activity, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), (AlbumComposer) null, CreationDslKt.callback(new ALambdaS896S0100000_12(service, 973)));
                }
            });
        }
    }

    public TemplateEnterRecordAction(FragmentActivity context, String shootWay, String mvId, String mvType, String mvSource, boolean z, ShortVideoContext shortVideoContext, PixelRequireMaterial pixelRequireMaterial, Function1 onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(mvType, "mvType");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = context;
        this.LIZIZ = shootWay;
        this.LIZJ = "album_page";
        this.LIZLLL = mvId;
        this.LJ = mvType;
        this.LJFF = mvSource;
        this.LJI = z;
        this.LJII = shortVideoContext;
        this.LJIIIIZZ = pixelRequireMaterial;
        this.LJIIIZ = onResult;
    }
}
