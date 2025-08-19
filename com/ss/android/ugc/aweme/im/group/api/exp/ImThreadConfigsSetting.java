package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_thread_chat_configs")
/* loaded from: classes29.dex */
public final class ImThreadConfigsSetting {

    @Group(isDefault = true)
    public static final ThreadDisplayConfig LIZ;
    public static final Lazy LIZIZ;

    public static ThreadDisplayConfig LIZIZ() {
        return (ThreadDisplayConfig) LIZIZ.getValue();
    }

    public static String LIZLLL() {
        String displayName = LIZIZ().getDisplayName();
        if (displayName == null) {
            return "讨论";
        }
        return displayName;
    }

    public static boolean LIZ() {
        Boolean bubbleUIOpt = LIZIZ().getBubbleUIOpt();
        if (bubbleUIOpt != null) {
            return bubbleUIOpt.booleanValue();
        }
        return false;
    }

    public static ThreadMsgElvConfig LIZJ() {
        ThreadMsgElvConfig msgElvConfig = LIZIZ().getMsgElvConfig();
        if (msgElvConfig == null) {
            return new ThreadMsgElvConfig(Boolean.FALSE, 0);
        }
        return msgElvConfig;
    }

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new ThreadDisplayConfig("讨论", bool, bool, bool, bool, bool, null, bool, new ThreadMsgElvConfig(bool, 0));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(470));
    }
}
