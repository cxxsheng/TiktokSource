package com.ss.android.ugc.aweme.fund.redpacket.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("im_red_packet_common_config")
/* loaded from: classes40.dex */
public final class IMRedPacketCommonConfig {
    public static final IMRedPacketCommonConfig LIZ = new IMRedPacketCommonConfig();

    @Group(isDefault = true)
    public static final RedPacketCommonConfig LIZIZ = new RedPacketCommonConfig(400, 10, true, false, false, 700, null, "0", 1000);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(583));

    public static RedPacketCommonConfig LIZ() {
        return (RedPacketCommonConfig) LIZJ.getValue();
    }
}
