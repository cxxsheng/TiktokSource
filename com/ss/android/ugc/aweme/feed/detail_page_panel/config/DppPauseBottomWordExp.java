package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseEnablePageAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("dpp_pause_mode_config")
/* loaded from: classes14.dex */
public final class DppPauseBottomWordExp {

    @Group(isDefault = true, value = "线上")
    public static final DppPauseModeConfig LIZ = new DppPauseModeConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(370));

    public static DppPauseModeConfig LJ() {
        return (DppPauseModeConfig) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        Integer enable = LJ().getEnable();
        if (enable != null && enable.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer enableScroll = LJ().getEnableScroll();
        if (enableScroll != null && enableScroll.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int LIZJ() {
        Integer positionType = LJ().getPositionType();
        if (positionType != null) {
            return positionType.intValue();
        }
        return 0;
    }

    public static int LIZLLL() {
        Integer style = LJ().getStyle();
        if (style != null) {
            return style.intValue();
        }
        return 0;
    }

    public static boolean LJFF(String str) {
        if (LIZ() && ArraysKt___ArraysKt.contains((String[]) DetailPagePauseEnablePageAB.LIZIZ.getValue(), str)) {
            return true;
        }
        return false;
    }
}
