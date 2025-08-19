package com.ss.android.ugc.aweme.flux.register.xigua;

import X.C791750Uuw;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module.XiGuaFeedAvatarModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaFeedCommentPresenter;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister;
import com.ss.android.ugc.aweme.flux.component.SceneType;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class XiGuaFluxComponentSceneRegister implements IFluxComponentSceneRegister {
    public static volatile XiGuaFluxComponentSceneRegister LIZ;

    public static XiGuaFluxComponentSceneRegister LJFF() {
        if (LIZ == null) {
            synchronized (XiGuaFluxComponentSceneRegister.class) {
                if (LIZ == null) {
                    LIZ = new XiGuaFluxComponentSceneRegister();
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
    public final SceneType LIZIZ() {
        return SceneType.NORMAL;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<FluxComponentId> LJ() {
        return SetsKt__SetsKt.setOf((Object[]) new FluxComponentId[]{FluxComponentId.DIGG, FluxComponentId.COMMENT, FluxComponentId.SHARE, FluxComponentId.AVATAR});
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<IFluxComponentRegister> LIZJ() {
        return SetsKt__SetsKt.setOf((Object[]) new IFluxComponentRegister[]{new IFluxComponentRegister() { // from class: X.0UuH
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
                return FluxComponentId.XIGUA_AVATAR;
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
                return new C2197908cY();
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final boolean LIZ(VideoItemParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                VideoItemParams videoItemParamsLIZIZ = C791350UuI.LIZIZ(model);
                if (videoItemParamsLIZIZ == null || C815020VrN.LIZIZ(videoItemParamsLIZIZ) != 0) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final ViewGroup LIZLLL(ViewGroup root) {
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.be5);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
                FeedRootModuleConfig feedRootModuleConfig;
                if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.XIGUA_AVATAR, feedRootModuleConfig)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
                return XiGuaFeedAvatarModule.Companion.LIZ(context, viewGroup);
            }
        }, new IFluxComponentRegister() { // from class: X.0UuE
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
                return FluxComponentId.XIGUA_COMMENT;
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
            public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
                Intrinsics.checkNotNullParameter(bizParams, "bizParams");
                return new XiGuaFeedCommentPresenter();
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
                if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.XIGUA_COMMENT, feedRootModuleConfig)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
                return C792740UwX.LIZIZ(context, c791750Uuw.LIZIZ);
            }
        }, new IFluxComponentRegister() { // from class: X.0UuD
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
                return FluxComponentId.XIGUA_DIGG;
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
                return new C792920Uwp();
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
                if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.XIGUA_DIGG, feedRootModuleConfig)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
                return C814920VrD.LIZ(context, c791750Uuw.LIZIZ);
            }
        }, new IFluxComponentRegister() { // from class: X.0UuC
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
                return FluxComponentId.XIGUA_SHARE;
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
            public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
                Intrinsics.checkNotNullParameter(bizParams, "bizParams");
                return new C2211008ef();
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
                if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.XIGUA_SHARE, feedRootModuleConfig)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
            public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
                return C791810Uv2.LIZ(context, c791750Uuw.LIZIZ);
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final boolean LIZLLL(C791750Uuw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FeedRootModuleConfig feedRootModuleConfig = params.LJII;
        if (feedRootModuleConfig == null || !feedRootModuleConfig.LJJIII) {
            return false;
        }
        return true;
    }
}
