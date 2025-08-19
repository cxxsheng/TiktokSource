package com.ss.android.ugc.aweme.feed.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("tabland_guide_setting_config")
/* loaded from: classes36.dex */
public final class TabLandGuideSettings {
    public static final TabLandGuideSettings LIZ = new TabLandGuideSettings();

    @Group(isDefault = true, value = "跨Tab跳转引导组件配置")
    public static final TabLandSettingConfig LIZIZ = new TabLandSettingConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(448));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(446));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(447));

    public static TabLandSettingConfig LIZIZ() {
        return (TabLandSettingConfig) LIZJ.getValue();
    }

    public static TabLandItemConfig LIZ(String str) {
        if (str != null && str.length() != 0) {
            TabLandItemConfig[] tabLandItemConfigArrLIZLLL = LIZIZ().LIZLLL();
            if (tabLandItemConfigArrLIZLLL != null && tabLandItemConfigArrLIZLLL.length != 0) {
                return (TabLandItemConfig) ((Map) LJ.getValue()).get(str);
            }
            Lazy lazy = LIZLLL;
            TabLandItemConfig tabLandItemConfig = (TabLandItemConfig) ((ConcurrentHashMap) lazy.getValue()).get(str);
            if (tabLandItemConfig != null) {
                return tabLandItemConfig;
            }
            TabLandItemConfig tabLandItemConfig2 = new TabLandItemConfig();
            tabLandItemConfig2.LJIIJ(str);
            ((ConcurrentHashMap) lazy.getValue()).put(str, tabLandItemConfig2);
            return tabLandItemConfig2;
        }
        return null;
    }
}
