package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "live_audience_list_avatar_format")
/* loaded from: classes17.dex */
public final class LiveAudienceAvatarConfig {

    @Group(isDefault = true, value = "对照组-使用jpeg")
    public static final String DEFAULT = "normal";

    @Group("实验组-使用heic")
    public static final String V1 = "heic";

    @Group("实验组-webp")
    public static final String V2 = "webp";
    public static final LiveAudienceAvatarConfig INSTANCE = new LiveAudienceAvatarConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(462));

    public final String getValue() {
        return (String) value$delegate.getValue();
    }
}
