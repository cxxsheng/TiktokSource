package com.ss.android.ugc.aweme.flux.register.full;

import X.C1240920iHv;
import X.C14L0;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C791840Uv5;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedStickerModule;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedStickerComponentRegister implements IFluxComponentRegister {
    public static volatile FeedStickerComponentRegister LIZIZ;

    public static FeedStickerComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedStickerComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedStickerComponentRegister();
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
        return FluxComponentId.STICKER;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZIZ(ViewGroup dependencyRoot) {
        Intrinsics.checkNotNullParameter(dependencyRoot, "dependencyRoot");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        return FluxExp.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LIZ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return FeedStickerModule.Companion.LIZIZ(model);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C791750Uuw c791750Uuw = bizParams.a;
        if (c791750Uuw != null) {
            LegacyParams legacyParams = c791750Uuw.LJIIJJI;
            ViewGroup viewGroup = c791750Uuw.LIZIZ;
            if (legacyParams != null && viewGroup != null) {
                return new FeedStickerPresenter(viewGroup, legacyParams);
            }
        }
        C1240920iHv.LIZJ("FeedStickerComponentRegister pageParams is null", null);
        return C791840Uv5.a;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LJII(C791750Uuw params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup viewGroup = params.LIZIZ;
        FeedRootModuleConfig config = params.LJII;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJJIIZI) {
            i = R.id.p_x;
        } else {
            i = R.id.ikp;
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d08bb);
    }
}
