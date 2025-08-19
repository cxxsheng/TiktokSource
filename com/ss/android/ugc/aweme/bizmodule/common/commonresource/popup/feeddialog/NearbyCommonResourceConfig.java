package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_common_dialog_resource_preLoad_config")
/* loaded from: classes17.dex */
public final class NearbyCommonResourceConfig {

    @Group(isDefault = true)
    public static final ResourceConfig LIZ = new ResourceConfig(0, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(321));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(322));

    public static ResourceConfig LIZ() {
        return (ResourceConfig) LIZIZ.getValue();
    }
}
