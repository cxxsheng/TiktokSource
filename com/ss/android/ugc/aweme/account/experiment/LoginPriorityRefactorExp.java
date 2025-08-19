package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("dynamic_configure_login_priority")
/* loaded from: classes13.dex */
public final class LoginPriorityRefactorExp {

    @Group(isDefault = true, value = "线上优先级")
    public static final LoginPriorityInfo LIZ = LIZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(297));

    public static LoginPriorityInfo LIZ() {
        LoginPriorityInfo loginPriorityInfo = new LoginPriorityInfo();
        loginPriorityInfo.setFirstShowPanel("combine_login");
        LoginMethodConfig loginMethodConfig = new LoginMethodConfig();
        loginMethodConfig.setFail("phone_one_key");
        loginMethodConfig.setManual("phone_one_key");
        loginMethodConfig.setName("combine_login");
        LoginMethodConfig loginMethodConfig2 = new LoginMethodConfig();
        loginMethodConfig2.setFail("phone_sms");
        loginMethodConfig2.setManual("phone_sms");
        loginMethodConfig2.setName("phone_one_key");
        loginPriorityInfo.setLoginMethodList(CollectionsKt__CollectionsKt.listOf((Object[]) new LoginMethodConfig[]{loginMethodConfig, loginMethodConfig2}));
        return loginPriorityInfo;
    }
}
