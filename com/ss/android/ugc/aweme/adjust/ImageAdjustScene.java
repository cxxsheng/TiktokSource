package com.ss.android.ugc.aweme.adjust;

import X.AbstractC2274651Dts;
import X.C04AB;
import X.C05U6;
import X.C0GR3;
import X.C0GX3;
import X.C0R1K;
import X.C0XNL;
import X.C1431405cD;
import X.C1AOU;
import X.C1AOW;
import X.C1AOY;
import X.C2182981AOv;
import X.C427150GiE;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.InterfaceC1370120leJ;
import X.InterfaceC1370130leK;
import X.InterfaceC2182781AOb;
import X.InterfaceC2182791AOc;
import X.InterfaceC2182851AOi;
import X.InterfaceC2182921AOp;
import X.InterfaceC2271008oL;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC719890S5o;
import Y.ACListenerS53S0100000_16;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.ss.android.ugc.aweme.adjust.ImageAdjustScene;
import com.ss.android.ugc.aweme.adjust.ui.ImageAdjustmentView;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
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
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes42.dex */
public final class ImageAdjustScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final C1AOW b;
    public final C680150QfK c;
    public final Lazy d;
    public final Lazy e;
    public final InterfaceC1370130leK f;
    public final Lazy g;
    public final C1AOU h;
    public final InterfaceC2182791AOc i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8524m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public InterfaceC679930Qey q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f8525t;
    public final Lazy u;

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

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLJLIL(false);
    }

    public final VideoPublishEditModel LLJJIJIIJIL() {
        return (VideoPublishEditModel) this.c.getValue(this, v[0]);
    }

    public final View LLJJIJIL() {
        return (View) this.p.getValue();
    }

    public final ImageAdjustViewModel LLJJJ() {
        return (ImageAdjustViewModel) this.d.getValue();
    }

    public final ImageAdjustmentView LLJJJIL() {
        return (ImageAdjustmentView) this.n.getValue();
    }

    public final PinchImageView LLJJL() {
        return (PinchImageView) this.f8524m.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageAdjustScene.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        v = new KProperty[]{propertyReference1Impl};
    }

    public final void LLJLLIL() {
        InterfaceC679930Qey interfaceC679930Qey = this.q;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            return;
        }
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZIZ = true;
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(contextRequireSceneContext, 1105, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        this.q = interfaceC679930QeyLIZ;
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) {
        super.onVisibleChanged(z);
        boolean z2 = true;
        if (this.h.LIZ.getInt("av_image_adjust_full_screen_warning_toast", 1) > 3) {
            z2 = false;
        }
        this.r = z2;
        this.s = false;
    }

    public final void LLJLIL(boolean z) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        if (z) {
            ComponentCallbacks2 activity = getActivity();
            if ((activity instanceof C0GX3) && (c0gx32 = (C0GX3) activity) != null) {
                c0gx32.LJJLIL((C0GR3) this.u.getValue());
                return;
            }
            return;
        }
        ComponentCallbacks2 activity2 = getActivity();
        if (!(activity2 instanceof C0GX3) || (c0gx3 = (C0GX3) activity2) == null) {
            return;
        }
        c0gx3.LJJIJIIJIL((C0GR3) this.u.getValue());
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public ImageAdjustScene(ObjectContainer diContainer, C1AOW config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = diContainer;
        this.b = config;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ImageAdjustViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 4));
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC719890S5o.class);
        C1AOY c1aoyLIZ = config.LIZ.LIZ();
        this.f = c1aoyLIZ;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 87));
        this.h = new C1AOU();
        this.i = config.LIZ.LIZIZ(c1aoyLIZ.getAdapterData(), new ALambdaS982S0100000_46(this, 54));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 154));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 151));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 150));
        this.f8524m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 153));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 149));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 146));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.f8525t = -1.0f;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 86));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View viewLLJJIJIL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C05U6.LIZ((View) this.l.getValue());
        C05U6.LIZ((View) this.k.getValue());
        if (!this.h.LIZ.getBoolean("av_image_adjust_scale_guide_view_visibility", true) && (viewLLJJIJIL = LLJJIJIL()) != null) {
            viewLLJJIJIL.setVisibility(8);
        }
        if (this.b.LIZIZ) {
            getView().setPadding(getView().getPaddingLeft(), (int) C04AB.LIZ(requireSceneContext(), 40.0f), getView().getPaddingRight(), getView().getPaddingBottom());
        }
        RecyclerView recyclerView = (RecyclerView) this.j.getValue();
        if (recyclerView != null) {
            Object obj = this.i;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<*>");
            recyclerView.setAdapter((RecyclerView.Adapter) obj);
        }
        RecyclerView recyclerView2 = (RecyclerView) this.j.getValue();
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(requireSceneContext(), 0, false));
        }
        RecyclerView recyclerView3 = (RecyclerView) this.j.getValue();
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new C1431405cD());
        }
        View view2 = (View) this.k.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS53S0100000_16(this, 31));
        }
        View view3 = (View) this.l.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.adjust.ImageAdjustScene$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ImageAdjustScene$initView$2.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ImageAdjustScene$initView$2 imageAdjustScene$initView$2, View view4) {
                    String simpleName;
                    InterfaceC719890S5o interfaceC719890S5o = (InterfaceC719890S5o) imageAdjustScene$initView$2.a.e.getValue();
                    if (interfaceC719890S5o != null) {
                        interfaceC719890S5o.L10(true);
                    }
                    imageAdjustScene$initView$2.a.LLJJJ().hide();
                    ImageAdjustScene imageAdjustScene = imageAdjustScene$initView$2.a;
                    BaseJediView.DefaultImpls.LJIJ(imageAdjustScene, imageAdjustScene.LLJJJ(), new ALambdaS930S0100000_46(imageAdjustScene$initView$2.a, 72));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(imageAdjustScene$initView$2.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.adj1.ImageAdjustScene$initView$2", "com_ss_android_ugc_aweme_adjust_ImageAdjustScene$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ImageAdjustmentView imageAdjustmentViewLLJJJIL = LLJJJIL();
        if (imageAdjustmentViewLLJJJIL != null) {
            InterfaceC1370120leJ cutRatio = (InterfaceC1370120leJ) CollectionsKt___CollectionsKt.first((List) this.f.getAdapterData());
            Intrinsics.checkNotNullParameter(cutRatio, "cutRatio");
            imageAdjustmentViewLLJJJIL.a = cutRatio;
        }
        ImageAdjustmentView imageAdjustmentViewLLJJJIL2 = LLJJJIL();
        if (imageAdjustmentViewLLJJJIL2 != null) {
            imageAdjustmentViewLLJJJIL2.setRatioChangeListener(new InterfaceC2271008oL() { // from class: com.ss.android.ugc.aweme.adjust.ImageAdjustScene$initView$3
                @Override // X.InterfaceC2271008oL
                public final void LIZ(InterfaceC1370120leJ currentRatio, boolean z, boolean z2, boolean z3, Rect centerCutRect) {
                    Intrinsics.checkNotNullParameter(currentRatio, "currentRatio");
                    Intrinsics.checkNotNullParameter(centerCutRect, "centerCutRect");
                    ImageAdjustScene imageAdjustScene = this.LIZ;
                    if (imageAdjustScene.b.LIZJ && (z2 || z3)) {
                        return;
                    }
                    if (z) {
                        PinchImageView pinchImageViewLLJJL = imageAdjustScene.LLJJL();
                        if (pinchImageViewLLJJL != null) {
                            boolean z4 = !this.LIZ.s;
                            pinchImageViewLLJJL.setDisplayWindowRect(centerCutRect);
                            PinchImageView.LJIIL(pinchImageViewLLJJL, false, z4, 1);
                        }
                    } else {
                        BaseJediView.DefaultImpls.LJIJ(imageAdjustScene, imageAdjustScene.LLJJJ(), new ALambdaS518S0200000_46(this.LIZ, centerCutRect, 18));
                    }
                    View view4 = (View) this.LIZ.o.getValue();
                    Intrinsics.checkNotNull(view4);
                    int width = view4.getWidth();
                    Intrinsics.checkNotNull(this.LIZ.LLJJIJIL());
                    ImageAdjustScene imageAdjustScene2 = this.LIZ;
                    imageAdjustScene2.LLJLLL((width - r0.getWidth()) / 2.0f, centerCutRect.top + C427150GiE.LIZ(16.0d), imageAdjustScene2.h.LIZ.getBoolean("av_image_adjust_scale_guide_view_visibility", true));
                }
            });
        }
        PinchImageView pinchImageViewLLJJL = LLJJL();
        if (pinchImageViewLLJJL != null) {
            pinchImageViewLLJJL.setScaleListener(new InterfaceC2182851AOi() { // from class: com.ss.android.ugc.aweme.adjust.ImageAdjustScene$initView$4
                @Override // X.InterfaceC2182851AOi
                public final void LIZ(boolean z) {
                    ImageAdjustScene imageAdjustScene = this.LIZ;
                    BaseJediView.DefaultImpls.LJIJ(imageAdjustScene, imageAdjustScene.LLJJJ(), new ALambdaS111S0110000_46(this.LIZ, z, 0));
                    ImageAdjustScene imageAdjustScene2 = this.LIZ;
                    imageAdjustScene2.s = true;
                    if (imageAdjustScene2.g.getValue() != null) {
                        try {
                            ((Vibrator) imageAdjustScene2.g.getValue()).vibrate(30L);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.adj1.ima69", "vir1", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                    this.LIZ.LLJLLL(0.0f, 0.0f, false);
                }
            });
        }
        PinchImageView pinchImageViewLLJJL2 = LLJJL();
        if (pinchImageViewLLJJL2 != null) {
            pinchImageViewLLJJL2.setTouchListener(new InterfaceC2182921AOp() { // from class: X.1AOT
                @Override // X.InterfaceC2182921AOp
                public final void LIZ() {
                    ImageAdjustScene imageAdjustScene = this.LIZ;
                    if (!imageAdjustScene.b.LIZJ) {
                        return;
                    }
                    ImageAdjustmentView imageAdjustmentViewLLJJJIL3 = imageAdjustScene.LLJJJIL();
                    if (imageAdjustmentViewLLJJJIL3 != null) {
                        imageAdjustmentViewLLJJJIL3.setRatioChangeByPinchUp(true);
                    }
                    ImageAdjustmentView imageAdjustmentViewLLJJJIL4 = this.LIZ.LLJJJIL();
                    if (imageAdjustmentViewLLJJJIL4 != null) {
                        imageAdjustmentViewLLJJJIL4.setNeedDrawCenterRectCutLines(false);
                    }
                    ImageAdjustmentView imageAdjustmentViewLLJJJIL5 = this.LIZ.LLJJJIL();
                    if (imageAdjustmentViewLLJJJIL5 != null) {
                        imageAdjustmentViewLLJJJIL5.postInvalidate();
                    }
                }

                @Override // X.InterfaceC2182921AOp
                public final void LIZIZ() {
                    ImageAdjustScene imageAdjustScene = this.LIZ;
                    if (!imageAdjustScene.b.LIZJ) {
                        return;
                    }
                    ImageAdjustmentView imageAdjustmentViewLLJJJIL3 = imageAdjustScene.LLJJJIL();
                    if (imageAdjustmentViewLLJJJIL3 != null) {
                        imageAdjustmentViewLLJJJIL3.setRatioChangeByPinch(true);
                    }
                    ImageAdjustmentView imageAdjustmentViewLLJJJIL4 = this.LIZ.LLJJJIL();
                    if (imageAdjustmentViewLLJJJIL4 != null) {
                        imageAdjustmentViewLLJJJIL4.setNeedDrawCenterRectCutLines(true);
                    }
                    ImageAdjustmentView imageAdjustmentViewLLJJJIL5 = this.LIZ.LLJJJIL();
                    if (imageAdjustmentViewLLJJJIL5 != null) {
                        imageAdjustmentViewLLJJJIL5.postInvalidate();
                    }
                }
            });
        }
        PinchImageView pinchImageViewLLJJL3 = LLJJL();
        if (pinchImageViewLLJJL3 != null) {
            pinchImageViewLLJJL3.setImageFirstInitFinishedListener(new InterfaceC2182781AOb() { // from class: com.ss.android.ugc.aweme.adjust.ImageAdjustScene$initView$6
                @Override // X.InterfaceC2182781AOb
                public final void LIZ(Matrix outMatrix) {
                    Intrinsics.checkNotNullParameter(outMatrix, "outMatrix");
                    this.LIZ.f8525t = C2182981AOv.LIZ(outMatrix)[0];
                    ImageAdjustScene imageAdjustScene = this.LIZ;
                    BaseJediView.DefaultImpls.LJIJ(imageAdjustScene, imageAdjustScene.LLJJJ(), new ALambdaS491S0200000_18(outMatrix, this.LIZ, 3));
                }
            });
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LLJJJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.adjust.ImageAdjustScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((ImageAdjustState) obj2).getEditParams();
            }
        }, null, new ALambdaS982S0100000_46(this, 55), 2, null);
        LLJLIL(true);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0344, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    public final void LLJLLL(float f, float f2, boolean z) {
        if (!this.h.LIZ.getBoolean("av_image_adjust_scale_guide_view_visibility", true)) {
            return;
        }
        if (!z) {
            this.h.LIZ.storeBoolean("av_image_adjust_scale_guide_view_visibility", z);
            View viewLLJJIJIL = LLJJIJIL();
            Intrinsics.checkNotNull(viewLLJJIJIL);
            viewLLJJIJIL.setVisibility(8);
            return;
        }
        View viewLLJJIJIL2 = LLJJIJIL();
        Intrinsics.checkNotNull(viewLLJJIJIL2);
        viewLLJJIJIL2.setVisibility(0);
        View viewLLJJIJIL3 = LLJJIJIL();
        Intrinsics.checkNotNull(viewLLJJIJIL3);
        viewLLJJIJIL3.setX(f);
        View viewLLJJIJIL4 = LLJJIJIL();
        Intrinsics.checkNotNull(viewLLJJIJIL4);
        viewLLJJIJIL4.setY(f2);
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
