package com.ss.android.ugc.aweme.album.flow;

import android.app.Activity;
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
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommentSingleFileFlowControlNextService implements IFlowControlService {
    public final Creation a;
    public final ArrayList<MediaModel> b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "comment_flow_control_single";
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
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.b.isEmpty()) {
            return true;
        }
        CommentDurationCache commentDurationCache = CommentDurationCache.INSTANCE;
        DurationParam durationParam = commentDurationCache.getDurationParam();
        if (durationParam != null) {
            durationParam.setPicAdd(1);
        }
        DurationParam durationParam2 = commentDurationCache.getDurationParam();
        if (durationParam2 != null) {
            durationParam2.setEnterMethod("select_pic");
        }
        Creation creation = this.a;
        if (creation != null && (bizData = creation.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, FlowPage.ALBUM, "comment_flow_control_single", true, 0, new CommentAlbumFlowResult(this.b, null, null, null), null, 64, null);
        Creation creation2 = this.a;
        if (creation2 != null && (flowConfig = creation2.getFlowConfig()) != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(39));
        }
        return true;
    }

    public CommentSingleFileFlowControlNextService(Activity activity, Creation creation, ArrayList<MediaModel> selectMediaModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        this.a = creation;
        this.b = selectMediaModel;
    }
}
