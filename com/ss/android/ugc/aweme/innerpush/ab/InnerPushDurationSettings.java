package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use InnerPushBannerDisplayDurationSettings instead")
@SettingsKey("inner_push_duration_settings")
/* loaded from: classes2.dex */
public final class InnerPushDurationSettings {
    public static final InnerPushDurationSettings INSTANCE = new InnerPushDurationSettings();

    @Group(isDefault = true)
    public static final Map<String, Double> DefaultMap = MapsKt__MapsKt.emptyMap();
    public static final Lazy durationMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(299));

    public final Map<String, Double> getDefaultMap() {
        return DefaultMap;
    }

    private final Map<String, Double> getDurationMap() {
        return (Map) durationMap$delegate.getValue();
    }

    public final Double getPushDuration(String businessType) {
        Double d;
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Map<String, Double> durationMap = getDurationMap();
        if (durationMap == null || (d = durationMap.get(businessType)) == null) {
            return DefaultMap.get(businessType);
        }
        return d;
    }
}
