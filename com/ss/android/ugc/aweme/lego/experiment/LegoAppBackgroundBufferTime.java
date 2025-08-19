package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_app_background_buffer_time")
/* loaded from: classes21.dex */
public final class LegoAppBackgroundBufferTime {

    @Group(isDefault = true, value = "默认")
    public static final long DEFAULT = 0;
    public static final String REPO_LEGO_APP_BACKGROUND_BUFFER_TIME = "repo_lego_app_background_buffer_time";
    public static final LegoAppBackgroundBufferTime INSTANCE = new LegoAppBackgroundBufferTime();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1146));

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final void updateConfig() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeLong(REPO_LEGO_APP_BACKGROUND_BUFFER_TIME, ABManager.getInstance().getLongValue(true, "lego_app_background_buffer_time", 31744, 0L));
    }
}
