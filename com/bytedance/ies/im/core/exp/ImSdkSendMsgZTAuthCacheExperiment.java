package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.SendMsgZTAuthCacheConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("im_sdk_send_msg_zt_auth_cache")
/* loaded from: classes36.dex */
public final class ImSdkSendMsgZTAuthCacheExperiment {
    public static final ImSdkSendMsgZTAuthCacheExperiment INSTANCE = new ImSdkSendMsgZTAuthCacheExperiment();

    @Group(isDefault = true, value = "默认关闭")
    public static final SendMsgZTAuthCacheConfig DEFAULT = new SendMsgZTAuthCacheConfig(false, false, Long.MAX_VALUE, Long.MIN_VALUE);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(15));

    public final SendMsgZTAuthCacheConfig getConfig() {
        return (SendMsgZTAuthCacheConfig) config$delegate.getValue();
    }
}
