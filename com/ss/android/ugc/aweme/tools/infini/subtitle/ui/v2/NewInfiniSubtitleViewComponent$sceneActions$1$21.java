package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$21 extends FunctionReferenceImpl implements Function2<Long, Long, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$21(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "playRange", "playRange(JJ)V", 0);
    }

    public final void invoke(long j, long j2) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.O0().J0(j, j2);
        newInfiniSubtitleViewComponent.O0().tt0(j, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        newInfiniSubtitleViewComponent.Z0();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2) {
        invoke(l.longValue(), l2.longValue());
        return Unit.INSTANCE;
    }
}
