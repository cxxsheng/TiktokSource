package com.bytedance.android.livesdk.tetris;

import X.C1528505rs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final /* synthetic */ class PublicScreenTetrominoV2$initEvent$6 extends FunctionReferenceImpl implements Function1<C1528505rs, Unit> {
    public PublicScreenTetrominoV2$initEvent$6(Object obj) {
        super(1, obj, PublicScreenTetrominoV2.class, "onEvent", "onEvent(Lcom/bytedance/android/live/core/tetris/layer/core/event/LayerEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1528505rs c1528505rs) throws JSONException {
        invoke2(c1528505rs);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1528505rs p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PublicScreenTetrominoV2) this.receiver).onEvent(p0);
    }
}
