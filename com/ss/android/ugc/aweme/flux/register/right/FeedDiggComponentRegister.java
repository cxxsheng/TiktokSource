package com.ss.android.ugc.aweme.flux.register.right;

import X.C21607119aU;
import X.C788760Uq7;
import X.C789060Uqb;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C792520UwB;
import X.C792610UwK;
import X.C814920VrD;
import X.C816140VtB;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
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
public class FeedDiggComponentRegister implements IFluxComponentRegister {
    public static volatile FeedDiggComponentRegister LIZIZ;

    public static FeedDiggComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedDiggComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedDiggComponentRegister();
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
        return FluxComponentId.DIGG;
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
        if (C814920VrD.LIZJ(model) != 8) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f6p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.DIGG, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        C792520UwB c792520UwBLIZJ;
        C788760Uq7 c788760Uq7;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C791750Uuw c791750Uuw = bizParams.a;
        C792610UwK c792610UwK = null;
        if (c791750Uuw != null && (c788760Uq7 = c791750Uuw.LJIILIIL) != null) {
            c792520UwBLIZJ = DefaultRootModulePicker.LIZLLL().LIZIZ(c788760Uq7).LIZ().LIZJ();
        } else {
            c792520UwBLIZJ = null;
        }
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (c792520UwBLIZJ != null) {
            c792610UwK = new C792610UwK();
        }
        qGroupPresenter2.addAll(C814920VrD.LIZIZ(new C21607119aU(c792610UwK)));
        Intrinsics.checkNotNull(qGroupPresenter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.flux.IComponent");
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        return C814920VrD.LIZ(context, c791750Uuw.LIZIZ);
    }
}
