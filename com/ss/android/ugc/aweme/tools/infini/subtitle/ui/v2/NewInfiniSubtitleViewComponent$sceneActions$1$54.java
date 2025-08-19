package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$54 extends FunctionReferenceImpl implements Function2<Boolean, String, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$54(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "mobExitSubtitlePage", "mobExitSubtitlePage(ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
        invoke(bool.booleanValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, String p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniSubtitleMobKt.LJI(newInfiniSubtitleViewComponent.getCreationData(), newInfiniSubtitleViewComponent.Q0().hf(), z, p1);
    }
}
