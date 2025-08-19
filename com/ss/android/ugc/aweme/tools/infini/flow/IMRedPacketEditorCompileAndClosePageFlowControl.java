package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C0QV5;
import X.C679720Qed;
import X.InterfaceC679710Qec;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.infini.flow.IMRedPacketEditorCompileAndClosePageFlowControl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS0S1411000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IMRedPacketEditorCompileAndClosePageFlowControl implements IFlowControlService {
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public InterfaceC679930Qey d;
    public final C0QV5 e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMRPEditorCompileAndClosePageFlowControl";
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
    public final boolean processFlow(final Serializable serializable, final IFlowResultCallback callback) {
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(callback, "callback");
        FlowConfig flowConfig = this.c.getCreationData().getFlowConfig();
        if (flowConfig != null && (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) != null) {
            publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(432));
        }
        ThreadExtensionKt.LIZJ(300L, this.e);
        new C679720Qed(this.a, this.b, this.c).processFlow(serializable, new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.IMRedPacketEditorCompileAndClosePageFlowControl.processFlow.2
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "IMRPEditorCompileAndClosePageFlowControl.processFlow";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S1411000_16(IMRedPacketEditorCompileAndClosePageFlowControl.this, iFlowResult, serializable, callback, str, z, i, 2));
            }
        });
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0QV5] */
    public IMRedPacketEditorCompileAndClosePageFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.e = new Runnable() { // from class: X.0QV5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    IMRedPacketEditorCompileAndClosePageFlowControl iMRedPacketEditorCompileAndClosePageFlowControl = this.a;
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    String string = iMRedPacketEditorCompileAndClosePageFlowControl.a.getApplicationContext().getString(R.string.__res_0x7f1129e2);
                    C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                    c1883160yzn.LIZJ = string;
                    c1883160yzn.LIZLLL = true;
                    InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(validTopActivity, 1800, creativeStyleProgressBuilder);
                    interfaceC679930QeyLIZ.show();
                    iMRedPacketEditorCompileAndClosePageFlowControl.d = interfaceC679930QeyLIZ;
                }
            }
        };
    }
}
