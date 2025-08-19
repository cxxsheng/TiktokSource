package com.ss.android.ugc.aweme.sticker.prop.widget;

import X.AbstractC1342250kvM;
import X.C04EG;
import X.C0GY1;
import X.C0R1K;
import X.C1342040kv1;
import X.C1DWT;
import X.C693630R2o;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.i18n.NumberFormatWithSpace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes22.dex */
public final class StickerTitleBarWidget extends AbstractC1342250kvM<C04EG, NewFaceStickerBean> implements LifecycleOwner, BaseJediView {
    public final FragmentActivity a;
    public final StickerPropDetailViewModel b;
    public final Lifecycle c;
    public final Fragment d;
    public final Bundle e;
    public NewFaceStickerBean f;
    public final Lazy g;
    public final boolean h;
    public boolean i;
    public final Lazy j;
    public final C04EG k;

    @Override // X.AbstractC1342250kvM
    public final C04EG LIZLLL() {
        return this.k;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.InterfaceC1342270kvO
    public final void render(Object obj) {
        boolean z;
        boolean z2;
        int i;
        List<String> urlList;
        String str;
        List<String> urlList2;
        NewFaceStickerBean data = (NewFaceStickerBean) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        if (!C0GY1.LJII(data) || (C0GY1.LJII(data) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().optCollectService())) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        C04EG c04eg = this.k;
        String str2 = data.name;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c04eg.setText(str2);
        UrlModel urlModel = data.activityIcon;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty() && StringUtilsKt.isNonNullOrEmpty(data.activityUrl) && !C1342040kv1.LIZ(this, data, this.e)) {
            UrlModel urlModel2 = data.activityIcon;
            if (urlModel2 == null || (urlList2 = urlModel2.getUrlList()) == null || (str = urlList2.get(0)) == null) {
                str = "";
            }
            String str4 = data.activityUrl;
            if (str4 != null) {
                str3 = str4;
            }
            LJ(str, str3, true);
        } else if (StringUtilsKt.isNonNullOrEmpty(((IAvOutsideSettingService) this.g.getValue()).getStickerArtistIconUrl()) && StringUtilsKt.isNonNullOrEmpty(SharePrefCache.inst().getStickerArtlistUrl().getCache()) && !C1342040kv1.LIZ(this, data, this.e)) {
            String stickerArtistIconUrl = ((IAvOutsideSettingService) this.g.getValue()).getStickerArtistIconUrl();
            String cache = SharePrefCache.inst().getStickerArtlistUrl().getCache();
            Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
            LJ(stickerArtistIconUrl, cache, false);
        }
        if (this.h) {
            if (this.i && !C1342040kv1.LIZ(this, data, this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.i = z2;
            ImageView imageView = (ImageView) ((C04EG) this.j.getValue()).LIZ(R.id.ibs);
            boolean z3 = this.i;
            imageView.setEnabled(z3);
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            C04EG c04eg2 = this.k;
            String string = this.a.getString(R.string.__res_0x7f1160da);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str5 = String.format(string, Arrays.copyOf(new Object[]{NumberFormatWithSpace.getDisplayCount2(data.userCount)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            c04eg2.setUseCount(str5);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    public final void LJ(String str, final String str2, final boolean z) {
        int i;
        final RemoteImageView remoteImageView = (RemoteImageView) ((C04EG) this.j.getValue()).LIZ(R.id.muf);
        boolean z2 = !this.h;
        remoteImageView.setEnabled(z2);
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        remoteImageView.setVisibility(i);
        if (!Fresco.hasBeenInitialized()) {
            ToolsLogUtil.d(C1DWT.LIZIZ, "loadIconUrl init fresco");
            Fresco.initialize(this.a, null, null);
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(remoteImageView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>() { // from class: X.0Qdb
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String id, Object obj) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String id, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, ImageInfo imageInfo, Animatable animatable) {
                ImageInfo imageInfo2 = imageInfo;
                Intrinsics.checkNotNullParameter(id, "id");
                if (imageInfo2 != null && imageInfo2.getWidth() != 0 && imageInfo2.getHeight() != 0) {
                    ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                    layoutParams.width = (int) ((UIUtils.dip2Px(this.a, 25.0f) * imageInfo2.getWidth()) / imageInfo2.getHeight());
                    layoutParams.height = (int) UIUtils.dip2Px(this.a, 25.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                }
            }
        });
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        remoteImageView.setController(abstractDraweeControllerBuild);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new View.OnClickListener() { // from class: X.0BMi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC291090BMi.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC291090BMi r5, android.view.View r6) {
                /*
                    com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r1
                    float r1 = r0.getAlpha()
                    r0 = 897988541(0x358637bd, float:1.0E-6)
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    r4 = 0
                    if (r0 < 0) goto L8a
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.f
                    if (r0 == 0) goto L88
                    java.lang.String r0 = r0.effectId
                L16:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto L3b
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.f
                    if (r0 == 0) goto L39
                    java.lang.String r0 = r0.activityTitle
                L24:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto L3b
                    java.lang.String r2 = r3
                L2c:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel r1 = r0.b
                    boolean r0 = r4
                    r1.Zk1(r2, r0)
                    goto L8a
                L39:
                    r0 = r4
                    goto L24
                L3b:
                    java.lang.String r0 = r3
                    android.net.Uri r0 = android.net.Uri.parse(r0)
                    android.net.Uri$Builder r2 = r0.buildUpon()
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.f
                    if (r0 == 0) goto L86
                    java.lang.String r0 = r0.effectId
                L4d:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L60
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.f
                    if (r0 == 0) goto L84
                    java.lang.String r1 = r0.effectId
                L5b:
                    java.lang.String r0 = "prop_id"
                    r2.appendQueryParameter(r0, r1)
                L60:
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.f
                    if (r0 == 0) goto L82
                    java.lang.String r0 = r0.activityTitle
                L68:
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L7b
                    com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget r0 = r2
                    com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r0.f
                    if (r0 == 0) goto L80
                    java.lang.String r1 = r0.activityTitle
                L76:
                    java.lang.String r0 = "title"
                    r2.appendQueryParameter(r0, r1)
                L7b:
                    java.lang.String r2 = r2.toString()
                    goto L2c
                L80:
                    r1 = r4
                    goto L76
                L82:
                    r0 = r4
                    goto L68
                L84:
                    r1 = r4
                    goto L5b
                L86:
                    r0 = r4
                    goto L4d
                L88:
                    r0 = r4
                    goto L16
                L8a:
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld6
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld6
                    if (r0 == 0) goto Le2
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld6
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld6
                    if (r0 == 0) goto Le2
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld6
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld6
                    r2.<init>()     // Catch: java.lang.Exception -> Ld6
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld6
                    r2.append(r0)     // Catch: java.lang.Exception -> Ld6
                    java.lang.String r0 = ",2,"
                    r2.append(r0)     // Catch: java.lang.Exception -> Ld6
                    java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Ld6
                    r2.append(r0)     // Catch: java.lang.Exception -> Ld6
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> Ld6
                    if (r6 == 0) goto Lc3
                    java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Ld6
                    java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld6
                Lc3:
                    r2.append(r4)     // Catch: java.lang.Exception -> Ld6
                    r2.append(r1)     // Catch: java.lang.Exception -> Ld6
                    r2.append(r3)     // Catch: java.lang.Exception -> Ld6
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld6
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld6
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld6
                    return
                Ld6:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.st.pro10.w.StickerTitleBarWidget$configureEntrance$1$1"
                    java.lang.String r2 = "com_ss_android_ugc_aweme_sticker_prop_widget_StickerTitleBarWidget$configureEntrance$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                Le2:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC291090BMi.LIZ(X.0BMi, android.view.View):void");
            }
        });
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    public StickerTitleBarWidget(FragmentActivity context, StickerPropDetailViewModel viewModel, Lifecycle _lifecycle, Fragment fragment, Bundle bundle, Function0<Unit> onTitleClicked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(onTitleClicked, "onTitleClicked");
        this.a = context;
        this.b = viewModel;
        this.c = _lifecycle;
        this.d = fragment;
        this.e = bundle;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(477));
        this.h = fragment instanceof HalfStickerPropDetailFragment;
        this.i = true;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(this, (StickerTitleBarWidget) onTitleClicked, (Function0<Unit>) 72));
        this.j = lazy;
        this.k = (C04EG) lazy.getValue();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
