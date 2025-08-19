package com.bytedance.locallife.cube.experiments;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class CubeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(264));
    public static final CubeErrorIgnoreConfig LIZIZ = new CubeErrorIgnoreConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"groupon_lynx_detail_takeout_components", "groupon_lynx_detail_components", "groupon_lynx_detail_components_secondary"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"delivery_main_info_group/template.js", "main_info_group/template.js", "mini_main_info/template.js"}), 1101, "ReferenceError: NativeModules is not defined");

    public static CubeSetting LIZ() {
        return (CubeSetting) LIZ.getValue();
    }
}
