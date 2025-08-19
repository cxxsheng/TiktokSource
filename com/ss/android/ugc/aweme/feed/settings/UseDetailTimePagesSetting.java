package com.ss.android.ugc.aweme.feed.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("feed_interaction_time_safety_pages")
/* loaded from: classes45.dex */
public final class UseDetailTimePagesSetting {
    public static final UseDetailTimePagesSetting LIZ = new UseDetailTimePagesSetting();

    @Group
    public static final String[] LIZIZ = {"others_homepage"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(425));

    public static boolean LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return ArraysKt___ArraysKt.contains((String[]) LIZJ.getValue(), eventType);
    }
}
