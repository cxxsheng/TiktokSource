package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest;

import X.C1114370ezo;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("im_pic_inline_config_key")
/* loaded from: classes19.dex */
public final class IMInlineSetting {

    @Group(isDefault = true, value = "默认")
    public static final C1114370ezo LIZ = new C1114370ezo(BalanceExecutionNormalLow.ID, 10, 100, 4096, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(331));

    public static C1114370ezo LIZ() {
        return (C1114370ezo) LIZIZ.getValue();
    }
}
