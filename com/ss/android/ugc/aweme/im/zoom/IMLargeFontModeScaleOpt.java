package com.ss.android.ugc.aweme.im.zoom;

import X.C1828640xZr;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_big_font_style_v3")
/* loaded from: classes31.dex */
public final class IMLargeFontModeScaleOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C1828640xZr LIZ = new C1828640xZr(false, 1.15f, 1.0f, 1.05f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(777));

    public static C1828640xZr LIZ() {
        return (C1828640xZr) LIZIZ.getValue();
    }
}
