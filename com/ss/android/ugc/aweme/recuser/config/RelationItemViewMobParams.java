package com.ss.android.ugc.aweme.recuser.config;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationItemViewMobParams {
    public static final /* synthetic */ int LJJIJIIJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Aweme LJII;
    public final String LJIIIIZZ;
    public int LJIIIZ;
    public final int LJIIJ;
    public final Function0<Integer> LJIIJJI;
    public final Function0<Integer> LJIIL;
    public final Function0<Integer> LJIILIIL;
    public final Function0<Integer> LJIILJJIL;
    public final int LJIILL;
    public final Function0<Integer> LJIILLIIL;
    public final Function0<Boolean> LJIIZILJ;
    public final Function0<Integer> LJIJ;
    public final Function0<Integer> LJIJI;
    public final Function0<Integer> LJIJJ;
    public final Function1<String, Unit> LJIJJLI;
    public final String LJIL;
    public final int LJJ;
    public int LJJI = 0;
    public final Set<String> LJJIFFI = new LinkedHashSet();
    public String LJJII;
    public final String LJJIII;
    public final boolean LJJIIJ;
    public final String LJJIIJZLJL;
    public final String LJJIIZ;
    public final int LJJIIZI;
    public transient Function0<Integer> LJJIJ;

    @Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationItemViewMobParams.build()", imports = {""}))
    public static final class Builder {
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public Aweme LJII;
        public Function0<Integer> LJIILL;
        public Function0<Integer> LJIJI;
        public Function0<Integer> LJIJJ;
        public Function1<? super String, Unit> LJIJJLI;
        public int LJJ;
        public boolean LJJII;
        public int LJJIIJZLJL;
        public String LIZ = "";
        public String LIZIZ = "";
        public String LIZJ = "";
        public String LJIIIIZZ = "";
        public int LJIIIZ = 12;
        public int LJIIJ = -1;
        public Function0<Integer> LJIIJJI = AFLambdaS323S0000000_25.get$arr$(410);
        public Function0<Integer> LJIIL = AFLambdaS323S0000000_25.get$arr$(409);
        public Function0<Integer> LJIILIIL = AFLambdaS323S0000000_25.get$arr$(407);
        public final Function0<Integer> LJIILJJIL = AFLambdaS323S0000000_25.get$arr$(408);
        public int LJIILLIIL = -1;
        public Function0<Boolean> LJIIZILJ = AFLambdaS336S0000000_38.get$arr$(622);
        public Function0<Integer> LJIJ = AFLambdaS323S0000000_25.get$arr$(411);
        public String LJIL = "";
        public String LJJI = "list_card";
        public String LJJIFFI = "";
        public final String LJJIII = "";
        public String LJJIIJ = "";

        public final RelationItemViewMobParams LIZ() {
            return new RelationItemViewMobParams(this);
        }

        public final void LIZIZ(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZ = str;
        }

        public final void LIZJ(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZJ = str;
        }
    }

    public RelationItemViewMobParams(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIIIZZ;
        this.LJIIIZ = builder.LJIIIZ;
        this.LJIIJ = builder.LJIIJ;
        this.LJIIJJI = builder.LJIIJJI;
        this.LJIIL = builder.LJIIL;
        this.LJIILIIL = builder.LJIILIIL;
        this.LJIILJJIL = builder.LJIILL;
        this.LJIILL = builder.LJIILLIIL;
        this.LJIILLIIL = builder.LJIILJJIL;
        this.LJIIZILJ = builder.LJIIZILJ;
        this.LJIJ = builder.LJIJ;
        this.LJIJI = builder.LJIJI;
        this.LJIJJ = builder.LJIJJ;
        this.LJIJJLI = builder.LJIJJLI;
        this.LJIL = builder.LJIL;
        this.LJJ = builder.LJJ;
        this.LJJII = builder.LJJI;
        this.LJJIII = builder.LJJIFFI;
        this.LJJIIJ = builder.LJJII;
        this.LJJIIJZLJL = builder.LJJIII;
        this.LJJIIZ = builder.LJJIIJ;
        this.LJJIIZI = builder.LJJIIJZLJL;
    }
}
