package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS28S0000100_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$6(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "onProgressChanged", "onProgressChanged(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.O0().tt0(1000 * j, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        newInfiniSubtitleViewComponent.setState(new ALambdaS28S0000100_29(j, 10));
    }
}
