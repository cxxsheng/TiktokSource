package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.SendMsgWsRetryIntervalConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("imsdk_send_msg_ws_retry")
/* loaded from: classes37.dex */
public final class SendMsgWsRetryIntervalExperiment {
    public static final SendMsgWsRetryIntervalExperiment INSTANCE = new SendMsgWsRetryIntervalExperiment();

    @Group(isDefault = true, value = "默认配置")
    public static final SendMsgWsRetryIntervalConfig DEFAULT = new SendMsgWsRetryIntervalConfig(1000);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(48));

    @JvmStatic
    public static /* synthetic */ void getConfig$annotations() {
    }

    public final SendMsgWsRetryIntervalConfig getDEFAULT() {
        return DEFAULT;
    }

    public static final SendMsgWsRetryIntervalConfig getConfig() {
        return (SendMsgWsRetryIntervalConfig) config$delegate.getValue();
    }
}
