package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.C719490S4a;
import X.C719530S4e;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$30 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$30(Object obj) {
        super(0, obj, C719490S4a.class, "cleanAllVEBuffer", "cleanAllVEBuffer()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C719490S4a c719490S4a = (C719490S4a) this.receiver;
        for (StickerItemModel stickerItemModel : c719490S4a.LJ().s0()) {
            if (StringExtKt.isNotNullOrEmpty(stickerItemModel.uuid)) {
                C719530S4e c719530S4eLJFF = c719490S4a.LJFF();
                String uuid = stickerItemModel.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                c719530S4eLJFF.LIZ(uuid);
            }
        }
        c719490S4a.LJFF().LJII();
    }
}
