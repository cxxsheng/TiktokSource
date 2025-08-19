package com.ss.android.ugc.aweme.im.abtest;

import X.C1846490y2e;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_share_pane_postscript_ui_opt_exp")
/* loaded from: classes31.dex */
public final class IMSharePanelPostScriptUIOpt {

    @Group(isDefault = true, value = "默认关")
    public static final C1846490y2e LIZ = new C1846490y2e(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(301));

    public static boolean LIZIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPad().isPad() && !platformAbility.getPad().isFoldDevice()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if ((!((C1846490y2e) lazy.getValue()).LIZIZ() || LIZIZ()) && ((C1846490y2e) lazy.getValue()).LIZJ() && !LIZIZ() && ((C1846490y2e) lazy.getValue()).LIZLLL() && !LIZIZ()) {
            return true;
        }
        return false;
    }
}
