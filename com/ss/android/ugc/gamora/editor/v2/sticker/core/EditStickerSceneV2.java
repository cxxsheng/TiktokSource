package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.AbstractC2274651Dts;
import X.C01ZR;
import X.C0GW1;
import X.C0R1K;
import X.C0R66;
import X.C0RMJ;
import X.C0S4R;
import X.C0SH6;
import X.C0SZ2;
import X.C0SZ4;
import X.C0T35;
import X.C1FJO;
import X.C2269431DlS;
import X.C2274291DtI;
import X.C693630R2o;
import X.C727540SYz;
import X.C731290Sfc;
import X.C732620Shl;
import X.C732630Shm;
import X.C732860Si9;
import X.C733480Sj9;
import X.C737340SpN;
import X.C737370SpQ;
import X.C743850Szs;
import X.InterfaceC680210QfQ;
import X.InterfaceC718580S0n;
import X.InterfaceC718610S0q;
import X.InterfaceC722080SDz;
import X.InterfaceC726790SWc;
import X.InterfaceC727360SYh;
import X.InterfaceC731370Sfk;
import X.InterfaceC731550Sg2;
import X.InterfaceC731620Sg9;
import X.InterfaceC732660Shp;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734440Skh;
import X.InterfaceC736910Sog;
import X.InterfaceC737250SpE;
import X.InterfaceC737470Spa;
import X.InterfaceC737570Spk;
import X.InterfaceC737690Spw;
import X.InterfaceC737800Sq7;
import X.InterfaceC737840SqB;
import X.InterfaceC738620SrR;
import X.InterfaceC739120SsF;
import X.InterfaceC739180SsL;
import X.InterfaceC739320SsZ;
import X.InterfaceC739530Ssu;
import X.InterfaceC742370SxU;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.DefaultStickerInnerApiHolder;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.livetag.LiveTagStickerComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.livetag.LiveTagStickerComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagStickerComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.restore.TagStickerRestoreComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.mob.StickerRefactorMobUtils;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.vesdk.VESize;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes10.dex */
public final class EditStickerSceneV2 extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13917J;
    public final Lazy K;
    public final Lazy L;
    public final CompletableJob M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13918O;
    public final CompositeDisposable P;
    public final C732860Si9 a;
    public FrameLayout b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13919m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13920t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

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

    /* renamed from: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$onActivityCreated$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<InterfaceC733950Sju> {
        public AnonymousClass2(Object obj) {
            super(0, obj, InterfaceC732660Shp.class, "stickerService", "stickerService()Lcom/ss/android/ugc/tools/sticker/services/IStickerContainerService;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final InterfaceC733950Sju invoke() {
            return ((InterfaceC732660Shp) this.receiver).Xw0();
        }
    }

    public final EditStickerAdaptApi LLJJIJIL() {
        return (EditStickerAdaptApi) this.D.getValue();
    }

    public final InterfaceC732660Shp LLJJJ() {
        return (InterfaceC732660Shp) this.B.getValue();
    }

    public final InterfaceC732920SiF LLJJJIL() {
        return (InterfaceC732920SiF) this.h.getValue();
    }

    public final C0SH6 LLJJL() {
        return (C0SH6) this.j.getValue();
    }

    public final EditStickerViewModelV2 LLJLIL() {
        return (EditStickerViewModelV2) this.c.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.G.getValue();
    }

    public final void LLJLLIL() {
        if (!this.f13918O) {
            this.f13918O = true;
            C0SH6 c0sh6LLJJL = LLJJL();
            if (c0sh6LLJJL != null) {
                c0sh6LLJJL.wb1();
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        C727540SYz c727540SYz = (C727540SYz) this.L.getValue();
        QmiHandler.removeCallbacks2(c727540SYz.LIZIZ, c727540SYz.LIZJ);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        C727540SYz c727540SYz = (C727540SYz) this.L.getValue();
        c727540SYz.LIZIZ.post(c727540SYz.LIZJ);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        Job.DefaultImpls.cancel$default((Job) this.M, (CancellationException) null, 1, (Object) null);
        DefaultStickerInnerApiHolder defaultStickerInnerApiHolderYk1 = LLJLIL().Yk1();
        defaultStickerInnerApiHolderYk1.LIZIZ.clear();
        defaultStickerInnerApiHolderYk1.LIZLLL.clear();
        this.P.dispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLL() {
        String str;
        C731290Sfc c731290Sfc;
        Pair pair = (Pair) LLJJIJIL().Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        VESize vESizeLJJIIJ = jy().getEditor().LJJIIJ(str);
        if (vESizeLJJIIJ.width > 0 && vESizeLJJIIJ.height > 0) {
            StickerContainer container = LLJJJ().M6(str).getContainer();
            if (container != null) {
                jy().LJFF().LIZIZ(vESizeLJJIIJ.width, vESizeLJJIIJ.height, container);
            }
            ((EditStickerGestureInterceptorApi) this.C.getValue()).nv0(vESizeLJJIIJ.width, vESizeLJJIIJ.height);
        }
    }

    public static void LLJZIJLIL(AlsComponentBuilder alsComponentBuilder) {
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "<this>");
        AttachOption attachOption = AttachOption.LAZY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(TagStickerComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC738620SrR.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC738620SrR.class, TagStickerComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 449));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(TagStickerRestoreComponent.class.getName());
        sb2.append(" api ");
        sb2.append(InterfaceC737470Spa.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC737470Spa.class, TagStickerRestoreComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 450));
    }

    public EditStickerSceneV2(C732860Si9 componentConfig) {
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.a = componentConfig;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditStickerViewModelV2.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 48));
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC734440Skh.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC731550Sg2.class);
        this.f = GamoraAlsExtKt.LIZIZ(this, InterfaceC734140SkD.class);
        this.g = GamoraAlsExtKt.LIZ(this, C0SZ4.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC732920SiF.class);
        this.i = GamoraAlsExtKt.LIZIZ(this, InterfaceC737800Sq7.class);
        this.j = GamoraAlsExtKt.LIZIZ(this, C0SH6.class);
        this.k = GamoraAlsExtKt.LIZIZ(this, InterfaceC739180SsL.class);
        this.l = GamoraAlsExtKt.LIZIZ(this, InterfaceC739120SsF.class);
        this.f13919m = GamoraAlsExtKt.LIZIZ(this, InterfaceC739320SsZ.class);
        this.n = GamoraAlsExtKt.LIZIZ(this, InterfaceC737840SqB.class);
        this.o = GamoraAlsExtKt.LIZIZ(this, FlashMobDefaultRecListApi.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC739530Ssu.class);
        this.q = GamoraAlsExtKt.LIZIZ(this, InterfaceC731620Sg9.class);
        this.r = GamoraAlsExtKt.LIZ(this, InterfaceC727360SYh.class);
        this.s = GamoraAlsExtKt.LIZIZ(this, ADVEditorTextStickerEditorApi.class);
        this.f13920t = GamoraAlsExtKt.LIZIZ(this, ADVEditorTextStickerAbilityApi.class);
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(386));
        this.v = GamoraAlsExtKt.LIZIZ(this, InterfaceC737250SpE.class);
        this.w = GamoraAlsExtKt.LIZIZ(this, InterfaceC731370Sfk.class);
        this.x = GamoraAlsExtKt.LIZIZ(this, InterfaceC718580S0n.class);
        this.y = GamoraAlsExtKt.LIZIZ(this, InterfaceC718610S0q.class);
        this.z = GamoraAlsExtKt.LIZIZ(this, InterfaceC742370SxU.class);
        this.A = GamoraAlsExtKt.LIZIZ(this, InterfaceC736910Sog.class);
        this.B = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.C = GamoraAlsExtKt.LIZ(this, EditStickerGestureInterceptorApi.class);
        this.D = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
        this.E = GamoraAlsExtKt.LIZIZ(this, C0RMJ.class);
        this.F = GamoraAlsExtKt.LIZIZ(this, InterfaceC738620SrR.class);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1068));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1100));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1069));
        this.f13917J = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1067));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(387));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1101));
        this.M = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.N = true;
        this.P = new CompositeDisposable();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        MutableLiveData mutableLiveDataWk;
        Set set;
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ComponentActivity componentActivity = (ComponentActivity) activity2;
        Intrinsics.checkNotNullParameter(componentActivity, "default");
        LyricEffectViewModel.Companion.LIZ((FragmentActivity) activity, C0R66.LJFF(this, componentActivity, true), this);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        c743850Szs.LJIIJJI("EditStickerSceneV2", "registerComponent");
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 899), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 900));
        LLJLIL().Yk1().LIZ(C0RMJ.class, new ALambdaS848S0100000_17(this, 1081));
        EditStickerViewModelV2 editStickerViewModelV2LLJLIL = LLJLIL();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(LLJJJ());
        editStickerViewModelV2LLJLIL.getClass();
        editStickerViewModelV2LLJLIL.i.setValue(anonymousClass2);
        LLJLIL().Yk1().LIZ(InterfaceC726790SWc.class, new ALambdaS848S0100000_17(this, 1091));
        LLJLIL().Yk1().LIZ(InterfaceC722080SDz.class, new ALambdaS848S0100000_17(this, 1092));
        LLJLIL().Yk1().LIZ(EditStickerGestureInterceptorApi.class, new ALambdaS848S0100000_17(this, 1093));
        LLJLIL().Yk1().LIZ(InterfaceC727360SYh.class, new ALambdaS848S0100000_17(this, 1094));
        LLJLIL().Yk1().LIZ(ADVEditorTextStickerEditorApi.class, new ALambdaS848S0100000_17(this, 1095));
        LLJLIL().Yk1().LIZ(ADVEditorTextStickerAbilityApi.class, new ALambdaS848S0100000_17(this, 1096));
        LLJLIL().Yk1().LIZ(InterfaceC737250SpE.class, new ALambdaS848S0100000_17(this, 1097));
        LLJLIL().Yk1().LIZ(C737340SpN.class, new ALambdaS848S0100000_17(this, 1071));
        LLJLIL().Yk1().LIZ(InterfaceC734140SkD.class, new ALambdaS848S0100000_17(this, 1072));
        LLJLIL().Yk1().LIZ(C0SZ4.class, new ALambdaS848S0100000_17(this, 1073));
        LLJLIL().Yk1().LIZ(InterfaceC732920SiF.class, new ALambdaS848S0100000_17(this, 1074));
        LLJLIL().Yk1().LIZ(InterfaceC737800Sq7.class, new ALambdaS848S0100000_17(this, 1075));
        LLJLIL().Yk1().LIZ(C0SH6.class, new ALambdaS848S0100000_17(this, 1076));
        LLJLIL().Yk1().LIZ(InterfaceC739180SsL.class, new ALambdaS848S0100000_17(this, 1077));
        LLJLIL().Yk1().LIZ(InterfaceC739320SsZ.class, new ALambdaS848S0100000_17(this, 1078));
        LLJLIL().Yk1().LIZ(InterfaceC739120SsF.class, new ALambdaS848S0100000_17(this, 1079));
        LLJLIL().Yk1().LIZ(InterfaceC737840SqB.class, new ALambdaS848S0100000_17(this, 1080));
        LLJLIL().Yk1().LIZ(FlashMobDefaultRecListApi.class, new ALambdaS848S0100000_17(this, 1082));
        LLJLIL().Yk1().LIZ(InterfaceC739530Ssu.class, new ALambdaS848S0100000_17(this, 1083));
        LLJLIL().Yk1().LIZ(InterfaceC732660Shp.class, new ALambdaS848S0100000_17(this, 1084));
        EditStickerViewModelV2 editStickerViewModelV2LLJLIL2 = LLJLIL();
        Integer numValueOf = null;
        Object api = getDiContainer().LJII(null, EditStickerGestureInterceptorApi.class);
        editStickerViewModelV2LLJLIL2.getClass();
        Intrinsics.checkNotNullParameter(api, "api");
        editStickerViewModelV2LLJLIL2.j.setValue(api);
        LLJLIL().Yk1().LIZ(InterfaceC738620SrR.class, new ALambdaS848S0100000_17(this, 1085));
        LLJLIL().Yk1().LIZ(InterfaceC731620Sg9.class, new ALambdaS848S0100000_17(this, 1086));
        LLJLIL().Yk1().LIZ(InterfaceC731370Sfk.class, new ALambdaS848S0100000_17(this, 1087));
        LLJLIL().Yk1().LIZ(InterfaceC718610S0q.class, new ALambdaS848S0100000_17(this, 1088));
        LLJLIL().Yk1().LIZ(InterfaceC718580S0n.class, new ALambdaS848S0100000_17(this, 1089));
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("force init sticker restore api! ");
            InterfaceC731620Sg9 interfaceC731620Sg9 = (InterfaceC731620Sg9) getDiContainer().LJIILIIL(null, InterfaceC731620Sg9.class);
            if (interfaceC731620Sg9 != null && (mutableLiveDataWk = interfaceC731620Sg9.wk()) != null && (set = (Set) mutableLiveDataWk.getValue()) != null) {
                numValueOf = Integer.valueOf(set.size());
            }
            sb.append(numValueOf);
            c743850Szs.LJIIJ(StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.v2.st.co.edi28", "oaccr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LLJLIL().Yk1().LIZ(C732860Si9.class, new ALambdaS848S0100000_17(this, 1090));
        subscribeEvent(LLJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerStateV2) obj).getOnInit();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 148));
        subscribeEvent(LLJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerStateV2) obj).getOnStickerChooseEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 149));
        subscribeEvent(LLJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerStateV2) obj).getEnableTimeLineForTemplate();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 150));
        subscribeEvent(LLJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerStateV2) obj).getShowTextSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 151));
        subscribeEvent(LLJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerStateV2) obj).getShowAdvEditorTextSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 146));
        subscribeEvent(LLJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerStateV2) obj).getRestoreSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        LLJLIL().q.observe(this, new AObjectS287S0100000_17(this, 179));
        LLJLIL().n.observe(this, new AObjectS155S0100000_17(this, 188));
        LLJJIJIL().rO0().observe(this, new AObjectS287S0100000_17(this, 180));
        ((C727540SYz) this.L.getValue()).LIZLLL = new C0SZ2() { // from class: X.0SpG
            @Override // X.C0SZ2
            public final void LIZ() {
                InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.LIZ.r.getValue();
                if (((interfaceC727360SYh == null || !interfaceC727360SYh.Uc()) && this.LIZ.N) || this.LIZ.LLJJIJIL().jy().LIZLLL().LJLJJLL()) {
                    this.LIZ.LLJJJ().Xw0().LJIJI();
                }
            }
        };
        StickerContainer stickerContainer = (StickerContainer) findViewById(R.id.u3z);
        if (stickerContainer != null) {
            ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, stickerContainer, 125);
            switch (C732620Shl.LIZ[LLJJIJIL().F41().LIZ.ordinal()]) {
                case 1:
                    aLambdaS542S0200000_17.invoke();
                    break;
                case 2:
                    aLambdaS542S0200000_17.invoke();
                    break;
                case 3:
                case 4:
                    break;
                case 5:
                    aLambdaS542S0200000_17.invoke();
                    break;
                case 6:
                    aLambdaS542S0200000_17.invoke();
                    break;
                case 7:
                    aLambdaS542S0200000_17.invoke();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        MeasureFrameLayout measureFrameLayout = (MeasureFrameLayout) findViewById(R.id.i7r);
        if (measureFrameLayout != null) {
            ALambdaS542S0200000_17 aLambdaS542S0200000_172 = new ALambdaS542S0200000_17(this, measureFrameLayout, 126);
            switch (C732630Shm.LIZ[LLJJIJIL().F41().LIZ.ordinal()]) {
                case 1:
                    aLambdaS542S0200000_172.invoke();
                    break;
                case 2:
                    aLambdaS542S0200000_172.invoke();
                    break;
                case 3:
                case 4:
                    break;
                case 5:
                    aLambdaS542S0200000_172.invoke();
                    break;
                case 6:
                    aLambdaS542S0200000_172.invoke();
                    break;
                case 7:
                    aLambdaS542S0200000_172.invoke();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        C0T35 c0t35LIZIZ = C0T35.LIZIZ();
        Activity activity3 = getActivity();
        jy().LIZLLL().getShortVideoContext().getEditContextModel().getCreationId();
        jy().LIZLLL().getShortVideoContext().getEditReportModel().getShootWay();
        new ALambdaS901S0100000_17(this, 898);
        c0t35LIZIZ.LIZLLL(activity3);
        StickerRefactorMobUtils.LIZ();
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0SpL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DefaultStickerInnerApiHolder defaultStickerInnerApiHolderYk1 = this.a.LLJLIL().Yk1();
                Iterator<Runnable> it = defaultStickerInnerApiHolderYk1.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                defaultStickerInnerApiHolderYk1.LIZLLL.clear();
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((C737340SpN) this.u.getValue()).LIZ((ViewGroup) view);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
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
        int i;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        StickerRefactorMobUtils.LIZ = System.currentTimeMillis();
        if (C0S4R.LIZ()) {
            i = R.layout.__res_0x7f0d2dd3;
        } else {
            i = R.layout.__res_0x7f0d2dd1;
        }
        if (StoryOptimizeSwitch.LIZLLL() && getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLIZ = C1FJO.LIZ(activity, i, container);
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
            }
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.widget.FrameLayout");
            frameLayout = (FrameLayout) viewLIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.b = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return frameLayout;
    }

    public static void LLJLLL(AlsComponentBuilder builder, EditStickerSceneV2 parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        if (z) {
            AttachOption attachOption = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(LiveTagStickerComponentV2.class.getName());
            sb.append(" api ");
            sb.append(InterfaceC737570Spk.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            builder.LIZ.LIZ(null, attachOption, null, InterfaceC737570Spk.class, LiveTagStickerComponentV2.class, new ALambdaS490S0200000_17(new C0GW1(), builder, 442));
        } else {
            AttachOption attachOption2 = AttachOption.IMMEDIATE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(LiveTagStickerComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC737570Spk.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            builder.LIZ.LIZ(null, attachOption2, null, InterfaceC737570Spk.class, LiveTagStickerComponent.class, new ALambdaS490S0200000_17(new C0GW1(), builder, 443));
        }
        AttachOption attachOption3 = AttachOption.IMMEDIATE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(C737370SpQ.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC737690Spw.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        builder.LIZ.LIZ(null, attachOption3, null, InterfaceC737690Spw.class, C737370SpQ.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 352));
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

    public static C733480Sj9 LLJJIJIIJIL(EditStickerSceneV2 editStickerSceneV2, String str, StickerMobParams stickerMobParams, String curPackUuid, boolean z, boolean z2, int i) throws NumberFormatException {
        ConcurrentHashMap<String, Object> concurrentHashMapLIZ;
        boolean z3 = false;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) == 0) {
            z3 = z2;
        }
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        if (!TextUtils.isEmpty(str) && (concurrentHashMapLIZ = C01ZR.LIZ(str)) != null) {
            Object obj = concurrentHashMapLIZ.get("cutout");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            boolean z4 = Boolean.parseBoolean((String) obj);
            Object obj2 = concurrentHashMapLIZ.get("stickerId");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            if (z3) {
                InterfaceC732920SiF interfaceC732920SiFLLJJJIL = editStickerSceneV2.LLJJJIL();
                FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(editStickerSceneV2);
                Object obj3 = concurrentHashMapLIZ.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = concurrentHashMapLIZ.get("width");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                int i2 = Integer.parseInt((String) obj4);
                Object obj5 = concurrentHashMapLIZ.get("height");
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                int i3 = Integer.parseInt((String) obj5);
                stickerMobParams.setCutout(z4);
                stickerMobParams.setPropId(str2);
                return interfaceC732920SiFLLJJJIL.iu0(fragmentActivityLJ, str2, (String) obj3, i2, i3, stickerMobParams, curPackUuid, str);
            }
            if (z) {
                InterfaceC732920SiF interfaceC732920SiFLLJJJIL2 = editStickerSceneV2.LLJJJIL();
                FragmentActivity fragmentActivityLJ2 = SceneExtensionsKt.LJ(editStickerSceneV2);
                Object obj6 = concurrentHashMapLIZ.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                Object obj7 = concurrentHashMapLIZ.get("width");
                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                int i4 = Integer.parseInt((String) obj7);
                Object obj8 = concurrentHashMapLIZ.get("height");
                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                int i5 = Integer.parseInt((String) obj8);
                stickerMobParams.setCutout(z4);
                stickerMobParams.setPropId(str2);
                return interfaceC732920SiFLLJJJIL2.GT(fragmentActivityLJ2, str2, (String) obj6, i4, i5, stickerMobParams, curPackUuid, str);
            }
            InterfaceC732920SiF interfaceC732920SiFLLJJJIL3 = editStickerSceneV2.LLJJJIL();
            FragmentActivity fragmentActivityLJ3 = SceneExtensionsKt.LJ(editStickerSceneV2);
            Object obj9 = concurrentHashMapLIZ.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
            Object obj10 = concurrentHashMapLIZ.get("width");
            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
            int i6 = Integer.parseInt((String) obj10);
            Object obj11 = concurrentHashMapLIZ.get("height");
            Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.String");
            int i7 = Integer.parseInt((String) obj11);
            stickerMobParams.setCutout(z4);
            stickerMobParams.setPropId(str2);
            return interfaceC732920SiFLLJJJIL3.eX(fragmentActivityLJ3, str2, (String) obj9, i6, i7, stickerMobParams, curPackUuid, str);
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
