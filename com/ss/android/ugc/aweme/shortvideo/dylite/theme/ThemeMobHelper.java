package com.ss.android.ugc.aweme.shortvideo.dylite.theme;

import X.C0R2S;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creative.DyLiteParams;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS7S0202000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ThemeMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("enter_concept_select_page", new ALambdaS900S0100000_16(shortVideoContext, 462));
    }

    public static EventMapBuilder LIZIZ(ShortVideoContext shortVideoContext) {
        String themeName;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilderNewBuilder.appendParam("task_id", shortVideoContext.h6);
        DyLiteParams dyLiteParams = shortVideoContext.x6;
        if (dyLiteParams != null) {
            themeName = dyLiteParams.getThemeName();
        } else {
            themeName = null;
        }
        eventMapBuilderNewBuilder.appendParam("concept_name", themeName);
        return eventMapBuilderNewBuilder;
    }

    public static void LJ(ShortVideoContext shortVideoContext, C0R2S c0r2s) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (c0r2s == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("show_concept_prop", new ALambdaS489S0200000_16(shortVideoContext, c0r2s, 185));
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext, int i, String str) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("select_concept", new ALambdaS18S1101000_16(shortVideoContext, i, str, 5));
    }

    public static void LIZ(ShortVideoContext shortVideoContext, C0R2S c0r2s, int i, int i2) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("click_concept_prop", new ALambdaS7S0202000_16(shortVideoContext, c0r2s, i, i2, 3));
    }
}
