package com.ss.android.ugc.aweme.feed.experiment;

import X.C030D;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("live_outer_feature_provider_config")
/* loaded from: classes12.dex */
public final class LiveFeatureOuterProviderConfig {

    @Group(isDefault = true, value = "直播单特征上报")
    public static final C030D[] LIZ = {new C030D("refer_page", "homepage_hot_refer_page"), new C030D("live_index_in_session", "")};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(317));
}
