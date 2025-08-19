package com.ss.android.ugc.aweme.im.sparktoyguide;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_maya_guide_info_notice")
/* loaded from: classes13.dex */
public final class IMMayaGuideInfoNoticeSettings {
    public static final IMMayaGuideInfoNoticeSettings LIZ = new IMMayaGuideInfoNoticeSettings();

    @Group(isDefault = true)
    public static final Map<String, Map<String, String>> LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme_streak_achievement_chat_task", MapsKt__MapsKt.emptyMap()));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(721));
}
