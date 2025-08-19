package com.ss.android.ugc.aweme.search.abtest.settings;

import X.C805002yT;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("search_widget_smart_card_alasrc_settings")
/* loaded from: classes12.dex */
public final class SearchWidgetSmartCardAlasrcSettings {
    public static final Set<String> LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C805002yT LIZIZ;
    public static final Lazy LIZJ;

    static {
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"douyin_microapp_playlet", "moji_weather", "douyin_lightgamebox", "douyin_playlet_aggr", "lottery_all1"});
        LIZ = of;
        LIZIZ = new C805002yT(of);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(810));
    }

    public static boolean LIZ(String str) {
        Set set;
        if (str != null && str.length() != 0 && (set = (Set) LIZJ.getValue()) != null && set.contains(str)) {
            return true;
        }
        return false;
    }
}
