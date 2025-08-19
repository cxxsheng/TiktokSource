package com.ss.android.ugc.aweme.recuser.config;

import X.C102G;
import X.C1758920vlP;
import X.C192228102d;
import X.C19326610cX;
import X.C19326710cY;
import X.C775860UOv;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserModelConfig {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final C19326710cY LIZ;
    public final boolean LIZIZ;
    public final Function1<Integer, Integer> LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final C102G LJFF;
    public final C192228102d LJI;
    public final C1758920vlP LJII;
    public final C775860UOv LJIIIIZZ;
    public final Function0<List<String>> LJIIIZ;
    public final String LJIIJ;

    public static final class Builder {
        public boolean LIZIZ;
        public boolean LJ;
        public Function0<? extends List<String>> LJIIIZ;
        public String LJIIJ;
        public C19326710cY LIZ = new C19326710cY(new C19326610cX());
        public Function1<? super Integer, Integer> LIZJ = AFLambdaS353S0000000_1.get$arr$(359);
        public int LIZLLL = UserPublishActiveness.INVALID_VALUE;
        public C102G LJFF = new C102G(true);
        public C192228102d LJI = new C192228102d(2);
        public C1758920vlP LJII = new C1758920vlP(0);
        public final C775860UOv LJIIIIZZ = new C775860UOv(0);

        public final RecUserModelConfig LIZ() {
            return new RecUserModelConfig(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
        }

        public final void LIZIZ(C19326710cY c19326710cY) {
            Intrinsics.checkNotNullParameter(c19326710cY, "<set-?>");
            this.LIZ = c19326710cY;
        }
    }

    public RecUserModelConfig(C19326710cY c19326710cY, boolean z, Function1 function1, int i, boolean z2, C102G c102g, C192228102d c192228102d, C1758920vlP c1758920vlP, C775860UOv c775860UOv, Function0 function0, String str) {
        this.LIZ = c19326710cY;
        this.LIZIZ = z;
        this.LIZJ = function1;
        this.LIZLLL = i;
        this.LJ = z2;
        this.LJFF = c102g;
        this.LJI = c192228102d;
        this.LJII = c1758920vlP;
        this.LJIIIIZZ = c775860UOv;
        this.LJIIIZ = function0;
        this.LJIIJ = str;
    }
}
