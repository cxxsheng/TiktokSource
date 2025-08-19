package com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch;

import X.C0NFN;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ecom_prefetch")
/* loaded from: classes7.dex */
public final class ECPrefetchSetting {
    public static final ECPrefetchSetting LIZ = new ECPrefetchSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECPrefetchSetting$setting$2) new Function0<C0NFN>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting$setting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C0NFN invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ECPrefetchSetting eCPrefetchSetting = ECPrefetchSetting.LIZ;
            return (C0NFN) settingsManager.getValueSafely("ecom_prefetch", C0NFN.class, null);
        }
    });

    public static C0NFN LIZ() {
        C0NFN c0nfn = (C0NFN) LIZIZ.getValue();
        if (c0nfn == null) {
            return new C0NFN(null, null, null, false, false, new ArrayList(), null, false, false, false, -1, false);
        }
        return c0nfn;
    }
}
