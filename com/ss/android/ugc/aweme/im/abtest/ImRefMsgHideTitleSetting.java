package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_quote_reply_degrade_type_map")
/* loaded from: classes.dex */
public final class ImRefMsgHideTitleSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<Integer, List<Integer>> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImRefMsgHideTitleSetting$value$2) new Function0<Map<Integer, ? extends List<? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImRefMsgHideTitleSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends List<? extends Integer>> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Map<Integer, List<Integer>> map = ImRefMsgHideTitleSetting.LIZ;
            Map<Integer, ? extends List<? extends Integer>> map2 = (Map) settingsManager.getValueSafely("im_quote_reply_degrade_type_map", Map.class, map);
            if (map2 != null) {
                return map2;
            }
            return map;
        }
    });
}
