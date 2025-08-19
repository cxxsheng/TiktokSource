package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@SettingsKey("skylight_story_ring_gradient_config")
/* loaded from: classes32.dex */
public final class StoryRingGradientSettings {
    public static final StoryRingGradientSettings INSTANCE = new StoryRingGradientSettings();

    @Group(isDefault = true)
    public static final StoryRingGradientConfig DEFAULT = new StoryRingGradientConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#9159FF", "#FF2983", "#FF2121", "#FFC400"}), CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.1181d), Double.valueOf(0.3339d), Double.valueOf(0.667d), Double.valueOf(0.8858d)}), 135, "#FF1764");
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(654));

    public final StoryRingGradientConfig getDEFAULT() {
        return DEFAULT;
    }

    private final StoryRingGradientConfig getValue() {
        return (StoryRingGradientConfig) value$delegate.getValue();
    }

    public final StoryRingGradientConfig getConfig() {
        StoryRingGradientConfig value = getValue();
        if (value == null) {
            return DEFAULT;
        }
        return value;
    }
}
