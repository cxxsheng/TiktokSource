package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractC2274651Dts;
import X.C0GR4;
import X.C0R1K;
import X.C0SBS;
import X.C0SBT;
import X.C2274291DtI;
import X.C693630R2o;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC719760S5b;
import X.InterfaceC721410SBk;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class ImagesPublishPreviewRootScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ, C0GR4 {
    public static final /* synthetic */ KProperty<Object>[] B;
    public Intent A;
    public final C0SBS a;
    public boolean b;
    public ViewPager d;
    public FrameLayout e;
    public ImagesPublishPreviewPagerAdapter f;
    public LinearLayout g;
    public View h;
    public View i;
    public VideoPublishEditModel j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12567m;
    public TextView n;
    public DmtLoadingDialog p;
    public LifecycleAwareMusicPlayer q;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12568t;
    public final Lazy u;
    public int v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public boolean z;
    public final ArrayList<String> c = new ArrayList<>();
    public final ArrayList<String> o = new ArrayList<>();
    public final CompositeDisposable r = new CompositeDisposable();

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene$onViewCreated$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function0<Unit> {
        public AnonymousClass5(Object obj) {
            super(0, obj, ImagesPublishPreviewRootScene.class, "quit", "quit(ZLjava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ImagesPublishPreviewRootScene) this.receiver).LLJJL("slide", false);
        }
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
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

    public final void LLJJIJIIJIL() {
        DmtLoadingDialog dmtLoadingDialog = this.p;
        if (dmtLoadingDialog != null && dmtLoadingDialog.isShowing()) {
            dmtLoadingDialog.dismiss();
        }
    }

    public final InterfaceC719760S5b LLJJJIL() {
        return (InterfaceC719760S5b) this.w.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        ((CompositeDisposable) this.s.getValue()).dispose();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ImagesPublishPreviewRootScene.class, "currentPosition", "getCurrentPosition()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        B = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final int LLJJJ() {
        return getValue(this, B[0]).intValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (requireActivity().isFinishing() && !this.b) {
            if (!this.r.isDisposed()) {
                this.r.dispose();
            }
            LifecycleAwareMusicPlayer lifecycleAwareMusicPlayer = this.q;
            if (lifecycleAwareMusicPlayer != null) {
                lifecycleAwareMusicPlayer.LIZLLL();
                lifecycleAwareMusicPlayer.LIZIZ().LJII();
            }
            this.q = null;
            this.b = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0SBS] */
    public ImagesPublishPreviewRootScene() {
        final int i = 0;
        this.a = new ObservableProperty<Integer>(i) { // from class: X.0SBS
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                C0SBT c0sbt;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                if (AlsDSLKt.LJIIIIZZ(this) != null && (c0sbt = (C0SBT) this.y.getValue()) != null) {
                    c0sbt.uj(this.LLJJIJIL(iIntValue));
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS315S0000000_17.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.f12568t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 211));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 212));
        this.w = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.x = GamoraAlsExtKt.LIZIZ(this, InterfaceC721410SBk.class);
        this.y = GamoraAlsExtKt.LIZIZ(this, C0SBT.class);
    }

    public final String LLJJIJIL(int i) throws Resources.NotFoundException {
        VideoPublishEditModel videoPublishEditModel = this.j;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        if (i == videoPublishEditModel.getCoverPublishModel().getImageCurrentIndex()) {
            String string = getResources().getString(R.string.__res_0x7f1107f7);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getResources().getString(R.string.__res_0x7f1107fc);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C694510R5y<Integer> c694510R5yQT;
        C694510R5y<Integer> c694510R5yQa;
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, AFLambdaS373S0000000_17.get$arr$(63), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 664));
        InterfaceC719760S5b interfaceC719760S5bLLJJJIL = LLJJJIL();
        if (interfaceC719760S5bLLJJJIL != null && (c694510R5yQa = interfaceC719760S5bLLJJJIL.qa()) != null) {
            c694510R5yQa.observe(this, new AObjectS287S0100000_17(this, 37));
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJJIL2 = LLJJJIL();
        if (interfaceC719760S5bLLJJJIL2 != null && (c694510R5yQT = interfaceC719760S5bLLJJJIL2.qT()) != null) {
            c694510R5yQT.observe(this, new AObjectS287S0100000_17(this, 38));
        }
        C0SBT c0sbt = (C0SBT) this.y.getValue();
        if (c0sbt != null) {
            Disposable disposableSubscribe = c0sbt.KD0().subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 192), 8));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((CompositeDisposable) this.s.getValue()).add(disposableSubscribe);
            Disposable disposableSubscribe2 = c0sbt.P11().subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 193), 8));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            ((CompositeDisposable) this.s.getValue()).add(disposableSubscribe2);
        }
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0SBR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImagesPublishPreviewRootScene imagesPublishPreviewRootScene = this.a;
                imagesPublishPreviewRootScene.z = true;
                InterfaceC719760S5b interfaceC719760S5bLLJJJIL3 = imagesPublishPreviewRootScene.LLJJJIL();
                if (interfaceC719760S5bLLJJJIL3 != null) {
                    VideoPublishEditModel videoPublishEditModel = this.a.j;
                    if (videoPublishEditModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                        videoPublishEditModel = null;
                    }
                    interfaceC719760S5bLLJJJIL3.se(videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size(), true);
                }
                InterfaceC719760S5b interfaceC719760S5bLLJJJIL4 = this.a.LLJJJIL();
                if (interfaceC719760S5bLLJJJIL4 != null) {
                    interfaceC719760S5bLLJJJIL4.J7(0.0f, this.a.v);
                }
                C0SBT c0sbt2 = (C0SBT) this.a.y.getValue();
                if (c0sbt2 != null) {
                    c0sbt2.show();
                }
                C0SBT c0sbt3 = (C0SBT) this.a.y.getValue();
                if (c0sbt3 != null) {
                    ImagesPublishPreviewRootScene imagesPublishPreviewRootScene2 = this.a;
                    c0sbt3.uj(imagesPublishPreviewRootScene2.LLJJIJIL(imagesPublishPreviewRootScene2.v));
                }
            }
        }, 100L);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLJJL(String quitMethod, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(quitMethod, "quitMethod");
        VideoPublishEditModel videoPublishEditModel = this.j;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel = null;
        }
        PublishMobHelper.LJIJI(videoPublishEditModel, quitMethod);
        Intent intent = new Intent();
        boolean z2 = false;
        if (z) {
            i = 9;
        } else if (!this.f12567m && !this.k) {
            i = 0;
        } else {
            i = -1;
        }
        VideoPublishEditModel videoPublishEditModel3 = this.j;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel3 = null;
        }
        if (videoPublishEditModel3 instanceof Serializable) {
            videoPublishEditModel2 = videoPublishEditModel3;
        }
        intent.putExtra("extra_image_edit_model", (Serializable) videoPublishEditModel2);
        if (this.l || this.k) {
            z2 = true;
        }
        intent.putExtra("extra_has_edit_cover", z2);
        Activity activity = getActivity();
        if (activity != null) {
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJII(activity, i, intent);
            } else {
                activity.setResult(i, intent);
            }
            activity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a2  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r20, android.os.Bundle r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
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

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0345, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Serializable serializableExtra;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (i != 5) {
            return false;
        }
        VideoPublishEditModel videoPublishEditModel = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("extra_image_edit_model");
            if (serializableExtra != null && (serializableExtra instanceof VideoPublishEditModel)) {
                this.j = (VideoPublishEditModel) serializableExtra;
            }
        } else {
            serializableExtra = null;
        }
        if (serializableExtra != null) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if (i2 == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f12567m = z2;
        VideoPublishEditModel videoPublishEditModel2 = this.j;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel2 = null;
        }
        videoPublishEditModel2.getPublishModel().setCoverImageEdited(this.f12567m);
        VideoPublishEditModel videoPublishEditModel3 = this.j;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
            videoPublishEditModel3 = null;
        }
        PublishModel publishModel = videoPublishEditModel3.getPublishModel();
        if (!this.l && !this.k) {
            z3 = false;
        } else {
            z3 = true;
        }
        publishModel.setCoverChanged(z3);
        VideoPublishEditModel videoPublishEditModel4 = this.j;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
        } else {
            videoPublishEditModel = videoPublishEditModel4;
        }
        if (this.l || this.k) {
            z4 = true;
        }
        videoPublishEditModel.setHasCoverChanged(z4);
        LLJJL("else", false);
        return true;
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
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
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
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
