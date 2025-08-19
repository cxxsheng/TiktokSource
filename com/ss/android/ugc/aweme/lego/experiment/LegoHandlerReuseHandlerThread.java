package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.BusyLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_handler_reuse_handler_thread")
/* loaded from: classes21.dex */
public final class LegoHandlerReuseHandlerThread {

    @Group(isDefault = true, value = "默认")
    public static final int DEFAULT = 0;
    public static final int FRESCO_IN_REUSE = 8;
    public static final String REPO_LEGO_HANDLER_REUSE_HANDLER_THREAD = "repo_lego_handler_reuse_handler_thread";
    public static final LegoHandlerReuseHandlerThread INSTANCE = new LegoHandlerReuseHandlerThread();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1160));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1157));
    public static final Lazy level$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1159));
    public static final Lazy frescoInReuse$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1158));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final boolean getFrescoInReuse() {
        return ((Boolean) frescoInReuse$delegate.getValue()).booleanValue();
    }

    public final BusyLevel getLevel() {
        return (BusyLevel) level$delegate.getValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void update() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt(REPO_LEGO_HANDLER_REUSE_HANDLER_THREAD, ABManager.getInstance().getIntValue(true, "lego_handler_reuse_handler_thread", 31744, 0));
    }
}
