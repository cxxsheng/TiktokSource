package com.ss.android.ugc.aweme.c2feed.helper;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2FrameworkHelper {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(95));
    public static final String LIZLLL = "bottom_tab_changed_times";

    public static void LIZ(boolean z) {
        LIZIZ = z;
        if (z) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.enableViewPagerPaging(false);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            return;
        }
        topTabAbility2.enableViewPagerPaging(true);
    }

    public static void LIZJ(FragmentActivity fragmentActivity, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2FrameworkHelper");
        sb.append("_updateTabCleanMode");
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, StringBuilderCache.release(sb));
        cleanModeCommand.LIZJ();
        cleanModeCommand.LIZIZ();
        cleanModeCommand.LIZ();
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LIZLLL = 2147483642;
        CleanModeService.INSTANCE.toggleCleanMode(fragmentActivity, "homepage_square", cleanModeCommand);
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, String reason, boolean z) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            if (!LIZ) {
                LIZJ(fragmentActivity, true);
                LIZ = true;
                return;
            }
            return;
        }
        if (!LIZ) {
            return;
        }
        LIZJ(fragmentActivity, false);
        LIZ = false;
    }
}
