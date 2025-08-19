package com.ss.android.ugc.aweme.playlet.profiletab.presenter;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("playlet_series_tab_request_count")
/* loaded from: classes33.dex */
public final class SeriesTabLoadCountSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(488));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
