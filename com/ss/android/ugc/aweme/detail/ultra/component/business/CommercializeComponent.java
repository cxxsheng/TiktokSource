package com.ss.android.ugc.aweme.detail.ultra.component.business;

import X.C0LN9;
import X.C0LNZ;
import X.C0LOB;
import X.C0LPN;
import X.C1554520qRj;
import X.C1555220qSr;
import X.C1558850qYi;
import X.C1672040tVH;
import X.C21615119bm;
import X.C549580LaD;
import X.InterfaceC551280Lcx;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class CommercializeComponent extends C0LOB implements InterfaceC551280Lcx {
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 221));
    public final Lazy c = FeedDescExternalKt.LIZLLL(AFLambdaS342S0000000_44.get$arr$(347));
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 222));
    public Aweme e;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    public final C21615119bm LJIJJ() {
        return (C21615119bm) this.c.getValue();
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        C0LPN.LIZ(LJIILL().getActivity().getParent(), LJIILL().getFragment());
        C0LN9 c0ln9 = (C0LN9) this.b.getValue();
        if (c0ln9 != null) {
            c0ln9.LIZIZ((C0LNZ) this.d.getValue());
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0LN9 c0ln9 = (C0LN9) this.b.getValue();
        if (c0ln9 != null) {
            c0ln9.close();
        }
    }

    @Override // X.C0LOB
    public final void LJIJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (Intrinsics.areEqual(pageName, "page_profile") && LJIILL().Iw().LJIJJ() != null) {
            LJIJJ().LJIIJJI();
        }
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJIJJ().LJIIIIZZ(LJIILL().getActivity(), aweme, C549580LaD.LIZ(LJIILL()));
        C0LN9 c0ln9 = (C0LN9) this.b.getValue();
        if (c0ln9 != null) {
            c0ln9.onPageSelected(LJIILL().Iw().LJIJJLI());
        }
        if (CommonAdDataBaseUtils.LJJJJJL(C549580LaD.LIZ(LJIILL()))) {
            Aweme aweme2 = this.e;
            if (aweme2 != null && !Intrinsics.areEqual(aweme2, aweme)) {
                LJIJJ().LJFF();
            }
        } else {
            LJIJJ().LJFF();
        }
        this.e = aweme;
        if (aweme.getAuthor() != null) {
            if (LJIJJ().isAd() && Intrinsics.areEqual("compilation_play", C549580LaD.LIZ(LJIILL()))) {
                LJIILL().kV().LJIJJ(false);
                return;
            }
            if (!LJIJJ().isAd() || LJIJJ().isRealAuthor()) {
                return;
            }
            if (CommonAdDataBaseUtils.LJ(aweme)) {
                LJIILL().kV().LJIJJ(false);
                return;
            } else if (LJIJJ().hasLandPage()) {
                LJIILL().kV().LJIJJ(true);
                return;
            } else {
                LJIILL().kV().LJIJJ(false);
                return;
            }
        }
        if (LJIJJ().isRealAuthor()) {
            LJIILL().kV().LJIJJ(true);
        } else {
            LJIILL().kV().LJIJJ(false);
        }
    }

    @Subscribe
    public final void onScrollToProfileEvent(C1672040tVH event) {
        Aweme awemeLJIJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == LJIILL().getActivity().hashCode() && LJIILL().Iw().LJIJJ() != null && (awemeLJIJJ = LJIILL().Iw().LJIJJ()) != null && awemeLJIJJ.isAd()) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(LJIILL().Iw().LJIJJ(), "draw_ad");
            c1554520qRjLJIIIIZZ.LIZ.LJII = LJIJJ();
            if (LJIILL().Iw().LJJIFFI()) {
                c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = true;
            } else {
                C1558850qYi c1558850qYi = c1554520qRjLJIIIIZZ.LIZ;
                c1558850qYi.LJIILJJIL = 1;
                c1558850qYi.LJIIZILJ = new ALambdaS538S0200000_13(this, event, 13);
            }
            c1554520qRjLJIIIIZZ.LIZ.LJIIIZ = event.LIZJ;
            iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, LJIILL().getActivity()).execute();
        }
    }
}
