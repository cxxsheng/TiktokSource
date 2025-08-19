package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.dislike;

import X.C1BB7;
import X.C2204841BAx;
import X.C2205121BBz;
import X.InterfaceC2201071AyU;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DislikeConfig {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Integer LJ;
    public final Function1<Aweme, Boolean> LJFF;
    public final Function2<Aweme, InterfaceC2201071AyU, Boolean> LJI;
    public final Function1<Aweme, List<C2205121BBz>> LJII;
    public final Function1<Rect, Unit> LJIIIIZZ;
    public final C1BB7 LJIIIZ;
    public final boolean LJIIJ;

    public DislikeConfig() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DislikeConfig)) {
            return false;
        }
        DislikeConfig dislikeConfig = (DislikeConfig) obj;
        return this.LIZ == dislikeConfig.LIZ && this.LIZIZ == dislikeConfig.LIZIZ && this.LIZJ == dislikeConfig.LIZJ && this.LIZLLL == dislikeConfig.LIZLLL && Intrinsics.areEqual(this.LJ, dislikeConfig.LJ) && Intrinsics.areEqual(this.LJFF, dislikeConfig.LJFF) && Intrinsics.areEqual(this.LJI, dislikeConfig.LJI) && Intrinsics.areEqual(this.LJII, dislikeConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, dislikeConfig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, dislikeConfig.LJIIIZ) && this.LJIIJ == dislikeConfig.LJIIJ;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode = (((i + (num == null ? 0 : num.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Function2<Aweme, InterfaceC2201071AyU, Boolean> function2 = this.LJI;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1<Aweme, List<C2205121BBz>> function1 = this.LJII;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Rect, Unit> function12 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (function12 == null ? 0 : function12.hashCode())) * 31;
        C1BB7 c1bb7 = this.LJIIIZ;
        return ((iHashCode4 + (c1bb7 != null ? c1bb7.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "DislikeConfig(enableDislikeComponent=" + this.LIZ + ", enableDislikePanel=" + this.LIZIZ + ", newDislikeText=" + this.LIZJ + ", deleteWhenDislike=" + this.LIZLLL + ", dislikeToastContent=" + this.LJ + ", interruptPanelShow=" + this.LJFF + ", onDislikeAction=" + this.LJI + ", optItemList=" + this.LJII + ", calculatePanelRect=" + this.LJIIIIZZ + ", feedbackConfig=" + this.LJIIIZ + ", panelBackOpt=" + this.LJIIJ + ')';
    }

    public /* synthetic */ DislikeConfig(int i) {
        this(true, true, true, true, null, AFLambdaS353S0000000_1.get$arr$(89), null, null, null, null, false);
    }

    public static final class Builder {
        public final /* synthetic */ C2204841BAx LIZ;
        public final C2Scene LIZIZ;
        public boolean LIZJ;
        public boolean LIZLLL;
        public boolean LJ;
        public final boolean LJFF;
        public Integer LJI;
        public Function1<? super Aweme, Boolean> LJII;
        public Function2<? super Aweme, ? super InterfaceC2201071AyU, Boolean> LJIIIIZZ;
        public Function1<? super Aweme, ? extends List<C2205121BBz>> LJIIIZ;
        public final C1BB7 LJIIJ;
        public boolean LJIIJJI;
        public Function1<? super Rect, Unit> LJIIL;

        public Builder(C2Scene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.LIZ = new C2204841BAx();
            this.LIZIZ = scene;
            this.LIZJ = true;
            this.LIZLLL = true;
            this.LJ = true;
            this.LJFF = true;
            this.LJII = AFLambdaS353S0000000_1.get$arr$(90);
            this.LJIIJ = new C1BB7(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DislikeConfig(boolean z, boolean z2, boolean z3, boolean z4, Integer num, Function1<? super Aweme, Boolean> interruptPanelShow, Function2<? super Aweme, ? super InterfaceC2201071AyU, Boolean> function2, Function1<? super Aweme, ? extends List<C2205121BBz>> function1, Function1<? super Rect, Unit> function12, C1BB7 c1bb7, boolean z5) {
        Intrinsics.checkNotNullParameter(interruptPanelShow, "interruptPanelShow");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = num;
        this.LJFF = interruptPanelShow;
        this.LJI = function2;
        this.LJII = function1;
        this.LJIIIIZZ = function12;
        this.LJIIIZ = c1bb7;
        this.LJIIJ = z5;
    }
}
