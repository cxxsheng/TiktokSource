package com.ss.android.ugc.aweme.legoImp.configservice;

import com.ss.android.ugc.aweme.setting.IThemeSwitchShowInitConfigService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class ThemeSwitchShowInitConfigService implements IThemeSwitchShowInitConfigService {
    public static volatile ThemeSwitchShowInitConfigService LIZ;

    public static ThemeSwitchShowInitConfigService LIZ() {
        if (LIZ == null) {
            synchronized (ThemeSwitchShowInitConfigService.class) {
                if (LIZ == null) {
                    LIZ = new ThemeSwitchShowInitConfigService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.IThemeSwitchShowInitConfigService
    public final Integer getExperimentValue() {
        return Integer.valueOf(SettingServiceImpl.LIZ().getThemeSwitchShowValue());
    }

    @Override // com.ss.android.ugc.aweme.setting.IThemeSwitchShowInitConfigService
    public final Function0<Integer> getExperimentValueFunc() {
        return AFLambdaS318S0000000_20.get$arr$(471);
    }
}
