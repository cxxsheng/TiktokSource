package com.ss.android.ugc.aweme.feed.anchor.framework.exp;

import X.InterfaceC987230bgk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("template_anchor_line_height_adapt")
/* loaded from: classes40.dex */
public final class TemplateAnchorLineHeightAdapt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(477));

    public static int LIZ(InterfaceC987230bgk fontScale) {
        Intrinsics.checkNotNullParameter(fontScale, "fontScale");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return 6;
        }
        if (fontScale == FeedFontMode.SCALE_115) {
            return 5;
        }
        if (fontScale != FeedFontMode.SCALE_130) {
            return 6;
        }
        return 4;
    }

    public static int LIZIZ(InterfaceC987230bgk fontScale) {
        Intrinsics.checkNotNullParameter(fontScale, "fontScale");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return 2;
        }
        if (fontScale == FeedFontMode.SCALE_115) {
            return 1;
        }
        if (fontScale != FeedFontMode.SCALE_130) {
            return 2;
        }
        return 0;
    }
}
