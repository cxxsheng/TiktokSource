package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchLFeedInnerTopConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("AWELFeedInnerSearchDefault")
/* loaded from: classes19.dex */
public final class SearchLFeedInnerTopDefault {

    @Group(isDefault = true, value = "线上")
    public static final SearchLFeedInnerTopConfig.Config LIZ = new SearchLFeedInnerTopConfig.Config(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(117));
}
