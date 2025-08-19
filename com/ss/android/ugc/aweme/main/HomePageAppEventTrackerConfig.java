package com.ss.android.ugc.aweme.main;

import X.C319920CZf;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@ABKey("hp_track_queue_config")
/* loaded from: classes53.dex */
public final class HomePageAppEventTrackerConfig {

    @Group(isDefault = true, value = "线上默认开启EnterTab、TabStayTime")
    public static final C319920CZf LIZ = new C319920CZf(Boolean.TRUE, 100, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_homepage_tab", "homepage_tab_stay_time"}));
    public static final Lazy LIZIZ;
    public static Set<String> LIZJ;

    static {
        new C319920CZf(Boolean.FALSE, null, null);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(751));
    }
}
