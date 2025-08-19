package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("search_hubble_voice_entrance_blacklist")
/* loaded from: classes13.dex */
public final class HubbleInnerBottomVoiceExp {

    @Group(isDefault = true, value = "线上对照")
    public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(101);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(850));
}
