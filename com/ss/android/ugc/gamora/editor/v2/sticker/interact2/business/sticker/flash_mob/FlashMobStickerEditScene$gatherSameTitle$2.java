package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C742400SxX;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class FlashMobStickerEditScene$gatherSameTitle$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public FlashMobStickerEditScene$gatherSameTitle$2(Object obj) {
        super(1, obj, C742400SxX.class, "onFail", "onFail(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C742400SxX) this.receiver).LIZ(p0);
    }
}
