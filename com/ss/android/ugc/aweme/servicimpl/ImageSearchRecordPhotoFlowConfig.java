package com.ss.android.ugc.aweme.servicimpl;

import X.AbstractC678440QcZ;
import X.InterfaceC678450Qca;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent;
import java.io.Serializable;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImageSearchRecordPhotoFlowConfig extends AbstractC678440QcZ {
    public final Activity c;
    public final InterfaceC678450Qca d;
    public final ShortVideoContext e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "ImageSearchRecordPhotoFlowConfig";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.CAMERA;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        boolean z;
        PublishNoLandingStack publishNoLandingStack;
        FlowConfig flowConfig;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.a.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IFlowResultCallback.DefaultImpls.onResult$default(callback, this.e.getEditReportModel().getShootWay(), FlowPage.CAMERA, "ImageSearchRecordPhotoFlowConfig", true, 0, new RecordPhotoResult(this.a, this.b), null, 64, null);
            CreativeMonitorExperiment.LJII("search_ai_record_pic", AFLambdaS356S0000000_4.get$arr$(562));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.c, "//search/aigc/shoot_confirm");
            smartRouteBuildRoute.withParam("image_path", this.a);
            smartRouteBuildRoute.withParam("picture_source", "camera");
            Creation creation = this.e.U6;
            if (creation != null && (flowConfig = creation.getFlowConfig()) != null) {
                publishNoLandingStack = flowConfig.getPublishNoLandingStack();
            } else {
                publishNoLandingStack = null;
            }
            smartRouteBuildRoute.withParam("publish_no_landing_stack", publishNoLandingStack);
            smartRouteBuildRoute.open();
            this.a = "";
        } else {
            IFlowResultCallback.DefaultImpls.onResult$default(callback, this.e.getEditReportModel().getShootWay(), FlowPage.CAMERA, "ImageSearchRecordPhotoFlowConfig", false, -1, null, null, 64, null);
        }
        this.b = "";
        InterfaceC678450Qca interfaceC678450Qca = this.d;
        if (interfaceC678450Qca != null) {
            interfaceC678450Qca.hideLoading();
        }
        return true;
    }

    public ImageSearchRecordPhotoFlowConfig(FragmentActivity activity, PhotoShootModeComponent photoShootModeComponent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.c = activity;
        this.d = photoShootModeComponent;
        this.e = shortVideoContext;
    }
}
