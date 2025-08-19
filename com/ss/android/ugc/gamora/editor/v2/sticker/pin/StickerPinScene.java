package com.ss.android.ugc.gamora.editor.v2.sticker.pin;

import X.C040V;
import X.C0R1K;
import X.C0SWY;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C706770RhA;
import X.C733310Sis;
import X.C733480Sj9;
import X.C736090SnM;
import X.C736120SnP;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733950Sju;
import X.InterfaceC735400SmF;
import X.InterfaceC736130SnQ;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS54S0100000_17;
import Y.ACallableS404S0100000_17;
import Y.AContinuationS92S1100000_17;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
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
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinViewModel;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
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
public final class StickerPinScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] E;
    public C736090SnM A;
    public C736120SnP B;
    public C733480Sj9 C;
    public final Function1<RectF, RectF> D;
    public final ObjectContainer a;
    public View b;
    public TextView c;
    public TextView d;
    public SeekBar e;
    public ViewGroup f;
    public int g;
    public View h;
    public View i;
    public View j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public Button f13943m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13944t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public volatile boolean z;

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

    public final InterfaceC732900SiD LLJJIJIL() {
        return (InterfaceC732900SiD) this.o.getValue(this, E[1]);
    }

    public final C733310Sis LLJJJ() {
        return (C733310Sis) this.q.getValue();
    }

    public final IPreviewApiDelegate LLJJL() {
        return (IPreviewApiDelegate) this.n.getValue(this, E[0]);
    }

    public final C736120SnP LLJLLIL() {
        C736120SnP c736120SnP = this.B;
        if (c736120SnP != null) {
            return c736120SnP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiActions");
        return null;
    }

    public final StickerPinViewModel LLJLLL() {
        return (StickerPinViewModel) this.s.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final int LLJJJIL() {
        return (C706770RhA.LIZJ(SceneExtensionsKt.LJ(this)) - this.g) - C706770RhA.LJFF(SceneExtensionsKt.LJ(this));
    }

    public final InterfaceC733950Sju LLJLIL() {
        return ((InterfaceC732660Shp) this.u.getValue()).M6(LLJLLIL().LIZ.invoke());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerPinScene.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerPinScene.class, "editor", "getEditor()Lcom/ss/android/ugc/aweme/sticker/delegate/IASVEEditorDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerPinScene.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LLJJIJIIJIL() {
        LLJJIJIL().LJIIJJI(LLJLLIL().LIZ.invoke(), true);
        LLJJIJIL().LIZ(100);
        LLJZIJLIL(false);
        StickerPinViewModel stickerPinViewModelLLJLLL = LLJLLL();
        stickerPinViewModelLLJLLL.getClass();
        stickerPinViewModelLLJLLL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(355));
        stickerPinViewModelLLJLLL.setState(AFLambdaS373S0000000_17.get$arr$(356));
        ((InterfaceC735400SmF) this.w.getValue()).fY();
    }

    public final void LLJZIJLIL(boolean z) {
        InterfaceC736130SnQ interfaceC736130SnQBd = LLJJL().Bd();
        if (interfaceC736130SnQBd != null) {
            interfaceC736130SnQBd.LIZ(false);
        }
        if (this.z) {
            this.z = false;
        }
        LLJJL().xd("StickerPinScene", !z, true);
        ((EditStickerGestureInterceptorApi) this.x.getValue()).ty(true, EditStickerGestureInterceptorApi.GestureEventType.END, "StickerPinScene");
        View view = this.b;
        Intrinsics.checkNotNull(view);
        int i = this.g;
        View view2 = this.b;
        Intrinsics.checkNotNull(view2);
        C040V.LIZIZ(view, false, i, view2, new ALambdaS848S0100000_17(this, 1262));
        LLJJL().zd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061be3), C706770RhA.LJIILIIL(SceneExtensionsKt.LJ(this)), this.g + 16, LLJJJIL(), AVScreenAdaptPresenter.LIZ.LIZLLL(), z);
        LLJJL().Kd(IPreviewApiDelegate.GestureStatus.NORMAL);
    }

    public final void LLL(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup viewGroup = this.f;
        int i5 = 8;
        if (viewGroup != null) {
            if (z) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            viewGroup.setVisibility(i4);
        }
        View view = this.h;
        if (view != null) {
            if (z) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            view.setVisibility(i3);
        }
        View view2 = this.i;
        if (view2 != null) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            view2.setVisibility(i2);
        }
        View view3 = this.j;
        if (view3 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view3.setVisibility(i);
        }
        View view4 = this.k;
        if (view4 != null) {
            if (z) {
                i5 = 0;
            }
            view4.setVisibility(i5);
        }
    }

    public StickerPinScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.n = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC732900SiD.class);
        this.p = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1264));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1261));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StickerPinViewModel.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 50));
        this.f13944t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1260));
        this.u = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1258));
        this.w = GamoraAlsExtKt.LIZ(this, InterfaceC735400SmF.class);
        this.x = GamoraAlsExtKt.LIZ(this, EditStickerGestureInterceptorApi.class);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1259));
        this.D = new ALambdaS901S0100000_17(this, 941);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdq);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdo);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdv);
        this.e = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tds);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdt);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdn);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdl);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_t);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_p);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_r);
        this.f13943m = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_q);
        Typeface typefaceLIZ = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
        if (typefaceLIZ == null) {
            typefaceLIZ = Typeface.defaultFromStyle(1);
        }
        TextView textView = this.d;
        Intrinsics.checkNotNull(textView);
        textView.setTypeface(typefaceLIZ);
        TextView textView2 = this.c;
        Intrinsics.checkNotNull(textView2);
        textView2.setTypeface(typefaceLIZ);
        TextView textView3 = this.c;
        Intrinsics.checkNotNull(textView3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(this, 613));
        TextView textView4 = this.d;
        Intrinsics.checkNotNull(textView4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS54S0100000_17(this, 76));
        SeekBar seekBar = this.e;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0SnN
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar2) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar2) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                    if (z) {
                        StickerPinScene stickerPinScene = this.a;
                        stickerPinScene.LLJJIJIL().LJLZ((int) ((stickerPinScene.LLJJIJIL().LJJLIIIJ(stickerPinScene.LLJLLIL().LIZ.invoke()) * i) / 100.0f), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, stickerPinScene.LLJLLIL().LIZ.invoke());
                    }
                }
            });
        }
        LLJJJ().LJII = new C0SWY() { // from class: X.0SnL
            @Override // X.C0SWY
            public final void LIZ(C0SVY c0svy) {
            }

            @Override // X.C0SWY
            public final void onError() {
                C733310Sis c733310SisLLJJJ = this.LIZ.LLJJJ();
                c733310SisLLJJJ.getClass();
                C733310Sis.LIZ(new ALambdaS848S0100000_17(c733310SisLLJJJ, 1254));
                this.LIZ.LLJJL().xd("StickerPinScene", true, true);
                StickerPinViewModel stickerPinViewModelLLJLLL = this.LIZ.LLJLLL();
                stickerPinViewModelLLJLLL.getClass();
                stickerPinViewModelLLJLLL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(355));
                stickerPinViewModelLLJLLL.setState(AFLambdaS373S0000000_17.get$arr$(356));
            }

            @Override // X.C0SWY
            public final void LIZJ() {
                StickerPinScene stickerPinScene = this.LIZ;
                stickerPinScene.LLJZIJLIL(true);
                stickerPinScene.LLJLIL().LJJJLIIL();
                C733480Sj9 c733480Sj9 = stickerPinScene.C;
                if (c733480Sj9 != null && c733480Sj9.LJJIIZI() == 0) {
                    c733480Sj9.LLI(stickerPinScene.LLJJIJIL().LJJLIIIJ(stickerPinScene.LLJLLIL().LIZ.invoke()));
                }
                C733310Sis c733310SisLLJJJ = stickerPinScene.LLJJJ();
                SceneExtensionsKt.LJ(stickerPinScene);
                c733310SisLLJJJ.getClass();
                C733310Sis.LIZ(new ALambdaS848S0100000_17(c733310SisLLJJJ, 1255));
                final C733310Sis c733310SisLLJJJ2 = stickerPinScene.LLJJJ();
                final String pinCacheDir = ((EditInfoStickerConfigure) stickerPinScene.v.getValue()).LJI;
                Function2<? super String[], ? super InterfaceC744660T2v, Unit> fetchRequest = ((EditInfoStickerConfigure) stickerPinScene.v.getValue()).LJIILJJIL;
                c733310SisLLJJJ2.getClass();
                Intrinsics.checkNotNullParameter(pinCacheDir, "pinCacheDir");
                Intrinsics.checkNotNullParameter(fetchRequest, "fetchRequest");
                fetchRequest.invoke(new String[]{"objectTracking"}, new InterfaceC744660T2v() { // from class: X.0Siu
                    @Override // X.InterfaceC744660T2v
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C0SWY c0swy = c733310SisLLJJJ2.LJII;
                        if (c0swy != null) {
                            c0swy.onError();
                        }
                    }

                    @Override // X.InterfaceC744660T2v
                    public final void onSuccess(String[] requirements) {
                        Intrinsics.checkNotNullParameter(requirements, "requirements");
                        Task.call(new ACallableS404S0100000_17(c733310SisLLJJJ2, 20), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS92S1100000_17(c733310SisLLJJJ2, pinCacheDir, 3), Task.BACKGROUND_EXECUTOR);
                    }
                });
            }

            @Override // X.C0SWY
            public final void LIZIZ(C733480Sj9 c733480Sj9) {
                C733310Sis c733310SisLLJJJ = this.LIZ.LLJJJ();
                c733310SisLLJJJ.getClass();
                C733310Sis.LIZ(new ALambdaS848S0100000_17(c733310SisLLJJJ, 1254));
                this.LIZ.LLJJL().xd("StickerPinScene", true, true);
                StickerPinScene stickerPinScene = this.LIZ;
                if (c733480Sj9 != null) {
                    stickerPinScene.LLJJIJIL().LJJIJIIJI(c733480Sj9.LJJJLZIJ(), c733480Sj9.LJJIIZI(), c733480Sj9.L.LIZIZ.getStickerUuid(), c733480Sj9.j);
                } else {
                    stickerPinScene.getClass();
                }
                StickerPinViewModel stickerPinViewModelLLJLLL = this.LIZ.LLJLLL();
                stickerPinViewModelLLJLLL.getClass();
                stickerPinViewModelLLJLLL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(355));
                stickerPinViewModelLLJLLL.setState(AFLambdaS373S0000000_17.get$arr$(356));
            }
        };
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPinState) obj).getInfoSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 162));
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPinState) obj).getRegisterGestureInterceptor();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 163));
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPinState) obj).getUnregisterGestureInterceptor();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 164));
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d208b, container, false);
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
