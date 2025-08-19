package com.ss.android.ugc.aweme.teen.creation.edit.sticker;

import X.AbstractC2274651Dts;
import X.C08VT;
import X.C0R1K;
import X.C0SEA;
import X.C0SEM;
import X.C0SEP;
import X.C0SET;
import X.C0SW8;
import X.C2274291DtI;
import X.C302990BnS;
import X.C690300Qvh;
import X.C693630R2o;
import X.C706770RhA;
import X.C736370Sno;
import X.InterfaceC1370190leQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC726790SWc;
import X.InterfaceC733950Sju;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VESize;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class EditStickerScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC1370190leQ, InterfaceC680210QfQ {
    public final Lazy a = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
    public final Lazy b;
    public InterfaceC726790SWc c;
    public final Lazy d;
    public C0SEM e;
    public final boolean f;
    public final List<InteractStickerStruct> g;
    public FrameLayout h;
    public ImageView i;
    public boolean j;
    public StickerContainer k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12948m;

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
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

    public final InterfaceC716520Rwt LLJJIJIIJIL() {
        return (InterfaceC716520Rwt) this.a.getValue();
    }

    public final C0SEP LLJJIJIL() {
        return (C0SEP) this.d.getValue();
    }

    public final EditStickerViewModel LLJJJ() {
        return (EditStickerViewModel) this.b.getValue();
    }

    @Override // X.InterfaceC1370190leQ
    public final void LLZILL() {
        LLJJIJIIJIL().tc(true, false, true);
    }

    @Override // X.InterfaceC1370190leQ
    public final void a2() {
        LLJJIJIIJIL().tc(false, false, false);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LLJJJIL() {
        if (!this.j) {
            this.j = true;
            LLJJIJIL().WT();
            LLJJIJIIJIL().E30().observe(this, new AObjectS287S0100000_17(this, 47));
        }
    }

    public EditStickerScene() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditStickerViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 19));
        this.d = GamoraAlsExtKt.LIZ(this, C0SEP.class);
        this.f = true;
        this.g = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 337));
        this.f12948m = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(183));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ViewModelProviders.of((FragmentActivity) activity).get(C0SW8.class);
        C690300Qvh.LIZIZ(this, AFLambdaS373S0000000_17.get$arr$(96));
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 257), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 258));
        InterfaceC733950Sju interfaceC733950Sju = (InterfaceC733950Sju) this.l.getValue();
        List list = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 256);
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textPoiLayout");
            frameLayout = null;
        }
        boolean z = false;
        interfaceC733950Sju.LJJIJIIJIL(new C736370Sno(list, objArr10 == true ? 1 : 0, aLambdaS901S0100000_17, frameLayout, z, objArr9 == true ? 1 : 0, objArr8 == true ? 1 : 0, objArr7 == true ? 1 : 0, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, z, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 523296), null);
        ((LiveData) LLJJJ().a.getValue()).observe(this, new AObjectS287S0100000_17(this, 49));
        ((LiveData) LLJJJ().b.getValue()).observe(this, new AObjectS287S0100000_17(this, 53));
        ((LiveData) LLJJJ().f.getValue()).observe(this, new AObjectS287S0100000_17(this, 54));
        LLJJIJIIJIL().Ax().observe(this, new C08VT() { // from class: X.08fx
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    num.intValue();
                }
            }
        });
        subscribeEvent(LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerState) obj).getDismissStickerHintText();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 66));
        selectNonNullSubscribe(LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerState) obj).getCancelPinState();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 67));
        selectNonNullSubscribe(LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerState) obj).getRemoveInteractCache();
            }
        }, new SubscriptionConfig(), AFLambdaS429S0000000_16.get$arr$(26));
        selectNonNullSubscribe(LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerState) obj).getHideInteractionHelpBox();
            }
        }, new SubscriptionConfig(), AFLambdaS429S0000000_16.get$arr$(27));
        selectNonNullSubscribe(LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerState) obj).getClearStickers();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 64));
        selectNonNullSubscribe(LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerState) obj).getClearInfoStickers();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 65));
        EditStickerViewModel editStickerViewModelLLJJJ = LLJJJ();
        new EditStickerScene$initObserver$17(this);
        editStickerViewModelLLJJJ.getClass();
        EditStickerViewModel editStickerViewModelLLJJJ2 = LLJJJ();
        new EditStickerScene$initObserver$18(this);
        editStickerViewModelLLJJJ2.getClass();
        LLJJJ().Yk1().observe(this, new AObjectS287S0100000_17(this, 48));
        ((LiveData) LLJJJ().d.getValue()).observe(this, new AObjectS287S0100000_17(this, 50));
        LLJJIJIIJIL().qO().observe(this, new AObjectS287S0100000_17(this, 51));
        LLJJIJIIJIL().E30().observe(this, new AObjectS287S0100000_17(this, 52));
        ViewModelProviders.of(SceneExtensionsKt.LJ(this)).get(C0SEA.class);
        if (this.e == null) {
            C0SEM c0sem = new C0SEM();
            this.e = c0sem;
            Intrinsics.checkNotNull(c0sem);
            add(R.id._3ay_res_0x7f0abe7e, c0sem, "StickerHintTextScene");
        }
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0SEL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair pair;
                VESize vESizeLJJ;
                EditStickerScene editStickerScene = this.a;
                C0S1H c0s1h = (C0S1H) editStickerScene.LLJJIJIIJIL().Ll().getValue();
                if (c0s1h != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
                    pair = new Pair(Integer.valueOf(vESizeLJJ.width), Integer.valueOf(vESizeLJJ.height));
                } else {
                    pair = null;
                }
                C0SEM c0sem2 = editStickerScene.e;
                if (c0sem2 != null && pair != null) {
                    int iIntValue = Integer.valueOf(((Number) pair.getFirst()).intValue()).intValue();
                    ViewGroup.LayoutParams layoutParams = c0sem2.getView().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.width = iIntValue;
                    marginLayoutParams.leftMargin = (C706770RhA.LJIIIZ(c0sem2.getView().getContext()) - iIntValue) / 2;
                    marginLayoutParams.setMarginStart((C706770RhA.LJIIIZ(c0sem2.getView().getContext()) - iIntValue) / 2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0sem2.getView(), marginLayoutParams);
                }
            }
        }, 200L);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.InterfaceC1370190leQ
    public final void LLILL(Effect effect, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        LLJJJIL();
        if (LLJJIJIL().XY()) {
            return;
        }
        LLJJIJIL().uQ0(effect.getEffectType(), effect.getEffectId(), effect.getUnzipPath(), str);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._0d3_res_0x7f0aac07);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.h = (FrameLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.r4h);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.k = (StickerContainer) viewRequireViewById2;
        ViewGroup viewGroup = (ViewGroup) view;
        ImageView imageView = new ImageView(getSceneContext());
        this.i = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f085d4d);
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        viewGroup.addView(this.i, new FrameLayout.LayoutParams(-2, -2));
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

    public final void ER(ViewGroup.MarginLayoutParams params, int i, int i2) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerScene updateLayout: width: ");
        sb.append(i);
        sb.append(", height: ");
        sb.append(i2);
        CrashlyticsWrapper.log(4, "EditStickerScene", StringBuilderCache.release(sb));
        LLJJIJIL().il(i, i2, new int[]{params.leftMargin, params.topMargin, params.rightMargin, params.bottomMargin});
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d35ff, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C0SET c0set = (C0SET) this.f12948m.getValue();
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C302990BnS c302990BnS = new C302990BnS(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 110.0f), (int) UIUtils.dip2Px(context, 72.0f));
        layoutParams.topMargin = C706770RhA.LJIILIIL(context);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 8.0f);
        View view = c302990BnS.c;
        if (view != null) {
            view.setBackground(c302990BnS.getContext().getResources().getDrawable(R.drawable.__res_0x7f085d39));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c302990BnS, layoutParams);
        c0set.getClass();
        c0set.a = c302990BnS;
        viewGroup.addView(((C0SET) this.f12948m.getValue()).getContentView());
        return viewGroup;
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
