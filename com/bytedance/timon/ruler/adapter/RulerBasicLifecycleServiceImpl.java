package com.bytedance.timon.ruler.adapter;

import X.C716602kD;
import X.C721202kx;
import com.bytedance.timonbase.ITMBasicModeLifecycleService;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class RulerBasicLifecycleServiceImpl implements ITMBasicModeLifecycleService {
    public static volatile RulerBasicLifecycleServiceImpl LIZ;

    public static RulerBasicLifecycleServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (RulerBasicLifecycleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RulerBasicLifecycleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMBasicModeLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMBasicModeLifecycleService
    public final void init() {
        C721202kx.LJIIJ(new C716602kD("has_agreed_privacy", AFLambdaS325S0000000_27.get$arr$(335)));
        C721202kx.LJIIJ(new C716602kD("is_basic_mode", AFLambdaS325S0000000_27.get$arr$(336)));
        C721202kx.LJIIJ(new C716602kD("app_status", AFLambdaS325S0000000_27.get$arr$(337)));
        C721202kx.LJIIJ(new C716602kD("cold_launch_duration", AFLambdaS325S0000000_27.get$arr$(338)));
        C721202kx.LJIIJ(new C716602kD("hot_launch_duration", AFLambdaS325S0000000_27.get$arr$(339)));
        C721202kx.LJIIJ(new C716602kD("is_teen_mode", AFLambdaS325S0000000_27.get$arr$(340)));
        C721202kx.LJIIJ(new C716602kD("enter_background_duration", AFLambdaS325S0000000_27.get$arr$(341)));
        C721202kx.LJIIJ(new C716602kD("is_silent_mode", AFLambdaS325S0000000_27.get$arr$(342)));
        C721202kx.LJIIJ(new C716602kD("silent_mode_duration", AFLambdaS325S0000000_27.get$arr$(343)));
    }
}
