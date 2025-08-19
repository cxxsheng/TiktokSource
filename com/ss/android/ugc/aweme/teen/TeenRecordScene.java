package com.ss.android.ugc.aweme.teen;

import X.AbstractC2274651Dts;
import X.C0R7M;
import X.C0RB5;
import X.C0RB6;
import X.C0RB7;
import X.C0RBG;
import X.C0RNJ;
import X.C0RSK;
import X.C0RXU;
import X.C0SH0;
import X.C2274291DtI;
import X.C2301971Ewq;
import X.C2311791FUg;
import X.C2317371Fga;
import X.C500380Jd3;
import X.C683750Ql8;
import X.C683760Ql9;
import X.C690170QvU;
import X.C694390R5m;
import X.C701580RXd;
import X.C701690RXo;
import X.C703930Rca;
import X.InterfaceC689680Quh;
import X.InterfaceC690560Qw7;
import X.InterfaceC694490R5w;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordStatus;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.teen.TeenRecordScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class TeenRecordScene extends AbstractC2274651Dts {
    public final ActivityCallbackRegisterLogicComponent a;
    public final RecordLogicCallbackComponent b;
    public final Intent c;
    public final InterfaceC694490R5w d;
    public InterfaceC690560Qw7 e;
    public FrameLayout f;
    public FrameLayout g;
    public View h;
    public FrameLayout i;
    public ShortVideoContext j;
    public final Lazy k;
    public String l;

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C0RBG.LIZ.clear();
        C0RBG.LIZIZ.clear();
        C2317371Fga.LJII.LJJJJJL().LJ();
        C701690RXo.LJ().LJI(null, false);
        RecommendMusicModule.LIZ.getClass();
        RecommendMusicModule.LIZ();
        C701580RXd.LIZ = null;
        C701690RXo.LJ().LIZIZ = false;
        C690170QvU.LIZIZ(null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        IEffectController effectController;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL02;
        IEffectController effectController2;
        super.onResume();
        InterfaceC690560Qw7 interfaceC690560Qw7 = this.e;
        if (interfaceC690560Qw7 != null && (iCaptureSessionServiceL02 = interfaceC690560Qw7.l0()) != null && (effectController2 = iCaptureSessionServiceL02.getEffectController()) != null) {
            effectController2.pauseEffectAudio(false);
        }
        ShortVideoContext shortVideoContext = this.j;
        if (shortVideoContext != null) {
            boolean zLJJJ = shortVideoContext.LJJJ();
            InterfaceC690560Qw7 interfaceC690560Qw72 = this.e;
            if (interfaceC690560Qw72 != null && (iCaptureSessionServiceL0 = interfaceC690560Qw72.l0()) != null && (effectController = iCaptureSessionServiceL0.getEffectController()) != null) {
                effectController.LJJIJIIJIL(zLJJJ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0RB6] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        String stringExtra;
        InterfaceC690560Qw7 interfaceC690560Qw7;
        View viewG;
        ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0;
        C2301971Ewq c2301971Ewq;
        String str;
        MutableLiveData mutableLiveDataPY0;
        C703930Rca c703930RcaOf1;
        ShortVideoContext shortVideoContext;
        String stringExtra2;
        super.onActivityCreated(bundle);
        C0RNJ.LIZ = this.c.getStringExtra("enter_from");
        C0RNJ.LIZIZ = this.c.getStringExtra("shoot_entrance");
        C0RNJ.LIZJ = this.c.getStringExtra("from_group_id");
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(this.c);
        String str2 = shortVideoContextLIZIZ.F;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            shortVideoContextLIZIZ.LJJJJZI(C500380Jd3.LIZ());
        }
        String shootWay = shortVideoContextLIZIZ.getEditReportModel().getShootWay();
        if (shootWay == null || shootWay.length() == 0) {
            shortVideoContextLIZIZ.getEditReportModel().setShootWay(C0RNJ.LIZIZ);
        }
        String shootEnterFrom = shortVideoContextLIZIZ.getEditReportModel().getShootEnterFrom();
        if (shootEnterFrom == null || shootEnterFrom.length() == 0) {
            shortVideoContextLIZIZ.getEditReportModel().setShootEnterFrom(C0RNJ.LIZ);
        }
        this.j = shortVideoContextLIZIZ;
        Intent intent = this.c;
        FrameLayout frameLayout = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("init_tab");
        } else {
            stringExtra = null;
        }
        this.l = stringExtra;
        ShortVideoContext shortVideoContext2 = this.j;
        if (shortVideoContext2 != null) {
            if (intent != null) {
                stringExtra2 = intent.getStringExtra("go_home_after_publish_success");
            } else {
                stringExtra2 = null;
            }
            shortVideoContext2.B = stringExtra2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter init_tab:");
        sb.append(this.l);
        sb.append(" enter_from:");
        sb.append(C0RNJ.LIZ);
        sb.append(" shoot_entrance:");
        sb.append(C0RNJ.LIZIZ);
        CreativeMonitorExperiment.LIZIZ(4, "TeenRecordActivity", StringBuilderCache.release(sb));
        C683760Ql9.LIZ(C683750Ql8.LIZJ(getActivity()), getActivity());
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C694390R5m) ViewModelProviders.of((FragmentActivity) activityRequireActivity).get(C694390R5m.class)).a = this.j;
        C0SH0 c0sh0 = C0SH0.LJI;
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        c0sh0.LJI(contextRequireSceneContext);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.getDuration() > 0 && (shortVideoContext = this.j) != null) {
            shortVideoContext.e = aVMusic.getDuration();
        }
        C0RB7.LIZ = true;
        ShortVideoContext shortVideoContext3 = this.j;
        if (shortVideoContext3 != null) {
            C2274291DtI.LIZIZ(this, false, new ALambdaS239S0300000_16(shortVideoContext3, this, C2311791FUg.LIZJ(null, new C0R7M(), AFLambdaS464S0000000_50.get$arr$(15)), 249), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS94S0400000_16(this, shortVideoContext3, (C0RB6) new C0RSK() { // from class: X.0RB6
                public int LIZ;

                @Override // X.C0RSK
                public final Integer getDefaultCameraFacing() {
                    return Integer.valueOf(this.LIZ);
                }

                @Override // X.C0RSK
                public final void LIZ(int i) {
                    this.LIZ = i;
                }
            }, this, 43));
        }
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(this).LJFF();
        if (objectContainerLJFF != null) {
            interfaceC690560Qw7 = (InterfaceC690560Qw7) objectContainerLJFF.LJIILIIL(null, InterfaceC690560Qw7.class);
        } else {
            interfaceC690560Qw7 = null;
        }
        this.e = interfaceC690560Qw7;
        if (interfaceC690560Qw7 != null) {
            viewG = interfaceC690560Qw7.G();
        } else {
            viewG = null;
        }
        this.h = viewG;
        InterfaceC690560Qw7 interfaceC690560Qw72 = this.e;
        if (interfaceC690560Qw72 != null && (c703930RcaOf1 = interfaceC690560Qw72.Of1()) != null) {
            c703930RcaOf1.enableDoubleClick(false);
            FrameLayout frameLayout2 = this.g;
            if (frameLayout2 != null) {
                frameLayout2.addView(c703930RcaOf1.getCkCameraViewLikeFunction().getView());
            }
        }
        InterfaceC690560Qw7 interfaceC690560Qw73 = this.e;
        if (interfaceC690560Qw73 != null && (mutableLiveDataPY0 = interfaceC690560Qw73.PY0()) != null) {
            mutableLiveDataPY0.observe(this, new AObjectS286S0100000_16(this, 494));
        }
        InterfaceC690560Qw7 interfaceC690560Qw74 = this.e;
        if (interfaceC690560Qw74 != null && (iCaptureSessionServiceL0 = interfaceC690560Qw74.l0()) != null) {
            ShortVideoContext shortVideoContext4 = this.j;
            if (shortVideoContext4 != null && (str = shortVideoContext4.F) != null) {
                c2301971Ewq = new C2301971Ewq(str, shortVideoContext4);
            } else {
                c2301971Ewq = null;
            }
            iCaptureSessionServiceL0.setControllerCallback(c2301971Ewq);
        }
        AVExternalServiceImpl.LIZ().legacyService().legacyEffectSDKService().generalParam().setNetWorkInfoCallback();
        if (!requireActivity().isFinishing()) {
            FrameLayout frameLayout3 = this.i;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGameExtra");
            } else {
                frameLayout = frameLayout3;
            }
            C0RB5.LIZ(frameLayout);
            RecordLogicCallbackComponent recordLogicCallbackComponent = this.b;
            InterfaceC689680Quh interfaceC689680Quh = new InterfaceC689680Quh() { // from class: X.0RB8
                @Override // X.InterfaceC689680Quh
                public final void onPostStart() {
                }

                @Override // X.InterfaceC689680Quh
                public final void onPostResume() {
                    RecordTaskManager.LIZJ(RecordStatus.RECORD_ON_UI_SHOW);
                }

                @Override // X.InterfaceC689680Quh
                public final void LIZ() {
                    TeenRecordScene teenRecordScene = this.LIZ;
                    FrameLayout frameLayout4 = teenRecordScene.i;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mGameExtra");
                        frameLayout4 = null;
                    }
                    C0RB5.LIZ(frameLayout4);
                    final Activity activityRequireActivity2 = teenRecordScene.requireActivity();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityRequireActivity2.getWindow()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.063o
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityRequireActivity2.getWindow()).getViewTreeObserver(), this);
                        }
                    });
                    teenRecordScene.b.s0();
                }
            };
            recordLogicCallbackComponent.getClass();
            recordLogicCallbackComponent.s.setValue(interfaceC689680Quh);
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d016b, container, false);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root);
        this.f = frameLayout;
        this.b.e = frameLayout;
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oio);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oct);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ((Handler) this.k.getValue()).post(new Runnable() { // from class: X.0RB2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Point pointLg;
                InterfaceC690560Qw7 interfaceC690560Qw7;
                TeenRecordScene teenRecordScene = this.a;
                teenRecordScene.getClass();
                Context contextRequireSceneContext = teenRecordScene.requireSceneContext();
                FrameLayout frameLayout2 = teenRecordScene.i;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mGameExtra");
                    frameLayout2 = null;
                }
                C707560RiR c707560RiR = new C707560RiR(contextRequireSceneContext, teenRecordScene, null, frameLayout2);
                InterfaceC690560Qw7 interfaceC690560Qw72 = teenRecordScene.e;
                if (interfaceC690560Qw72 != null && (pointLg = interfaceC690560Qw72.lg()) != null && (interfaceC690560Qw7 = teenRecordScene.e) != null) {
                    C706150RgA c706150RgA = new C706150RgA(interfaceC690560Qw7.l0().getEffectController());
                    int i = pointLg.x;
                    int i2 = pointLg.y;
                    if (i != 0 && i2 != 0) {
                        c706150RgA.i = i;
                        c706150RgA.j = i2;
                    }
                    c707560RiR.LJIILJJIL(1, c706150RgA);
                }
            }
        });
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public TeenRecordScene(ActivityCallbackRegisterLogicComponent activityCallbackRegisterApi, RecordLogicCallbackComponent recordLogic, Intent intent, InterfaceC694490R5w activityDelegate) {
        Intrinsics.checkNotNullParameter(activityCallbackRegisterApi, "activityCallbackRegisterApi");
        Intrinsics.checkNotNullParameter(recordLogic, "recordLogic");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activityDelegate, "activityDelegate");
        this.a = activityCallbackRegisterApi;
        this.b = recordLogic;
        this.c = intent;
        this.d = activityDelegate;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 929));
        this.l = "RecordTab";
    }
}
