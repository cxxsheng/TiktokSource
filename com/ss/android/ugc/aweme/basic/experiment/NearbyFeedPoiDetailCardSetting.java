package com.ss.android.ugc.aweme.basic.experiment;

import X.C1003970c7k;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("poi_detail_card_in_nearby_settings")
/* loaded from: classes17.dex */
public final class NearbyFeedPoiDetailCardSetting {

    @Group(isDefault = true)
    public static final C1003970c7k LIZ = new C1003970c7k(3, 7, 3, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(165));

    public static C1003970c7k LIZ() {
        return (C1003970c7k) LIZIZ.getValue();
    }
}
