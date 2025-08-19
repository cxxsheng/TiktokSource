package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aweme_splash_realtime_config_v3")
/* loaded from: classes40.dex */
public final class AwemeSplashRealtimeAb {

    @Group(isDefault = true, value = "不进行抖音开屏实时请求实验")
    public static final AwemeSplashRealtimeModel LIZ;
    public static final Lazy LIZIZ;

    static {
        AwemeSplashRealtimeModel.Companion.getClass();
        LIZ = AwemeSplashRealtimeModel.DEFAULT;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(37));
    }

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        AwemeSplashRealtimeModel awemeSplashRealtimeModel = (AwemeSplashRealtimeModel) ABManager.getInstance().getValueSafely(true, "aweme_splash_realtime_config_v3", 31744, AwemeSplashRealtimeModel.class, LIZ);
        if (awemeSplashRealtimeModel != null) {
            AwemeSplashRealtimeModel.Companion.getClass();
            keva.storeInt("key_enable", awemeSplashRealtimeModel.getEnable());
            keva.storeInt("key_aweme_frame_delay", awemeSplashRealtimeModel.getFrameDelay());
            keva.storeInt("key_use_get_request", awemeSplashRealtimeModel.getUseGetRequest());
            return;
        }
        AwemeSplashRealtimeModel.Companion.getClass();
        keva.erase("key_enable");
        keva.erase("key_aweme_frame_delay");
        keva.erase("key_realtime_ads_work");
        keva.erase("key_realtime_in_hot_start");
        keva.erase("key_realtime_refresh_count");
        keva.erase("key_use_get_request");
        keva.erase("key_use_realtime_double_queue");
        keva.erase("key_not_main_ac_timeout");
        keva.erase("key_delete_after_show");
        keva.erase("key_spilt_day_save");
        keva.erase("key_use_parcel_android");
        keva.erase("key_cache_limit");
        keva.erase("key_cache_limit_type");
        keva.erase("key_send_event_opt");
        keva.erase("key_prevent_repeat_show");
        keva.erase("key_enable_data_replace_mode");
    }
}
