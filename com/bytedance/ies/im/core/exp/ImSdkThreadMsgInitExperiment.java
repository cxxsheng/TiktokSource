package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.ThreadMessageInitConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_sdk_thread_msg_init_config")
/* loaded from: classes37.dex */
public final class ImSdkThreadMsgInitExperiment {
    public static final ImSdkThreadMsgInitExperiment INSTANCE = new ImSdkThreadMsgInitExperiment();

    @Group(isDefault = true, value = "默认截断")
    public static final ThreadMessageInitConfig DEFAULT = new ThreadMessageInitConfig(50, 20, CameraPositionSearchWaitTime.DEFAULT, TimeUnit.MINUTES.toMillis(1), true);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(46));

    public final ThreadMessageInitConfig getConfig() {
        return (ThreadMessageInitConfig) config$delegate.getValue();
    }
}
