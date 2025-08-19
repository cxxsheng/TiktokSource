package com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel;

import X.C0GR3;
import X.C0GX3;
import X.C0MAT;
import X.C0R1K;
import X.C1298460jmj;
import X.C1359570lNI;
import X.C567970M9g;
import X.C693630R2o;
import X.C722170SEi;
import X.InterfaceC1354120lEV;
import X.InterfaceC1354200lEd;
import X.InterfaceC1354280lEl;
import X.InterfaceC1354460lF3;
import X.InterfaceC1370190leQ;
import X.InterfaceC1372970liu;
import X.InterfaceC680210QfQ;
import Y.AConsumerS116S0100000_29;
import Y.AConsumerS97S0100000_9;
import Y.AObjectS149S0100000_9;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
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
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewPageType;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes24.dex */
public final class EditStickerPanelScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final boolean b;
    public final InterfaceC1354200lEd c;
    public final Lazy d;
    public String e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public String i;
    public final Map<String, String> j;
    public InterfaceC1370190leQ k;
    public final List<C1359570lNI> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<C1359570lNI> f12949m;
    public volatile long n;
    public final CompositeDisposable o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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

    public final EditStickerPanelViewModel LLJJIJIIJIL() {
        return (EditStickerPanelViewModel) this.d.getValue();
    }

    public final InterfaceC1372970liu LLJJIJIL() {
        return (InterfaceC1372970liu) this.h.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        if (!this.o.isDisposed()) {
            this.o.dispose();
        }
    }

    public final void LLJJJIL(C1359570lNI c1359570lNI) {
        String str;
        String name;
        List<Pair<InfoStickerEffect, Integer>> list = c1359570lNI.LJIIL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                StickerViewPageType stickerViewPageType = c1359570lNI.LIZIZ;
                StickerViewPageType stickerViewPageType2 = StickerViewPageType.MAIN;
                if (stickerViewPageType == stickerViewPageType2) {
                    str = "sticker";
                } else {
                    str = "emoji";
                }
                String effect_id = ((InfoStickerEffect) pair.getFirst()).getLoki_effect().getEffect_id();
                String id = "";
                if (c1359570lNI.LIZIZ == stickerViewPageType2) {
                    EffectCategoryModel effectCategoryModel = c1359570lNI.LJIIJ;
                    if (effectCategoryModel != null && (name = effectCategoryModel.getName()) != null) {
                        id = name;
                    } else {
                        EffectCategoryModel effectCategoryModelLJ = this.c.LJ(effect_id);
                        if (effectCategoryModelLJ != null) {
                            id = effectCategoryModelLJ.getId();
                        }
                    }
                }
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("shoot_type", (String) null);
                eventMapBuilderNewBuilder.appendParam("shoot_entrance", C722170SEi.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
                eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
                eventMapBuilderNewBuilder.appendParam("prop_first_category_title", "stickers");
                eventMapBuilderNewBuilder.appendParam("prop_second_category_title", str);
                eventMapBuilderNewBuilder.appendParam("prop_third_category_id", id);
                eventMapBuilderNewBuilder.appendParam("prop_id", effect_id);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("teen_prop_show", mapBuilder);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0leO] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        final C0GX3 c0gx3;
        super.onActivityCreated(bundle);
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof C0GX3) {
            c0gx3 = (C0GX3) activity;
        } else {
            c0gx3 = null;
        }
        final ?? r5 = new C0GR3() { // from class: X.0leO
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                this.a.LLJJIJIIJIL().LJJLIIJ(null, false);
                return true;
            }
        };
        InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3NM = ((InterfaceC1354280lEl) this.g.getValue()).nM();
        if (interfaceC1354460lF3NM != null) {
            interfaceC1354460lF3NM.LJIILIIL().observe(this, new Observer() { // from class: X.03C2
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            });
        }
        InterfaceC1354120lEV<ProviderEffect> interfaceC1354120lEVPJ = ((InterfaceC1354280lEl) this.g.getValue()).pJ();
        if (interfaceC1354120lEVPJ != null) {
            interfaceC1354120lEVPJ.LJIILIIL().observe(this, new Observer() { // from class: X.03C3
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            });
            LiveData<Object> extraData = interfaceC1354120lEVPJ.getExtraData();
            if (extraData != null) {
                extraData.observe(this, new AObjectS149S0100000_9(this, 24));
            }
        }
        CompositeDisposable compositeDisposable = this.o;
        Observable<Pair<InfoStickerEffect, Boolean>> observableLJ = LLJJIJIL().LJ();
        AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 117);
        C0MAT c0mat = C567970M9g.LIZ;
        compositeDisposable.add(observableLJ.subscribe(aConsumerS116S0100000_29, c0mat));
        this.o.add(LLJJIJIL().LJFF().subscribe(new AConsumerS116S0100000_29(this, 118), c0mat));
        this.o.add(LLJJIJIL().LJIIIZ().subscribe(new AConsumerS116S0100000_29(this, 119), c0mat));
        this.o.add(LLJJIJIL().LJI().subscribe(new Consumer() { // from class: X.0leP
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    C0GX3 c0gx32 = c0gx3;
                    if (c0gx32 != null) {
                        c0gx32.LJJLIL(r5);
                    }
                    InterfaceC1370190leQ interfaceC1370190leQ = this.k;
                    if (interfaceC1370190leQ != null) {
                        interfaceC1370190leQ.a2();
                        return;
                    }
                    return;
                }
                C0GX3 c0gx33 = c0gx3;
                if (c0gx33 != null) {
                    c0gx33.LJJIJIIJIL(r5);
                }
                InterfaceC1370190leQ interfaceC1370190leQ2 = this.k;
                if (interfaceC1370190leQ2 == null) {
                    return;
                }
                interfaceC1370190leQ2.LLZILL();
            }
        }, c0mat));
        this.o.add(LLJJIJIL().LJII().subscribe(new AConsumerS97S0100000_9(this, 76), c0mat));
        this.o.add(LLJJIJIL().LJIIIIZZ().subscribe(new AConsumerS97S0100000_9(this, 77), c0mat));
        this.o.add(LLJJIJIL().LIZLLL().subscribe(new AConsumerS116S0100000_29(this, 120), c0mat));
        this.o.add(LLJJIJIL().LIZ().subscribe(new AConsumerS116S0100000_29(this, 116), c0mat));
        subscribeEvent(LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene$bindView$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getStickerViewVisibleEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 30));
        subscribeEvent(LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene$bindView$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getSelectEffectEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 31));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLJJJ(InfoStickerEffect infoStickerEffect, StickerViewPageType stickerViewPageType) {
        String str;
        String id;
        EffectCategoryModel effectCategoryModelLJ;
        StickerViewPageType stickerViewPageType2 = StickerViewPageType.MAIN;
        if (stickerViewPageType == stickerViewPageType2) {
            str = "sticker";
        } else {
            str = "emoji";
        }
        String effect_id = infoStickerEffect.getLoki_effect().getEffect_id();
        if (stickerViewPageType != stickerViewPageType2 || (effectCategoryModelLJ = this.c.LJ(effect_id)) == null || (id = effectCategoryModelLJ.getId()) == null) {
            id = "";
        }
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_type", (String) null);
        eventMapBuilderNewBuilder.appendParam("shoot_entrance", C722170SEi.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("prop_first_category_title", "stickers");
        eventMapBuilderNewBuilder.appendParam("prop_second_category_title", str);
        eventMapBuilderNewBuilder.appendParam("prop_third_category_id", id);
        eventMapBuilderNewBuilder.appendParam("prop_id", effect_id);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_prop_click", mapBuilder);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d35fd, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    public EditStickerPanelScene(ObjectContainer diContainer, boolean z, InterfaceC1354200lEd stickerRepository) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerRepository, "stickerRepository");
        this.a = diContainer;
        this.b = z;
        this.c = stickerRepository;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditStickerPanelViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 21));
        this.e = "sticker";
        this.f = true;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 755));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 754));
        this.i = "";
        this.j = new LinkedHashMap();
        this.l = new ArrayList();
        this.f12949m = new ArrayList();
        this.o = new CompositeDisposable();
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
