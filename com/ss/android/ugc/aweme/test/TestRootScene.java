package com.ss.android.ugc.aweme.test;

import X.AbstractC2274651Dts;
import X.C0R1K;
import X.C0R7N;
import X.C0S5B;
import X.C0S5P;
import X.C0S5Q;
import X.C0S5Y;
import X.C0S7H;
import X.C0SD3;
import X.C0SX7;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C693630R2o;
import X.C694510R5y;
import X.C721380SBh;
import X.C732490ShY;
import X.HandlerC285110Azi;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC719760S5b;
import X.InterfaceC719780S5d;
import X.InterfaceC720500S7x;
import X.InterfaceC727360SYh;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS54S0100000_17;
import Y.ACallableS404S0100000_17;
import Y.AObjectS287S0100000_17;
import Y.ATListenerS623S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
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
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustViewModel;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.spi.ICreativeComponentRegisterService;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.UUID;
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
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class TestRootScene extends AbstractC2274651Dts implements InterfaceC680210QfQ, BaseJediView {
    public final String A;
    public final Lazy B;
    public final Lazy C;
    public C732490ShY D;
    public final ObjectContainer a;
    public final Lazy b;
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
    public final Lazy f13024m;
    public final Lazy n;
    public VideoPublishEditModel o;
    public ViewGroup p;
    public Button q;
    public Button r;
    public Button s;

    /* renamed from: t, reason: collision with root package name */
    public Button f13025t;
    public Button u;
    public Button v;
    public C721380SBh w;
    public int x;
    public float y;
    public boolean z;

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

    public final InterfaceC719760S5b LLJJIJIL() {
        return (InterfaceC719760S5b) this.e.getValue();
    }

    public final C0S5Q LLJJJ() {
        return (C0S5Q) this.c.getValue();
    }

    public final C0S7H LLJJJIL() {
        return (C0S7H) this.b.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.B.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJJJ().Pj();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = LLJJIJIL();
        if (interfaceC719760S5bLLJJIJIL != null) {
            interfaceC719760S5bLLJJIJIL.resume();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = LLJJIJIL();
        if (interfaceC719760S5bLLJJIJIL != null) {
            interfaceC719760S5bLLJJIJIL.pause(false);
        }
    }

    public final List<ImageEditBean> getItems() {
        VideoPublishEditModel videoPublishEditModel = this.o;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        return videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C0SD3.LIZ.LIZJ(null);
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        VEImageBufferManager.LIZ();
        Task.call(new ACallableS404S0100000_17(this, 12), ThreadPoolHelper.getBackgroundExecutor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2274651Dts
    public final void onPostActivityCreated() {
        super.onPostActivityCreated();
        final boolean z = false;
        final Object[] objArr = 0 == true ? 1 : 0;
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0S5T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                float f;
                InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = this.a.LLJJIJIL();
                if (interfaceC719760S5bLLJJIJIL != null) {
                    interfaceC719760S5bLLJJIJIL.se(this.a.getItems().size(), z);
                }
                InterfaceC719760S5b interfaceC719760S5bLLJJIJIL2 = this.a.LLJJIJIL();
                if (interfaceC719760S5bLLJJIJIL2 != null) {
                    int i2 = objArr;
                    this.a.getClass();
                    if (i2 != 0) {
                        i = objArr;
                    } else {
                        this.a.getClass();
                        i = 0;
                    }
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    interfaceC719760S5bLLJJIJIL2.J7(f, i);
                }
            }
        }, 200L);
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "TestRootScene_initTagGesture");
        handlerC285110Azi.postDelayed(new C0S5P(this), 300L);
        ((C0R7N) this.g.getValue()).P31();
        ((InterfaceC720500S7x) this.h.getValue()).dd1();
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0S5R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TestRootScene testRootScene = this.a;
                ((C0S5V) testRootScene.f13024m.getValue()).LIZIZ(testRootScene, (C0S5B) testRootScene.k.getValue(), testRootScene.LLJJJ());
            }
        });
    }

    public final String LLJJIJIIJIL(FilterBean filterBean) {
        if (filterBean == null) {
            return null;
        }
        String resId = filterBean.getResId();
        Intrinsics.checkNotNullExpressionValue(resId, "getResId(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resId);
        sb.append(getItems().get(this.x).getOriginalImageInfo().getFilePath());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        C694510R5y<Boolean> c694510R5yN71;
        C694510R5y<Integer> c694510R5yQT;
        C694510R5y<Integer> c694510R5yQa;
        super.onActivityCreated(bundle);
        VideoPublishEditModel videoPublishEditModel = null;
        Object objLJII = this.a.LJII(null, VideoPublishEditModel.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.o = (VideoPublishEditModel) objLJII;
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            C732490ShY c732490ShY = this.D;
            if (c732490ShY == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureService");
                c732490ShY = null;
            }
            c732490ShY.LJ(new C2312821FYf(0, new C0SX7(viewPager, AFLambdaS315S0000000_17.get$arr$(199), AFLambdaS315S0000000_17.get$arr$(CameraPositionSearchWaitTime.DEFAULT))));
        }
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 268), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 269));
        ViewPager viewPager2 = getViewPager();
        if (viewPager2 != null) {
            this.w = new C721380SBh(viewPager2);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager2, new ATListenerS623S0100000_17(this, 7));
            viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0S5U
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i == 0) {
                        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = this.a.LLJJIJIL();
                        if (interfaceC719760S5bLLJJIJIL != null) {
                            interfaceC719760S5bLLJJIJIL.resume();
                        }
                        this.a.z = false;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    TestRootScene testRootScene = this.a;
                    testRootScene.x = i;
                    if (!testRootScene.z) {
                        testRootScene.getClass();
                    }
                    InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = this.a.LLJJIJIL();
                    if (interfaceC719760S5bLLJJIJIL != null) {
                        this.a.getClass();
                        interfaceC719760S5bLLJJIJIL.J7(1.0f, i);
                    }
                }
            });
            ViewPager viewPager3 = getViewPager();
            if (viewPager3 != null) {
                LLJJJ().cH(viewPager3);
            }
            C0S5Q c0s5qLLJJJ = LLJJJ();
            List<ImageEditBean> items = getItems();
            VideoPublishEditModel videoPublishEditModel2 = this.o;
            if (videoPublishEditModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
            } else {
                videoPublishEditModel = videoPublishEditModel2;
            }
            c0s5qLLJJJ.El(videoPublishEditModel, items);
            ViewPager viewPager4 = getViewPager();
            if (viewPager4 != null) {
                viewPager4.setCurrentItem(0, false);
            }
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = LLJJIJIL();
        if (interfaceC719760S5bLLJJIJIL != null && (c694510R5yQa = interfaceC719760S5bLLJJIJIL.qa()) != null) {
            c694510R5yQa.observe(this, new AObjectS287S0100000_17(this, 55));
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL2 = LLJJIJIL();
        if (interfaceC719760S5bLLJJIJIL2 != null && (c694510R5yQT = interfaceC719760S5bLLJJIJIL2.qT()) != null) {
            c694510R5yQT.observe(this, new AObjectS287S0100000_17(this, 56));
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL3 = LLJJIJIL();
        if (interfaceC719760S5bLLJJIJIL3 != null && (c694510R5yN71 = interfaceC719760S5bLLJJIJIL3.N71()) != null) {
            c694510R5yN71.observe(this, new AObjectS287S0100000_17(this, 57));
        }
        this.q = (Button) requireViewById(R.id.fkr);
        this.r = (Button) requireViewById(R.id.zxm);
        this.s = (Button) requireViewById(R.id.int_res_0x7f0a3bb1);
        this.f13025t = (Button) requireViewById(R.id._0d1_res_0x7f0aac05);
        this.u = (Button) requireViewById(R.id.y40);
        this.v = (Button) requireViewById(R.id.kjj);
        Button button = this.q;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS54S0100000_17(this, 61));
        }
        Button button2 = this.r;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS41S0100000_3(this, 431));
        }
        Button button3 = this.s;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS53S0100000_16(this, 118));
        }
        Button button4 = this.f13025t;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS53S0100000_16(this, 119));
        }
        Button button5 = this.u;
        if (button5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button5, new ACListenerS53S0100000_16(this, 120));
        }
        Button button6 = this.v;
        if (button6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button6, new ACListenerS54S0100000_17(this, 62));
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

    public TestRootScene(ObjectContainer activityIOCContainer, ICreativeComponentRegisterService componentRegisterService) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        Intrinsics.checkNotNullParameter(componentRegisterService, "componentRegisterService");
        this.a = activityIOCContainer;
        this.b = GamoraAlsExtKt.LIZ(this, C0S7H.class);
        this.c = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC719780S5d.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 357));
        this.g = GamoraAlsExtKt.LIZ(this, C0R7N.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC720500S7x.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC727360SYh.class);
        this.k = GamoraAlsExtKt.LIZIZ(this, C0S5B.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(componentRegisterService, 350));
        this.f13024m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(componentRegisterService, 348));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(componentRegisterService, 349));
        this.y = 1.0f;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.A = string;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 358));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 351));
    }

    public final void LLJJL(boolean z, boolean z2) {
        LLJJJ().d11();
        ImageEditBean imageEditBean = getItems().get(this.x);
        if (imageEditBean.getImageAdjustInfo() == null) {
            ToolsLogUtil.LIZLLL("ImageAdjust: showPanel imageAdjustInfo is null generate new instance");
            imageEditBean.setImageAdjustInfo(new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f));
        }
        if (z) {
            VideoPublishEditModel videoPublishEditModel = this.o;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            videoPublishEditModel.setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
        }
        ImageAdjustViewModel imageAdjustViewModel = (ImageAdjustViewModel) this.f.getValue();
        VideoPublishEditModel videoPublishEditModel2 = this.o;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        String creationId = videoPublishEditModel2.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        int i = this.x;
        String originFilePathBeforeCheck = imageEditBean.getOriginalImageInfo().getOriginFilePathBeforeCheck();
        ImageAdjustInfo imageAdjustInfo = imageEditBean.getImageAdjustInfo();
        Intrinsics.checkNotNull(imageAdjustInfo);
        imageAdjustViewModel.Zk1(i, creationId, imageAdjustInfo, originFilePathBeforeCheck);
        if (z2) {
            VideoPublishEditModel videoPublishEditModel3 = this.o;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            ImageAdjustMobClick.LIZ(this.x, videoPublishEditModel3);
        }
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
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36f7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.p = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hf7);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.D = C0S5Y.LIZ(context, viewGroup2);
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup3;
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
