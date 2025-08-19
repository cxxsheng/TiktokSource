package com.ss.android.ugc.aweme.flux.register.right;

import X.C1207160hPT;
import X.C789060Uqb;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C807150Veg;
import X.C816140VtB;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedAISearchComponentRegister implements IFluxComponentRegister {
    public static volatile FeedAISearchComponentRegister LIZIZ;

    public static FeedAISearchComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedAISearchComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAISearchComponentRegister();
                }
            }
        }
        return LIZIZ;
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
        return FluxComponentId.AI_SEARCH;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final FluxComponentId LIZJ() {
        if (FeedCommonAvatarEntranceExp.LIZ()) {
            return FluxComponentId.AVATAR_ENTRANCE;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LJII(C791750Uuw c791750Uuw) {
        return C789060Uqb.LIZ(this, c791750Uuw);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZIZ(ViewGroup dependencyRoot) {
        Intrinsics.checkNotNullParameter(dependencyRoot, "dependencyRoot");
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dependencyRoot, R.id.ek0);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        return new C1207160hPT();
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LIZ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if ((FeedCommonAvatarEntranceExp.LIZ() && model.LJFF() != FeedAvatarEntranceIdentify.AI_SEARCH) || C807150Veg.LIZ(model) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (FeedCommonAvatarEntranceExp.LIZ()) {
            return null;
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.acc);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.AI_SEARCH, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        return C807150Veg.LIZIZ(context);
    }
}
