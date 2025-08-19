package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import X.InterfaceC736910Sog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditStickerGestureInterceptorComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Function2<? super Integer, ? super Integer, ? extends Boolean>> {
    public EditStickerGestureInterceptorComponent$sceneActions$1$9(Object obj) {
        super(0, obj, EditStickerGestureInterceptorComponent.class, "addDeleteAreaHandler", "addDeleteAreaHandler()Lkotlin/jvm/functions/Function2;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Function2<? super Integer, ? super Integer, ? extends Boolean> invoke() {
        InterfaceC736910Sog interfaceC736910Sog = (InterfaceC736910Sog) ((EditStickerGestureInterceptorComponent) this.receiver).e.getValue();
        if (interfaceC736910Sog == null) {
            return null;
        }
        return new ALambdaS954S0100000_17(interfaceC736910Sog, 153);
    }
}
