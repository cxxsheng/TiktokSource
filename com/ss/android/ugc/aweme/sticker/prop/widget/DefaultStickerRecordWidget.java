package com.ss.android.ugc.aweme.sticker.prop.widget;

import X.C08SH;
import X.C0GY1;
import X.C0R1K;
import X.C1331070kdK;
import X.C1342040kv1;
import X.C2252381Cz3;
import X.C693630R2o;
import X.InterfaceC1342270kvO;
import X.InterfaceC1342480kvj;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.BulletContainerViewOfCanClick;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.ab.StickerHeaderOptAndQingyanExp;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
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
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes22.dex */
public final class DefaultStickerRecordWidget implements InterfaceC1342270kvO<NewFaceStickerBean>, BaseJediView, ByteXGenericLifecycleObserver {
    public final Context a;
    public final Bundle b;
    public final Lifecycle c;
    public final InterfaceC1342480kvj d;
    public final boolean e;
    public final Function0<Effect> f;
    public NewFaceStickerBean g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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

    public final C1331070kdK LJI() {
        return (C1331070kdK) this.h.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        BulletCardView bulletCardView;
        View view = LJI().LJIIJ;
        if ((view instanceof BulletContainerViewOfCanClick) && (bulletCardView = (BulletCardView) view) != null) {
            bulletCardView.onEnterBackground();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        BulletCardView bulletCardView;
        View view = LJI().LJIIJ;
        if ((view instanceof BulletContainerViewOfCanClick) && (bulletCardView = (BulletCardView) view) != null) {
            bulletCardView.onEnterForeground();
        }
    }

    public final void LIZLLL() {
        if (this.g == null) {
            return;
        }
        Bundle bundle = this.b;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!bundle.getBoolean("extra_is_text_to_image", false)) {
            NewFaceStickerBean newFaceStickerBean = this.g;
            NewFaceStickerBean newFaceStickerBean2 = null;
            if (newFaceStickerBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurStickerBean");
                newFaceStickerBean = null;
            }
            if (!C0GY1.LJIIJJI(newFaceStickerBean)) {
                C1331070kdK c1331070kdKLJI = LJI();
                String string = this.a.getString(R.string.__res_0x7f11820f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c1331070kdKLJI.LJI(string);
                LJI().LJFF(R.drawable.__res_0x7f081723);
                Bundle bundle2 = this.b;
                Intrinsics.checkNotNullParameter(bundle2, "bundle");
                if (!bundle2.getBoolean("extra_is_text_to_image", false)) {
                    NewFaceStickerBean newFaceStickerBean3 = this.g;
                    if (newFaceStickerBean3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCurStickerBean");
                    } else {
                        newFaceStickerBean2 = newFaceStickerBean3;
                    }
                    if (!C0GY1.LJIIJJI(newFaceStickerBean2)) {
                        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
                        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
                        String str = (String) this.j.getValue();
                        String str2 = (String) this.i.getValue();
                        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.PROP_DETAIL;
                        if (iSocialCameraFollowShootServiceLJ.LJI(str, null, str2, null, page)) {
                            c2252381Cz3.LJ().LIZIZ(LJI().LJIIIIZZ, LJI().LIZJ, page);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        if (container instanceof RelativeLayout) {
            LJI().LIZIZ((RelativeLayout) container, this.b);
            if (this.e) {
                View view = LJI().LJIIIIZZ;
                if (view != null) {
                    view.setVisibility(8);
                }
                LJI().LJFF(R.drawable.__res_0x7f081723);
                View view2 = LJI().LJIIIIZZ;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vpt)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = C08SH.LIZ(4);
                        marginLayoutParams.setMarginStart(C08SH.LIZ(4));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("[DefaultCreateMovieButtonWidget]:the ViewGroup needed to be instance of RelativeLayout");
    }

    public final void LJFF(NewFaceStickerBean newFaceStickerBean) {
        BulletCardView bulletCardView;
        BulletCardView bulletCardView2;
        BulletCardView bulletCardView3;
        if (!((Boolean) StickerHeaderOptAndQingyanExp.LIZJ.getValue()).booleanValue()) {
            return;
        }
        if (newFaceStickerBean.effectSource == 6) {
            Bundle bundle = this.b;
            String string = bundle.getString("previous_page", "");
            String string2 = bundle.getString("group_id", "");
            String str = newFaceStickerBean.effectId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://lynxview/?bundle=pages%2Fbtn%2Ftemplate.js&channel=ulike_lynx_share&dynamic=1&block_back_press=1&download_id=*effect_ulike_apk&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fulike%2Flynx_share%2Fulike_lynx_share%2Fpages%2Fbtn%2Ftemplate.js&type=capsule");
            sb.append("&parent_enter_from=");
            sb.append(string);
            sb.append("&group_id=");
            sb.append(string2);
            sb.append("&effect_id=");
            sb.append(str);
            sb.append("&enter_from=special_effect_anchor");
            String strRelease = StringBuilderCache.release(sb);
            this.c.addObserver(this);
            C1331070kdK c1331070kdKLJI = LJI();
            View view = c1331070kdKLJI.LJIIJ;
            if ((view instanceof BulletContainerViewOfCanClick) && (bulletCardView3 = (BulletCardView) view) != null) {
                Uri uri = Uri.parse(strRelease);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                bulletCardView3.loadUri(uri, this.b, null);
            }
            View view2 = c1331070kdKLJI.LJIIJ;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ViewGroup viewGroup = c1331070kdKLJI.LJI;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            View view3 = c1331070kdKLJI.LJIIJ;
            if ((view3 instanceof BulletContainerViewOfCanClick) && (bulletCardView2 = (BulletCardView) view3) != null) {
                bulletCardView2.onEnterForeground();
                return;
            }
            return;
        }
        this.c.removeObserver(this);
        C1331070kdK c1331070kdKLJI2 = LJI();
        View view4 = c1331070kdKLJI2.LJIIJ;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = c1331070kdKLJI2.LJIIJ;
        if (!(view5 instanceof BulletContainerViewOfCanClick) || (bulletCardView = (BulletCardView) view5) == null) {
            return;
        }
        bulletCardView.onEnterBackground();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0189  */
    @Override // X.InterfaceC1342270kvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void render(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r14) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.prop.widget.DefaultStickerRecordWidget.render(java.lang.Object):void");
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

    public final void LJ(C1331070kdK c1331070kdK, int i, int i2, DebounceOnClickListener debounceOnClickListener) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View view = c1331070kdK.LJIIJ;
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup = c1331070kdK.LJI;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            viewGroup.setBackground(ResourcesCompat.getDrawable(viewGroup.getContext().getResources(), R.drawable.__res_0x7f084946, null));
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            layoutParams2.width = (int) UIUtils.dip2Px(viewGroup.getContext(), 159.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
            int iDip2Px = (int) UIUtils.dip2Px(viewGroup.getContext(), 8.0f);
            viewGroup.setPadding(iDip2Px, viewGroup.getPaddingTop(), iDip2Px, viewGroup.getPaddingBottom());
            viewGroup.setVisibility(0);
        }
        CheckableImageView checkableImageView = c1331070kdK.LJFF;
        if (checkableImageView != null) {
            checkableImageView.setActualImageResource(i);
        }
        DmtTextView dmtTextView = c1331070kdK.LIZLLL;
        if (dmtTextView != null) {
            dmtTextView.setText(c1331070kdK.LIZ.getResources().getString(i2));
        }
        View view2 = c1331070kdK.LJ;
        if (view2 != null) {
            view2.setBackground(ResourcesCompat.getDrawable(view2.getContext().getResources(), R.drawable.__res_0x7f08496f, null));
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            if (this.e) {
                layoutParams4.height = (int) UIUtils.dip2Px(view2.getContext(), 47.0f);
            } else {
                layoutParams4.height = (int) UIUtils.dip2Px(view2.getContext(), 50.0f);
            }
            layoutParams4.width = (int) UIUtils.dip2Px(view2.getContext(), 143.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams4);
            view2.setPadding(0, 0, 0, 0);
            view2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, debounceOnClickListener);
            if (this.e) {
                DmtTextView dmtTextView2 = c1331070kdK.LIZLLL;
                if (dmtTextView2 != null) {
                    layoutParams = dmtTextView2.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.setMarginStart(C08SH.LIZ(4));
                    marginLayoutParams2.leftMargin = C08SH.LIZ(4);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView3 = c1331070kdK.LIZLLL;
            if (dmtTextView3 != null) {
                layoutParams = dmtTextView3.getLayoutParams();
            }
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                return;
            }
            marginLayoutParams.setMarginStart(C08SH.LIZ(8));
            marginLayoutParams.leftMargin = C08SH.LIZ(8);
        }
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

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultStickerRecordWidget(Context context, Bundle bundle, Lifecycle _lifecycle, StickerPropDetailViewModel viewModel, InterfaceC1342480kvj interfaceC1342480kvj, boolean z, Function0<? extends Effect> currentEffect) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        this.a = context;
        this.b = bundle;
        this.c = _lifecycle;
        this.d = interfaceC1342480kvj;
        this.e = z;
        this.f = currentEffect;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 651));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 652));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 650));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
