package com.ss.android.ugc.aweme.feed.experiment;

import X.C422701du;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("choose_best_video_show_when_back_exit")
/* loaded from: classes.dex */
public final class FeedWarnBackChooseBestVideoShowExp {

    @Group(isDefault = true)
    public static final C422701du LIZ = new C422701du(0, MapsKt__MapsKt.mapOf(TuplesKt.to(1, 0), TuplesKt.to(2, 50), TuplesKt.to(3, 50)), 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedWarnBackChooseBestVideoShowExp$config$2) new Function0<C422701du>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedWarnBackChooseBestVideoShowExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C422701du invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C422701du c422701du = FeedWarnBackChooseBestVideoShowExp.LIZ;
            C422701du c422701du2 = (C422701du) settingsManager.getValueSafely("choose_best_video_show_when_back_exit", C422701du.class, c422701du);
            if (c422701du2 == null) {
                C422701du c422701du3 = FeedWarnBackChooseBestVideoShowExp.LIZ;
                return c422701du;
            }
            return c422701du2;
        }
    });

    public static boolean LIZ() {
        if (((C422701du) LIZIZ.getValue()).LIZ() > 0) {
            return true;
        }
        return false;
    }
}
