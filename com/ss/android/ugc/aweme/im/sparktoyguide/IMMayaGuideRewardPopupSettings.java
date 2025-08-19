package com.ss.android.ugc.aweme.im.sparktoyguide;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_maya_guide_reward_popup")
/* loaded from: classes33.dex */
public final class IMMayaGuideRewardPopupSettings {
    public static final IMMayaGuideRewardPopupSettings LIZ = new IMMayaGuideRewardPopupSettings();

    @Group(isDefault = true)
    public static final Map<String, Map<String, String>> LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme_streak_achievement_download_task", MapsKt__MapsKt.emptyMap()));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(397));
}
