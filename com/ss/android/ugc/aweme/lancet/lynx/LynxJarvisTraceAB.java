package com.ss.android.ugc.aweme.lancet.lynx;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lynx_jarvis_trace_enable")
/* loaded from: classes21.dex */
public final class LynxJarvisTraceAB {

    @Group(isDefault = true, value = "关闭")
    public static final boolean CLOSE = false;

    @Group("打开")
    public static final boolean OPEN = true;
    public static final LynxJarvisTraceAB INSTANCE = new LynxJarvisTraceAB();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(968));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
