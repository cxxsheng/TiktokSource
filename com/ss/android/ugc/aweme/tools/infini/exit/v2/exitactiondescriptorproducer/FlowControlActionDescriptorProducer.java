package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C1385760m3X;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC680210QfQ;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class FlowControlActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        FlowEditor flowEditor;
        FlowControl backFlowControl;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        FlowConfig flowConfig = ((CreationData) this.a.LJII(null, CreationData.class)).getFlowConfig();
        if (flowConfig != null && (flowEditor = flowConfig.getFlowEditor()) != null && (backFlowControl = flowEditor.getBackFlowControl()) != null && Intrinsics.areEqual(backFlowControl.getEnable(), Boolean.TRUE)) {
            return ExitActionDescriptorExtKt.LJ("FlowControlActionDescriptorProducer", "DefaultMethod", new ALambdaS847S0100000_16(backFlowControl, 1015));
        }
        return new C1385760m3X(ExitActionDescriptorType.NotMe, "FlowControlActionDescriptorProducer", null, null, 12);
    }

    public FlowControlActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
    }
}
