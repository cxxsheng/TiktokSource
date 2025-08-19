package com.ss.android.ugc.aweme.im.abtest;

import X.C1853280yDb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_active_status_accurate_metric")
/* loaded from: classes31.dex */
public final class IMActiveStatusAccurateSetting {

    @Group(isDefault = true, value = "默认值")
    public static final C1853280yDb LIZ = new C1853280yDb(0, null, 2000, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(273));
}
