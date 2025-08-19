package com.ss.android.ugc.aweme.recuser.config;

import X.AbstractC19320210bV;
import X.C105J;
import X.C105K;
import X.C105O;
import X.C105P;
import X.C105U;
import X.C105V;
import X.C105W;
import X.C19322910bw;
import X.C19323410c1;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class RelationAdapterConfig extends C105P {
    public static final /* synthetic */ int LJIJ = 0;
    public final C105V LIZJ;
    public final C105O LIZLLL;
    public final C19322910bw LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final Function0<Unit> LJIIL;
    public final C105K LJIILIIL;
    public final C105J LJIILJJIL;
    public final AbstractC19320210bV LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;

    @Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationAdapterConfig.build()", imports = {""}))
    public static final class Builder {
        public LifecycleOwner LIZ;
        public Function0<Unit> LJFF;
        public boolean LJI;
        public boolean LJII;
        public int LJIIIZ;
        public String LJIIJ;
        public Function0<Unit> LJIIJJI;
        public int LJIILL;
        public boolean LJIILLIIL;
        public int LJIIZILJ;
        public C105V LIZIZ = new C105V(new C105W());
        public C105O LIZJ = new C105O(new C105U());
        public C19322910bw LIZLLL = new C19322910bw(new C19323410c1());
        public final Function0<Unit> LJ = AFLambdaS336S0000000_38.get$arr$(621);
        public boolean LJIIIIZZ = true;
        public C105K LJIIL = new C105K(0);
        public C105J LJIILIIL = new C105J(null, 0, 7);
        public AbstractC19320210bV LJIILJJIL = new AbstractC19320210bV() { // from class: X.10bX
        };

        public final RelationAdapterConfig LIZ() {
            return new RelationAdapterConfig(this);
        }
    }

    public RelationAdapterConfig(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LJIIZILJ;
        C105V c105v = builder.LIZIZ;
        this.LIZJ = c105v;
        C105O c105o = builder.LIZJ;
        this.LIZLLL = c105o;
        C19322910bw c19322910bw = builder.LIZLLL;
        this.LJ = c19322910bw;
        this.LJFF = builder.LJ;
        this.LJI = builder.LJFF;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJI;
        this.LJIIIZ = builder.LJIIIIZZ;
        this.LJIIJ = builder.LJIIIZ;
        this.LJIIJJI = builder.LJIIJ;
        this.LJIIL = builder.LJIIJJI;
        this.LJIILIIL = builder.LJIIL;
        this.LJIILJJIL = builder.LJIILIIL;
        this.LJIILL = builder.LJIILJJIL;
        this.LJIILLIIL = builder.LJIILL;
        this.LJIIZILJ = builder.LJIILLIIL;
        int i = 0;
        RelationActionConfig relationActionConfig = c19322910bw.LJII;
        C105P[] c105pArr = {c105v, c105o, c19322910bw, relationActionConfig, c19322910bw.LJFF, c19322910bw.LJI, relationActionConfig, c19322910bw.LJIIIIZZ};
        do {
            C105P c105p = c105pArr[i];
            c105p.LIZ = this.LIZ;
            c105p.LIZIZ = this.LIZIZ;
            i++;
        } while (i < 8);
    }
}
