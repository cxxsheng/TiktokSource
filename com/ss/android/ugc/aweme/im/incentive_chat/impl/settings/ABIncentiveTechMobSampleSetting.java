package com.ss.android.ugc.aweme.im.incentive_chat.impl.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_incentive_chat_sample_rate")
/* loaded from: classes17.dex */
public final class ABIncentiveTechMobSampleSetting {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, Double> LIZ;
    public static final Lazy LIZIZ;

    static {
        Double dValueOf = Double.valueOf(1.0d);
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cold_up", dValueOf), TuplesKt.to("conv_info_other", dValueOf), TuplesKt.to("invite_approve", dValueOf), TuplesKt.to("private_invite_send", dValueOf), TuplesKt.to("group_invite_send", dValueOf), TuplesKt.to("push_task", dValueOf), TuplesKt.to("feed_task", dValueOf));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(679));
    }
}
