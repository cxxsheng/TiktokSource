package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.AbstractC694000R3z;
import X.C08VT;
import X.C0QPF;
import X.C0R40;
import X.C0R58;
import X.C0RXU;
import X.C1339120kqJ;
import X.C1764500vuP;
import X.C1G59;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680240QfT;
import X.C680550Qfy;
import X.C680750QgI;
import X.C682030QiM;
import X.C683250QkK;
import X.C685840QoV;
import X.C689390QuE;
import X.C689640Qud;
import X.C689870Qv0;
import X.C690140QvR;
import X.C690170QvU;
import X.C692300Qyv;
import X.C701330RWe;
import X.C703240RbT;
import X.C704130Rcu;
import X.C841800WtT;
import X.HandlerC285110Azi;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC429680GmJ;
import X.InterfaceC429690GmK;
import X.InterfaceC429720GmN;
import X.InterfaceC429730GmO;
import X.InterfaceC429750GmQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC682780QjZ;
import X.InterfaceC683150QkA;
import X.InterfaceC683350QkU;
import X.InterfaceC683370QkW;
import X.InterfaceC683580Qkr;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC688580Qsv;
import X.InterfaceC688630Qt0;
import X.InterfaceC688720Qt9;
import X.InterfaceC688810QtI;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import Y.AObjectS286S0100000_16;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Looper;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordActivityDelegateComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class MainRecordActivityDelegateComponent extends LogicComponent<InterfaceC683150QkA> implements InterfaceC683150QkA, InterfaceC429720GmN, InterfaceC429680GmJ, InterfaceC429750GmQ, InterfaceC429730GmO, InterfaceC429690GmK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public boolean b;
    public boolean c;
    public final HandlerC285110Azi d;
    public final MainRecordActivityDelegateComponent e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680240QfT i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680550Qfy l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12582m;
    public final C680160QfL n;
    public final C680750QgI o;
    public final C685840QoV p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C683250QkK f12583t;
    public boolean u;
    public long v;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public final RecordPageUIComponent A0() {
        return (RecordPageUIComponent) this.h.getValue(this, w[2]);
    }

    public final InterfaceC687510QrC B0() {
        return (InterfaceC687510QrC) this.n.getValue(this, w[8]);
    }

    public final InterfaceC688630Qt0 D0() {
        return (InterfaceC688630Qt0) this.l.getValue(this, w[6]);
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.s.getValue(this, w[13]);
    }

    public final Context getContext() {
        return (Context) this.r.getValue(this, w[12]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.q.getValue(this, w[11]);
    }

    public final InterfaceC688480Qsl t0() {
        return (InterfaceC688480Qsl) this.f.getValue(this, w[0]);
    }

    public final InterfaceC689590QuY u0() {
        return (InterfaceC689590QuY) this.f12582m.getValue(this, w[7]);
    }

    public final InterfaceC690560Qw7 x0() {
        return (InterfaceC690560Qw7) this.j.getValue(this, w[4]);
    }

    public final InterfaceC688550Qss z0() {
        return (InterfaceC688550Qss) this.g.getValue(this, w[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        InterfaceC688580Qsv interfaceC688580QsvDu0;
        super.onPause();
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.du0() != null && interfaceC688630Qt0 != null && (interfaceC688580QsvDu0 = interfaceC688630Qt0.du0()) != null) {
            interfaceC688580QsvDu0.LIZJ(false);
        }
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        if (IExternalService.Companion.isInjected() && A0() != null) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
                if (interfaceC692890Qzs != null) {
                    interfaceC692890Qzs.LLZLI(false);
                    return;
                }
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Qst
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainRecordActivityDelegateComponent mainRecordActivityDelegateComponent = this.a;
                    mainRecordActivityDelegateComponent.getClass();
                    InterfaceC692890Qzs interfaceC692890Qzs2 = (InterfaceC692890Qzs) mainRecordActivityDelegateComponent.findReadyComponent(mainRecordActivityDelegateComponent, InterfaceC692890Qzs.class);
                    if (interfaceC692890Qzs2 != null) {
                        interfaceC692890Qzs2.LLZLI(false);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        this.v = 0L;
        InterfaceC683350QkU interfaceC683350QkU = (InterfaceC683350QkU) findReadyComponent(this, InterfaceC683350QkU.class);
        if (interfaceC683350QkU != null && interfaceC683350QkU.aU() != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAU = interfaceC683350QkU.aU();
            if (jCurrentTimeMillis - jAU < ImSdkSlowDbOpCostLimitSettings.DEFAULT && jAU != -1) {
                this.f12583t.LIZ(jAU, "click_close_camera", false);
            }
            interfaceC683350QkU.W51();
        }
    }

    public final void s0() {
        InterfaceC688630Qt0 interfaceC688630Qt0D0;
        InterfaceC700130RRo interfaceC700130RRoB;
        if (D0() == null) {
            return;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0D02 = D0();
        if (interfaceC688630Qt0D02 != null && interfaceC688630Qt0D02.B() != null && (interfaceC688630Qt0D0 = D0()) != null && (interfaceC700130RRoB = interfaceC688630Qt0D0.B()) != null) {
            interfaceC700130RRoB.LJIIZILJ();
        }
        InterfaceC688630Qt0 interfaceC688630Qt0D03 = D0();
        if (interfaceC688630Qt0D03 != null) {
            interfaceC688630Qt0D03.Jc("", true);
        }
        x0().gR(new C704130Rcu(false, false, false));
    }

    public final void E0() {
        Workspace workspace = getShortVideoContext().b.j;
        Intrinsics.checkNotNullExpressionValue(workspace, "getWorkspace(...)");
        C1764500vuP c1764500vuP = new C1764500vuP(new ASRecorderWorkspaceProvider(workspace));
        IRecorder iRecorder = x0().l0().getIRecorder();
        String absolutePath = getShortVideoContext().b.j.cv().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        iRecorder.LIZ(c1764500vuP, absolutePath);
        x0().Bd1();
    }

    public final void F0() {
        InterfaceC683370QkW interfaceC683370QkW;
        InterfaceC682780QjZ interfaceC682780QjZ;
        if (A0() != null && A0().getObjectContainer() != null) {
            if (this.a.LIZLLL(InterfaceC682730QjU.class)) {
                whenReadyOrThrowInternal(this.a, InterfaceC682730QjU.class, new ALambdaS900S0100000_16(this, 713));
            }
            if ((A0() == null || A0().getObjectContainer() == null || (interfaceC682780QjZ = (InterfaceC682780QjZ) this.a.LJIILIIL(null, InterfaceC682780QjZ.class)) == null || !interfaceC682780QjZ.ol0()) && (interfaceC683370QkW = (InterfaceC683370QkW) ObjectContainerExtensionsKt.LIZ(this.a, InterfaceC683370QkW.class)) != null) {
                interfaceC683370QkW.z31("shoot");
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        InterfaceC688580Qsv interfaceC688580QsvDu0;
        super.onResume();
        final long longExtra = ((Intent) this.a.LJII(null, Intent.class)).getLongExtra("extra_start_record_time", 0L);
        C690170QvU.LIZLLL("MainRecordActivityDelegateComponent_onResume", getShortVideoContext().getEditReportModel(), getShortVideoContext().F, longExtra, System.currentTimeMillis());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C690170QvU.LIZIZ = jCurrentTimeMillis;
        C690140QvR.LIZIZ(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordActivityDelegateComponent.onResume.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                MainRecordActivityDelegateComponent.this.f12583t.LIZ(jCurrentTimeMillis - longExtra, "click_plus", true);
                return Unit.INSTANCE;
            }
        });
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.du0() != null && interfaceC688630Qt0 != null && (interfaceC688580QsvDu0 = interfaceC688630Qt0.du0()) != null) {
            interfaceC688580QsvDu0.LIZJ(true);
        }
        this.u = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "activityApi", "getActivityApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "recordLogicApi", "getRecordLogicApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "recordPageUIComponent", "getRecordPageUIComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "exitApiComponent", "getExitApiComponent()Lcom/ss/android/ugc/gamora/recorder/exit/ExitApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "recordPermissionApi", "getRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "beautyApiComponent", "getBeautyApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "context", "getContext()Landroid/content/Context;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(MainRecordActivityDelegateComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl14);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().mt().LIZIZ(this);
        t0().O4().LIZIZ(this);
        t0().lI().LIZIZ(this);
        t0().xo().LIZIZ(this);
        t0().sy0().LIZIZ(this);
        z0().s4().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 696)));
        z0().X6().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 703)));
        z0().J9().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 704)));
        z0().sa().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 705)));
        z0().aR0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 706)));
        z0().Py0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 707)));
        z0().Xg1().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 708)));
        z0().IU().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 709)));
        z0().Hj0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 711)));
        z0().R01().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 685)));
        z0().tv0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 687)));
        z0().wT0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 688)));
        z0().xR().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 689)));
        z0().wD().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 690)));
        z0().IP().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 691)));
        z0().iO0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 692)));
        z0().zc0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 693)));
        z0().m50().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 695)));
        C689870Qv0<Boolean> c689870Qv0NI = z0().nI();
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 709);
        c689870Qv0NI.getClass();
        ObjectContainer objectContainer = c689870Qv0NI.LIZ;
        if (objectContainer != null) {
            Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688720Qt9.class);
            if (interfaceC688720Qt9 != null) {
                c689870Qv0NI.LIZJ.put(interfaceC688720Qt9.Q1(), aLambdaS847S0100000_16);
            }
        }
        z0().OP().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 697)));
        z0().cp0().observe(this, new AObjectS286S0100000_16(this, 280));
        z0().ep0().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 698)));
        z0().jP().observe(this, new C689390QuE(new ALambdaS900S0100000_16(this, 700)));
        z0().ob0().observe(this, new C08VT() { // from class: X.0R9k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractActivityC706820RhF abstractActivityC706820RhF;
                int iLIZLLL;
                int iLJIIJJI;
                Pair pair = (Pair) obj;
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    View viewG = this.a.x0().G();
                    int i = this.a.getShortVideoContext().b.d;
                    int i2 = this.a.getShortVideoContext().b.e;
                    if (viewG != null) {
                        Context context = viewG.getContext();
                        Display displayLIZIZ = C706770RhA.LIZIZ(context);
                        if (Build.VERSION.SDK_INT >= 30 && ((Boolean) ScreenAdaptUseWindowMetrics.LIZJ.getValue()).booleanValue()) {
                            WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
                            iLIZLLL = C706770RhA.LJ(windowMetricsLJIILJJIL);
                            iLJIIJJI = C706770RhA.LJIIL(windowMetricsLJIILJJIL);
                        } else {
                            iLIZLLL = C706770RhA.LIZLLL(displayLIZIZ);
                            iLJIIJJI = C706770RhA.LJIIJJI(displayLIZIZ);
                        }
                        int iLJIIIIZZ = C706770RhA.LJIIIIZZ(iLIZLLL, iLJIIJJI, context, displayLIZIZ);
                        if (iLJIIIIZZ != 1 && iLJIIIIZZ != 3) {
                            int i3 = iLIZLLL;
                            iLIZLLL = iLJIIJJI;
                            iLJIIJJI = i3;
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        if (iLJIIJJI * 9 >= iLIZLLL * 16 && i < i2) {
                            int i4 = (i * iLJIIJJI) / i2;
                            layoutParams.width = i4;
                            layoutParams.height = iLJIIJJI;
                            layoutParams.leftMargin = (iLIZLLL - i4) / 2;
                            layoutParams.topMargin = 0;
                        } else {
                            layoutParams.width = iLIZLLL;
                            int i5 = (i2 * iLIZLLL) / i;
                            layoutParams.height = i5;
                            int i6 = (iLJIIJJI - i5) / 2;
                            layoutParams.topMargin = i6;
                            if (i6 < 0) {
                                i6 = 0;
                            }
                            layoutParams.topMargin = i6;
                            layoutParams.leftMargin = 0;
                        }
                        layoutParams.setMarginStart(layoutParams.leftMargin);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewG, layoutParams);
                    }
                    this.a.z0().Ni(false);
                }
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    FragmentActivity activity = this.a.getActivity();
                    if ((activity instanceof AbstractActivityC706820RhF) && (abstractActivityC706820RhF = (AbstractActivityC706820RhF) activity) != null) {
                        abstractActivityC706820RhF.yc0();
                    }
                    this.a.z0().Ni(true);
                }
            }
        });
        z0().mu().observe(this, new AObjectS286S0100000_16(this, 281));
        z0().KU().observeForever(new C689390QuE(new ALambdaS900S0100000_16(this, 702)));
        if (RecordComponentsPerfExperiment.LIZ()) {
            if (this.a.LIZLLL(C0QPF.class)) {
                whenReadyOrThrowInternal(this.a, C0QPF.class, new ALambdaS900S0100000_16(this, 682));
            }
        } else {
            this.d.postDelayed(new Runnable() { // from class: X.0Qsu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.F0();
                }
            }, 1500L);
        }
        if (this.a.LIZLLL(InterfaceC683580Qkr.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC683580Qkr.class, new ALambdaS900S0100000_16(this, 683));
        }
        this.v = ((Intent) this.a.LJII(null, Intent.class)).getLongExtra("extra_start_record_time", 0L);
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        A0().he();
    }

    public MainRecordActivityDelegateComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "MainRecordActivityDelegateComponent_<init>_mSafeHandler");
        this.d = handlerC285110Azi;
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC688550Qss.class);
        this.h = C680170QfM.LIZ(diContainer, RecordPageUIComponent.class);
        this.i = new C680240QfT(diContainer);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.l = new C680550Qfy(diContainer);
        this.f12582m = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.o = new C680750QgI(diContainer);
        this.p = new C685840QoV(diContainer);
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.r = C680170QfM.LIZ(diContainer, Context.class);
        this.s = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.f12583t = new C683250QkK();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        RecordPresetResource recordPresetResource;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        InterfaceC688810QtI interfaceC688810QtIIH02;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        C1G59.LIZJ(c1339120kqJ, "MainRecordActivityDelegateComponent onNewIntent");
        if (getShortVideoContext() != null && C703240RbT.LIZ(getActivity(), getShortVideoContext().getEditReportModel().getShootWay())) {
            int intExtra = intent.getIntExtra("retake_shoot_mode", -1);
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
            boolean z = false;
            Object[] objArr = 0;
            if (intExtra != 1) {
                if (intExtra == 2) {
                    C0RXU.LJII(intent, getShortVideoContext());
                    E0();
                    C0R58 c0r58LIZ = C0R58.LIZ(getShortVideoContext().LJII(), getShortVideoContext().LJI(), false);
                    InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) findReadyComponent(this, InterfaceC685810QoS.class);
                    if (interfaceC692890Qzs != null) {
                        Intrinsics.checkNotNull(c0r58LIZ);
                        interfaceC692890Qzs.NF0(c0r58LIZ);
                    }
                    if (interfaceC685810QoS != null && (interfaceC688810QtIIH02 = interfaceC685810QoS.IH0()) != null) {
                        interfaceC688810QtIIH02.p8();
                    }
                    if (interfaceC692890Qzs != null) {
                        interfaceC692890Qzs.OY0(false);
                    }
                    getShortVideoContext().d7 = (RedPacketInfo) intent.getParcelableExtra("red_packet_video_info");
                }
            } else {
                C0RXU.LJIIIZ(intent, getShortVideoContext());
                E0();
                C680150QfK c680150QfK = this.k;
                KProperty<?>[] kPropertyArr = w;
                InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) c680150QfK.getValue(this, kPropertyArr[5]);
                if (interfaceC690730QwO != null) {
                    RetakeVideoContext retakeVideoContext = getShortVideoContext().b.C;
                    Intrinsics.checkNotNullExpressionValue(retakeVideoContext, "getRetakeVideoContext(...)");
                    interfaceC690730QwO.dd(retakeVideoContext);
                }
                InterfaceC690730QwO interfaceC690730QwO2 = (InterfaceC690730QwO) this.k.getValue(this, kPropertyArr[5]);
                if (interfaceC690730QwO2 != null) {
                    interfaceC690730QwO2.X7(0);
                }
                if (interfaceC692890Qzs != null) {
                    interfaceC692890Qzs.Tz0();
                    interfaceC692890Qzs.OY0(true);
                }
                getShortVideoContext().d7 = (RedPacketInfo) intent.getParcelableExtra("red_packet_video_info");
            }
            if (getShortVideoContext().getMusicPath() == null) {
                Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC685810QoS interfaceC685810QoS2 = (InterfaceC685810QoS) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685810QoS.class);
                if (interfaceC685810QoS2 != null && (interfaceC688810QtIIH0 = interfaceC685810QoS2.IH0()) != null) {
                    interfaceC688810QtIIH0.S7();
                }
            }
            VideoRecordPreferences videoRecordPreferences = (VideoRecordPreferences) new C841800WtT((int) (objArr == true ? 1 : 0)).LIZ(getActivity(), VideoRecordPreferences.class);
            if (videoRecordPreferences.isFirstEnterRecordPage(true)) {
                videoRecordPreferences.setFirstEnterRecordPage(false);
            }
            this.b = intent.getBooleanExtra("sticker_pannel_show", false);
            boolean booleanExtra = intent.getBooleanExtra("enter_record_from_other_platform", false);
            this.d.post(new Runnable() { // from class: X.0Qs2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String uiTag;
                    CameraShootMode cameraShootModeD2;
                    if (this.a.A0() != null) {
                        boolean booleanExtra2 = this.a.getActivity().getIntent().getBooleanExtra("extra_only_show_live_tab", false);
                        InterfaceC689590QuY interfaceC689590QuYU0 = this.a.u0();
                        if (interfaceC689590QuYU0 == null || (uiTag = interfaceC689590QuYU0.P1()) == null) {
                            InterfaceC687510QrC interfaceC687510QrCB0 = this.a.B0();
                            if (interfaceC687510QrCB0 != null && (cameraShootModeD2 = interfaceC687510QrCB0.d2()) != null) {
                                uiTag = cameraShootModeD2.getUiTag();
                            } else {
                                uiTag = null;
                            }
                        }
                        if (Intrinsics.areEqual(this.a.getActivity().getApplicationContext().getResources().getString(R.string.__res_0x7f11743a), uiTag) && !booleanExtra2) {
                            InterfaceC689590QuY interfaceC689590QuYU02 = this.a.u0();
                            if (interfaceC689590QuYU02 != null) {
                                FamiliarRecordPageUtil.LIZJ.getClass();
                                interfaceC689590QuYU02.E6(0, FamiliarRecordPageUtil.LJIIIZ);
                            }
                            InterfaceC689590QuY interfaceC689590QuYU03 = this.a.u0();
                            if (interfaceC689590QuYU03 != null) {
                                FamiliarRecordPageUtil.LIZJ.getClass();
                                interfaceC689590QuYU03.Z4(FamiliarRecordPageUtil.LJFF);
                            }
                            InterfaceC687510QrC interfaceC687510QrCB02 = this.a.B0();
                            if (interfaceC687510QrCB02 != null) {
                                interfaceC687510QrCB02.pG(0, CameraShootMode.SHOOT_MODE_QUICK, true);
                            }
                        }
                    }
                }
            });
            C1G59.LJIILIIL(c1339120kqJ, "VideoRecordNewActivity->GamePromote onClearReshoot notify");
            if (x0().aE() != null) {
                x0().aE().getClass();
            }
            if (intent.hasExtra("record_preset_resource") && (recordPresetResource = (RecordPresetResource) intent.getParcelableExtra("record_preset_resource")) != null && !recordPresetResource.equals(getShortVideoContext().L1)) {
                getShortVideoContext().L1 = recordPresetResource;
                InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class);
                if (interfaceC688630Qt0 != null) {
                    if (interfaceC688630Qt0.du0() != null) {
                        InterfaceC688580Qsv interfaceC688580QsvDu0 = interfaceC688630Qt0.du0();
                        if (interfaceC688580QsvDu0 != null) {
                            interfaceC688580QsvDu0.LJI(false);
                        }
                        InterfaceC688580Qsv interfaceC688580QsvDu02 = interfaceC688630Qt0.du0();
                        if (interfaceC688580QsvDu02 != null) {
                            RecordPresetResource recordPresetResource2 = getShortVideoContext().L1;
                            Intrinsics.checkNotNullExpressionValue(recordPresetResource2, "recordPresetResource");
                            interfaceC688580QsvDu02.LIZIZ(recordPresetResource2);
                        }
                    } else {
                        interfaceC688630Qt0.b7(false);
                    }
                }
            }
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (booleanExtra || getShortVideoContext().k4 != null) {
                z = true;
            }
            shortVideoContext.l4 = z;
            if (this.b) {
                s0();
                return;
            }
            return;
        }
        C1G59.LIZJ(c1339120kqJ, "close record page because of null shortVideoContext instance when invoking onNewIntent method");
        C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(getActivity());
    }

    @Override // X.InterfaceC429720GmN
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        InterfaceC683350QkU interfaceC683350QkU;
        C689640Qud c689640QudS0;
        NavigationScene navigationSceneLIZ;
        C692300Qyv c692300QyvHe0;
        if (i != 4 || A0() == null) {
            return false;
        }
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs != null && ((c692300QyvHe0 = interfaceC692890Qzs.he0()) == null || !Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE))) {
            return true;
        }
        RecordPageUIComponent recordPageUIComponentA0 = A0();
        if ((recordPageUIComponentA0 == null || (c689640QudS0 = recordPageUIComponentA0.s0()) == null || (navigationSceneLIZ = C682030QiM.LIZ(c689640QudS0)) == null || !navigationSceneLIZ.onBackPressed()) && (interfaceC683350QkU = (InterfaceC683350QkU) this.i.getValue(this, w[3])) != null) {
            interfaceC683350QkU.U20(System.currentTimeMillis(), null, true, false);
        }
        return true;
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        switch (i) {
            case 12344:
            case 12345:
            case 12346:
                if (i2 == -1) {
                    getShortVideoContext().y1 = true;
                    break;
                }
                break;
        }
        if (((getShortVideoContext() != null && getShortVideoContext().U6 != null && C701330RWe.LJJJJI(getShortVideoContext())) || i == 10008) && i2 == -1) {
            getActivity().setResult(i2, intent);
            C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(getActivity());
            return false;
        }
        return false;
    }
}
