package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public InfiniAILoraPostProcessComponent$OldEffectStrategy$initEffectMsgHandler$1(Object obj) {
        super(2, obj, InfiniAILoraPostProcessComponent.class, "onResponse", "onResponse(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((InfiniAILoraPostProcessComponent) this.receiver).onResponse(p0, p1);
    }
}
