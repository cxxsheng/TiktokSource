package com.ss.android.ugc.aweme.flux.register.right;

import X.C030J;
import X.C1077430e2E;
import X.C788760Uq7;
import X.C789060Uqb;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C792510UwA;
import X.C792590UwI;
import X.C792740UwX;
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
public class FeedCommentComponentRegister implements IFluxComponentRegister {
    public static volatile FeedCommentComponentRegister LIZIZ;

    public static FeedCommentComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedCommentComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedCommentComponentRegister();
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
        return FluxComponentId.COMMENT;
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
        if (C792740UwX.LIZJ(model) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.comment_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.COMMENT, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        C792510UwA c792510UwALIZIZ;
        C788760Uq7 c788760Uq7;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C791750Uuw c791750Uuw = bizParams.a;
        C792590UwI c792590UwI = null;
        if (c791750Uuw != null && (c788760Uq7 = c791750Uuw.LJIILIIL) != null) {
            c792510UwALIZIZ = DefaultRootModulePicker.LIZLLL().LIZIZ(c788760Uq7).LIZ().LIZIZ();
        } else {
            c792510UwALIZIZ = null;
        }
        int i = C792740UwX.LIZ;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (c792510UwALIZIZ != null) {
            c792590UwI = new C792590UwI();
        }
        qGroupPresenter2.addAll(C030J.LIZ(FeedDecoupleScene.FEED_COMMENT, new C1077430e2E(c792590UwI)));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        return C792740UwX.LIZIZ(context, c791750Uuw.LIZIZ);
    }
}
