package com.ss.android.ugc.aweme.im.abtest;

import X.C1722380uoT;
import X.C1722390uoU;
import X.C1865790yXm;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_message_bubble_gradient_colors")
/* loaded from: classes29.dex */
public final class BubbleColorSettings {

    @Group(isDefault = true, value = "默认")
    public static final C1722380uoT LIZ = new C1722380uoT(new C1722390uoU("E66675FF", "E60A8BFF", "FF0A8BFF"), new C1722390uoU("FF6675FF", "FF0A8BFF", "FF0A8BFF"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(145));

    public static int LIZ() {
        C1722390uoU c1722390uoULIZIZ;
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        if (!C1865790yXm.LJIILJJIL() ? (c1722390uoULIZIZ = ((C1722380uoT) LIZIZ.getValue()).LIZIZ()) != null : (c1722390uoULIZIZ = ((C1722380uoT) LIZIZ.getValue()).LIZ()) != null) {
            strLIZIZ = c1722390uoULIZIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
    }

    public static int LIZIZ() {
        C1722390uoU c1722390uoULIZIZ;
        String strLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        if (!C1865790yXm.LJIILJJIL() ? (c1722390uoULIZIZ = ((C1722380uoT) LIZIZ.getValue()).LIZIZ()) != null : (c1722390uoULIZIZ = ((C1722380uoT) LIZIZ.getValue()).LIZ()) != null) {
            strLIZJ = c1722390uoULIZIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
    }
}
