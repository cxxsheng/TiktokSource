package com.ss.android.ugc.aweme.commercialize.log;

import X.C443910HMc;
import X.C443920HMd;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@ABKey("uaid_config_new")
/* loaded from: classes3.dex */
public final class UAIDABConfig {

    @Group(isDefault = true, value = "关闭")
    public static final C443910HMc LIZ = new C443910HMc(false, new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), false);
    public static final Lazy LIZIZ;

    static {
        new C443910HMc(true, new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), false);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(163));
    }
}
