package com.ss.android.ugc.aweme.album.flow;

import X.C1202790hIQ;
import X.C1202800hIR;
import android.app.Activity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiShootConfirmHighFrequencyWordsShowExperiment;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.creation.BizData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImageSearchFileFlowControlNextService implements IFlowControlService {
    public final Activity a;
    public final Creation b;
    public final ArrayList<MediaModel> c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "ImageSearchFileFlowControlNextService";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.ALBUM;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        String shootWay;
        FlowConfig flowConfig;
        PublishNoLandingStack publishNoLandingStack;
        FlowConfig flowConfig2;
        BizData bizData;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Creation creation = this.b;
        PublishNoLandingStack publishNoLandingStack2 = null;
        if (creation != null && (bizData = creation.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        FlowPage flowPage = FlowPage.ALBUM;
        ArrayList<MediaModel> arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<MediaModel> it = arrayList.iterator();
        while (it.hasNext()) {
            MediaModel next = it.next();
            String fileLocalUriPath = next.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            arrayList2.add(new AlbumFlowItem(fileLocalUriPath, next.isVideoType()));
        }
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "ImageSearchFileFlowControlNextService", true, 0, new IMAlbumFlowResult(arrayList2), null, 64, null);
        CreativeMonitorExperiment.LJII("search_ai_album_page_click", AFLambdaS371S0000000_16.get$arr$(44));
        if (this.c.isEmpty()) {
            return true;
        }
        if (((Boolean) SearchAiShootConfirmHighFrequencyWordsShowExperiment.LIZ.getValue()).booleanValue()) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a, "//search/aigc/shoot_confirm");
            smartRouteBuildRoute.withParam("image_path", ((MediaModel) CollectionsKt___CollectionsKt.first((List) this.c)).getFileLocalUriPath());
            smartRouteBuildRoute.withParam("picture_source", "album");
            Creation creation2 = this.b;
            if (creation2 != null && (flowConfig2 = creation2.getFlowConfig()) != null) {
                publishNoLandingStack2 = flowConfig2.getPublishNoLandingStack();
            }
            smartRouteBuildRoute.withParam("publish_no_landing_stack", publishNoLandingStack2);
            smartRouteBuildRoute.open();
        } else {
            String fileLocalUriPath2 = ((MediaModel) CollectionsKt___CollectionsKt.first((List) this.c)).getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
            EventBusWrapper.post(new C1202800hIR(fileLocalUriPath2, null, "album", null));
            String fileLocalUriPath3 = ((MediaModel) CollectionsKt___CollectionsKt.first((List) this.c)).getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath3, "getFileLocalUriPath(...)");
            EventBusWrapper.post(new C1202790hIQ(fileLocalUriPath3, null, "album", null));
            Creation creation3 = this.b;
            if (creation3 != null && (flowConfig = creation3.getFlowConfig()) != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(45));
                return true;
            }
        }
        return true;
    }

    public ImageSearchFileFlowControlNextService(Activity activity, Creation creation, ArrayList<MediaModel> selectMediaModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        this.a = activity;
        this.b = creation;
        this.c = selectMediaModel;
    }
}
