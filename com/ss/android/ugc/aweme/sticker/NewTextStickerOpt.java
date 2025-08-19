package com.ss.android.ugc.aweme.sticker;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tools_new_text_sticker_opt")
/* loaded from: classes11.dex */
public final class NewTextStickerOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(482));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(483));

    public static int LIZ(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return ((Number) LIZIZ.getValue()).intValue();
    }
}
