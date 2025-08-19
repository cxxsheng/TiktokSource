package com.ss.android.ugc.aweme.album.flow;

import X.InterfaceC672920QKx;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumEditFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumEditFlowResult;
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
public final class AlbumEditModeFileFlowControlNextService implements IFlowControlService {
    public final AvAlbumModel a;
    public final Creation b;
    public final InterfaceC672920QKx c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "AlbumEditModeFileFlowControlNextService";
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
        FlowAlbum flowAlbum;
        FlowControl nextFlowControl;
        PublishNoLandingStack publishNoLandingStack;
        int width;
        int height;
        BizData bizData;
        String shootWay2;
        BizData bizData2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<MyMediaModel> listLJIIL = this.c.LJIIL();
        if (listLJIIL == null) {
            Creation creation = this.b;
            if (creation != null && (bizData2 = creation.getBizData()) != null) {
                shootWay2 = bizData2.getShootWay();
            } else {
                shootWay2 = null;
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay2, FlowPage.ALBUM, "AlbumEditModeFileFlowControlNextService", false, -1, null, null, 64, null);
            return true;
        }
        Creation creation2 = this.b;
        if (creation2 != null && (bizData = creation2.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        FlowPage flowPage = FlowPage.ALBUM;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIL, 10));
        for (MyMediaModel myMediaModel : listLJIIL) {
            String strLJIIIZ = AlbumExtensionKt.LJIIIZ(myMediaModel);
            String editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
            boolean zIsVideoType = myMediaModel.isVideoType();
            if (myMediaModel.getEditedFileLocalUriPath() != null) {
                width = myMediaModel.getEditedWidth();
            } else {
                width = myMediaModel.getWidth();
            }
            if (myMediaModel.getEditedFileLocalUriPath() != null) {
                height = myMediaModel.getEditedHeight();
            } else {
                height = myMediaModel.getHeight();
            }
            arrayList.add(new AlbumEditFlowItem(strLJIIIZ, editedFileLocalUriPath, zIsVideoType, width, height));
        }
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "AlbumEditModeFileFlowControlNextService", true, 0, new AlbumEditFlowResult(arrayList, serializable, this.a.v4), null, 64, null);
        Creation creation3 = this.b;
        if (creation3 != null && (flowConfig = creation3.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (nextFlowControl = flowAlbum.getNextFlowControl()) != null && (publishNoLandingStack = nextFlowControl.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(36));
        }
        return true;
    }

    public AlbumEditModeFileFlowControlNextService(FragmentActivity activity, AvAlbumModel avAlbumModel, Creation creation, InterfaceC672920QKx controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = avAlbumModel;
        this.b = creation;
        this.c = controller;
    }
}
