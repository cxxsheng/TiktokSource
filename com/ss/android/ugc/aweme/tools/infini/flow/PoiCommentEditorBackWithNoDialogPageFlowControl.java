package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C679720Qed;
import X.InterfaceC679710Qec;
import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiCommentEditorBackWithNoDialogPageFlowControl implements IFlowControlService {
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "POICommentEditorBackWithNoDialogFlowControl";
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
    public final boolean processFlow(Serializable serializable, final IFlowResultCallback callback) {
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(442));
        }
        new C679720Qed(this.a, this.b, this.c).processFlow(serializable, new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.PoiCommentEditorBackWithNoDialogPageFlowControl.processFlow.2
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "POICommentEditorBackWithNoDialogFlowControl.processFlow";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(final String str, FlowPage flowPage, String actionTag, final boolean z, final int i, final IFlowResult iFlowResult, String mediaSource) {
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                final IFlowResultCallback iFlowResultCallback = callback;
                final PoiCommentEditorBackWithNoDialogPageFlowControl poiCommentEditorBackWithNoDialogPageFlowControl = this;
                MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.PoiCommentEditorBackWithNoDialogPageFlowControl$processFlow$2$onResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IFlowResultCallback iFlowResultCallback2 = iFlowResultCallback;
                        String str2 = str;
                        poiCommentEditorBackWithNoDialogPageFlowControl.getClass();
                        FlowPage flowPage2 = FlowPage.EDITOR;
                        poiCommentEditorBackWithNoDialogPageFlowControl.getClass();
                        IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback2, str2, flowPage2, "POICommentEditorBackWithNoDialogFlowControl", z, i, iFlowResult, null, 64, null);
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        return true;
    }

    public PoiCommentEditorBackWithNoDialogPageFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
    }
}
