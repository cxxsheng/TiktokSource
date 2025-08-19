package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.C2402151Iu2;
import X.C724850SOq;
import X.InterfaceC732090Sgu;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyAdjustRangeUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Long, Long, Unit> {
    public UnifyAdjustRangeUIComponent$sceneActions$1$1(Object obj) {
        super(2, obj, UnifyAdjustRangeUIComponent.class, "onSeekTime", "onSeekTime(JJ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2) {
        invoke(l.longValue(), l2.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, long j2) {
        UnifyAdjustRangeUIComponent unifyAdjustRangeUIComponent = (UnifyAdjustRangeUIComponent) this.receiver;
        if (unifyAdjustRangeUIComponent.t0().isPlaying()) {
            unifyAdjustRangeUIComponent.t0().mj(C2402151Iu2.LIZIZ);
        }
        unifyAdjustRangeUIComponent.t0().tt0(C724850SOq.LIZJ(j2), "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        InterfaceC732090Sgu interfaceC732090Sgu = unifyAdjustRangeUIComponent.k;
        if (interfaceC732090Sgu != null) {
            unifyAdjustRangeUIComponent.i.setValue(TuplesKt.to(Long.valueOf(j), Long.valueOf(interfaceC732090Sgu.getPlayDuration())));
        }
    }
}
