package com.ss.android.ugc.aweme.settings;

import X.C368001Oh;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_commodity_entrance_scene_settings")
/* loaded from: classes.dex */
public final class SearchCommodityEntranceSceneSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C368001Oh LIZ = new C368001Oh(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchCommodityEntranceSceneSettings$list$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.settings.SearchCommodityEntranceSceneSettings$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C368001Oh c368001Oh = SearchCommodityEntranceSceneSettings.LIZ;
            C368001Oh c368001Oh2 = (C368001Oh) settingsManager.getValueSafely("search_commodity_entrance_scene_settings", C368001Oh.class, c368001Oh);
            if (c368001Oh2 == null) {
                C368001Oh c368001Oh3 = SearchCommodityEntranceSceneSettings.LIZ;
            } else {
                c368001Oh = c368001Oh2;
            }
            return c368001Oh.LIZ();
        }
    });
}
