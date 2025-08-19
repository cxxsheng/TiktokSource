package com.ss.android.ugc.aweme.lancet.webview;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("enable_web_user_agent_opt")
/* loaded from: classes14.dex */
public final class EnableWebUserAgentOpt {

    @Group(isDefault = true, value = "线上逻辑")
    public static final int DISABLE = 0;
    public static final EnableWebUserAgentOpt INSTANCE = new EnableWebUserAgentOpt();

    @Group("缓存优化")
    public static final int ENABLE = 1;
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(468));

    @JvmStatic
    public static final boolean enable() {
        if (INSTANCE.getConfig() == ENABLE) {
            return true;
        }
        return false;
    }

    private final int getConfig() {
        return ((Number) config$delegate.getValue()).intValue();
    }
}
