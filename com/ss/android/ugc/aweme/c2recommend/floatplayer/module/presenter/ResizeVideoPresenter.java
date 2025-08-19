package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.C1167804an;
import X.C14HE;
import X.C1682640tmN;
import X.C20279914Gs;
import X.C920003bv;
import X.InterfaceC1682730tmW;
import android.content.Context;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.C2FloatWindowUtil;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ResizeVideoPresenter extends AbsFloatWindowPresenter {
    public final C20279914Gs e = new C20279914Gs();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 173));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 172));

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void W() {
        super.W();
        U().h.observe(getQContext().lifecycleOwner(), new C1167804an(new ALambdaS917S0100000_33(this, 168)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y() {
        VerticalViewPager verticalViewPagerLa1;
        int screenWidth;
        int height;
        if (this.b != null && this.f.getValue() != null) {
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.g.getValue();
            if (interfaceC1682730tmW != null) {
                verticalViewPagerLa1 = interfaceC1682730tmW.la1();
            } else {
                verticalViewPagerLa1 = null;
            }
            if (verticalViewPagerLa1 != null) {
                screenWidth = verticalViewPagerLa1.getWidth();
                height = verticalViewPagerLa1.getHeight();
            } else {
                screenWidth = 0;
                height = 0;
            }
            if (screenWidth <= 0) {
                screenWidth = UIUtils.getScreenWidth(QPresenterKt.getContext(this));
            }
            if (height <= 0) {
                int i = C14HE.LJIIL;
                height = C920003bv.LIZ.LIZJ;
            }
            C20279914Gs c20279914Gs = this.e;
            Context context = getQContext().context();
            Aweme aweme = this.b;
            View view = (View) this.f.getValue();
            Intrinsics.checkNotNull(view);
            c20279914Gs.LJIJJ(context, aweme, view, null, height, screenWidth, C2Scene.HOMEPAGE_SQUARE.getValue());
            Lazy lazy = C2FloatWindowUtil.LIZ;
            C2FloatWindowUtil.LIZ(this.f.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void X(C1682640tmN awemeInfo) {
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        Y();
    }
}
