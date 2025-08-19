package com.ss.android.ugc.aweme.playlet.center.mob;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletCenterLogger {
    public static String LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(521));
    public static String LIZJ = "";

    public static void LIZIZ(String enterFrom, String previousPage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        if (!TextUtils.equals(enterFrom, "playlet_center_page")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("return_to_playlet_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "logTabShowForAppWidget", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZ(String enterFrom, String previousPage, String from) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(from, "from");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("first_page_openway", from);
        String str = LIZIZ;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("first_page_openway_ofday", str);
        eventMapBuilderNewBuilder.appendParam("install_name", LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_center_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "logPageShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
