package com.ss.android.ugc.aweme.pineapple;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.flower.packet.BtnStateConfig;
import com.ss.android.ugc.aweme.flower.packet.FlowerRedPacketButtonConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("pineapple_player_red_packet_config")
/* loaded from: classes44.dex */
public final class RPBtnSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(360));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(464));

    @Group(isDefault = true, value = "默认配置")
    public static final FlowerRedPacketButtonConfig LIZJ;

    public static FlowerRedPacketButtonConfig LIZ() {
        return (FlowerRedPacketButtonConfig) LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    static {
        FlowerRedPacketButtonConfig flowerRedPacketButtonConfig = new FlowerRedPacketButtonConfig();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        flowerRedPacketButtonConfig.setEnable(((Boolean) callScope.getCallResult().value).booleanValue());
        BtnStateConfig btnStateConfig = new BtnStateConfig();
        btnStateConfig.setNeedIcon(true);
        btnStateConfig.setText("领小游戏分享红包");
        btnStateConfig.setBgColor("#FE2C55");
        flowerRedPacketButtonConfig.setNotOpenState(btnStateConfig);
        BtnStateConfig btnStateConfig2 = new BtnStateConfig();
        btnStateConfig2.setNeedIcon(true);
        btnStateConfig2.setText("领小游戏分享红包");
        btnStateConfig2.setBgColor("#FE2C55");
        flowerRedPacketButtonConfig.setNotOpenStateSelf(btnStateConfig2);
        BtnStateConfig btnStateConfig3 = new BtnStateConfig();
        btnStateConfig3.setNeedIcon(false);
        btnStateConfig3.setText("红包已领取");
        btnStateConfig3.setBgColor("#26FFFFFF");
        flowerRedPacketButtonConfig.setOpenedState(btnStateConfig3);
        BtnStateConfig btnStateConfig4 = new BtnStateConfig();
        btnStateConfig4.setNeedIcon(false);
        btnStateConfig4.setText("红包已领完");
        btnStateConfig4.setBgColor("#26FFFFFF");
        flowerRedPacketButtonConfig.setExhaustedState(btnStateConfig4);
        BtnStateConfig btnStateConfig5 = new BtnStateConfig();
        btnStateConfig5.setNeedIcon(false);
        btnStateConfig5.setText("红包已过期");
        btnStateConfig5.setBgColor("#26FFFFFF");
        flowerRedPacketButtonConfig.setExpiredState(btnStateConfig5);
        flowerRedPacketButtonConfig.setDialogFollowTitle("当前红包仅粉丝可领");
        flowerRedPacketButtonConfig.setDialogFollowMsg("关注后即可参与答题领红包");
        flowerRedPacketButtonConfig.setDialogFollowBtn("关注 Ta 去答题");
        flowerRedPacketButtonConfig.setDialogDenyTitle("当前红包不可领取");
        flowerRedPacketButtonConfig.setDialogDenyMsg("互相关注后，即可答题领红包");
        flowerRedPacketButtonConfig.setDialogDenyBtn("仅参与答题");
        flowerRedPacketButtonConfig.setDialogFollowTitleFl("当前红包仅粉丝可领");
        flowerRedPacketButtonConfig.setDialogFollowMsgFl("关注后，加入快闪领红包");
        flowerRedPacketButtonConfig.setDialogFollowBtnFl("关注 Ta 并加入快闪");
        flowerRedPacketButtonConfig.setDialogDenyTitleFl("当前红包不可领取");
        flowerRedPacketButtonConfig.setDialogDenyMsgFl("互相关注后，加入快闪领红包");
        flowerRedPacketButtonConfig.setDialogDenyBtnFl("仅加入快闪");
        LIZJ = flowerRedPacketButtonConfig;
    }
}
