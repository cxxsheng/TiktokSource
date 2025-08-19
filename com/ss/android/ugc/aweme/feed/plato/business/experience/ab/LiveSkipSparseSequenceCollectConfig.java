package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C887403Sb;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("live_skip_sparse_feature_sequence_upload_channel")
/* loaded from: classes12.dex */
public final class LiveSkipSparseSequenceCollectConfig {

    @Group(isDefault = true)
    public static final C887403Sb LIZ = new C887403Sb(0, "recent_skip_live_info_sequence", 50, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot"}), TuplesKt.to("aweme_type", new String[]{"101"})), new String[0], new String[]{"aid", "live_time_gap", "live_duration", "live_window_stay_duration", "live_show_time"}, new String[0], 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(399));
}
