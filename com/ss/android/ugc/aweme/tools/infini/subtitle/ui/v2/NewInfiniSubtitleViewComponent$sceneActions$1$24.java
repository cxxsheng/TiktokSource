package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$24 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$24(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "resetLoopMode", "resetLoopMode()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniWindowsPreviewApi.LoopMode loopMode = newInfiniSubtitleViewComponent.l;
        if (loopMode != null) {
            newInfiniSubtitleViewComponent.O0().Mc0(loopMode, "subtitle_reset");
            newInfiniSubtitleViewComponent.O0().J0(0L, newInfiniSubtitleViewComponent.O0().Op0());
            newInfiniSubtitleViewComponent.O0().tt0(newInfiniSubtitleViewComponent.f13519m, "subtitle", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            newInfiniSubtitleViewComponent.Z0();
        }
    }
}
