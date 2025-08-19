package com.ss.android.ugc.aweme.poi.anchor.utils;

import com.ss.android.ugc.aweme.poi.anchor.ab.PoiAnchorLargeFontExperiment;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.FeedLargeFontServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class PoiAnchorLargeFontUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(793));

    public static boolean LIZ() {
        if (((Boolean) PoiAnchorLargeFontExperiment.LIZ.getValue()).booleanValue() && FeedLargeFontServiceImpl.LJII().LIZLLL()) {
            Lazy lazy = LIZ;
            if (lazy.getValue() == FeedFontMode.SCALE_115 || lazy.getValue() == FeedFontMode.SCALE_130) {
                return true;
            }
            return false;
        }
        return false;
    }
}
