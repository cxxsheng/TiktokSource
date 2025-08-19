package com.ss.android.ugc.aweme.recuser.config;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class RecUserExitConfig {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public final Function0<Boolean> LIZIZ;

    public static final class Builder {
        public boolean LIZ = true;
        public Function0<Boolean> LIZIZ = AFLambdaS336S0000000_38.get$arr$(619);

        public final RecUserExitConfig LIZ() {
            return new RecUserExitConfig(this.LIZ, this.LIZIZ);
        }
    }

    public RecUserExitConfig(boolean z, Function0 function0) {
        this.LIZ = z;
        this.LIZIZ = function0;
    }
}
