package com.ss.android.ugc.aweme.flux.register.right;

import X.C030J;
import X.C21607219aV;
import X.C788760Uq7;
import X.C789060Uqb;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C791810Uv2;
import X.C792490Uw8;
import X.C792620UwL;
import X.C816140VtB;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pick.DefaultRootModulePicker;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedShareComponentRegister implements IFluxComponentRegister {
    public static volatile FeedShareComponentRegister LIZIZ;

    public static FeedShareComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedShareComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedShareComponentRegister();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final FluxComponentId LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final int LJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Integer LJI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final FluxComponentId id() {
        return FluxComponentId.SHARE;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZIZ(ViewGroup dependencyRoot) {
        Intrinsics.checkNotNullParameter(dependencyRoot, "dependencyRoot");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LJII(C791750Uuw c791750Uuw) {
        return C789060Uqb.LIZ(this, c791750Uuw);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LIZ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C791810Uv2.LIZIZ(model) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.w6m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.SHARE, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        C792490Uw8 c792490Uw8LIZLLL;
        C788760Uq7 c788760Uq7;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C791750Uuw c791750Uuw = bizParams.a;
        C792620UwL c792620UwL = null;
        if (c791750Uuw != null && (c788760Uq7 = c791750Uuw.LJIILIIL) != null) {
            c792490Uw8LIZLLL = DefaultRootModulePicker.LIZLLL().LIZIZ(c788760Uq7).LIZ().LIZLLL();
        } else {
            c792490Uw8LIZLLL = null;
        }
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (c792490Uw8LIZLLL != null) {
            c792620UwL = new C792620UwL();
        }
        qGroupPresenter2.addAll(C030J.LIZ(FeedDecoupleScene.FEED_SHARE, new C21607219aV(c792620UwL)));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        return C791810Uv2.LIZ(context, c791750Uuw.LIZIZ);
    }
}
