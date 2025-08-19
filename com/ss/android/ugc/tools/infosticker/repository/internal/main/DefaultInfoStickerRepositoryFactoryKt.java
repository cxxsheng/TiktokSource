package com.ss.android.ugc.tools.infosticker.repository.internal.main;

import X.C0GDR;
import X.C1357360lJj;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS148S0400000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DefaultInfoStickerRepositoryFactoryKt {
    public static final C1357360lJj LIZ(Function0<? extends C0GDR> effectPlatform, Function0<String> stickerPanelSupplier, Function0<String> stickerNameSupplier, Function0<String> emojiPanelSupplier, Function0<String> emojiNameSupplier) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(stickerPanelSupplier, "stickerPanelSupplier");
        Intrinsics.checkNotNullParameter(stickerNameSupplier, "stickerNameSupplier");
        Intrinsics.checkNotNullParameter(emojiPanelSupplier, "emojiPanelSupplier");
        Intrinsics.checkNotNullParameter(emojiNameSupplier, "emojiNameSupplier");
        return new C1357360lJj(effectPlatform, new ALambdaS148S0400000_29(stickerPanelSupplier, stickerNameSupplier, emojiPanelSupplier, emojiNameSupplier, (Function0<String>) 8));
    }
}
