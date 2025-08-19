package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import com.bytedance.creationkit.jni.NPVideoSlotInfo;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class GenericEffectCoreComponent$trackChangeSynchronizer$1 extends FunctionReferenceImpl implements Function1<NPVideoSlotInfo, Unit> {
    public GenericEffectCoreComponent$trackChangeSynchronizer$1(Object obj) {
        super(1, obj, GenericEffectCoreComponent.class, "setOriginalVolume", "setOriginalVolume(Lcom/bytedance/creationkit/jni/NPVideoSlotInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NPVideoSlotInfo nPVideoSlotInfo) {
        invoke2(nPVideoSlotInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NPVideoSlotInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        GenericEffectCoreComponent genericEffectCoreComponent = (GenericEffectCoreComponent) this.receiver;
        genericEffectCoreComponent.getClass();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS542S0200000_17(genericEffectCoreComponent, p0, 68));
    }
}
