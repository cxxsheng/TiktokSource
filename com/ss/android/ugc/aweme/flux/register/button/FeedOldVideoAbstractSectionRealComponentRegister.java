package com.ss.android.ugc.aweme.flux.register.button;

import X.C789060Uqb;
import X.C791510UuY;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C809520ViV;
import X.C816140VtB;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedVideoAbstractSectionRealModule;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedOldVideoAbstractSectionRealComponentRegister implements IFluxComponentRegister {
    public static volatile FeedOldVideoAbstractSectionRealComponentRegister LIZIZ;

    public static FeedOldVideoAbstractSectionRealComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedOldVideoAbstractSectionRealComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedOldVideoAbstractSectionRealComponentRegister();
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
        return FluxComponentId.OLD_VIDEO_ABSTRACT_SECTION;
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
        boolean z = FeedVideoAbstractSectionRealModule.c;
        if (C791510UuY.LIZIZ(model) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._4bz_res_0x7f0ac4f7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        InterfaceC791860Uv7 feedVideoAbstractSectionPresenter;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        if (FeedVideoAbstractSectionRealModule.c) {
            feedVideoAbstractSectionPresenter = new C809520ViV();
        } else {
            feedVideoAbstractSectionPresenter = new FeedVideoAbstractSectionPresenter();
        }
        Intrinsics.checkNotNull(feedVideoAbstractSectionPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.flux.IComponent");
        return feedVideoAbstractSectionPresenter;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.OLD_VIDEO_ABSTRACT_SECTION, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        boolean z = FeedVideoAbstractSectionRealModule.c;
        return C791510UuY.LIZ(context);
    }
}
