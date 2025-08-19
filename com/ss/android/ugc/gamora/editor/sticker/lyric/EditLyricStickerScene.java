package com.ss.android.ugc.gamora.editor.sticker.lyric;

import X.C0R1K;
import X.C0R66;
import X.C0SFO;
import X.C0SKB;
import X.C0SWT;
import X.C1AOH;
import X.C1AOI;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C715170Rui;
import X.C716550Rww;
import X.C731290Sfc;
import X.C733480Sj9;
import X.C738060SqX;
import X.C739390Ssg;
import X.C739940StZ;
import X.InterfaceC730710Seg;
import X.InterfaceC732920SiF;
import X.InterfaceC738250Sqq;
import Y.AObjectS155S0100000_17;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class EditLyricStickerScene extends LyricView implements BaseJediView {
    public static final /* synthetic */ KProperty<Object>[] U;
    public final ObjectContainer D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final C680150QfK f13858J;
    public final C680150QfK K;
    public final C680150QfK L;
    public C733480Sj9 M;
    public C716550Rww N;

    /* renamed from: O, reason: collision with root package name */
    public int f13859O;
    public int P;
    public int Q;
    public boolean R;
    public final Lazy S;
    public String T;

    @Override // com.ss.android.ugc.gamora.editor.sticker.lyric.LyricView, X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.D;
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

    public final InterfaceC732920SiF LLJLLIL() {
        return (InterfaceC732920SiF) this.E.getValue();
    }

    public final InterfaceC738250Sqq LLJLLL() {
        return (InterfaceC738250Sqq) this.S.getValue();
    }

    public final IPreviewApiDelegate LLJZIJLIL() {
        return (IPreviewApiDelegate) this.K.getValue(this, U[1]);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.f13858J.getValue(this, U[0]);
    }

    public final int LLJJL() {
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        C733480Sj9 c733480Sj9 = this.M;
        if (c733480Sj9 != null && (c0sfo = c733480Sj9.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
            return infoStickerBizModel.getIndex();
        }
        return -1;
    }

    public final String LLJLIL() {
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        String stickerUuid;
        C733480Sj9 c733480Sj9 = this.M;
        if (c733480Sj9 == null || (c0sfo = c733480Sj9.L) == null || (infoStickerBizModel = c0sfo.LIZIZ) == null || (stickerUuid = infoStickerBizModel.getStickerUuid()) == null) {
            return "";
        }
        return stickerUuid;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditLyricStickerScene.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditLyricStickerScene.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditLyricStickerScene.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        U = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.gamora.editor.sticker.lyric.LyricView
    public final void show() {
        String str;
        C731290Sfc c731290Sfc;
        Pair pair = (Pair) ((EditStickerAdaptApi) this.L.getValue(this, U[2])).Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        this.T = str;
        super.show();
    }

    public final void LLLFF() {
        String musicId;
        InterfaceC738250Sqq interfaceC738250SqqLLJLLL = LLJLLL();
        int iLLJJL = LLJJL();
        String strLLJLIL = LLJLIL();
        int i = this.f13859O;
        int i2 = this.P;
        int i3 = this.Q;
        boolean z = this.R;
        AVMusic curMusic = LLJLLL().getCurMusic();
        if (curMusic != null) {
            musicId = curMusic.getMusicId();
        } else {
            musicId = null;
        }
        interfaceC738250SqqLLJLLL.LJI(new C715170Rui(strLLJLIL, iLLJJL, musicId, i, i2, i3, z), this.T);
        EditLyricStickerViewModel editLyricStickerViewModelInvoke = this.b.invoke();
        editLyricStickerViewModelInvoke.getClass();
        editLyricStickerViewModelInvoke.setState(AFLambdaS373S0000000_17.get$arr$(297));
    }

    public final void LLL(int i) {
        LLJLLL().LJ(this.T);
        if (i == 2) {
            show();
        } else {
            LLJZIJLIL().tc(true, false, true);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getCleanSelected();
            }
        }, null, new ALambdaS954S0100000_17(this, 128), 2, null);
        LLJLLL().LIZLLL(this, new AObjectS155S0100000_17(this, BuildConfig.VERSION_CODE));
        LLJLLL().LJFF(this, new AObjectS155S0100000_17(this, 122));
        LLJLLL().LIZIZ(this, new AObjectS155S0100000_17(this, 123));
        selectNonNullSubscribe(this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getShow();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 129));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getLyricSticker();
            }
        }, null, new ALambdaS954S0100000_17(this, 130), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getDefaultColor();
            }
        }, null, new ALambdaS954S0100000_17(this, 120), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getCurColor();
            }
        }, null, new ALambdaS954S0100000_17(this, BuildConfig.VERSION_CODE), 2, null);
        subscribeEvent(this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getClickCutMusic();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 122));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getCurLyricEffect();
            }
        }, null, new ALambdaS954S0100000_17(this, 123), 2, null);
        subscribeEvent(this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getDeleteLyric();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 124));
        subscribeEvent(this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getStartChooseMusicEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 125));
        subscribeEvent(this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getInEditState();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 126));
        subscribeEvent(this.b.invoke(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initObserver$24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLyricStickerState) obj).getSaveAudioTime();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, NitaOptAB.OPEN_ALL));
        this.u = new C0SKB() { // from class: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene$initTransitionListener$1
            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZIZ() {
                this.LIZ.LLJZIJLIL().tc(false, false, true);
            }

            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void onShowEnd() {
                CreativeMonitorExperiment.LJII("edit_lyricsticker", new ALambdaS901S0100000_17(this.LIZ, 847));
            }

            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                EditLyricStickerScene editLyricStickerScene = this.LIZ;
                if (editLyricStickerScene.f) {
                    editLyricStickerScene.f = false;
                    editLyricStickerScene.LLJLLL().h4(false);
                } else {
                    if (editLyricStickerScene.g) {
                        editLyricStickerScene.g = false;
                        return;
                    }
                    MutableLiveData<Boolean> mutableLiveData = ((C0SWT) editLyricStickerScene.H.getValue()).c;
                    if ((mutableLiveData != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) || ((C0SWT) this.LIZ.H.getValue()).c == null) {
                        this.LIZ.LLJZIJLIL().tc(true, false, true);
                    }
                    EditLyricStickerScene editLyricStickerScene2 = this.LIZ;
                    CreativeMonitorExperiment.LJII("edit_lyricsticker_complete", new ALambdaS490S0200000_17(editLyricStickerScene2, editLyricStickerScene2.LLJLLL().getCurMusic(), 421));
                }
            }
        };
        if (this.N == null) {
            boolean enableMusicLoop = false;
            this.f13859O = 0;
            float f = 1000;
            this.P = ((int) (jy().LIZLLL().LJLLL().LIZIZ() * f)) + jy().LIZLLL().LJZL().Bi();
            this.Q = (((int) (jy().LIZLLL().LJLLL().LIZIZ() * f)) + jy().LIZLLL().LJZL().LJIIL()) - jy().LIZLLL().LJZL().Bi();
            EditMusicModel editMusicModelLJJIFFI = jy().LIZLLL().LJZL().LJJIFFI();
            if (editMusicModelLJJIFFI != null) {
                enableMusicLoop = editMusicModelLJJIFFI.getEnableMusicLoop();
            }
            this.R = enableMusicLoop;
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity context = (FragmentActivity) activity;
        Intrinsics.checkNotNullParameter(context, "context");
        C739940StZ c739940StZLLJJJ = LLJJJ();
        c739940StZLLJJJ.getClass();
        if (c739940StZLLJJJ.l == null) {
            LifecycleOwner lifecycleOwnerLJIIIZ = c739940StZLLJJJ.n;
            if (lifecycleOwnerLJIIIZ == null) {
                lifecycleOwnerLJIIIZ = C0R66.LJIIIZ(this, context);
            }
            c739940StZLLJJJ.l = LyricEffectViewModel.Companion.LIZ(context, lifecycleOwnerLJIIIZ, this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditLyricStickerScene(ObjectContainer diContainer, Function0<EditLyricStickerViewModel> viewModel) {
        super(diContainer, viewModel);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.D = diContainer;
        this.E = GamoraAlsExtKt.LIZIZ(this, InterfaceC732920SiF.class);
        this.F = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(376));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1015));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1016));
        this.f13858J = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.K = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.L = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1017));
        this.T = "";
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

    /* JADX WARN: Removed duplicated region for block: B:50:0x0207 A[PHI: r9
      0x0207: PHI (r9v1 boolean) = (r9v6 boolean), (r9v0 boolean), (r9v5 boolean) binds: [B:3:0x0017, B:5:0x001d, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void qM(com.ss.android.ugc.effectmanager.effect.model.Effect r25, java.lang.String r26, boolean r27, int r28) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene.qM(com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, boolean, int):void");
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(com.ss.android.ugc.aweme.shortvideo.AVMusic r23, com.ss.android.ugc.effectmanager.effect.model.Effect r24, java.lang.String r25, org.json.JSONArray r26, com.ss.android.ugc.aweme.editSticker.model.StickerMobParams r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene.LLJJJIL(com.ss.android.ugc.aweme.shortvideo.AVMusic, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, org.json.JSONArray, com.ss.android.ugc.aweme.editSticker.model.StickerMobParams):void");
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

    public final void d71(final AVMusic music, final Effect effect, final String str, boolean z, final StickerMobParams stickerMobParams, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(music, "music");
        new C738060SqX().LIZ.storeBoolean("lyric_sticker_hint_set", !z);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(music.getLrcUrl())) {
            CreativeStyleToastFactory.LIZJ(getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1120db));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                jSONObject.put("music_id", music.id);
                jSONObject.put("lrc_url", "");
                TerminalMonitor.monitorStatusRate("aweme_type_download_lyric_rate", 1, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.lyr.edi8", "alyrsti", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        String lrcUrl = music.getLrcUrl();
        Intrinsics.checkNotNullExpressionValue(lrcUrl, "getLrcUrl(...)");
        c1aohLJLJLLL.LJJJJ(lrcUrl, music.getLrcType(), new C1AOI() { // from class: X.0Sqr
            @Override // X.C1AOI
            public final void LIZ(int i, JSONArray jSONArray) throws JSONException {
                if (jSONArray != null && !jSONArray.isNull(0)) {
                    this.LIZ.LLJJJIL(music, effect, str, jSONArray, stickerMobParams);
                    if (i == 2) {
                        long j = jCurrentTimeMillis;
                        AVMusic aVMusic = music;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("duration", System.currentTimeMillis() - j);
                            jSONObject2.put("music_id", aVMusic.id);
                            TerminalMonitor.monitorStatusRate("aweme_type_download_lyric_rate", 0, jSONObject2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.st.lyr.EditLyricStickerScene$addLyricSticker$2", "callback", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                } else if (i == 2) {
                    CreativeStyleToastFactory.LIZJ(this.LIZ.getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1120db));
                    long j2 = jCurrentTimeMillis;
                    AVMusic aVMusic2 = music;
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("duration", System.currentTimeMillis() - j2);
                        jSONObject3.put("music_id", aVMusic2.id);
                        TerminalMonitor.monitorStatusRate("aweme_type_download_lyric_rate", 1, jSONObject3);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.ga.ed.st.lyr.EditLyricStickerScene$addLyricSticker$2", "callback", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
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
