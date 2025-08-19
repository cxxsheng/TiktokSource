package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorEffectLogicComponent$onCreate$1$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public ADVEditorEffectLogicComponent$onCreate$1$1$1(Object obj) {
        super(1, obj, ADVEditorEffectLogicComponent.class, "notifyTrackPanelChooseEffectTrack", "notifyTrackPanelChooseEffectTrack(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ADVEditorEffectLogicComponent) this.receiver).x0(p0);
    }
}
