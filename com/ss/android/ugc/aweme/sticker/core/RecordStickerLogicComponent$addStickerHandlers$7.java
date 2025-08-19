package com.ss.android.ugc.aweme.sticker.core;

import X.C19BB;
import X.C2249061Cth;
import X.C2268221DjV;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes40.dex */
public /* synthetic */ class RecordStickerLogicComponent$addStickerHandlers$7 extends FunctionReferenceImpl implements Function1<Effect, Unit> {
    public static final RecordStickerLogicComponent$addStickerHandlers$7 INSTANCE = new RecordStickerLogicComponent$addStickerHandlers$7();

    public RecordStickerLogicComponent$addStickerHandlers$7() {
        super(1, C19BB.class, "openUrl", "openUrl(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
        invoke2(effect);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Effect effect) {
        if (effect != null && effect.getEffectType() == 2) {
            String schema = effect.getSchema();
            C2268221DjV.LIZ().getApplicationService().getClass();
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIJJI(null, schema);
        }
    }
}
