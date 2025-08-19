package com.ss.android.ugc.aweme.shortvideo.duet;

import X.AbstractC707570RiS;
import X.C0GU1;
import X.C0GY5;
import X.C0R66;
import X.C0RQX;
import X.C0RT0;
import X.C0RT9;
import X.C0RTA;
import X.C0SKB;
import X.C1390150mAc;
import X.C20342614c1;
import X.C2311601FTn;
import X.C533890Kq0;
import X.C680000Qf5;
import X.C680010Qf6;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C700410RSq;
import X.C700440RSt;
import X.C700480RSx;
import X.C702270RZu;
import X.InterfaceC2276231DwQ;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC690730QwO;
import X.InterfaceC700400RSp;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import Y.AObjectS154S0100000_16;
import Y.AObjectS282S0100000_9;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class DuetLayoutScene extends UIScene<DuetLayoutModeState, Unit> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] L;
    public final Function0<Unit> A;
    public final C0RT0 B;
    public final Lazy C;
    public boolean D;
    public float E;
    public final C680150QfK F;
    public final C680150QfK G;
    public final IEffectController H;
    public final C680160QfL I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12394J;
    public final Lazy K;
    public final ObjectContainer a;
    public final LiveData<C533890Kq0> b;
    public final Function1<AbstractC707570RiS, Unit> c;
    public int d;
    public int e;
    public View f;
    public RelativeLayout g;
    public ImageView h;
    public DmtTextView i;
    public StyleRecyclerView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f12395m;
    public View n;
    public View o;
    public C680000Qf5 p;
    public FrameLayout q;
    public final C702270RZu r;
    public C700410RSq s;

    /* renamed from: t, reason: collision with root package name */
    public C2311601FTn f12396t;
    public DuetLayoutDragGuide u;
    public C0GU1 v;
    public final C680150QfK w;
    public final Lazy x;
    public final C0RTA y;
    public final Function2<Float, Float, Unit> z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC687550QrG LLJJIJIL() {
        return (InterfaceC687550QrG) this.F.getValue(this, L[1]);
    }

    public final InterfaceC690730QwO LLJJJ() {
        return (InterfaceC690730QwO) this.I.getValue(this, L[3]);
    }

    public final InterfaceC700400RSp LLJJJIL() {
        return (InterfaceC700400RSp) this.w.getValue(this, L[0]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.G.getValue(this, L[2]);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        MessageCenter.removeListener(this.B);
    }

    public final void LLJJIJIIJIL() {
        DuetLayoutDragGuide duetLayoutDragGuide = this.u;
        if (duetLayoutDragGuide != null) {
            ValueAnimator valueAnimator = duetLayoutDragGuide.d;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            duetLayoutDragGuide.c.removeAllAnimatorListeners();
            duetLayoutDragGuide.c.cancelAnimation();
            duetLayoutDragGuide.c.setVisibility(8);
            duetLayoutDragGuide.LIZ();
        }
        LLJJJIL().LIZ(false);
        NavigationScene navigationSceneLIZIZ = C0GY5.LIZIZ(this);
        C0RTA c0rta = this.y;
        C20342614c1.LIZ();
        navigationSceneLIZIZ.d.LJIILLIIL(c0rta);
    }

    public final void LLJLLL() {
        if (LLJJJIL().getCurrentEffect() == null) {
            LLJJJIL().LT(C1390150mAc.LIZIZ(C700480RSx.LJ));
            LLJJJIL().mz0(1, 0, 0);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuetLayoutScene.class, "recordDuetApiComponent", "getRecordDuetApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/duet/RecordDuetApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DuetLayoutScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DuetLayoutScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DuetLayoutScene.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL() {
        /*
            r5 = this;
            kotlin.Lazy r0 = r5.x
            java.lang.Object r4 = r0.getValue()
            X.0RT1 r4 = (X.C0RT1) r4
            X.0GU1 r3 = r5.v
            r1 = 0
            java.lang.String r0 = "effectPlatform"
            if (r3 != 0) goto L13
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = r1
        L13:
            r4.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r2 = "duet-layout"
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse>> r0 = r4.LIZ
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
        L29:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 == r0) goto L4a
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse>> r3 = r4.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
        L32:
            kotlin.Lazy r0 = r5.f12394J
            java.lang.Object r2 = r0.getValue()
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            kotlin.jvm.internal.ALambdaS900S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS900S0100000_16
            r0 = 441(0x1b9, float:6.18E-43)
            r1.<init>(r5, r0)
            X.04zq r0 = new X.04zq
            r0.<init>(r1)
            r3.observe(r2, r0)
            return
        L4a:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse>> r0 = r4.LIZ
            if (r0 != 0) goto L55
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r4.LIZ = r0
        L55:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse>> r1 = r4.LIZ
            if (r1 == 0) goto L60
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r1.setValue(r0)
        L60:
            com.ss.android.ugc.effectmanager.EffectManager r1 = r3.getEffectManager()
            if (r1 == 0) goto L6e
            X.0RSu r0 = new X.0RSu
            r0.<init>()
            r1.fetchEffectListFromCache(r2, r0)
        L6e:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse>> r3 = r4.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene.LLJJL():void");
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Throwable {
        LiveState liveStateO71;
        super.onActivityCreated(bundle);
        View view = this.f;
        StyleRecyclerView styleRecyclerView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gnm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gnn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gno);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gnh), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gnk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gnl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gni);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gnj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f12395m = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        View view2 = this.f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d02e5, (ViewGroup) view2, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hvw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(this, 3896));
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC700400RSp interfaceC700400RSp = (InterfaceC700400RSp) ((InterfaceC419010GOi) objLJII).B41(InterfaceC700400RSp.class);
        if (interfaceC700400RSp != null && (liveStateO71 = interfaceC700400RSp.O71()) != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveStateO71.LJ(C0R66.LJIIIZ(this, (ComponentActivity) activity), new AObjectS282S0100000_9(this, 3));
        }
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwitchContainer");
            relativeLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS46S0100000_9(this, 23));
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOutsideView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3897));
        DmtStatusView dmtStatusView = this.f12395m;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getApplicationContext());
        View view4 = this.n;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            view4 = null;
        }
        builderCreateDefaultBuilder.setErrorView(view4);
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f1150e1);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        this.b.observe((LifecycleOwner) this.f12394J.getValue(), new AObjectS154S0100000_16(this, 14));
        StateContainer<DuetLayoutModeState> uiStates = getUiStates();
        DuetLayoutScene$initViewModelObserver$2 duetLayoutScene$initViewModelObserver$2 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene$initViewModelObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((DuetLayoutModeState) obj).getChangeDirectionMode());
            }
        };
        Lifecycle.State state = Lifecycle.State.CREATED;
        observe(uiStates, duetLayoutScene$initViewModelObserver$2, state, new ALambdaS900S0100000_16(this, 438));
        observe(getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene$initViewModelObserver$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((DuetLayoutModeState) obj).getGuideMode());
            }
        }, state, new ALambdaS930S0100000_46(this, 758));
        observe(getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene$initViewModelObserver$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((DuetLayoutModeState) obj).getTouchGesture());
            }
        }, state, new ALambdaS900S0100000_16(this, 439));
        observe(getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene$initViewModelObserver$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((DuetLayoutModeState) obj).getChosenPosition());
            }
        }, state, new ALambdaS900S0100000_16(this, 440));
        observe(getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene$initViewModelObserver$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DuetLayoutModeState) obj).getEffect();
            }
        }, state, new ALambdaS900S0100000_16(this, 437));
        View view5 = this.f;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomRootView");
            view5 = null;
        }
        C2311601FTn c2311601FTn = new C2311601FTn(view5);
        this.f12396t = c2311601FTn;
        c2311601FTn.LIZ = new C0SKB() { // from class: X.0Qwp
            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                C680000Qf5 c680000Qf5 = this.LIZ.p;
                if (c680000Qf5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCameraReverseView");
                    c680000Qf5 = null;
                }
                c680000Qf5.LIZLLL.setVisibility(4);
                this.LIZ.LLJJIJIL().gR(new C704130Rcu(true, false, false));
                InterfaceC690730QwO interfaceC690730QwOLLJJJ = this.LIZ.LLJJJ();
                if (interfaceC690730QwOLLJJJ != null) {
                    interfaceC690730QwOLLJJJ.Tv0(true);
                }
                InterfaceC690730QwO interfaceC690730QwOLLJJJ2 = this.LIZ.LLJJJ();
                if (interfaceC690730QwOLLJJJ2 != null) {
                    interfaceC690730QwOLLJJJ2.Qb(true);
                }
            }

            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZIZ() {
                C680000Qf5 c680000Qf5 = this.LIZ.p;
                if (c680000Qf5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCameraReverseView");
                    c680000Qf5 = null;
                }
                c680000Qf5.LIZLLL.setVisibility(0);
                this.LIZ.LLJJIJIL().gR(new C704130Rcu(false, false, false));
                InterfaceC690730QwO interfaceC690730QwOLLJJJ = this.LIZ.LLJJJ();
                if (interfaceC690730QwOLLJJJ != null) {
                    interfaceC690730QwOLLJJJ.Tv0(false);
                }
                InterfaceC690730QwO interfaceC690730QwOLLJJJ2 = this.LIZ.LLJJJ();
                if (interfaceC690730QwOLLJJJ2 != null) {
                    interfaceC690730QwOLLJJJ2.Qb(false);
                }
            }
        };
        MessageCenter.addListener(this.B);
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        this.v = EffectPlatformExtension.LIZIZ(activity2, true, null);
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity3;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        C0GU1 c0gu1 = this.v;
        if (c0gu1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectPlatform");
            c0gu1 = null;
        }
        this.s = new C700410RSq(appCompatActivity, shortVideoContext, c0gu1, this.a);
        StyleRecyclerView styleRecyclerView2 = this.j;
        if (styleRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModeRecyclerView");
            styleRecyclerView2 = null;
        }
        styleRecyclerView2.setAdapter(this.s);
        StyleRecyclerView styleRecyclerView3 = this.j;
        if (styleRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModeRecyclerView");
        } else {
            styleRecyclerView = styleRecyclerView3;
        }
        styleRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
    }

    public final void LLJLLIL(final int i, final Effect effect) {
        C0GU1 c0gu1 = this.v;
        C0GU1 c0gu12 = null;
        if (c0gu1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectPlatform");
            c0gu1 = null;
        }
        if (c0gu1.LJIJJ(effect)) {
            LLJLIL(effect, getShortVideoContext().b.s, i);
            return;
        }
        C0GU1 c0gu13 = this.v;
        if (c0gu13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectPlatform");
        } else {
            c0gu12 = c0gu13;
        }
        c0gu12.LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.0RSw
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                DuetLayoutScene duetLayoutScene = this.LIZ;
                duetLayoutScene.LLJLIL(effect, duetLayoutScene.getShortVideoContext().b.s, i);
                C700480RSx.LIZ(CollectionsKt__CollectionsJVMKt.listOf(effect), new ALambdaS900S0100000_16(this.LIZ, 442), new ALambdaS900S0100000_16(this.LIZ, 443));
            }
        });
    }

    public final void LLJLIL(Effect effect, DuetContext duetContext, int i) {
        if (effect == null || duetContext == null || getActivity() == null) {
            return;
        }
        LLJJJIL().LT(effect);
        LLJJJIL().bg1(C0RT9.LIZ(effect.getIconUrl()));
        LLJJJIL().mz0(C700440RSt.LIZ(effect), C0RQX.LJJIZ(effect) ? 1 : 0, i);
        C700410RSq c700410RSq = this.s;
        if (c700410RSq != null) {
            c700410RSq.f = i;
        }
        LLJJJIL().Lp(duetContext.p);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02de, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.q = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.gnt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.mot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = new C680000Qf5((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (C680010Qf6) this.K.getValue());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0RTA] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0RT0] */
    public DuetLayoutScene(ObjectContainer diContainer, MutableLiveData stickerMessageLiveData, Function1 onChangeGestureListener) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerMessageLiveData, "stickerMessageLiveData");
        Intrinsics.checkNotNullParameter(onChangeGestureListener, "onChangeGestureListener");
        this.a = diContainer;
        this.b = stickerMessageLiveData;
        this.c = onChangeGestureListener;
        this.e = 1;
        this.r = new C702270RZu();
        this.w = C680170QfM.LIZ(diContainer, InterfaceC700400RSp.class);
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(499));
        this.y = new InterfaceC2276231DwQ() { // from class: X.0RTA
            @Override // X.InterfaceC2276231DwQ
            public final boolean onBackPressed() {
                this.a.LLJJIJIIJIL();
                return true;
            }
        };
        this.z = new ALambdaS953S0100000_16(this, 29);
        this.A = new ALambdaS847S0100000_16(this, 452);
        this.B = new MessageCenter.Listener() { // from class: X.0RT0
            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                if (i == 20482) {
                    this.a.getShortVideoContext().b.s.k = str;
                }
            }
        };
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(LivePhotoEditExperiments.DEFAULT));
        this.D = true;
        this.F = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.G = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.H = LLJJIJIL().l0().getEffectController();
        this.I = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.f12394J = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 454));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 453));
    }
}
