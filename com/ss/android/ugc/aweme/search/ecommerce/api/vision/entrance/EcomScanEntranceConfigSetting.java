package com.ss.android.ugc.aweme.search.ecommerce.api.vision.entrance;

import X.C0UZ5;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("ecom_search_entrance_config")
/* loaded from: classes13.dex */
public final class EcomScanEntranceConfigSetting {
    public static final EcomScanEntranceConfigSetting INSTANCE = new EcomScanEntranceConfigSetting();

    @Group(isDefault = true)
    public static final C0UZ5 DEFAULT = new C0UZ5();
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(868));

    public final C0UZ5 getConfig() {
        return (C0UZ5) config$delegate.getValue();
    }
}
