package com.ss.android.ugc.aweme.homepage.bubble.expr;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@SettingsKey("home_bubble_scroll_tab_enable")
/* loaded from: classes.dex */
public final class HomeBubbleSupportScrollTab {
    public static final HomeBubbleSupportScrollTab LIZ = new HomeBubbleSupportScrollTab();

    @Group(isDefault = true, value = "默认允许的场景")
    public static final String[] LIZIZ = {"nearby_move_guide_bubble", "groupon_first_move_guide_bubble", "groupon_second_move_guide_bubble", "familiar_tab_exchange_top_bubble", "mall_tab_exchange_top_bubble"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.homepage.bubble.expr.HomeBubbleSupportScrollTab$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                String[] strArr = HomeBubbleSupportScrollTab.LIZIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("home_bubble_scroll_tab_enable", String[].class, strArr);
                if (strArr2 != null) {
                    return strArr2;
                }
                return strArr;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.bub.expr.HomeBubbleSupportScrollTab$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return HomeBubbleSupportScrollTab.LIZIZ;
            }
        }
    });

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        LIZ.getClass();
        return ArraysKt___ArraysKt.contains((String[]) LIZJ.getValue(), str);
    }
}
