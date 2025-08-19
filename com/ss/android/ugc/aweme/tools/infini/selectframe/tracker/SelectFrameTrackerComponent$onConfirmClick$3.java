package com.ss.android.ugc.aweme.tools.infini.selectframe.tracker;

import X.C2274291DtI;
import X.InterfaceC762370Toe;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS1S1002100_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final /* synthetic */ class SelectFrameTrackerComponent$onConfirmClick$3 extends FunctionReferenceImpl implements Function4<String, Integer, Integer, Long, Unit> {
    public SelectFrameTrackerComponent$onConfirmClick$3(Object obj) {
        super(4, obj, SelectFrameTrackerComponent.class, "onSelectFrameSuccess", "onSelectFrameSuccess(Ljava/lang/String;IIJ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, Integer num2, Long l) {
        invoke(str, num.intValue(), num2.intValue(), l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        SelectFrameTrackerComponent selectFrameTrackerComponent = (SelectFrameTrackerComponent) this.receiver;
        ((InterfaceC762370Toe) selectFrameTrackerComponent.e.getValue(selectFrameTrackerComponent, SelectFrameTrackerComponent.f[3])).LIZ();
        Intent intent = new Intent();
        intent.putExtra("infini_composer", CreationDslKt.infini(new ALambdaS1S1002100_18(p0, i, i2, j, 1)));
        C2274291DtI.LJ(selectFrameTrackerComponent).setResult(-1, intent);
        C2274291DtI.LJ(selectFrameTrackerComponent).finish();
    }
}
