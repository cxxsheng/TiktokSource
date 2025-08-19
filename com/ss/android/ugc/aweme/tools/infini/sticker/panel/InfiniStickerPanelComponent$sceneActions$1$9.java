package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.C759160TjT;
import X.InterfaceC738070SqY;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniStickerPanelComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniStickerPanelComponent$sceneActions$1$9(Object obj) {
        super(0, obj, InfiniStickerPanelComponent.class, "isInAdvance", "isInAdvance()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean boolValueOf;
        InfiniStickerPanelComponent infiniStickerPanelComponent = (InfiniStickerPanelComponent) this.receiver;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = ((EditStickerAdaptApi) infiniStickerPanelComponent.k.getValue(infiniStickerPanelComponent, InfiniStickerPanelComponent.u[2])).jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        return Boolean.valueOf(C759160TjT.LIZLLL(boolValueOf));
    }
}
