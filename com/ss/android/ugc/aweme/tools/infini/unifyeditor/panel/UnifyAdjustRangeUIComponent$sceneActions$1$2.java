package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.InterfaceC732090Sgu;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class UnifyAdjustRangeUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public UnifyAdjustRangeUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, UnifyAdjustRangeUIComponent.class, "onPlayTimeUpdate", "onPlayTimeUpdate(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        ClipTrimDecoration clipTrimDecorationLJJIJ;
        UnifyAdjustRangeUIComponent unifyAdjustRangeUIComponent = (UnifyAdjustRangeUIComponent) this.receiver;
        InterfaceC732090Sgu interfaceC732090Sgu = unifyAdjustRangeUIComponent.k;
        if (interfaceC732090Sgu != null && (clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ()) != null) {
            unifyAdjustRangeUIComponent.i.setValue(TuplesKt.to(Long.valueOf(j), Long.valueOf(clipTrimDecorationLJJIJ.getTrimDuration())));
        }
    }
}
