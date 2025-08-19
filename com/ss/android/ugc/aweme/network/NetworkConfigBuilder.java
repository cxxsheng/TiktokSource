package com.ss.android.ugc.aweme.network;

import android.app.Application;
import com.bytedance.ttnet.ITTNetDepend;
import com.bytedance.ttnet.cronet.AbsCronetDependAdapter;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NetworkConfigBuilder {
    public final Application LIZ;
    public final Function1<NetworkConfigBuilder, Unit> LIZIZ;
    public ITTNetDepend LIZJ;
    public AbsCronetDependAdapter LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public Executor LJII;
    public Function0<String> LJIIIIZZ;
    public final Function0<Integer> LJIIIZ;
    public Function0<Boolean> LJIIJ;
    public Function0<Integer> LJIIJJI;
    public final OptimizeConfig LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkConfigBuilder(Application application, Function1<? super NetworkConfigBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = application;
        this.LIZIZ = block;
        this.LJIIIIZZ = AFLambdaS338S0000000_40.get$arr$(675);
        this.LJIIIZ = AFLambdaS323S0000000_25.get$arr$(381);
        this.LJIIJ = AFLambdaS338S0000000_40.get$arr$(676);
        this.LJIIJJI = AFLambdaS323S0000000_25.get$arr$(380);
        this.LJIIL = new OptimizeConfig();
    }
}
