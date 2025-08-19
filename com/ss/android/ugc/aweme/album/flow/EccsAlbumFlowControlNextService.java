package com.ss.android.ugc.aweme.album.flow;

import X.InterfaceC672920QKx;
import android.app.Activity;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.EccsAlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.EccsAlbumFlowResult;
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
public final class EccsAlbumFlowControlNextService implements IFlowControlService {
    public final Creation a;
    public final InterfaceC672920QKx b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "EccsAlbumFlowControlNextService";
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
        boolean z;
        String shootWay;
        FlowConfig flowConfig;
        PublishNoLandingStack publishNoLandingStack;
        BizData bizData;
        String shootWay2;
        BizData bizData2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        DuxCheckBox duxCheckBoxLJIILL = this.b.LJIILL();
        if (duxCheckBoxLJIILL != null && duxCheckBoxLJIILL.isChecked()) {
            z = true;
        } else {
            z = false;
        }
        List<MyMediaModel> listLJIIL = this.b.LJIIL();
        if (listLJIIL == null) {
            Creation creation = this.a;
            if (creation != null && (bizData2 = creation.getBizData()) != null) {
                shootWay2 = bizData2.getShootWay();
            } else {
                shootWay2 = null;
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay2, FlowPage.ALBUM, "EccsAlbumFlowControlNextService", false, -1, null, null, 64, null);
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
            arrayList.add(new EccsAlbumFlowItem(mediaModel.getFileLocalUriPath(), mediaModel.isVideoType()));
        }
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "EccsAlbumFlowControlNextService", true, 0, new EccsAlbumFlowResult(z, arrayList, serializable), null, 64, null);
        Creation creation3 = this.a;
        if (creation3 != null && (flowConfig = creation3.getFlowConfig()) != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(41));
        }
        return true;
    }

    public EccsAlbumFlowControlNextService(Activity activity, Creation creation, InterfaceC672920QKx controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = creation;
        this.b = controller;
    }
}
