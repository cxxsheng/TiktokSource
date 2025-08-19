package com.bytedance.ies.powerpreload.outer;

import X.C1882190yyE;
import X.InterfaceC1882200yyF;
import X.InterfaceC1882340yyT;
import android.app.Application;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PreloadInitConfig {
    public final Application LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1882200yyF LIZJ;
    public final Function0<ExecutorService> LIZLLL;
    public final HashMap<Class<?>, InterfaceC1882340yyT<?>> LJ;

    public PreloadInitConfig() {
        throw null;
    }

    public static final class Builder {
        public boolean LIZ;
        public Function0<? extends ExecutorService> LIZJ;
        public final Application LJ;
        public final C1882190yyE LIZIZ = new C1882190yyE();
        public final HashMap<Class<?>, InterfaceC1882340yyT<?>> LIZLLL = new HashMap<>();

        public final PreloadInitConfig LIZ() {
            if (this.LIZJ == null) {
                this.LIZJ = AFLambdaS325S0000000_27.get$arr$(37);
            }
            Application application = this.LJ;
            boolean z = this.LIZ;
            C1882190yyE c1882190yyE = this.LIZIZ;
            Function0<? extends ExecutorService> function0 = this.LIZJ;
            if (function0 == null) {
                Intrinsics.throwNpe();
            }
            return new PreloadInitConfig(application, z, c1882190yyE, function0, this.LIZLLL);
        }

        public Builder(Application application) {
            this.LJ = application;
        }
    }

    public PreloadInitConfig(Application application, boolean z, C1882190yyE c1882190yyE, Function0 function0, HashMap map) {
        this.LIZ = application;
        this.LIZIZ = z;
        this.LIZJ = c1882190yyE;
        this.LIZLLL = function0;
        this.LJ = map;
    }
}
