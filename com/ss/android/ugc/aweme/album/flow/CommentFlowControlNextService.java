package com.ss.android.ugc.aweme.album.flow;

import X.C1053000dOp;
import X.C1748690vUu;
import X.InterfaceC672920QKx;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentDurationCache;
import com.ss.android.ugc.aweme.services.composer.flow.result.DurationParam;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.ugc.aweme.creation.BizData;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommentFlowControlNextService implements IFlowControlService {
    public final Creation a;
    public final InterfaceC672920QKx b;
    public final List<MediaModel> c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "CommentFlowControlNextService";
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
        Integer numValueOf;
        Integer numValueOf2;
        List listLJIIL;
        String shootWay;
        BizData bizData;
        String shootWay2;
        FlowConfig flowConfig;
        PublishNoLandingStack publishNoLandingStack;
        BizData bizData2;
        List<MyMediaModel> listLJIIL2;
        List<MyMediaModel> listLJIIL3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFlowControlNextService: ");
        InterfaceC672920QKx interfaceC672920QKx = this.b;
        if (interfaceC672920QKx != null && (listLJIIL3 = interfaceC672920QKx.LJIIL()) != null) {
            numValueOf = Integer.valueOf(listLJIIL3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" / ");
        List<MediaModel> list = this.c;
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        InterfaceC672920QKx interfaceC672920QKx2 = this.b;
        if (interfaceC672920QKx2 != null && (listLJIIL2 = interfaceC672920QKx2.LJIIL()) != null && C1748690vUu.LIZIZ(listLJIIL2)) {
            listLJIIL = this.b.LJIIL();
        } else {
            listLJIIL = this.c;
        }
        if (listLJIIL != null && !listLJIIL.isEmpty()) {
            CommentDurationCache commentDurationCache = CommentDurationCache.INSTANCE;
            DurationParam durationParam = commentDurationCache.getDurationParam();
            if (durationParam != null) {
                durationParam.setEnterMethod("select_pic");
            }
            DurationParam durationParam2 = commentDurationCache.getDurationParam();
            if (durationParam2 != null) {
                durationParam2.setPicAdd(1);
            }
            Creation creation = this.a;
            if (creation != null && (bizData2 = creation.getBizData()) != null) {
                shootWay2 = bizData2.getShootWay();
            } else {
                shootWay2 = null;
            }
            IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay2, FlowPage.ALBUM, "CommentFlowControlNextService", true, 0, new CommentAlbumFlowResult(listLJIIL, null, null, null), null, 64, null);
            Creation creation2 = this.a;
            if (creation2 != null && (flowConfig = creation2.getFlowConfig()) != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(38));
            }
            return true;
        }
        Creation creation3 = this.a;
        if (creation3 != null && (bizData = creation3.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, FlowPage.ALBUM, "CommentFlowControlNextService", false, -1, null, null, 64, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentFlowControlNextService(Activity activity, Creation creation, InterfaceC672920QKx interfaceC672920QKx, List<? extends MediaModel> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = creation;
        this.b = interfaceC672920QKx;
        this.c = list;
    }
}
