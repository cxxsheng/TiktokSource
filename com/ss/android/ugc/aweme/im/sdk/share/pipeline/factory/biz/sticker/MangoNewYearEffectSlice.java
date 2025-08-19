package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.sticker;

import X.AbstractC1845090y0O;
import X.C1748690vUu;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MangoNewYearEffectSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile MangoNewYearEffectSlice LIZIZ;

    public static MangoNewYearEffectSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (MangoNewYearEffectSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MangoNewYearEffectSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return C1748690vUu.LIZ(shareContext.LIZJ.getExtras().getString("a:effect_biz_scene"));
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = shareContext.LIZJ.getExtras().getString("a:effect_biz_scene");
        if (string != null && C1748690vUu.LIZ(string)) {
            input.LIZIZ.put("a:effect_biz_scene", string);
        }
    }
}
