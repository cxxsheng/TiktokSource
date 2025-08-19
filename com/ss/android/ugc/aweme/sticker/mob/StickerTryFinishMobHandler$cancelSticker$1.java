package com.ss.android.ugc.aweme.sticker.mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class StickerTryFinishMobHandler$cancelSticker$1 extends FunctionReferenceImpl implements Function1<EventMapBuilder, Unit> {
    public StickerTryFinishMobHandler$cancelSticker$1(Object obj) {
        super(1, obj, StickerTryFinishMobHandler.class, "appendExtraParam", "appendExtraParam(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        invoke2(eventMapBuilder);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(EventMapBuilder p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((StickerTryFinishMobHandler) this.receiver).LJIIIIZZ(p0);
    }
}
