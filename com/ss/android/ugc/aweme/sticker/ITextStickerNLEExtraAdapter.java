package com.ss.android.ugc.aweme.sticker;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class ITextStickerNLEExtraAdapter<T> {
    public final String LIZ;

    public static final class Break extends Exception {
        public static final Break INSTANCE = new Break();
    }

    public abstract void LIZ(TextStickerV2 textStickerV2, String str);

    public abstract String LIZIZ(TextStickerV2 textStickerV2);

    public ITextStickerNLEExtraAdapter(String subKey) {
        Intrinsics.checkNotNullParameter(subKey, "subKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text_sticker_nle_extra_");
        sb.append(subKey);
        this.LIZ = StringBuilderCache.release(sb);
    }
}
