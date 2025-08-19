package com.ss.android.ugc.aweme.album.flow;

import X.C429360Gln;
import X.InterfaceC672920QKx;
import X.InterfaceC673550QNi;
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
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creation.BizData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IMFlowControlNextService implements IFlowControlService {
    public final Creation a;
    public final InterfaceC672920QKx b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMFlowControlNextService";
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
        boolean z2;
        boolean z3;
        String shootWay;
        FlowConfig flowConfig;
        PublishNoLandingStack publishNoLandingStack;
        BizData bizData;
        String shootWay2;
        BizData bizData2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<MyMediaModel> listLJIIL = this.b.LJIIL();
        InterfaceC673550QNi interfaceC673550QNiLJIILJJIL = this.b.LJIILJJIL();
        List<MyMediaModel> listLJIIZILJ = this.b.LJIIZILJ();
        if (listLJIIL == null) {
            Creation creation = this.a;
            if (creation != null && (bizData2 = creation.getBizData()) != null) {
                shootWay2 = bizData2.getShootWay();
            } else {
                shootWay2 = null;
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay2, FlowPage.ALBUM, "IMFlowControlNextService", false, -1, null, null, 64, null);
            return true;
        }
        if ((listLJIIL instanceof Collection) && listLJIIL.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listLJIIL.iterator();
            while (it.hasNext()) {
                if (C429360Gln.LIZLLL((MediaModel) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        boolean z4 = listLJIIZILJ instanceof Collection;
        if (z4 && listLJIIZILJ.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it2 = listLJIIZILJ.iterator();
            while (it2.hasNext()) {
                if (!((MediaModel) it2.next()).isVideoType()) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        if (z4 && listLJIIZILJ.isEmpty()) {
            z3 = false;
        } else {
            Iterator<T> it3 = listLJIIZILJ.iterator();
            while (it3.hasNext()) {
                if (((MediaModel) it3.next()).isVideoType()) {
                    z3 = true;
                    break;
                }
            }
            z3 = false;
        }
        if (z2 && z3) {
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
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, flowPage, "IMFlowControlNextService", true, 0, new IMAlbumFlowResult(arrayList), null, 64, null);
            Creation creation3 = this.a;
            if (creation3 != null && (flowConfig = creation3.getFlowConfig()) != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(42));
            }
            return true;
        }
        if (!z) {
            if (interfaceC673550QNiLJIILJJIL != null) {
                interfaceC673550QNiLJIILJJIL.LIZLLL(listLJIIZILJ);
            }
            return true;
        }
        if (interfaceC673550QNiLJIILJJIL != null) {
            interfaceC673550QNiLJIILJJIL.LIZLLL(listLJIIZILJ);
        }
        if (listLJIIL.size() > 1) {
            CreativeMonitorExperiment.LJII("multi_import_video_error", AFLambdaS371S0000000_16.get$arr$(43));
        }
        return true;
    }

    public IMFlowControlNextService(Activity activity, Creation creation, InterfaceC672920QKx controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = creation;
        this.b = controller;
    }
}
