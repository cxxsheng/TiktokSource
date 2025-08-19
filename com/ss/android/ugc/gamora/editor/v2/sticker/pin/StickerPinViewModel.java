package com.ss.android.ugc.gamora.editor.v2.sticker.pin;

import X.C693740R2z;
import X.C733480Sj9;
import X.InterfaceC731550Sg2;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerPinViewModel extends JediViewModel<StickerPinState> implements InterfaceC731550Sg2 {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StickerPinState(new C693740R2z(), null, null, null);
    }

    @Override // X.InterfaceC731550Sg2
    public final void n00(C733480Sj9 infoSticker) {
        Intrinsics.checkNotNullParameter(infoSticker, "infoSticker");
        setState(new ALambdaS901S0100000_17(infoSticker, 942));
    }
}
