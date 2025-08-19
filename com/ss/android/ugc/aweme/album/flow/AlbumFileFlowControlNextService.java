package com.ss.android.ugc.aweme.album.flow;

import X.InterfaceC672920QKx;
import android.app.Activity;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.ugc.aweme.creation.BizData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumFileFlowControlNextService implements IFlowControlService {
    public final Creation a;
    public final InterfaceC672920QKx b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "AlbumFileFlowControlNextService";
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
        BizData bizData;
        BizData bizData2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<MyMediaModel> listLJIIL = this.b.LJIIL();
        String shootWay2 = null;
        if (listLJIIL == null) {
            Creation creation = this.a;
            if (creation != null && (bizData2 = creation.getBizData()) != null) {
                shootWay2 = bizData2.getShootWay();
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay2, FlowPage.ALBUM, "AlbumFileFlowControlNextService", false, -1, null, null, 64, null);
            return true;
        }
        Creation creation2 = this.a;
        if (creation2 != null && (bizData = creation2.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        FlowPage flowPage = FlowPage.ALBUM;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIL, 10));
        for (MediaModel mediaModel : listLJIIL) {
            arrayList.add(new AlbumFlowItem(mediaModel.getFileLocalUriPath(), mediaModel.isVideoType()));
        }
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "AlbumFileFlowControlNextService", true, 0, new IMAlbumFlowResult(arrayList), null, 64, null);
        Creation creation3 = this.a;
        if (creation3 != null && (flowConfig = creation3.getFlowConfig()) != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(37));
        }
        return true;
    }

    public AlbumFileFlowControlNextService(Activity activity, Creation creation, InterfaceC672920QKx controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = creation;
        this.b = controller;
    }
}
