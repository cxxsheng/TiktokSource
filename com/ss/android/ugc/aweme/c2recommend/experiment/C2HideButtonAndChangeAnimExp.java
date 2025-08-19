package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C855730Xaq;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@ABKey("c2_hide_button_and_change_anim")
/* loaded from: classes14.dex */
public final class C2HideButtonAndChangeAnimExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(181));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ() {
        if (!LIZIZ()) {
            return false;
        }
        if (C2HomePageLongPressExp.LIZIZ()) {
            if (Intrinsics.areEqual(C2PreviewSettingImpl.LJ().getSetting(), "refresh")) {
                return false;
            }
        } else if (C2FeedSwitchPreviewEntry.LIZIZ()) {
            if (C855730Xaq.LIZJ.LIZ(!C2PreviewEntrySettingSwitchExp.LIZ() ? 1 : 0, "show_c2_preview_entry") != 1) {
                return false;
            }
        } else {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LIZIZ() != 4) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final int[] LIZJ() {
        View tabView;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (tabView = bottomTabAbility.getTabView("homepage_home")) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
            return new int[]{0, 0, iArr[0] + (tabView.getWidth() / 2), iArr[1] - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))};
        }
        return null;
    }
}
