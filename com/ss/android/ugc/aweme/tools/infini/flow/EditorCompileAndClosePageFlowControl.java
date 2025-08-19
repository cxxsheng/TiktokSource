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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class EditorCompileAndClosePageFlowControl implements IFlowControlService {
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "EditorCompileAndClosePageFlowControl";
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
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(430));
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
        new C679720Qed(this.a, this.b, this.c).processFlow(serializable, new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.EditorCompileAndClosePageFlowControl.processFlow.3
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "EditorCompileAndClosePageFlowControl.processFlow";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(final String str, FlowPage flowPage, String actionTag, final boolean z, final int i, final IFlowResult iFlowResult, final String mediaSource) {
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                final Ref.ObjectRef<InterfaceC679930Qey> objectRef2 = objectRef;
                final IFlowResultCallback iFlowResultCallback = callback;
                final EditorCompileAndClosePageFlowControl editorCompileAndClosePageFlowControl = this;
                MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.EditorCompileAndClosePageFlowControl$processFlow$3$onResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        InterfaceC679930Qey interfaceC679930Qey = objectRef2.element;
                        if (interfaceC679930Qey != null) {
                            interfaceC679930Qey.dismiss();
                        }
                        IFlowResultCallback iFlowResultCallback2 = iFlowResultCallback;
                        String str2 = str;
                        editorCompileAndClosePageFlowControl.getClass();
                        FlowPage flowPage2 = FlowPage.EDITOR;
                        editorCompileAndClosePageFlowControl.getClass();
                        iFlowResultCallback2.onResult(str2, flowPage2, "EditorCompileAndClosePageFlowControl", z, i, iFlowResult, mediaSource);
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        return true;
    }

    public EditorCompileAndClosePageFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
    }
}
