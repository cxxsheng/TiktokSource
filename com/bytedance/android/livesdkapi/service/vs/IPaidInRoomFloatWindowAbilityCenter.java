package com.bytedance.android.livesdkapi.service.vs;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;

@ServiceLookup("com.bytedance.android.livesdk.paidlive.PaidInRoomFloatWindowAbilityCenterImpl")
/* loaded from: classes34.dex */
public interface IPaidInRoomFloatWindowAbilityCenter extends IService {
    AbsLiveBizWindowLayoutAbility provideWindowLayoutAbility();

    AbsLiveBizWindowLogAbility provideWindowLogAbility();

    AbsLiveBizWindowWidgetAbility provideWindowWidgetAbility();

    void registerWindowLayoutAbility(AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility);

    void registerWindowLogAbility(AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility);

    void registerWindowWidgetAbility(AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility);
}
