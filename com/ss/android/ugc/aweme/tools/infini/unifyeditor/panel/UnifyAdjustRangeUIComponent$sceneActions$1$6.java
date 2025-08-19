package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.C2402151Iu2;
import X.C724850SOq;
import X.InterfaceC732090Sgu;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyAdjustRangeUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public UnifyAdjustRangeUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, UnifyAdjustRangeUIComponent.class, "onPlayEnd", "onPlayEnd(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        ClipTrimDecoration clipTrimDecorationLJJIJ;
        UnifyAdjustRangeUIComponent unifyAdjustRangeUIComponent = (UnifyAdjustRangeUIComponent) this.receiver;
        if (unifyAdjustRangeUIComponent.t0().isPlaying()) {
            unifyAdjustRangeUIComponent.t0().mj(C2402151Iu2.LIZIZ);
        }
        unifyAdjustRangeUIComponent.t0().tt0(C724850SOq.LIZJ(j), "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        InterfaceC732090Sgu interfaceC732090Sgu = unifyAdjustRangeUIComponent.k;
        if (interfaceC732090Sgu != null && (clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ()) != null) {
            unifyAdjustRangeUIComponent.i.setValue(TuplesKt.to(0L, Long.valueOf(clipTrimDecorationLJJIJ.getTrimDuration())));
        }
    }
}
