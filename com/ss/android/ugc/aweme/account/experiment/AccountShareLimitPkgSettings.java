package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("account_share_limit_pkg")
/* loaded from: classes.dex */
public final class AccountShareLimitPkgSettings {

    @Group(isDefault = true, value = "DEFAULT")
    public static final Map<String, String> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("com.ss.android.ucenter.cn", "842F074BE474D152663F64DBA4B6321EE82F56361D5183EDD79E3026048C591A"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AccountShareLimitPkgSettings$value$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.account.experiment.AccountShareLimitPkgSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Map<String, String> map = AccountShareLimitPkgSettings.LIZ;
            Map<String, ? extends String> map2 = (Map) settingsManager.getValueSafely("account_share_limit_pkg", Map.class, map);
            if (map2 != null) {
                return map2;
            }
            return map;
        }
    });
}
