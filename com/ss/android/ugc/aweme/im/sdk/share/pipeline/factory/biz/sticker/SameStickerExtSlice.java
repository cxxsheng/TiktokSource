package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.sticker;

import X.AbstractC1845090y0O;
import X.C1748690vUu;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SameStickerExtSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile SameStickerExtSlice LIZIZ;

    public static SameStickerExtSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (SameStickerExtSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SameStickerExtSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return C1748690vUu.LIZ(shareContext.LIZJ.getExtras().getString("sticker_id"));
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = shareContext.LIZJ.getExtras().getString("sticker_id");
        if (C1748690vUu.LIZ(string)) {
            Map<String, String> map = input.LIZIZ;
            Intrinsics.checkNotNull(string);
            map.put("a:sticker_id", string);
            String string2 = shareContext.LIZJ.getExtras().getString("effect_ugc_id");
            if (C1748690vUu.LIZ(string2)) {
                Map<String, String> map2 = input.LIZIZ;
                Intrinsics.checkNotNull(string2);
                map2.put("a:effect_ugc_id", string2);
            }
        }
    }
}
