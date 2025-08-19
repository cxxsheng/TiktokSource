package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C0SAG;
import X.C1DRD;
import X.C694510R5y;
import X.InterfaceC679710Qec;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TemplateFollowupEditorBackWithDialogFlowControl implements IFlowControlService {
    public final InterfaceC679710Qec a;
    public final C0SAG b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "TemplateFollowupEditorBackWithDialogFlowControl";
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
        Intrinsics.checkNotNullParameter(callback, "callback");
        FragmentActivity activity = this.a.getActivity();
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = "删除当前内容并重新拍摄";
        c1drd.LIZIZ("重新拍摄", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.TemplateFollowupEditorBackWithDialogFlowControl$processFlow$1$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.b.LIZJ().LJ();
                CreativeMonitorExperiment.LJII("record_video_finish", new ALambdaS900S0100000_16(this.a, 1033));
            }
        });
        c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.0Qkp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        c1drd.LIZ.LJIIZILJ = false;
        CreativeStyleDialogFactory.LIZ(activity, 6006, c1drd).show();
        return true;
    }

    public TemplateFollowupEditorBackWithDialogFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi, C694510R5y hostComponentDestroyed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        Intrinsics.checkNotNullParameter(hostComponentDestroyed, "hostComponentDestroyed");
        this.a = flowControlApi;
        this.b = new C0SAG(diContainer, hostComponentDestroyed);
    }
}
