package com.ss.android.ugc.gamora.editor.cutsame.scene;

import X.C0GR3;
import X.C0GX3;
import X.C0R1K;
import X.C0R63;
import X.C0S9C;
import X.C0SH0;
import X.C0SH3;
import X.C0TQA;
import X.C1097540eYf;
import X.C1377880lqp;
import X.C1378090lrA;
import X.C1378500lrp;
import X.C1378510lrq;
import X.C1378530lrs;
import X.C427620Giz;
import X.C513440Jy7;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C701690RXo;
import X.C720990S9u;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC720390S7m;
import X.InterfaceC730710Seg;
import Y.AObjectS155S0100000_17;
import Y.AObjectS156S0100000_18;
import Y.AObjectS166S0100000_29;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import cn.everphoto.template_panel.fragment.CutSameRootFragment;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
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
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.gamora.editor.cutsame.helper.CutSameMobHelper;
import com.ss.android.ugc.gamora.editor.cutsame.helper.CutSameMonitorHelper;
import com.ss.android.ugc.gamora.editor.cutsame.viewModel.CutSameShowState;
import com.ss.android.ugc.gamora.editor.cutsame.viewModel.CutSameShowViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import dmt.av.video.VEPreviewMusicParams;
import io.reactivex.disposables.Disposable;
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
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes24.dex */
public final class CutSameRootScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public final CutSameShowViewModel b;
    public CutSameRootFragment c;
    public C1378530lrs d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13818m;
    public final C0S9C n;
    public boolean o;
    public boolean p;
    public C0GX3 q;
    public C0TQA r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public C1378500lrp f13819t;
    public boolean u;
    public C1378500lrp v;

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

    public final InterfaceC716520Rwt LLJJIJIIJIL() {
        return (InterfaceC716520Rwt) this.k.getValue();
    }

    public final EditToolbarViewModel LLJJIJIL() {
        return (EditToolbarViewModel) this.h.getValue();
    }

    public final VideoPublishEditModel LLJJJ() {
        return (VideoPublishEditModel) this.l.getValue(this, w[0]);
    }

    public final CutSameMaterialViewModel LLJJJIL() {
        return (CutSameMaterialViewModel) this.g.getValue();
    }

    public final C1377880lqp LLJJL() {
        return (C1377880lqp) this.e.getValue();
    }

    public final CutSameTemplateViewModel LLJLIL() {
        return (CutSameTemplateViewModel) this.f.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CutSameRootScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CutSameRootScene.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x026a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLLIL(int r13) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cutsame.scene.CutSameRootScene.LLJLLIL(int):void");
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [X.0lrs] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        boolean z;
        super.onActivityCreated(bundle);
        if (LLJJL().Zk1().LJIILL && !LLJJJ().fromDraft()) {
            C427620Giz.LIZ();
        }
        VideoPublishEditModel videoPublishEditModelLLJJJ = LLJJJ();
        if (videoPublishEditModelLLJJJ.getSmartVideoType() == -1) {
            z = true;
        } else {
            z = false;
        }
        C0GX3 c0gx3 = null;
        if (z) {
            this.r = new C0TQA(videoPublishEditModelLLJJJ.mWorkspace, videoPublishEditModelLLJJJ.getVideoEditorType(), videoPublishEditModelLLJJJ.uploadMiscInfoStruct, videoPublishEditModelLLJJJ.getPreviewInfo(), videoPublishEditModelLLJJJ.getEditImportModel().getVideoCount(), videoPublishEditModelLLJJJ.getEditImportModel().getPhotoCount());
        }
        Intent intent = new Intent();
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        shortVideoContext.f12357Y = LLJJJ().getEditReportModel();
        shortVideoContext.LJJJJZI(LLJJJ().getEditContextModel().getCreationId());
        shortVideoContext.x2 = LLJJJ().getEditContextModel().getShootMode();
        shortVideoContext.F5 = LLJJJ().getSmartVideoModel().dataSnapshot();
        cameraComponentModel.I = shortVideoContext.F;
        intent.putExtra("key_short_video_context", shortVideoContext);
        intent.putExtra("key_choose_scene", 5);
        intent.putExtra("mv_enter_method", "change_content");
        intent.putExtra("key_album_support_live_photo", false);
        intent.putExtra("key_album_add_live_photo_tab", false);
        CutSameMobHelper cutSameMobHelper = new CutSameMobHelper(LLJJJ(), new ALambdaS860S0100000_29(this, 1182));
        C1377880lqp c1377880lqpLLJJL = LLJJL();
        C1378090lrA c1378090lrA = new C1378090lrA();
        c1377880lqpLLJJL.getClass();
        c1377880lqpLLJJL.c = c1378090lrA;
        LLJJL().d = cutSameMobHelper;
        LLJLIL().l = cutSameMobHelper;
        CutSameTemplateViewModel cutSameTemplateViewModelLLJLIL = LLJLIL();
        C1097540eYf c1097540eYf = new C1097540eYf();
        cutSameTemplateViewModelLLJLIL.getClass();
        cutSameTemplateViewModelLLJLIL.b = c1097540eYf;
        LLJJJIL().e = cutSameMobHelper;
        CutSameMaterialViewModel cutSameMaterialViewModelLLJJJIL = LLJJJIL();
        cutSameMaterialViewModelLLJJJIL.getClass();
        cutSameMaterialViewModelLLJJJIL.b = intent;
        CutSameRootFragment cutSameRootFragment = new CutSameRootFragment();
        ViewModelProvider viewModelProvider = C0R63.LIZLLL(this, SceneExtensionsKt.LJ(this), null);
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        cutSameRootFragment.f5116m = viewModelProvider;
        this.c = cutSameRootFragment;
        FragmentTransaction fragmentTransactionBeginTransaction = SceneExtensionsKt.LJ(this).getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        CutSameRootFragment cutSameRootFragment2 = this.c;
        if (cutSameRootFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFragment");
            cutSameRootFragment2 = null;
        }
        fragmentTransactionBeginTransaction.replace(R.id.whz, cutSameRootFragment2, "CutSameRootFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        LLJLIL().c = new C1378510lrq();
        LLJLIL().f5123m = new CutSameMonitorHelper(LLJJJ());
        this.d = new C0GR3() { // from class: X.0lrs
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    CutSameRootFragment cutSameRootFragment3 = this.a.c;
                    if (cutSameRootFragment3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootFragment");
                        cutSameRootFragment3 = null;
                    }
                    cutSameRootFragment3.onBackPressed();
                    return true;
                }
                return false;
            }
        };
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof C0GX3) {
            c0gx3 = (C0GX3) activity;
        }
        this.q = c0gx3;
        this.b.a.observe(this, new C513440Jy7(new ALambdaS909S0100000_25(this, 267)));
        selectNonNullSubscribe(this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.cutsame.scene.CutSameRootScene$initObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutSameShowState) obj).getHotMusic();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 72));
        LLJLIL().R.observe(this, new AObjectS166S0100000_29(this, 241));
        LLJJL().r.observe(this, new AObjectS166S0100000_29(this, 242));
        LLJJL().B.observe(this, new AObjectS166S0100000_29(this, 243));
        LLJJL().z.observe(this, new AObjectS156S0100000_18(this, 67));
        LLJLIL().P.observe(this, new AObjectS155S0100000_17(this, 107));
        LLJLIL().H.observe(this, new AObjectS166S0100000_29(this, 244));
        LLJLIL().f5121J.observe(this, new C513440Jy7(new ALambdaS913S0100000_29(this, 1140)));
        LLJLIL().L.observe(this, new AObjectS166S0100000_29(this, 238));
        LLJLIL().S.observe(this, new AObjectS156S0100000_18(this, 66));
        LLJLIL().U.observe(this, new C513440Jy7(AFLambdaS387S0000000_29.get$arr$(419)));
        LLJLIL().W.observe(this, new C513440Jy7(new ALambdaS913S0100000_29(this, 1141)));
        LLJJJIL().p.observe(this, new AObjectS166S0100000_29(this, 239));
        LLJJIJIIJIL().e5().observe(this, new AObjectS166S0100000_29(this, ReportExperiment.MASK_REPORT));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public CutSameRootScene(ObjectContainer diContainer, CutSameShowViewModel cutSameShowViewModel) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(cutSameShowViewModel, "cutSameShowViewModel");
        this.a = diContainer;
        this.b = cutSameShowViewModel;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1135));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1136));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1134));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS541S0200000_16((Scene) this, this, 118));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS541S0200000_16((Scene) this, this, 119));
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.k = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.l = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f13818m = GamoraAlsExtKt.LIZ(this, InterfaceC720390S7m.class);
        C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.n = new C0S9C();
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS542S0200000_17(this, this, 106));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ad9, container, false);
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

    public final void LLJLLL(final AVMusic aVMusic, final int i, final C1378500lrp c1378500lrp) {
        float f;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        float f2;
        int i5;
        boolean z3;
        boolean z4 = true;
        if (aVMusic == null) {
            C701690RXo.LJ().LJI(null, false);
            InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.j.getValue();
            if (interfaceC716750RxG != null) {
                interfaceC716750RxG.RT0(null);
            }
            VEPreviewMusicParams vEPreviewMusicParams = new VEPreviewMusicParams();
            vEPreviewMusicParams.a = null;
            vEPreviewMusicParams.b = 0;
            vEPreviewMusicParams.f = null;
            vEPreviewMusicParams.c = 0;
            vEPreviewMusicParams.d = 0;
            vEPreviewMusicParams.j = 0.0f;
            vEPreviewMusicParams.p = 0;
            LLJJIJIIJIL().fG0(vEPreviewMusicParams);
            LLJJJ().setMusicPath(null);
            LLJJJ().musicId = null;
            LLJJJ().mMusicStart = 0;
            LLJJJ().getEditMusicModel().setEnableMusicLoop(true);
            return;
        }
        C701690RXo.LJ().LJI(aVMusic, false);
        InterfaceC716750RxG interfaceC716750RxG2 = (InterfaceC716750RxG) this.j.getValue();
        if (interfaceC716750RxG2 != null) {
            interfaceC716750RxG2.RT0(aVMusic);
        }
        VEPreviewMusicParams vEPreviewMusicParams2 = new VEPreviewMusicParams();
        vEPreviewMusicParams2.a = aVMusic.path;
        vEPreviewMusicParams2.b = 0;
        int i6 = aVMusic.duration;
        vEPreviewMusicParams2.c = i6;
        vEPreviewMusicParams2.d = i6;
        float f3 = 1.0f;
        if (c1378500lrp != null) {
            f = c1378500lrp.LJ;
        } else {
            f = 1.0f;
        }
        vEPreviewMusicParams2.e = f;
        vEPreviewMusicParams2.f = aVMusic.getMusicId();
        vEPreviewMusicParams2.j = aVMusic.getPreviewStartTime();
        if (c1378500lrp != null) {
            z = c1378500lrp.LJII;
        } else {
            z = true;
        }
        vEPreviewMusicParams2.o = z;
        vEPreviewMusicParams2.p = LLJJJ().getRecordBgmDelay();
        LLJJIJIIJIL().fG0(vEPreviewMusicParams2);
        LLJJJ().musicId = aVMusic.getMusicId();
        LLJJJ().setMusicPath(aVMusic.path);
        VideoPublishEditModel videoPublishEditModelLLJJJ = LLJJJ();
        if (c1378500lrp != null) {
            i2 = c1378500lrp.LIZIZ;
        } else {
            i2 = 0;
        }
        videoPublishEditModelLLJJJ.mMusicStart = i2;
        EditMusicModel editMusicModel = LLJJJ().getEditMusicModel();
        if (c1378500lrp != null) {
            z2 = c1378500lrp.LJIIIIZZ;
        } else {
            z2 = false;
        }
        editMusicModel.setRecommendClip(z2);
        EditMusicModel editMusicModel2 = LLJJJ().getEditMusicModel();
        if (c1378500lrp != null) {
            z4 = c1378500lrp.LJII;
        }
        editMusicModel2.setEnableMusicLoop(z4);
        VideoPublishEditModel videoPublishEditModelLLJJJ2 = LLJJJ();
        if (c1378500lrp != null) {
            i3 = c1378500lrp.LIZJ;
        } else {
            i3 = aVMusic.duration;
        }
        videoPublishEditModelLLJJJ2.mMusicEnd = i3;
        VideoPublishEditModel videoPublishEditModelLLJJJ3 = LLJJJ();
        if (c1378500lrp != null) {
            i4 = c1378500lrp.LIZLLL;
        } else {
            i4 = aVMusic.duration;
        }
        videoPublishEditModelLLJJJ3.mCurMusicLength = i4;
        VideoPublishEditModel videoPublishEditModelLLJJJ4 = LLJJJ();
        if (c1378500lrp != null) {
            f2 = c1378500lrp.LJ;
        } else {
            f2 = 1.0f;
        }
        videoPublishEditModelLLJJJ4.musicVolume = f2;
        VideoPublishEditModel videoPublishEditModelLLJJJ5 = LLJJJ();
        if (c1378500lrp != null) {
            f3 = c1378500lrp.LJFF;
        }
        videoPublishEditModelLLJJJ5.voiceVolume = f3;
        if (aVMusic.getMusicWaveData() != null) {
            AVMusicWaveBean aVMusicWaveBeanLIZ = C0SH0.LIZ(aVMusic);
            InterfaceC720390S7m interfaceC720390S7m = (InterfaceC720390S7m) this.f13818m.getValue();
            if (c1378500lrp != null) {
                i5 = c1378500lrp.LIZIZ;
                z3 = c1378500lrp.LJII;
            } else {
                i5 = 0;
                z3 = false;
            }
            interfaceC720390S7m.oA0(new C720990S9u(aVMusicWaveBeanLIZ, aVMusic, i5, i, z3, false, null, null, 224));
            return;
        }
        if (aVMusic.path == null) {
            return;
        }
        C0SH0.LIZLLL(aVMusic.path, new C0SH3() { // from class: X.0T3O
            @Override // X.C0SH3
            public final void LIZ(AVMusicWaveBean aVMusicWaveBean) {
                int i7;
                boolean z5;
                InterfaceC720390S7m interfaceC720390S7m2 = (InterfaceC720390S7m) this.LIZ.f13818m.getValue();
                AVMusic aVMusic2 = aVMusic;
                C1378500lrp c1378500lrp2 = c1378500lrp;
                if (c1378500lrp2 != null) {
                    i7 = c1378500lrp2.LIZIZ;
                } else {
                    i7 = 0;
                }
                int i8 = i;
                if (c1378500lrp2 != null) {
                    z5 = c1378500lrp2.LJII;
                } else {
                    z5 = false;
                }
                interfaceC720390S7m2.oA0(new C720990S9u(aVMusicWaveBean, aVMusic2, i7, i8, z5, false, null, null, 224));
            }
        });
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
