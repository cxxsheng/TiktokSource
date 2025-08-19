package com.ss.android.ugc.aweme.tools.infini.generictemplate.logic;

import X.C620802Nn;
import com.bytedance.creationkit.jni.NPVideoSlotInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class GenericTemplateCoreComponent$trackChangeSynchronizer$1 extends FunctionReferenceImpl implements Function1<NPVideoSlotInfo, Unit> {
    public GenericTemplateCoreComponent$trackChangeSynchronizer$1(Object obj) {
        super(1, obj, GenericTemplateCoreComponent.class, "setOriginalVolume", "setOriginalVolume(Lcom/bytedance/creationkit/jni/NPVideoSlotInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NPVideoSlotInfo nPVideoSlotInfo) {
        invoke2(nPVideoSlotInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NPVideoSlotInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        GenericTemplateCoreComponent genericTemplateCoreComponent = (GenericTemplateCoreComponent) this.receiver;
        genericTemplateCoreComponent.getClass();
        C620802Nn.LIZ(new ALambdaS542S0200000_17(genericTemplateCoreComponent, p0, 70));
    }
}
