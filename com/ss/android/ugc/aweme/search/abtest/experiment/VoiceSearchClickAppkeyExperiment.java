package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("voice_search_click_appkey_config")
/* loaded from: classes20.dex */
public final class VoiceSearchClickAppkeyExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(577));
}
