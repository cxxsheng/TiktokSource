package com.bytedance.ies.ugc.aweme.hangout.feed.context;

import X.C1327810kY4;
import X.C1AIY;
import X.C1BDC;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PageContext implements C1AIY {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final FeedScene LIZ;
    public final Fragment LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Function1<Rect, Unit> LJ;
    public final boolean LJFF;
    public final C1327810kY4 LJI;
    public final boolean LJII;
    public final C1BDC LJIIIIZZ;

    public PageContext() {
        throw null;
    }

    @Override // X.C1AIY
    public final C1327810kY4 LIZ() {
        return this.LJI;
    }

    @Override // X.C1AIY
    public final Function1<Rect, Unit> LIZIZ() {
        return this.LJ;
    }

    @Override // X.C1AIY
    public final boolean LIZJ() {
        return this.LJFF;
    }

    @Override // X.C1AIY
    public final C1BDC LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.C1AIY
    public final boolean LJ() {
        return this.LIZLLL;
    }

    @Override // X.C1AIY
    public final Fragment getFragment() {
        return this.LIZIZ;
    }

    @Override // X.C1AIY
    public final FeedScene getScene() {
        return this.LIZ;
    }

    @Override // X.C1AIY
    public final boolean isDarkMode() {
        return this.LIZJ;
    }

    public static final class Builder {
        public final FeedScene LIZ;
        public final Fragment LIZIZ;
        public boolean LIZJ;
        public final boolean LIZLLL;
        public Function1<? super Rect, Unit> LJ;
        public boolean LJFF;
        public boolean LJI;
        public C1327810kY4 LJII;
        public final C1BDC LJIIIIZZ;

        public final PageContext LIZ() {
            return new PageContext(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJII, this.LJI, this.LJIIIIZZ);
        }

        public Builder(FeedScene scene, Fragment fragment) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.LIZ = scene;
            this.LIZIZ = fragment;
            this.LIZJ = TiktokSkinHelper.isNightMode();
            this.LIZLLL = true;
            this.LJ = AFLambdaS367S0000000_13.get$arr$(32);
            this.LJI = true;
            int iDp2px = DuxUnitExtensionKt.dp2px(5);
            this.LJII = new C1327810kY4(iDp2px, iDp2px, 0, iDp2px, iDp2px, DuxUnitExtensionKt.dp2px(4.0f));
            this.LJIIIIZZ = new C1BDC();
        }
    }

    public PageContext(FeedScene feedScene, Fragment fragment, boolean z, boolean z2, Function1 function1, boolean z3, C1327810kY4 c1327810kY4, boolean z4, C1BDC c1bdc) {
        this.LIZ = feedScene;
        this.LIZIZ = fragment;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = function1;
        this.LJFF = z3;
        this.LJI = c1327810kY4;
        this.LJII = z4;
        this.LJIIIIZZ = c1bdc;
    }
}
