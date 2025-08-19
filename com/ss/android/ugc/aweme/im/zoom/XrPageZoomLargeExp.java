package com.ss.android.ugc.aweme.im.zoom;

import X.AbstractC1846960y3P;
import X.C1828640xZr;
import android.content.Context;
import com.bd.im.model.font.IMFontType;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("xr_rtv_big_font_config")
/* loaded from: classes31.dex */
public final class XrPageZoomLargeExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1828640xZr LIZ = new C1828640xZr(false, 1.15f, 1.0f, 1.05f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(781));

    public static boolean LIZ() {
        return ((C1828640xZr) LIZIZ.getValue()).LIZ();
    }

    public static Context LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZ()) {
            return context;
        }
        return ZoomUtils.LJIILL(context, new AbstractC1846960y3P() { // from class: X.0y31
            @Override // X.AbstractC1846960y3P
            public final boolean LIZIZ() {
                return XrPageZoomLargeExp.LIZ();
            }

            @Override // X.AbstractC1846960y3P
            public final C1846730y32 LIZ(C1846740y33 fontMode) {
                Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                if (XrPageZoomLargeExp.LIZ()) {
                    if (fontMode.LIZ()) {
                        Lazy lazy = XrPageZoomLargeExp.LIZIZ;
                        return new C1846730y32(((C1828640xZr) lazy.getValue()).LIZJ(), ((C1828640xZr) lazy.getValue()).LIZJ());
                    }
                    if (fontMode.LIZJ == IMFontType.LargeFont115V2) {
                        Lazy lazy2 = XrPageZoomLargeExp.LIZIZ;
                        return new C1846730y32(((C1828640xZr) lazy2.getValue()).LIZLLL(), ((C1828640xZr) lazy2.getValue()).LIZLLL());
                    }
                    return new C1846730y32(1.0f, 1.0f);
                }
                return new C1846730y32(fontMode);
            }
        }, true);
    }
}
