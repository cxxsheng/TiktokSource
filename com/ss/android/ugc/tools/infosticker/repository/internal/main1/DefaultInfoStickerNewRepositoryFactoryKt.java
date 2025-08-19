package com.ss.android.ugc.tools.infosticker.repository.internal.main1;

import X.C0GDR;
import X.C1357370lJk;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS148S0400000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DefaultInfoStickerNewRepositoryFactoryKt {
    public static final C1357370lJk LIZ(Context context, Function0<? extends C0GDR> effectPlatform, Function0<String> stickerPanelSupplier, Function0<String> stickerNameSupplier, Function0<String> emojiPanelSupplier, Function0<String> emojiNameSupplier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(stickerPanelSupplier, "stickerPanelSupplier");
        Intrinsics.checkNotNullParameter(stickerNameSupplier, "stickerNameSupplier");
        Intrinsics.checkNotNullParameter(emojiPanelSupplier, "emojiPanelSupplier");
        Intrinsics.checkNotNullParameter(emojiNameSupplier, "emojiNameSupplier");
        return new C1357370lJk(context, effectPlatform, new ALambdaS148S0400000_29(stickerPanelSupplier, stickerNameSupplier, emojiPanelSupplier, emojiNameSupplier, (Function0<String>) 9));
    }
}
