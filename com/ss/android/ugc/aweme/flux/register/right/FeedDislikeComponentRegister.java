package com.ss.android.ugc.aweme.flux.register.right;

import X.C2322708wg;
import X.C789060Uqb;
import X.C791350UuI;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C816140VtB;
import X.C817100Vuj;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedDislikeComponentRegister implements IFluxComponentRegister {
    public static volatile FeedDislikeComponentRegister LIZIZ;

    public static FeedDislikeComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedDislikeComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedDislikeComponentRegister();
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
        return FluxComponentId.DISLIKE;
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
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        return new FeedDislikePresenter();
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f80);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.DISLIKE, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LIZ(VideoItemParams model) {
        boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        VideoItemParams videoItemParamsLIZIZ = C791350UuI.LIZIZ(model);
        String eventType = null;
        if (videoItemParamsLIZIZ != null) {
            eventType = videoItemParamsLIZIZ.getEventType();
        }
        int i = C2322708wg.LIZ;
        int i2 = C2322708wg.LIZ;
        if (i2 == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && Intrinsics.areEqual(eventType, "homepage_hot")) {
            numValueOf = Integer.valueOf(R.id.f8y);
        } else if (i2 == 2 && Intrinsics.areEqual(eventType, "homepage_hot")) {
            numValueOf = Integer.valueOf(R.id.f8z);
        } else if (i2 == 3 && Intrinsics.areEqual(eventType, "homepage_hot")) {
            numValueOf = Integer.valueOf(R.id.f80);
        } else {
            if (i2 != 4 || !Intrinsics.areEqual(eventType, "homepage_hot")) {
                return false;
            }
            numValueOf = Integer.valueOf(R.id.f81);
        }
        if (numValueOf == null || C817100Vuj.LIZIZ(model) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        return C817100Vuj.LIZ(context);
    }
}
