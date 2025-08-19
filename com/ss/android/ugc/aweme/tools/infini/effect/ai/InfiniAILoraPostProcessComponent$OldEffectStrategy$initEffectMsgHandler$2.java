package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2 extends FunctionReferenceImpl implements Function3<String, String, String, Unit> {
    public InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$2(Object obj) {
        super(3, obj, InfiniAILoraPostProcessComponent.class, "onResponseWithFirstFrameImage", "onResponseWithFirstFrameImage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
        invoke2(str, str2, str3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((InfiniAILoraPostProcessComponent) this.receiver).Vr(p0, p1, p2);
    }
}
