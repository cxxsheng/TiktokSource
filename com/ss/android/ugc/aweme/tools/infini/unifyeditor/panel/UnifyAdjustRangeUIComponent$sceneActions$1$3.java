package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.C2402151Iu2;
import X.C724850SOq;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyAdjustRangeUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public UnifyAdjustRangeUIComponent$sceneActions$1$3(Object obj) {
        super(1, obj, UnifyAdjustRangeUIComponent.class, "cancel", "cancel(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        UnifyAdjustRangeUIComponent unifyAdjustRangeUIComponent = (UnifyAdjustRangeUIComponent) this.receiver;
        unifyAdjustRangeUIComponent.s0(j);
        unifyAdjustRangeUIComponent.t0().tt0(C724850SOq.LIZIZ(unifyAdjustRangeUIComponent.l), "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        if (unifyAdjustRangeUIComponent.t0().isPlaying()) {
            unifyAdjustRangeUIComponent.t0().mj(C2402151Iu2.LIZIZ);
        }
        unifyAdjustRangeUIComponent.x0().Pq();
    }
}
