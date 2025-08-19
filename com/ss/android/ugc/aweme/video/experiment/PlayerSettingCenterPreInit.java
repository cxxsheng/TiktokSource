package com.ss.android.ugc.aweme.video.experiment;

import X.AbstractC392601Xt;
import X.C675102dW;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("player_setting_center_pre_init")
/* loaded from: classes.dex */
public final class PlayerSettingCenterPreInit extends AbstractC392601Xt {
    public static final PlayerSettingCenterPreInit LIZ = new PlayerSettingCenterPreInit();

    @Group("开启-时机-PlayerKit初始化")
    public static final int LIZIZ = 1;

    @Group("开启-时机-播放配置加载")
    public static final int LIZJ = 2;

    @Group("开启-时机-AfterMultiDex Lego 任务")
    public static final int LIZLLL = 3;

    @Group("开启-时机-AfterMultiDex")
    public static final int LJ = 4;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_setting_center_pre_init";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_setting_center_pre_init", 31744, 0));
    }

    @JvmStatic
    public static final void LIZ(final int i) {
        PlayerJatoExpKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.experiment.PlayerSettingCenterPreInit$tryExecAsyncWhen$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C675102dW.LIZ.LIZ();
                if (PlayerSettingCenterPreInit.LIZ.getValue().intValue() == i) {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.02dX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PlayerSettingCenter.initMap();
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(int i) {
        C675102dW.LIZ.LIZ();
        if (LIZ.getValue().intValue() == i) {
            PlayerSettingCenter.initMap();
        }
    }
}
