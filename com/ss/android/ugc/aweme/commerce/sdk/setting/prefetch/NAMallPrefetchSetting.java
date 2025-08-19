package com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch;

import X.C0NFM;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("na_ecom_prefetch")
/* loaded from: classes7.dex */
public final class NAMallPrefetchSetting {
    public static final NAMallPrefetchSetting LIZ = new NAMallPrefetchSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NAMallPrefetchSetting$setting$2) new Function0<C0NFM>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.NAMallPrefetchSetting$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C0NFM invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            NAMallPrefetchSetting nAMallPrefetchSetting = NAMallPrefetchSetting.LIZ;
            return (C0NFM) settingsManager.getValueSafely("na_ecom_prefetch", C0NFM.class, null);
        }
    });

    public static C0NFM LIZ() {
        C0NFM c0nfm = (C0NFM) LIZIZ.getValue();
        if (c0nfm == null) {
            return new C0NFM(false, false, -1, -1, false, -1, -1, null, new ArrayList(), null, null, null);
        }
        return c0nfm;
    }
}
