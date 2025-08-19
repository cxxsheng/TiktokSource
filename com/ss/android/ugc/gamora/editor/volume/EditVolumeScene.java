package com.ss.android.ugc.gamora.editor.volume;

import X.C0GX3;
import X.C0R1K;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680400Qfj;
import X.C693630R2o;
import X.C729370ScW;
import X.C732210Sh6;
import X.InterfaceC674140QPp;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC730710Seg;
import X.InterfaceC732270ShC;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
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
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.music.EditMusicState;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.volume.EditVolumeScene;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class EditVolumeScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final EditVolumeViewModel b;
    public final C680150QfK c;
    public EditMusicViewModel d;
    public ViewGroup e;
    public C732210Sh6 f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;
    public final C680160QfL j;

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

    public final VideoPublishEditModel LLJJIJIIJIL() {
        return (VideoPublishEditModel) this.c.getValue(this, k[0]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditVolumeScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditVolumeScene.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LLJJIJIL() {
        boolean z;
        boolean z2;
        boolean z3;
        C732210Sh6 c732210Sh6 = this.f;
        C732210Sh6 c732210Sh62 = null;
        if (c732210Sh6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh6 = null;
        }
        float f = 100;
        c732210Sh6.LJI = (int) (LLJJIJIIJIL().musicVolume * f);
        C732210Sh6 c732210Sh63 = this.f;
        if (c732210Sh63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh63 = null;
        }
        c732210Sh63.LJII = ((int) (LLJJIJIIJIL().voiceVolume * f)) * 100;
        C732210Sh6 c732210Sh64 = this.f;
        if (c732210Sh64 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh64 = null;
        }
        float f2 = LLJJIJIIJIL().voiceVolume;
        c732210Sh64.getClass();
        int iLIZIZ = C729370ScW.LIZIZ(f2);
        if (c732210Sh64.LJIIIZ) {
            c732210Sh64.LIZIZ.setProgress(iLIZIZ);
        }
        C732210Sh6 c732210Sh65 = this.f;
        if (c732210Sh65 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh65 = null;
        }
        float f3 = LLJJIJIIJIL().musicVolume;
        c732210Sh65.getClass();
        int iLIZIZ2 = C729370ScW.LIZIZ(f3);
        c732210Sh65.LJIIIIZZ = iLIZIZ2;
        if (c732210Sh65.LJIIIZ) {
            c732210Sh65.LIZJ.setProgress(iLIZIZ2);
        }
        if ((LLJJIJIIJIL().isFastImport() || LLJJIJIIJIL().isCutSameVideoType() || LLJJIJIIJIL().hasOriginalSound() || LLJJIJIIJIL().isDuetUploadVideo()) && !LLJJIJIIJIL().isMuted) {
            C732210Sh6 c732210Sh66 = this.f;
            if (c732210Sh66 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
                c732210Sh66 = null;
            }
            if (LLJJIJIIJIL().getMusicPath() != null) {
                z = true;
            } else {
                z = false;
            }
            c732210Sh66.LIZ(z);
            c732210Sh66.LIZIZ(this.g);
        } else if (LLJJIJIIJIL().getEditMusicModel().getUseMusicBeforeEdit()) {
            C732210Sh6 c732210Sh67 = this.f;
            if (c732210Sh67 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
                c732210Sh67 = null;
            }
            if (LLJJIJIIJIL().getMusicPath() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            c732210Sh67.LIZ(z3);
            c732210Sh67.LIZIZ(false);
        } else if (VideoPublishEditModelExt.LJJIIZI(LLJJIJIIJIL())) {
            C732210Sh6 c732210Sh68 = this.f;
            if (c732210Sh68 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
                c732210Sh68 = null;
            }
            if (LLJJIJIIJIL().getMusicPath() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            c732210Sh68.LIZ(z2);
            c732210Sh68.LIZIZ(false);
        } else {
            C732210Sh6 c732210Sh69 = this.f;
            if (c732210Sh69 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
                c732210Sh69 = null;
            }
            c732210Sh69.LIZ(true);
            c732210Sh69.LIZIZ(false);
        }
        C732210Sh6 c732210Sh610 = this.f;
        if (c732210Sh610 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
        } else {
            c732210Sh62 = c732210Sh610;
        }
        c732210Sh62.LIZLLL(true);
        ((InterfaceC716520Rwt) this.h.getValue()).tc(false, false, false);
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.j.getValue(this, k[1]);
        if (editSlideSlipBottomStickerApi != null) {
            editSlideSlipBottomStickerApi.LLJJ(false);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        String string;
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(EditMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.d = (EditMusicViewModel) jediViewModelLIZ;
        LLJJIJIIJIL();
        int i = 0;
        this.f = new C732210Sh6(0);
        EditMusicViewModel editMusicViewModel = null;
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            c0gx3 = (C0GX3) activity2;
        } else {
            c0gx3 = null;
        }
        C732210Sh6 c732210Sh6 = this.f;
        if (c732210Sh6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh6 = null;
        }
        Intrinsics.checkNotNull(getActivity(), "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c732210Sh6.LJIIL = c0gx3;
        C732210Sh6 c732210Sh62 = this.f;
        if (c732210Sh62 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh62 = null;
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeLayout");
            viewGroup = null;
        }
        c732210Sh62.LIZ = viewGroup;
        C732210Sh6 c732210Sh63 = this.f;
        if (c732210Sh63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh63 = null;
        }
        boolean z = LLJJIJIIJIL().isMuted;
        c732210Sh63.getClass();
        if (!z) {
            i = 100;
        }
        c732210Sh63.LJII = i;
        C732210Sh6 c732210Sh64 = this.f;
        if (c732210Sh64 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh64 = null;
        }
        c732210Sh64.LIZJ();
        C732210Sh6 c732210Sh65 = this.f;
        if (c732210Sh65 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh65 = null;
        }
        c732210Sh65.LJIIJ = new InterfaceC732270ShC() { // from class: X.0Sh4
            @Override // X.InterfaceC732270ShC
            public final void LIZ(float f) {
                if ((this.LIZ.LLJJIJIIJIL().isFastImport() || this.LIZ.LLJJIJIIJIL().isCutSameVideoType() || this.LIZ.LLJJIJIIJIL().hasOriginalSound()) && !this.LIZ.LLJJIJIIJIL().isMuted) {
                    if (this.LIZ.LLJJIJIIJIL().getMusicPath() != null) {
                        InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) this.LIZ.h.getValue();
                        VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic(f);
                        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
                        interfaceC716520Rwt.XL0(vEVolumeChangeOpOfMusic);
                    }
                } else {
                    InterfaceC716520Rwt interfaceC716520Rwt2 = (InterfaceC716520Rwt) this.LIZ.h.getValue();
                    VEVolumeChangeOp vEVolumeChangeOpOfMusic2 = VEVolumeChangeOp.ofMusic(f);
                    Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic2, "ofMusic(...)");
                    interfaceC716520Rwt2.XL0(vEVolumeChangeOpOfMusic2);
                }
                this.LIZ.LLJJIJIIJIL().musicVolume = f;
                this.LIZ.b.As0((int) (f * 100), true);
            }

            @Override // X.InterfaceC732270ShC
            public final void LJJIIJZLJL(float f, boolean z2) {
                int smartVideoType;
                InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) this.LIZ.h.getValue();
                VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(f);
                Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
                interfaceC716520Rwt.XL0(vEVolumeChangeOpOfVoice);
                if (z2 && ((smartVideoType = this.LIZ.LLJJIJIIJIL().getSmartVideoType()) == 0 || smartVideoType == 2)) {
                    EditMusicViewModel editMusicViewModel2 = this.LIZ.d;
                    if (editMusicViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                        editMusicViewModel2 = null;
                    }
                    editMusicViewModel2.b = f;
                }
                this.LIZ.LLJJIJIIJIL().voiceVolume = f;
            }
        };
        C732210Sh6 c732210Sh66 = this.f;
        if (c732210Sh66 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
            c732210Sh66 = null;
        }
        c732210Sh66.LJIIJJI = new InterfaceC674140QPp() { // from class: X.0Sh7
            @Override // X.InterfaceC674140QPp
            public final void LJJJJIZL() {
                EditVolumeScene editVolumeScene = this.LIZ;
                EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) editVolumeScene.j.getValue(editVolumeScene, EditVolumeScene.k[1]);
                if (editSlideSlipBottomStickerApi != null) {
                    editSlideSlipBottomStickerApi.LLJJ(true);
                }
                C732210Sh6 c732210Sh67 = this.LIZ.f;
                if (c732210Sh67 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeHelper");
                    c732210Sh67 = null;
                }
                c732210Sh67.LIZLLL(false);
                ((InterfaceC716520Rwt) this.LIZ.h.getValue()).tc(true, false, true);
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.LIZ.i.getValue();
                if (interfaceC730710Seg != null) {
                    interfaceC730710Seg.bp0(true);
                }
            }
        };
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.volume.EditVolumeScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditVolumeState) obj).getMusicTitle();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 177));
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.volume.EditVolumeScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditVolumeState) obj).getVoiceTitle();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 178));
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.volume.EditVolumeScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditVolumeState) obj).getMusicVolume();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 179));
        EditVolumeViewModel editVolumeViewModel = this.b;
        String string2 = getString(R.string.__res_0x7f11017f);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        editVolumeViewModel.getClass();
        editVolumeViewModel.setState(new ALambdaS68S1000000_17(string2, 16));
        EditVolumeViewModel editVolumeViewModel2 = this.b;
        if (LLJJIJIIJIL().isReaction()) {
            string = getString(R.string.__res_0x7f117352);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = getString(R.string.__res_0x7f115677);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        editVolumeViewModel2.getClass();
        editVolumeViewModel2.setState(new ALambdaS68S1000000_17(string, 17));
        LLJJIJIL();
        EditMusicViewModel editMusicViewModel2 = this.d;
        if (editMusicViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
        } else {
            editMusicViewModel = editMusicViewModel2;
        }
        selectNonNullSubscribe(editMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.volume.EditVolumeScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getEnableChangeVoice();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 180));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public EditVolumeScene(ObjectContainer diContainer, EditVolumeViewModel mVolumeViewModel) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(mVolumeViewModel, "mVolumeViewModel");
        this.a = diContainer;
        this.b = mVolumeViewModel;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.g = true;
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.i = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.j = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pes);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
