package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$4 extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$4(Object obj) {
        super(2, obj, InfiniSubtitleWorkerComponent.class, "requestSubtitleByTaskId", "requestSubtitleByTaskId(Ljava/lang/String;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
        invoke(str, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniSubtitleWorkerComponent) this.receiver).A0(p0, z);
    }
}
