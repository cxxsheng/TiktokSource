package com.ss.android.ugc.aweme.im.abtest;

import X.C580540Mj3;
import X.C580550Mj4;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("share_merge_refresh_time_interval_config")
/* loaded from: classes6.dex */
public final class ShareMergeRefreshTimeIntervalConfigExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C580540Mj3 LIZ;
    public static final Lazy LIZIZ;

    static {
        C580540Mj3 c580540Mj3 = new C580540Mj3();
        c580540Mj3.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C580550Mj4[]{new C580550Mj4(10L, 10L), new C580550Mj4(60L, 30L), new C580550Mj4(240L, 60L), new C580550Mj4(720L, 120L), new C580550Mj4(1440L, 720L), new C580550Mj4(4320L, 1440L), new C580550Mj4(14400L, 14400L)}));
        LIZ = c580540Mj3;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(195));
    }
}
