package com.ss.android.ugc.aweme.plugin.experiment;

import X.C01RR;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("plugin_install_load_opt_v5")
/* loaded from: classes.dex */
public final class PluginInstallLoadOpt {

    @Group(isDefault = true, value = "默认状态")
    public static final C01RR LIZ = new C01RR();

    @Group("强制全关闭")
    public static final C01RR LIZIZ;

    @Group("强制全开启")
    public static final C01RR LIZJ;
    public static final C01RR LIZLLL;
    public static final C01RR LJ;
    public static final Lazy LJFF;

    public static C01RR LIZ() {
        return (C01RR) LJFF.getValue();
    }

    static {
        C01RR c01rr = new C01RR();
        c01rr.LJ(1);
        c01rr.LIZLLL(1);
        c01rr.LJFF(1);
        LIZIZ = c01rr;
        C01RR c01rr2 = new C01RR();
        c01rr2.LJ(2);
        c01rr2.LIZLLL(2);
        c01rr2.LJFF(2);
        LIZJ = c01rr2;
        C01RR c01rr3 = new C01RR();
        c01rr3.LJ(2);
        c01rr3.LIZLLL(1);
        c01rr3.LJFF(2);
        LIZLLL = c01rr3;
        C01RR c01rr4 = new C01RR();
        c01rr4.LJ(2);
        c01rr4.LIZLLL(2);
        c01rr4.LJFF(1);
        LJ = c01rr4;
        LJFF = LazyKt__LazyJVMKt.lazy((PluginInstallLoadOpt$experimentValue$2) new Function0<C01RR>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginInstallLoadOpt$experimentValue$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, X.01RR] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01RR invoke() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    C01RR c01rr5 = PluginInstallLoadOpt.LIZ;
                    callResult.value = PluginInstallLoadOpt.LIZIZ;
                }
                return (C01RR) callScope.getCallResult().value;
            }
        });
    }
}
