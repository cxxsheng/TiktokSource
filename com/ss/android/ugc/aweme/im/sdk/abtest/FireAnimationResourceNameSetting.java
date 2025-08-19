package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_enhance_consecutive_fire_animate_config")
/* loaded from: classes.dex */
public final class FireAnimationResourceNameSetting {

    @Group(isDefault = true, value = "对照组:线上策略")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, "普通火花-大动画"), TuplesKt.to("purple", "紫色火花-大动画"), TuplesKt.to("blue", "蓝色火花-大动画"), TuplesKt.to("green", "绿色火花-大动画"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FireAnimationResourceNameSetting$VALUE$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.FireAnimationResourceNameSetting$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Map<String, String> map = FireAnimationResourceNameSetting.LIZ;
            Map<String, ? extends String> map2 = (Map) settingsManager.getValueSafely("im_enhance_consecutive_fire_animate_config", Map.class, map);
            if (map2 != null) {
                return map2;
            }
            return map;
        }
    });
}
