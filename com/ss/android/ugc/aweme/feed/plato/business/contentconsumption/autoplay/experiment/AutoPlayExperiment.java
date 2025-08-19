package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("feed_auto_play_config")
/* loaded from: classes28.dex */
public final class AutoPlayExperiment {
    public static final AutoPlayExperiment LIZ = new AutoPlayExperiment();

    @Group(isDefault = true, value = "自动连播配置")
    public static final AutoPlayConfig LIZIZ = new AutoPlayConfig();

    @Group(defaultIn = {1}, value = "默认打开")
    public static final AutoPlayConfig LIZJ = new AutoPlayConfig(true, AutoPlayScheme.STYLE_1.getStyle(), 10, 5, 5, 10, false, 0, 24, 0, 0, 10, 0.1f, 1000, 0, "长按视频可开启自动连播功能，支持看完自动滑到下一视频");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(317));

    public static boolean LIZ() {
        if (LIZIZ().LJIIIZ() == 1) {
            return true;
        }
        return false;
    }

    public static AutoPlayConfig LIZIZ() {
        return (AutoPlayConfig) LIZLLL.getValue();
    }

    public static boolean LIZJ() {
        return !LIZIZ().LJIIIIZZ();
    }

    public static boolean LIZLLL() {
        if (LIZIZ().LJIIIIZZ() && LIZIZ().LJIIL() == AutoPlayScheme.STYLE_1.getStyle()) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (LIZIZ().LJIIIIZZ() && LIZIZ().LJIIL() == AutoPlayScheme.STYLE_2.getStyle()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        if (LIZIZ().LJIIIIZZ() && LIZIZ().LJIIL() == AutoPlayScheme.STYLE_3.getStyle()) {
            return true;
        }
        return false;
    }
}
