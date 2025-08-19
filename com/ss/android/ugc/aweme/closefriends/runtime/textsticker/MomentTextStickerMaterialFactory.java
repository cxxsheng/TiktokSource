package com.ss.android.ugc.aweme.closefriends.runtime.textsticker;

import X.C730380Se9;
import X.C730400SeB;
import X.InterfaceC1771430w5a;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.api.IMomentTextStickerMaterialFactory;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public final class MomentTextStickerMaterialFactory implements IMomentTextStickerMaterialFactory {
    @Override // com.ss.android.ugc.aweme.closefriends.runtime.textsticker.api.IMomentTextStickerMaterialFactory
    public InterfaceC1771430w5a createTextStickerMaterial(Function1<? super C730400SeB, Boolean> function1) {
        return new C730380Se9(function1);
    }
}
