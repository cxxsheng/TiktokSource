package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit;

import X.C0GR3;
import X.C0R1K;
import X.C1FMT;
import X.C513580JyL;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C700800RUd;
import X.C741060SvN;
import X.InterfaceC678890QdI;
import X.InterfaceC680210QfQ;
import X.InterfaceC737800Sq7;
import X.InterfaceC737810Sq8;
import X.InterfaceC739900StV;
import X.InterfaceC740980SvF;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS155S0100000_17;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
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
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditViewModel;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class PoiStickerStyleEditScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public C700800RUd i;
    public final C680150QfK j;
    public C741060SvN k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13941m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public String r;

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

    public final IEditPageEventsDelegate LLJJIJIIJIL() {
        return (IEditPageEventsDelegate) this.f13941m.getValue(this, s[2]);
    }

    public final PoiStickerStyleEditViewModel LLJJIJIL() {
        return (PoiStickerStyleEditViewModel) this.q.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        C741060SvN c741060SvN = this.k;
        if (c741060SvN != null) {
            ((InterfaceC740980SvF) this.j.getValue(this, s[0])).LJJIJIIJIL(c741060SvN);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        C741060SvN c741060SvN = this.k;
        if (c741060SvN != null) {
            ((InterfaceC740980SvF) this.j.getValue(this, s[0])).LJJLIL(c741060SvN);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiStickerStyleEditScene.class, "listenableActivityRegistry", "getListenableActivityRegistry()Lcom/ss/android/ugc/aweme/sticker/delegate/IListenableActivityRegistryDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiStickerStyleEditScene.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiStickerStyleEditScene.class, "editPageEventsDelegate", "getEditPageEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public PoiStickerStyleEditScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1244));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1240));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1245));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1242));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1241));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1239));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1243));
        this.j = C680170QfM.LIZ(diContainer, InterfaceC740980SvF.class);
        this.l = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f13941m = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.n = GamoraAlsExtKt.LIZ(this, InterfaceC737810Sq8.class);
        this.o = GamoraAlsExtKt.LIZ(this, InterfaceC737800Sq7.class);
        this.p = GamoraAlsExtKt.LIZ(this, InterfaceC739900StV.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PoiStickerStyleEditViewModel.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 49));
        this.r = "";
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0SvN] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((View) this.g.getValue()).setVisibility(0);
        C700800RUd c700800RUd = new C700800RUd((StyleRecyclerView) this.d.getValue(), ((InterfaceC739900StV) this.p.getValue()).ws0());
        this.i = c700800RUd;
        c700800RUd.e = new InterfaceC678890QdI() { // from class: X.0SvL
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC678890QdI
            public final void LIZ(EffectModel model) {
                Effect effect;
                Object next;
                Intrinsics.checkNotNullParameter(model, "model");
                PoiStickerStyleEditViewModel poiStickerStyleEditViewModelLLJJIJIL = this.LIZ.LLJJIJIL();
                String key = model.key;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                poiStickerStyleEditViewModelLLJJIJIL.getClass();
                List<Effect> value = poiStickerStyleEditViewModelLLJJIJIL.a.getValue();
                String effectId = null;
                if (value != null) {
                    Iterator<T> it = value.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Effect) next).getEffectId(), key)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    effect = (Effect) next;
                    if (effect != null && ((InterfaceC739900StV) this.LIZ.p.getValue()).rM(effect)) {
                        C427760GjD.LIZIZ(0);
                        this.LIZ.LLJJIJIL().vA0(effect);
                        PoiStickerStyleEditScene poiStickerStyleEditScene = this.LIZ;
                        PoiStruct poiStruct = (PoiStruct) ((InterfaceC737800Sq7) poiStickerStyleEditScene.o.getValue()).vW0().getValue();
                        if (poiStruct == null) {
                            C737430SpW.LIZIZ("[PoiStickerStyleEditScene:changePoiStickerStyle] failed curPoiStruct is null");
                        } else {
                            C734880SlP c734880SlP = (C734880SlP) CollectionsKt___CollectionsKt.firstOrNull((List) ((InterfaceC737810Sq8) poiStickerStyleEditScene.n.getValue()).I9(poiStickerStyleEditScene.r));
                            if (c734880SlP != null) {
                                ((InterfaceC737810Sq8) poiStickerStyleEditScene.n.getValue()).Az(c734880SlP, poiStruct, effect);
                            }
                        }
                        InterfaceC737820Sq9 interfaceC737820Sq9LJII = this.LIZ.LLJJIJIIJIL().LIZLLL().LJZ().LJII(this.LIZ.r);
                        if (interfaceC737820Sq9LJII != null) {
                            interfaceC737820Sq9LJII.LIZ(effect);
                        }
                        CreativeMonitorExperiment.LJII("select_locationsticker_style", new ALambdaS490S0200000_17(this.LIZ, effect, 468));
                        return;
                    }
                } else {
                    effect = null;
                }
                ((InterfaceC739900StV) this.LIZ.p.getValue()).pz0(effect);
                C427760GjD.LIZIZ(1);
                PoiStickerStyleEditScene poiStickerStyleEditScene2 = this.LIZ;
                C700800RUd c700800RUd2 = poiStickerStyleEditScene2.i;
                if (c700800RUd2 != null) {
                    Effect value2 = poiStickerStyleEditScene2.LLJJIJIL().b.getValue();
                    if (value2 != null) {
                        effectId = value2.getEffectId();
                    }
                    c700800RUd2.LLLLLILLIL(effectId);
                }
            }
        };
        ((RecyclerView) this.d.getValue()).setLayoutManager(new LinearLayoutManager(requireActivity(), 0, false));
        ((RecyclerView) this.d.getValue()).setAdapter(this.i);
        DmtStatusView dmtStatusView = (DmtStatusView) this.f.getValue();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(SceneExtensionsKt.LJ(this));
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.b.getValue(), new ACListenerS54S0100000_17(this, 73));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), new ACListenerS54S0100000_17(this, 74));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.h.getValue(), new ACListenerS54S0100000_17(this, 75));
        this.k = new C0GR3() { // from class: X.0SvN
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                PoiStickerStyleEditViewModel poiStickerStyleEditViewModelLLJJIJIL = this.a.LLJJIJIL();
                poiStickerStyleEditViewModelLLJJIJIL.getClass();
                poiStickerStyleEditViewModelLLJJIJIL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(349));
                poiStickerStyleEditViewModelLLJJIJIL.setState(AFLambdaS373S0000000_17.get$arr$(350));
                return true;
            }
        };
        ((InterfaceC739900StV) this.p.getValue()).ws0().LIZJ(new C1FMT() { // from class: X.0SvM
            @Override // X.C1FMT
            public final void Qb(Effect rawEffect) {
                int iLLLLLIL;
                C700800RUd c700800RUd2;
                Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
                C700800RUd c700800RUd3 = this.a.i;
                if (c700800RUd3 != null) {
                    iLLLLLIL = c700800RUd3.LLLLLIL(rawEffect);
                } else {
                    iLLLLLIL = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PoiStickerStyleEditScene:onDownloadStart] position: ");
                sb.append(iLLLLLIL);
                sb.append(", ");
                sb.append(rawEffect);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                if (iLLLLLIL >= 0 && (c700800RUd2 = this.a.i) != null) {
                    c700800RUd2.LLLLJI(iLLLLLIL, 8);
                }
            }

            @Override // X.C1FMT
            public final void cm(Effect effect, ExceptionResult exceptionResult) {
                int iLLLLLIL;
                String msg;
                if (effect == null) {
                    return;
                }
                C700800RUd c700800RUd2 = this.a.i;
                if (c700800RUd2 != null) {
                    iLLLLLIL = c700800RUd2.LLLLLIL(effect);
                } else {
                    iLLLLLIL = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PoiStickerStyleEditScene:onDownloadFailed] position: ");
                sb.append(iLLLLLIL);
                sb.append("， ");
                sb.append(effect);
                sb.append(", ");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                C737430SpW.LIZIZ(StringBuilderCache.release(sb));
                if (iLLLLLIL < 0) {
                    return;
                }
                CreativeStyleToastFactory.LIZJ(SceneExtensionsKt.LJ(this.a), C739390Ssg.LIZJ(R.string.__res_0x7f110828));
                C700800RUd c700800RUd3 = this.a.i;
                if (c700800RUd3 != null) {
                    c700800RUd3.LLLLJI(iLLLLLIL, 32);
                }
            }

            @Override // X.C1FMT
            public final void cH(Effect rawEffect, Effect effect, boolean z) {
                int iLLLLLIL;
                C700800RUd c700800RUd2;
                Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
                C700800RUd c700800RUd3 = this.a.i;
                if (c700800RUd3 != null) {
                    iLLLLLIL = c700800RUd3.LLLLLIL(rawEffect);
                } else {
                    iLLLLLIL = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PoiStickerStyleEditScene:onDownloadSuccess] position: ");
                sb.append(iLLLLLIL);
                sb.append(", ");
                sb.append(rawEffect);
                sb.append(", ");
                sb.append(effect);
                sb.append(", ");
                sb.append(z);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                if (iLLLLLIL >= 0 && (c700800RUd2 = this.a.i) != null) {
                    c700800RUd2.LLLLJI(iLLLLLIL, 16);
                }
            }
        });
        ((EditStickerAdaptApi) this.l.getValue(this, s[1])).Ak().observe(this, new AObjectS155S0100000_17(this, 195));
        ((InterfaceC737800Sq7) this.o.getValue()).vW0().observe(this, new C513580JyL(new ALambdaS901S0100000_17(this, 936)));
        MutableLiveData<List<Effect>> mutableLiveData = LLJJIJIL().a;
        JediView.DefaultImpls.getLifecycleOwner(this);
        mutableLiveData.observe(this, new C513580JyL(new ALambdaS901S0100000_17(this, 937)));
        MutableLiveData<Effect> mutableLiveData2 = LLJJIJIL().b;
        JediView.DefaultImpls.getLifecycleOwner(this);
        mutableLiveData2.observe(this, new C513580JyL(new ALambdaS901S0100000_17(this, 938)));
        selectNonNullSubscribe(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PoiStickerStyleEditState) obj).getEnterEditPanel();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 161));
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

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02e4, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
