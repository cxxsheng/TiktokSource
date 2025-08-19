package com.bytedance.aweme.open.kernel.ecocore;

import X.C471830IVm;
import com.bytedance.bdp.bdpbase.BdpBuildConstants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public class MiniAppEcoBuildConstants extends BdpBuildConstants {
    public static final C471830IVm Companion = new Object() { // from class: X.0IVm
    };
    public static final Lazy<String> BUILT_IN_PLUGIN_INFO$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(19));
    public static final Lazy<String> EMBED_PLUGIN_LIST$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(20));
    public static final int BUILT_IN_BUNDLER_VERSION_INT = Integer.parseInt("03770007");

    public static final int getBUILT_IN_BUNDLER_VERSION_INT() {
        Companion.getClass();
        return BUILT_IN_BUNDLER_VERSION_INT;
    }

    public static final String getBUILT_IN_PLUGIN_INFO() {
        Companion.getClass();
        return BUILT_IN_PLUGIN_INFO$delegate.getValue();
    }

    public static final String getEMBED_PLUGIN_LIST() {
        Companion.getClass();
        return EMBED_PLUGIN_LIST$delegate.getValue();
    }
}
