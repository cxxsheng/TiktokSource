package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C1883160yzn;
import X.C679720Qed;
import X.InterfaceC679710Qec;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS0S1411000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class PoiCommentEditorCompileAndClosePageFlowControl implements IFlowControlService {
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "POICommentEditorCompileAndClosePageFlowControl";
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

    /* JADX WARN: Type inference failed for: r0v10, types: [T, X.0Qey] */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, final IFlowResultCallback callback) {
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(443));
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        String string = this.a.getApplicationContext().getString(R.string.__res_0x7f1129e2);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = string;
        c1883160yzn.LIZLLL = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            ?? LIZ = CreativeStyleProgressFactory.LIZ(validTopActivity, 1800, creativeStyleProgressBuilder);
            LIZ.show();
            objectRef.element = LIZ;
        }
        new C679720Qed(this.a, this.b, this.c).processFlow(serializable, new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.PoiCommentEditorCompileAndClosePageFlowControl.processFlow.3
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "EditorCompileAndClosePageFlowControl.processFlow";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS0S1411000_16((Ref.ObjectRef) objectRef, (Ref.ObjectRef<InterfaceC679930Qey>) callback, (IFlowResultCallback) str, (String) this, (PoiCommentEditorCompileAndClosePageFlowControl) z, (boolean) i, (int) iFlowResult, (IFlowResult) 3));
            }
        });
        return true;
    }

    public PoiCommentEditorCompileAndClosePageFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
    }
}
