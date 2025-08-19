package com.ss.android.ugc.aweme.discover.absettings;

import X.C389401Wn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_bar_style_v2_config")
/* loaded from: classes.dex */
public final class SearchInputStyleV2Config {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchInputStyleV2Config$configValue$2) new Function0<C389401Wn>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleV2Config$configValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C389401Wn invoke() {
            Gson gson = GsonUtil.getGson();
            Lazy lazy = SearchInputStyleV2Config.LIZ;
            return (C389401Wn) GsonProtectorUtils.fromJson(gson, "{\n    \"active_enter_froms\":[\n        {\n            \"name\":\"search_order_center\",\n            \"active_enter_from_second\":[\n                \"order_homepage__personal_homepage\",\n                \"order_homepage__navigation_panel\",\n                \"personal_homepage\",\n                \"navigation_panel\"\n            ]\n        }\n    ],\n    \"search_bar_border_color\":\"57FE2C55\",\n    \"search_button_left_color\":\"FFFE2C55\",\n    \"search_button_right_color\":\"FFFE2C55\"\n}", C389401Wn.class);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchInputStyleV2Config$value$2) new Function0<C389401Wn>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleV2Config$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C389401Wn invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = SearchInputStyleV2Config.LIZ;
                C389401Wn c389401Wn = (C389401Wn) settingsManager.getValueSafely("search_bar_style_v2_config", C389401Wn.class, null);
                if (c389401Wn == null) {
                    return (C389401Wn) SearchInputStyleV2Config.LIZ.getValue();
                }
                return c389401Wn;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.SearchInputStyleV2Config$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return (C389401Wn) SearchInputStyleV2Config.LIZ.getValue();
            }
        }
    });
}
