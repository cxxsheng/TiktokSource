package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.ThreadChatConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("im_sdk_thread_chat_configs")
/* loaded from: classes30.dex */
public final class ImSdkThreadChatConfigExperiment {

    @Group(isDefault = true, value = "默认")
    public static final ThreadChatConfig DEFAULT;
    public static final ImSdkThreadChatConfigExperiment INSTANCE;
    public static final boolean isEnableShowMsgCount;
    public static final int outDisplayMsgCount;
    public static final Lazy value$delegate;

    public final int getOutDisplayMsgCount() {
        return outDisplayMsgCount;
    }

    public final boolean isEnableShowMsgCount() {
        return isEnableShowMsgCount;
    }

    public final ThreadChatConfig getValue() {
        return (ThreadChatConfig) value$delegate.getValue();
    }

    static {
        ImSdkThreadChatConfigExperiment imSdkThreadChatConfigExperiment = new ImSdkThreadChatConfigExperiment();
        INSTANCE = imSdkThreadChatConfigExperiment;
        DEFAULT = new ThreadChatConfig(false, 2, true);
        value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(58));
        outDisplayMsgCount = imSdkThreadChatConfigExperiment.getValue().LIZJ();
        isEnableShowMsgCount = imSdkThreadChatConfigExperiment.getValue().LIZLLL();
    }
}
