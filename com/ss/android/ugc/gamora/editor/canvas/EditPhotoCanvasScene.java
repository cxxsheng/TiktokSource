package com.ss.android.ugc.gamora.editor.canvas;

import X.C0R1K;
import X.C0SXG;
import X.C0SXH;
import X.C1378640ls3;
import X.C1776250wDM;
import X.C1FJO;
import X.C2312821FYf;
import X.C406630FqE;
import X.C513430Jy6;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C715310Ruw;
import X.C728670SbO;
import X.C731600Sg7;
import X.C763040Tpj;
import X.C763050Tpk;
import X.InterfaceC1378630ls2;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC726790SWc;
import X.InterfaceC739630St4;
import X.RunnableC762980Tpd;
import Y.AObjectS156S0100000_18;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class EditPhotoCanvasScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final Function0<InterfaceC726790SWc> b;
    public final View c;
    public final Lazy d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public CanvasFilterParam i;
    public int j;
    public final C763040Tpj k;
    public C763050Tpk l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13814m;
    public VEVideoTransformFilterParam n;
    public CanvasNewStyleConfig o;
    public boolean p;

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

    public final InterfaceC716300RwX LLJJIJIIJIL() {
        return (InterfaceC716300RwX) this.e.getValue(this, q[0]);
    }

    public final VideoPublishEditModel LLJJIJIL() {
        return (VideoPublishEditModel) this.g.getValue(this, q[2]);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        C763050Tpk c763050Tpk = this.l;
        if (c763050Tpk != null && c763050Tpk.f2289m && !this.f13814m) {
            this.f13814m = true;
            CreativeMonitorExperiment.LJII("zoom_photo", new ALambdaS900S0100000_16(this, 1187));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditPhotoCanvasScene.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditPhotoCanvasScene.class, "streamEditApi", "getStreamEditApi()Lcom/ss/android/ugc/gamora/editor/streamedit/StreamEditApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditPhotoCanvasScene.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditPhotoCanvasScene.class, "canvasStickerGroup", "getCanvasStickerGroup()Lcom/ss/android/ugc/aweme/editSticker/group/IGestureGroup;", 0);
        Reflection.property1(propertyReference1Impl4);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void LLJJJIL() {
        CanvasNewStyleConfig canvasNewStyleConfig;
        VEVideoTransformFilterParam vEVideoTransformFilterParam;
        int canvasNewStyleCurrentIndex;
        String customLayout;
        CanvasExtra extra;
        CanvasExtra extra2;
        if (!this.p && (canvasNewStyleConfig = this.o) != null && (vEVideoTransformFilterParam = this.n) != null) {
            C731600Sg7 c731600Sg7 = new C731600Sg7(true, vEVideoTransformFilterParam);
            vEVideoTransformFilterParam.animStartTime = canvasNewStyleConfig.getAnimStartTime();
            vEVideoTransformFilterParam.animEndTime = canvasNewStyleConfig.getAnimEndTime();
            String animationJson = canvasNewStyleConfig.getAnimationJson();
            CanvasVideoData canvasVideoData = LLJJIJIL().canvasVideoData;
            if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null) {
                canvasNewStyleCurrentIndex = extra2.getCanvasNewStyleCurrentIndex();
            } else {
                canvasNewStyleCurrentIndex = 0;
            }
            CanvasVideoData canvasVideoData2 = LLJJIJIL().canvasVideoData;
            if (canvasVideoData2 != null && (extra = canvasVideoData2.getExtra()) != null) {
                customLayout = extra.getCustomLayout();
            } else {
                customLayout = null;
            }
            vEVideoTransformFilterParam.animJsonParam = C406630FqE.LIZ(canvasNewStyleCurrentIndex, animationJson, customLayout);
            vEVideoTransformFilterParam.animPath = canvasNewStyleConfig.getAnimPath();
            vEVideoTransformFilterParam.borderWidth = 0;
            LLJJJ(c731600Sg7);
            this.p = true;
        }
    }

    public final void LLJJJ(C731600Sg7 c731600Sg7) {
        C1378640ls3 c1378640ls3;
        int i;
        List<CanvasFilterParam> transformInfo;
        ALambdaS491S0200000_18 aLambdaS491S0200000_18 = new ALambdaS491S0200000_18(c731600Sg7, this, 282);
        if (this.i != null) {
            aLambdaS491S0200000_18.invoke(Integer.valueOf(this.j));
            return;
        }
        Activity activity = getActivity();
        CanvasFilterParam canvasFilterParam = null;
        if (!(activity instanceof FragmentActivity) || (c1378640ls3 = (C1378640ls3) ViewModelProviders.of((FragmentActivity) activity).get(C1378640ls3.class)) == null || (i = c1378640ls3.a) == Integer.MIN_VALUE) {
            return;
        }
        this.j = i;
        CanvasVideoData canvasVideoData = LLJJIJIL().canvasVideoData;
        if (canvasVideoData != null && (transformInfo = canvasVideoData.getTransformInfo()) != null) {
            canvasFilterParam = (CanvasFilterParam) CollectionsKt___CollectionsKt.firstOrNull((List) transformInfo);
        }
        this.i = canvasFilterParam;
        if (canvasFilterParam == null) {
            CanvasFilterParam canvasFilterParam2 = new CanvasFilterParam();
            canvasFilterParam2.setClipIndex(0);
            this.i = canvasFilterParam2;
            CanvasVideoData canvasVideoData2 = LLJJIJIL().canvasVideoData;
            if (canvasVideoData2 != null) {
                CanvasFilterParam canvasFilterParam3 = this.i;
                Intrinsics.checkNotNull(canvasFilterParam3);
                canvasVideoData2.putTransform(canvasFilterParam3);
            }
        }
        aLambdaS491S0200000_18.invoke(Integer.valueOf(c1378640ls3.a));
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
        int i;
        MutableLiveData<CanvasNewStyleConfig> mutableLiveDataTW;
        MutableLiveData<Pair<Integer, Integer>> mutableLiveDataAf1;
        CanvasExtra extra;
        C763050Tpk c763050Tpk;
        CanvasExtra extra2;
        CanvasGesture canvasGesture;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C763040Tpj c763040Tpj = this.k;
        JediView.DefaultImpls.getLifecycleOwner(this);
        AObjectS156S0100000_18 aObjectS156S0100000_18 = new AObjectS156S0100000_18(this, 63);
        c763040Tpj.getClass();
        c763040Tpj.LJFF.LJFF.observe(this, aObjectS156S0100000_18);
        C763050Tpk c763050Tpk2 = new C763050Tpk(this.k, LLJJIJIL().canvasVideoData, new ALambdaS913S0100000_29(this, 1138));
        CanvasVideoData canvasVideoData = LLJJIJIL().canvasVideoData;
        if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null && (canvasGesture = extra2.getCanvasGesture()) != null) {
            c763050Tpk2.q = canvasGesture.getEnableMove();
            c763050Tpk2.p = canvasGesture.getEnableRotate();
            c763050Tpk2.o = canvasGesture.getEnableScale();
            c763050Tpk2.r = canvasGesture.getFingerCountForMove();
        }
        this.l = c763050Tpk2;
        if (LLJJIJIL().shareToDailySupportGesture()) {
            i = 10;
        } else {
            i = 0;
        }
        C763050Tpk c763050Tpk3 = this.l;
        Intrinsics.checkNotNull(c763050Tpk3);
        C2312821FYf c2312821FYf = new C2312821FYf(i, c763050Tpk3);
        InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) this.d.getValue();
        if (interfaceC726790SWc != null) {
            interfaceC726790SWc.LJ(c2312821FYf);
        }
        MutableLiveData mutableLiveDataQO = LLJJIJIIJIL().qO();
        JediView.DefaultImpls.getLifecycleOwner(this);
        mutableLiveDataQO.observe(this, new AObjectS156S0100000_18(this, 64));
        if (LLJJIJIL().disableCanvasGesture() && (c763050Tpk = this.l) != null && !c763050Tpk.i) {
            c763050Tpk.d = false;
            c763050Tpk.i = false;
            c763050Tpk.f.clear();
            c763050Tpk.n = false;
        }
        C715310Ruw.LJ("", new ALambdaS860S0100000_29(this, 1181));
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.iym);
        if (viewGroup != null) {
            C0SXH c0sxh = C728670SbO.LIZJ().LIZLLL;
            Intrinsics.checkNotNull(c0sxh);
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            C0SXG c0sxgLIZ = c0sxh.LIZ(0, activityRequireActivity);
            viewGroup.addView(c0sxgLIZ.getContentView());
            C763040Tpj c763040Tpj2 = this.k;
            c763040Tpj2.getClass();
            View contentView = c0sxgLIZ.getContentView();
            TimonTransmit.android_view_View_post(contentView, new RunnableC762980Tpd(contentView, c763040Tpj2, c0sxgLIZ));
            CanvasVideoData canvasVideoData2 = LLJJIJIL().canvasVideoData;
            if (canvasVideoData2 != null && (extra = canvasVideoData2.getExtra()) != null) {
                C763040Tpj c763040Tpj3 = this.k;
                float scaleMinLimit = extra.getScaleMinLimit();
                float scaleMaxLimit = extra.getScaleMaxLimit();
                c763040Tpj3.LJI = scaleMinLimit;
                c763040Tpj3.LJII = scaleMaxLimit;
            }
            LLJJIJIIJIL().wF0().observe(this, new AObjectS156S0100000_18(this, 65));
        }
        ToolsLogUtil.d(C1776250wDM.LIZIZ, "stream-edit observe in edit photo canvas scene");
        C680160QfL c680160QfL = this.f;
        KProperty<?>[] kPropertyArr = q;
        InterfaceC1378630ls2 interfaceC1378630ls2 = (InterfaceC1378630ls2) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC1378630ls2 != null && (mutableLiveDataAf1 = interfaceC1378630ls2.Af1()) != null) {
            mutableLiveDataAf1.observe(this, new C513430Jy6(new ALambdaS902S0100000_18(this, 946)));
        }
        InterfaceC1378630ls2 interfaceC1378630ls22 = (InterfaceC1378630ls2) this.f.getValue(this, kPropertyArr[1]);
        if (interfaceC1378630ls22 != null && (mutableLiveDataTW = interfaceC1378630ls22.tW()) != null) {
            mutableLiveDataTW.observe(this, new C513430Jy6(new ALambdaS913S0100000_29(this, 1139)));
        }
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
        if (StoryOptimizeSwitch.LIZLLL() && getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLIZ = C1FJO.LIZ(activity, R.layout.__res_0x7f0d2dc9, container);
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc9, container, false);
            }
            Intrinsics.checkNotNull(viewLIZ);
            return viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc9, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditPhotoCanvasScene(ObjectContainer diContainer, Function0<? extends InterfaceC726790SWc> gestureServiceProvider, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(gestureServiceProvider, "gestureServiceProvider");
        this.a = diContainer;
        this.b = gestureServiceProvider;
        this.c = view;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1180));
        this.e = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC1378630ls2.class);
        this.g = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC739630St4.class);
        this.j = Integer.MIN_VALUE;
        this.k = new C763040Tpj();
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
