package com.ss.android.ugc.aweme.homepage.experiment;

import X.C21330118Sq;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("home_scroll_monitor_config")
/* loaded from: classes40.dex */
public final class HomeScrollMonitorConfigExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C21330118Sq LIZ = new C21330118Sq(1, 300, null, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(600));
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final List<String> LJFF;

    public static C21330118Sq LIZ() {
        return (C21330118Sq) LIZIZ.getValue();
    }

    static {
        LIZ().getClass();
        LIZJ = LIZ().LIZIZ();
        LIZLLL = LIZ().LIZ();
        LJ = LIZ().LIZJ();
        LJFF = LIZ().LIZLLL();
    }
}
