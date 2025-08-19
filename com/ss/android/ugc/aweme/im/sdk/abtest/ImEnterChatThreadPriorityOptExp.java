package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_enter_chat_init_msg_sdk_thread_priority_exp")
/* loaded from: classes37.dex */
public final class ImEnterChatThreadPriorityOptExp {

    @Group(isDefault = true, value = "线上样式")
    public static final int DEFAULT = 0;

    @Group("接入IM单独线程池+接入超级线程池优先级管理")
    public static final int EXP_1 = 1;

    @Group("接入IM单独线程池+接入超级线程池优先级管理+降低ioPool线程数")
    public static final int EXP_2 = 2;
    public static final ImEnterChatThreadPriorityOptExp INSTANCE = new ImEnterChatThreadPriorityOptExp();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(382));
    public static final Lazy IS_OPEN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(381));
    public static final Lazy IS_EXP_2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(380));

    @JvmStatic
    public static /* synthetic */ void getIS_EXP_2$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getIS_OPEN$annotations() {
    }

    public static final boolean getIS_EXP_2() {
        return ((Boolean) IS_EXP_2$delegate.getValue()).booleanValue();
    }

    public static final boolean getIS_OPEN() {
        return ((Boolean) IS_OPEN$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
