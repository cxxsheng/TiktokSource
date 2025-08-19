package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import X.C801302xs;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("dpp_c2feed_height")
/* loaded from: classes20.dex */
public final class DetailPagePanelC2FeedHeightConfigAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(291));

    public static float LIZ(Aweme aweme) {
        if (LongerVideoSizeUtils.LIZJ(aweme)) {
            C801302xs c801302xs = (C801302xs) LIZ.getValue();
            if (c801302xs != null) {
                return c801302xs.LIZJ();
            }
            return 0.0f;
        }
        C801302xs c801302xs2 = (C801302xs) LIZ.getValue();
        if (c801302xs2 != null) {
            return c801302xs2.LIZ();
        }
        return 0.0f;
    }
}
