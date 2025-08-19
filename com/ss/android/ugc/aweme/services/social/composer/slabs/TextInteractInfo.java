package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TextInteractInfo implements Slab {
    public List<TextStickerExtra> extraInfos = new ArrayList();

    public final List<TextStickerExtra> getExtraInfos() {
        return this.extraInfos;
    }

    public final TextStickerExtra extraInfo(Function1<? super TextStickerExtra, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextStickerExtra textStickerExtra = new TextStickerExtra();
        init.invoke(textStickerExtra);
        this.extraInfos.add(textStickerExtra);
        return textStickerExtra;
    }
}
