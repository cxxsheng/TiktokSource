package com.ss.android.ugc.aweme.helper;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_live_autoplay_config")
/* loaded from: classes15.dex */
public final class SearchLiveAutoPlayConfigExperiment {

    @Group(isDefault = true, value = "配置一(0,1,150)")
    public static final SearchAutoPlayConfig LIZ = new SearchAutoPlayConfig(0.0f, 1.0f, 150, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(374));
}
