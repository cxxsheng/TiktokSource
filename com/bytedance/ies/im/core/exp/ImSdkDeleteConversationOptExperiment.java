package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.ImSdkDeleteConversationOptConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("im_sdk_delete_conv_opt")
/* loaded from: classes13.dex */
public final class ImSdkDeleteConversationOptExperiment {
    public static final ImSdkDeleteConversationOptExperiment INSTANCE = new ImSdkDeleteConversationOptExperiment();

    @Group(isDefault = true, value = "默认")
    public static final ImSdkDeleteConversationOptConfig DEFAULT = new ImSdkDeleteConversationOptConfig(false, 0, 0, 0);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(124));

    public final ImSdkDeleteConversationOptConfig getConfig() {
        return (ImSdkDeleteConversationOptConfig) config$delegate.getValue();
    }
}
