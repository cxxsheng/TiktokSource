package com.ss.android.ugc.aweme.sticker.text2.interact;

import X.C734710Sl8;
import X.InterfaceC733770Sjc;
import android.content.Context;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.sticker.text.v2.render.TextStickerRenderV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InteractTextStickerRenderV2 extends TextStickerRenderV2 {
    public final Lazy LJIIIZ;

    @Override // com.ss.android.ugc.tools.sticker.text.v2.render.TextStickerRenderV2
    public final TextStickerViewV2 LJJIII() {
        return (TextStickerViewV2) this.LJIIIZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractTextStickerRenderV2(Context context, TextStickerV2 sticker, InterfaceC733770Sjc interfaceC733770Sjc, C734710Sl8 coordinateTransformer) {
        super(context, sticker, interfaceC733770Sjc, coordinateTransformer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS291S0300000_17(context, sticker, coordinateTransformer, 6));
    }
}
