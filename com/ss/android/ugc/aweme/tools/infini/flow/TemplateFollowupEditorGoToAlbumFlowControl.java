package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C534960Krj;
import X.InterfaceC679710Qec;
import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.TemplateFollowupEditorFlowResult;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TemplateFollowupEditorGoToAlbumFlowControl implements IFlowControlService {
    public final InterfaceC679710Qec a;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "TemplateFollowupEditorGoToAlbumFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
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
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlowConfig flowConfig = this.a.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(444));
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.a.getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
            int i = C534960Krj.LIZ[infiniClipOriginalData.getType().ordinal()];
            if (i != 1 && i != 2) {
                IFlowResultCallback.DefaultImpls.onResult$default(callback, this.a.getCreationData().getEditReportModel().getShootWay(), FlowPage.EDITOR, "TemplateFollowupEditorGoToAlbumFlowControl", false, -1, null, null, 64, null);
            } else {
                IFlowResultCallback.DefaultImpls.onResult$default(callback, this.a.getCreationData().getEditReportModel().getShootWay(), FlowPage.EDITOR, "TemplateFollowupEditorGoToAlbumFlowControl", true, 0, new TemplateFollowupEditorFlowResult(infiniClipOriginalData.getOriginResourcePath(), infiniClipOriginalData.getType(), infiniClipOriginalData.getDuration()), null, 64, null);
            }
        } else {
            new ALambdaS541S0200000_16(callback, this, 110);
        }
        CreativeMonitorExperiment.LJII("record_video_finish", new ALambdaS900S0100000_16(this, 1034));
        return true;
    }

    public TemplateFollowupEditorGoToAlbumFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = flowControlApi;
    }
}
