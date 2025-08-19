package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.module;

import X.C791750Uuw;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister;
import com.ss.android.ugc.aweme.flux.component.SceneType;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedMeteorComponentSceneRegister implements IFluxComponentSceneRegister {
    public static volatile FeedMeteorComponentSceneRegister LIZ;

    public static FeedMeteorComponentSceneRegister LJFF() {
        if (LIZ == null) {
            synchronized (FeedMeteorComponentSceneRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedMeteorComponentSceneRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<FluxComponentId> LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<FluxComponentId> LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final SceneType LIZIZ() {
        return SceneType.NORMAL;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<IFluxComponentRegister> LIZJ() {
        return SetsKt__SetsKt.setOf((Object[]) new IFluxComponentRegister[]{new IFluxComponentRegister() { // from class: X.0Uu8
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
            public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final FluxComponentId id() {
                return FluxComponentId.METEOR_BLUR_COVER;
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
            public final ViewGroup LIZLLL(ViewGroup root) {
                Intrinsics.checkNotNullParameter(root, "root");
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.qth);
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
                Intrinsics.checkNotNullParameter(bizParams, "bizParams");
                return new C2221208gJ();
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final boolean LIZ(VideoItemParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Aweme aweme = model.getAweme();
                if (aweme == null || !aweme.isMeteor()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
                Intrinsics.checkNotNullParameter(context, "context");
                View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d08ae);
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                return view;
            }
        }, new IFluxComponentRegister() { // from class: X.0Uu5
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
            public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final FluxComponentId id() {
                return FluxComponentId.METEOR_SEEK_BAR;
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
            public final ViewGroup LIZLLL(ViewGroup root) {
                Intrinsics.checkNotNullParameter(root, "root");
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ig2);
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
                Intrinsics.checkNotNullParameter(bizParams, "bizParams");
                return new C807780Vfh();
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final boolean LIZ(VideoItemParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Aweme aweme = model.getAweme();
                if (aweme == null || !aweme.isMeteor()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0956, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final boolean LIZLLL(C791750Uuw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return FluxExp.LIZJ();
    }
}
