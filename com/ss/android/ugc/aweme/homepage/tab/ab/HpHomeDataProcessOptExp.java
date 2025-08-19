package com.ss.android.ugc.aweme.homepage.tab.ab;

import X.C964580b6D;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("hp_home_data_handle_opt_config")
/* loaded from: classes17.dex */
public final class HpHomeDataProcessOptExp {

    @Group(isDefault = true, value = "线上对照，默认流程")
    public static final C964580b6D LIZ;
    public static final Lazy LIZIZ;

    public static C964580b6D LIZ() {
        return (C964580b6D) LIZIZ.getValue();
    }

    static {
        Boolean bool = Boolean.FALSE;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Boolean bool2 = Boolean.TRUE;
        LIZ = new C964580b6D(bool, null, bool, 0L, listEmptyList, bool2);
        new C964580b6D(bool2, null, bool2, 20000L, CollectionsKt__CollectionsJVMKt.listOf("LiveChannelPluginInstallHandler"), bool2);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(588));
    }
}
