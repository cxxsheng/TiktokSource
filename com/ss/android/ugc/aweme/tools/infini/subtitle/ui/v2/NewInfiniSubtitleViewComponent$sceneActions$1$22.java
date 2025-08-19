package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$22 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$22(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "playOnce", "playOnce()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniWindowsPreviewApi.LoopMode loopMode;
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        Pair pair = (Pair) newInfiniSubtitleViewComponent.O0().Nm().getValue();
        if (pair != null) {
            loopMode = (InfiniWindowsPreviewApi.LoopMode) pair.getFirst();
        } else {
            loopMode = null;
        }
        newInfiniSubtitleViewComponent.l = loopMode;
        newInfiniSubtitleViewComponent.f13519m = newInfiniSubtitleViewComponent.O0().fc1();
        newInfiniSubtitleViewComponent.O0().Mc0(InfiniWindowsPreviewApi.LoopMode.LOOP_NONE_AND_PLAY_ONCE, "subtitle");
    }
}
