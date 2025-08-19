package com.ss.android.ugc.aweme.plugin.experiment;

import X.C2319301Fjh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("plugin_pre_download_before_host_v2")
/* loaded from: classes47.dex */
public final class PluginPreDownloadBeforeHostOptV2 {

    @Group(isDefault = true, value = "默认关闭")
    public static final C2319301Fjh LIZ = new C2319301Fjh(false, true, false, false, false, false, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(417));

    public static C2319301Fjh LIZ() {
        return (C2319301Fjh) LIZIZ.getValue();
    }
}
