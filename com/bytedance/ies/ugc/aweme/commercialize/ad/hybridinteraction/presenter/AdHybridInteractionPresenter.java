package com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.presenter;

import X.C08OV;
import X.C1509290pGm;
import X.C1544500qBZ;
import X.C1561460qcv;
import X.C1561470qcw;
import X.C1561540qd3;
import X.C1566240qkd;
import X.C1566250qke;
import X.C1570210qr2;
import X.C1572520qul;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C21401018iL;
import X.C215293197g;
import X.C929260aBF;
import X.C951690alQ;
import X.InterfaceC1561530qd2;
import X.InterfaceC1572460quf;
import X.RunnableC1572430quc;
import X.RunnableC1572440qud;
import Y.AObjectS168S0100000_31;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.util.VibrateUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdHybridInteractionPresenter extends BaseVHPresenter<C1566240qkd> {
    public C1572520qul h;
    public C1673740tY1 i;
    public final TransmitHandler j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7648m;
    public boolean n;
    public final C1561460qcv o;
    public boolean p;
    public boolean q;
    public final AObjectS168S0100000_31 r;
    public final AObjectS168S0100000_31 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS168S0100000_31 f7649t;
    public final Function1<Integer, Unit> u;
    public final Function1<C1509290pGm, Unit> v;
    public final Function2<Integer, Integer, Unit> w;
    public final RunnableC1572440qud x;
    public final RunnableC1572430quc y;

    public final boolean Z() {
        AdLynxContainerModel adLynxContainerModel;
        C1566240qkd c1566240qkd = (C1566240qkd) this.b;
        if (c1566240qkd != null && (adLynxContainerModel = c1566240qkd.e) != null && adLynxContainerModel.getLynxType() == 16) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        super.onUnBind();
    }

    public final void a0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheduleShowInteraction: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        this.n = false;
        QmiHandler.removeCallbacks2(this.j, this.y);
        this.y.run();
    }

    public AdHybridInteractionPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdHybridInteractionPresenter_<init>_handlerMain");
        this.j = transmitHandler;
        this.k = -1;
        this.l = -1;
        this.f7648m = -1;
        this.o = new C1561460qcv();
        this.r = new AObjectS168S0100000_31(this, 0);
        this.s = new AObjectS168S0100000_31(this, 1);
        this.f7649t = new AObjectS168S0100000_31(this, 2);
        this.u = new ALambdaS915S0100000_31(this, 97);
        this.v = new ALambdaS915S0100000_31(this, 96);
        this.w = new Function2<Integer, Integer, Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.presenter.AdHybridInteractionPresenter$interactionStateListener$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                Object objCreateFailure;
                Fragment fragment;
                ViewModelProvider viewModelProviderLIZ;
                C1572520qul c1572520qul;
                QArchLiveData<Integer> qArchLiveData;
                C1566240qkd c1566240qkd;
                Function0<Unit> function0;
                String str;
                C1566250qke c1566250qke;
                AdLynxContainerModel adLynxContainerModel;
                Integer numValueOf;
                boolean z;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interaction state: ");
                sb.append(iIntValue);
                sb.append(", ");
                sb.append(this.this$0.hashCode());
                AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
                AdHybridInteractionPresenter adHybridInteractionPresenter = this.this$0;
                try {
                    InterfaceC1572460quf interfaceC1572460qufLJIIZILJ = C215293197g.LIZIZ.LJIIZILJ();
                    if (interfaceC1572460qufLJIIZILJ != null && interfaceC1572460qufLJIIZILJ.LIZ(adHybridInteractionPresenter.getQContext().activity())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.ad.hyb10.pre.AdHybridInteractionPresenter$interactionStateListener$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                if (Intrinsics.areEqual(objCreateFailure, Boolean.TRUE)) {
                    if (iIntValue == 0) {
                        AdHybridInteractionPresenter adHybridInteractionPresenter2 = this.this$0;
                        C1566240qkd c1566240qkd2 = (C1566240qkd) adHybridInteractionPresenter2.b;
                        if ((c1566240qkd2 == null || (adLynxContainerModel = c1566240qkd2.e) == null || (numValueOf = Integer.valueOf(adLynxContainerModel.getLynxType())) == null || numValueOf.intValue() != 16) && (c1566240qkd = (C1566240qkd) adHybridInteractionPresenter2.b) != null && (function0 = c1566240qkd.k) != null) {
                            function0.invoke();
                        }
                        Lazy lazy = VibrateUtils.LIZ;
                        if (Build.VERSION.SDK_INT > 26) {
                            long[] jArr = {0, 1, 20, 21};
                            int[] iArr = {220, 220, 220, 220};
                            Vibrator vibrator = (Vibrator) VibrateUtils.LIZ.getValue();
                            if (vibrator != null) {
                                vibrator.vibrate(VibrationEffect.createWaveform(jArr, iArr, -1));
                            }
                        } else {
                            Vibrator vibrator2 = (Vibrator) VibrateUtils.LIZ.getValue();
                            if (vibrator2 != null) {
                                vibrator2.vibrate(60L);
                            }
                        }
                        if (this.this$0.Z()) {
                            str = "turn_east";
                        } else if (iIntValue2 != 1) {
                            if (iIntValue2 != 2) {
                                str = "";
                            } else {
                                str = "picture_click";
                            }
                        } else {
                            str = "picture_change";
                        }
                        C1566240qkd c1566240qkd3 = (C1566240qkd) this.this$0.b;
                        if (c1566240qkd3 != null) {
                            c1566250qke = c1566240qkd3.f;
                        } else {
                            c1566250qke = null;
                        }
                        if (c1566250qke != null) {
                            C19818112Zc c19818112ZcLIZ = C1570210qr2.LIZ(c1566250qke, "click");
                            c19818112ZcLIZ.LIZLLL(str, "refer");
                            c19818112ZcLIZ.LIZJ("turn", "trigger_method");
                            c19818112ZcLIZ.LJIIIZ();
                            IAdThirdTrackerDepend iAdThirdTrackerDepend = C1544500qBZ.LJI;
                            if (iAdThirdTrackerDepend != null) {
                                iAdThirdTrackerDepend.track(c19818112ZcLIZ.LIZIZ, c1566250qke.LJFF, StringsKt__StringNumberConversionsKt.toLongOrNull(c1566250qke.LIZJ), c1566250qke.LIZLLL, null);
                            }
                        }
                    }
                    C1566240qkd c1566240qkd4 = (C1566240qkd) this.this$0.b;
                    if (c1566240qkd4 != null && (fragment = c1566240qkd4.c) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class)) != null && (qArchLiveData = c1572520qul.b) != null) {
                        qArchLiveData.setValue(Integer.valueOf(iIntValue));
                    }
                    this.this$0.Y();
                } else {
                    AdALogHelper.LIZIZ("AdHybridInteraction", "block interaction!");
                }
                return Unit.INSTANCE;
            }
        };
        this.x = new RunnableC1572440qud(this);
        this.y = new RunnableC1572430quc(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter
    public final void U() {
        SensorManager sensorManager;
        SensorManager sensorManager2;
        Fragment fragment;
        C1673830tYA<C929260aBF> c1673830tYA;
        QArchLiveData<Boolean> qArchLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        this.q = true;
        C1566240qkd c1566240qkd = (C1566240qkd) this.b;
        if (c1566240qkd != null && (fragment = c1566240qkd.c) != null) {
            C1572520qul c1572520qul = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class);
            }
            this.h = c1572520qul;
            if (c1572520qul != null && (qArchLiveData = c1572520qul.a) != null) {
                qArchLiveData.observe(fragment, this.s);
            }
            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
            this.i = c1673740tY1LIZ;
            if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
                c1673830tYA.observe(fragment, this.f7649t, false);
            }
        }
        if (Z()) {
            final C1561460qcv c1561460qcv = this.o;
            C1561540qd3 c1561540qd3 = c1561460qcv.LJII;
            c1561540qd3.f = new InterfaceC1561530qd2() { // from class: X.0qd0
                @Override // X.InterfaceC1561530qd2
                public final void LIZ(int i) {
                    C1561460qcv c1561460qcv2 = c1561460qcv;
                    c1561460qcv2.LJIIIIZZ = i;
                    C1561540qd3 c1561540qd32 = c1561460qcv2.LJII;
                    SensorManager sensorManager3 = c1561540qd32.c;
                    if (sensorManager3 != null) {
                        sensorManager3.unregisterListener(c1561540qd32);
                    }
                }
            };
            Sensor sensor = c1561540qd3.d;
            if (sensor != null && (sensorManager2 = c1561540qd3.c) != null) {
                C1561540qd3.LIZ(sensorManager2, c1561540qd3, sensor);
            }
            Sensor sensor2 = c1561540qd3.e;
            if (sensor2 != null && (sensorManager = c1561540qd3.c) != null) {
                C1561540qd3.LIZ(sensorManager, c1561540qd3, sensor2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter
    public final void V() {
        Fragment fragment;
        ViewModelProvider viewModelProviderLIZ;
        C21401018iL c21401018iL;
        QArchLiveData<Integer> qArchLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnBind: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        this.p = false;
        this.l = -1;
        this.f7648m = -1;
        C1561460qcv c1561460qcv = this.o;
        View view = c1561460qcv.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        IRifleContainerViewHandler iRifleContainerViewHandler = c1561460qcv.LIZJ;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        Y();
        C1566240qkd c1566240qkd = (C1566240qkd) this.b;
        if (c1566240qkd != null && (fragment = c1566240qkd.c) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c21401018iL = (C21401018iL) viewModelProviderLIZ.get(C21401018iL.class)) != null && (qArchLiveData = c21401018iL.a) != null) {
            qArchLiveData.removeObserver(this.r);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter
    public final void W() {
        C1673830tYA<C929260aBF> c1673830tYA;
        QArchLiveData<Boolean> qArchLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelected: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        this.q = false;
        QmiHandler.removeCallbacks2(this.j, this.x);
        Y();
        C1566240qkd c1566240qkd = (C1566240qkd) this.b;
        if (c1566240qkd != null && c1566240qkd.c != null) {
            C1572520qul c1572520qul = this.h;
            if (c1572520qul != null && (qArchLiveData = c1572520qul.a) != null) {
                qArchLiveData.removeObserver(this.s);
            }
            C1673740tY1 c1673740tY1 = this.i;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.g) != null) {
                c1673830tYA.removeObserver(this.f7649t);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long X() {
        Object objCreateFailure;
        long jLongValue;
        try {
            Long l = (Long) ((C21401018iL) getQContext().vmOfFragment(C21401018iL.class)).c.getValue();
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            objCreateFailure = Long.valueOf(jLongValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.ad.hyb10.pre.adh4", "gplpos", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1L;
        }
        return ((Number) objCreateFailure).longValue();
    }

    public final void Y() {
        QArchLiveData<Integer> qArchLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideInteraction: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        QmiHandler.removeCallbacks2(this.j, this.y);
        C1572520qul c1572520qul = this.h;
        if (c1572520qul != null && (qArchLiveData = c1572520qul.c) != null) {
            qArchLiveData.setValue(null);
        }
        C1561460qcv c1561460qcv = this.o;
        IKitViewService iKitViewService = c1561460qcv.LIZLLL;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("hideContent", null);
        }
        View view = c1561460qcv.LIZIZ;
        if (view != null) {
            view.setVisibility(4);
        }
        C1561540qd3 c1561540qd3 = c1561460qcv.LJII;
        SensorManager sensorManager = c1561540qd3.c;
        if (sensorManager != null) {
            sensorManager.unregisterListener(c1561540qd3);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter
    public final void T() {
        int showButtonSeconds;
        ViewModelProvider viewModelProviderLIZ;
        C21401018iL c21401018iL;
        QArchLiveData<Integer> qArchLiveData;
        AdLynxContainerModel adLynxContainerModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderBind: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        this.p = true;
        C1566240qkd c1566240qkd = (C1566240qkd) this.b;
        if (c1566240qkd != null) {
            AdLynxContainerModel adLynxContainerModel2 = c1566240qkd.e;
            if (adLynxContainerModel2 != null) {
                showButtonSeconds = adLynxContainerModel2.getShowButtonSeconds();
            } else {
                showButtonSeconds = -1;
            }
            this.k = showButtonSeconds;
            C1566240qkd c1566240qkd2 = (C1566240qkd) this.b;
            if (c1566240qkd2 != null && (adLynxContainerModel = c1566240qkd2.e) != null && adLynxContainerModel.getLynxType() == 16) {
                this.k = 0;
            }
            this.o.LIZ(c1566240qkd, getQContext().getUiManager().rootView(), this.u, this.v, this.w);
            C1572920qvP logModel = c1566240qkd.g;
            Intrinsics.checkNotNullParameter(logModel, "logModel");
            C1572940qvR.LIZ(C1572920qvP.LIZ(logModel, "adtrace_bind")).LIZIZ();
            Fragment fragment = c1566240qkd.c;
            if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c21401018iL = (C21401018iL) viewModelProviderLIZ.get(C21401018iL.class)) != null && (qArchLiveData = c21401018iL.a) != null) {
                qArchLiveData.observe(fragment, this.r);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind: ");
        sb.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        super.onBind(qModel);
    }

    public final void b0(String str) {
        C1566250qke c1566250qke;
        QArchLiveData<String> qArchLiveData;
        C1566250qke c1566250qke2;
        QArchLiveData<String> qArchLiveData2;
        C1572920qvP c1572920qvP;
        Integer numValueOf;
        IKitViewService iKitViewService;
        String strInvoke;
        C1566250qke c1566250qke3;
        C1566250qke c1566250qke4;
        QArchLiveData<String> qArchLiveData3;
        C1566250qke c1566250qke5;
        QArchLiveData<String> qArchLiveData4;
        C1572920qvP c1572920qvP2;
        C1566240qkd c1566240qkd = (C1566240qkd) this.b;
        C1572920qvP c1572920qvP3 = null;
        if (c1566240qkd != null && (c1572920qvP2 = c1566240qkd.g) != null) {
            C1572940qvR.LIZ(C1572920qvP.LIZ(c1572920qvP2, "adtrace_try_show")).LIZIZ();
        }
        this.n = true;
        int i = this.l;
        if (i != 0) {
            if (i != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showInteraction:: load status not received: ");
                sb.append(hashCode());
                AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
                C1566240qkd c1566240qkd2 = (C1566240qkd) this.b;
                if (c1566240qkd2 != null) {
                    c1566250qke5 = c1566240qkd2.f;
                } else {
                    c1566250qke5 = null;
                }
                C1570210qr2.LIZIZ(c1566250qke5, "load_timeout");
                C1566240qkd c1566240qkd3 = (C1566240qkd) this.b;
                if (c1566240qkd3 != null) {
                    c1572920qvP3 = c1566240qkd3.g;
                }
                C1561470qcw.LIZIZ(c1572920qvP3, false, 2932, "load url not finished");
                C1572520qul c1572520qul = this.h;
                if (c1572520qul != null && (qArchLiveData4 = c1572520qul.d) != null) {
                    qArchLiveData4.setValue("load_timeout");
                }
            } else {
                int i2 = this.f7648m;
                if (i2 != 0) {
                    if (i2 != 1) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("showInteraction: cardStatus not received: ");
                        sb2.append(hashCode());
                        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb2));
                        C1566240qkd c1566240qkd4 = (C1566240qkd) this.b;
                        if (c1566240qkd4 != null) {
                            c1566250qke4 = c1566240qkd4.f;
                        } else {
                            c1566250qke4 = null;
                        }
                        C1570210qr2.LIZIZ(c1566250qke4, "load_timeout");
                        C1566240qkd c1566240qkd5 = (C1566240qkd) this.b;
                        if (c1566240qkd5 != null) {
                            c1572920qvP3 = c1566240qkd5.g;
                        }
                        C1561470qcw.LIZIZ(c1572920qvP3, false, 2933, "cardStatus not received");
                        C1572520qul c1572520qul2 = this.h;
                        if (c1572520qul2 != null && (qArchLiveData3 = c1572520qul2.d) != null) {
                            qArchLiveData3.setValue("load_timeout");
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("showInteraction: cardStatus success, ");
                        sb3.append(hashCode());
                        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb3));
                        C1566240qkd c1566240qkd6 = (C1566240qkd) this.b;
                        if (c1566240qkd6 != null && (c1566250qke3 = c1566240qkd6.f) != null) {
                            C19818112Zc c19818112ZcLIZ = C1570210qr2.LIZ(c1566250qke3, "othershow");
                            c19818112ZcLIZ.LIZLLL("turn_guide", "refer");
                            c19818112ZcLIZ.LIZJ("turn", "trigger_method");
                            c19818112ZcLIZ.LJIIIZ();
                        }
                        C1566240qkd c1566240qkd7 = (C1566240qkd) this.b;
                        if (c1566240qkd7 != null) {
                            c1572920qvP = c1566240qkd7.g;
                        } else {
                            c1572920qvP = null;
                        }
                        C1561470qcw.LIZIZ(c1572920qvP, true, null, null);
                        if (this.q && this.p) {
                            C1566240qkd c1566240qkd8 = (C1566240qkd) this.b;
                            if (c1566240qkd8 != null) {
                                String str2 = c1566240qkd8.a;
                                Function0<String> function0 = c1566240qkd8.l;
                                if (function0 != null) {
                                    strInvoke = function0.invoke();
                                } else {
                                    strInvoke = null;
                                }
                                if (str2 != null && strInvoke != null && !Intrinsics.areEqual(str2, strInvoke)) {
                                    AdALogHelper.LIZIZ("AdHybridInteraction", "showInteraction:: show fail, showingAweme != viewHolderAwemeId");
                                    EnsureManager.ensureNotReachHere("AdHybridInteraction: showing showingAweme != viewHolderAwemeId");
                                    return;
                                }
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("showInteraction:: show(), from: ");
                            sb4.append(str);
                            sb4.append(", ");
                            sb4.append(hashCode());
                            AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb4));
                            C1561460qcv c1561460qcv = this.o;
                            View view = c1561460qcv.LIZIZ;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            C1566240qkd c1566240qkd9 = c1561460qcv.LIZ;
                            if (c1566240qkd9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("model");
                                c1566240qkd9 = null;
                            }
                            AdLynxContainerModel adLynxContainerModel = c1566240qkd9.e;
                            if (adLynxContainerModel != null) {
                                numValueOf = Integer.valueOf(adLynxContainerModel.getLynxType());
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                return;
                            }
                            if (numValueOf.intValue() == 16) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("orientation", c1561460qcv.LJIIIIZZ);
                                IKitViewService iKitViewService2 = c1561460qcv.LIZLLL;
                                if (iKitViewService2 == null) {
                                    return;
                                }
                                iKitViewService2.sendEvent("showContent", jSONObject);
                                return;
                            }
                            if (numValueOf.intValue() != 9 || (iKitViewService = c1561460qcv.LIZLLL) == null) {
                                return;
                            }
                            iKitViewService.sendEvent("showContent", null);
                            return;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("showInteraction:: !isSelected || !isBond: ");
                        sb5.append(hashCode());
                        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb5));
                        EnsureManager.ensureNotReachHere("AdHybridInteraction: !isSelected || !isBond when try show");
                        return;
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("showInteraction:: cardStatus fail: ");
                    sb6.append(hashCode());
                    AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb6));
                    C1566240qkd c1566240qkd10 = (C1566240qkd) this.b;
                    if (c1566240qkd10 != null) {
                        c1566250qke2 = c1566240qkd10.f;
                    } else {
                        c1566250qke2 = null;
                    }
                    C1570210qr2.LIZIZ(c1566250qke2, "data_load_fail");
                    C1566240qkd c1566240qkd11 = (C1566240qkd) this.b;
                    if (c1566240qkd11 != null) {
                        c1572920qvP3 = c1566240qkd11.g;
                    }
                    C1561470qcw.LIZIZ(c1572920qvP3, false, 2934, "cardStatus fail");
                    C1572520qul c1572520qul3 = this.h;
                    if (c1572520qul3 != null && (qArchLiveData2 = c1572520qul3.d) != null) {
                        qArchLiveData2.setValue("data_load_fail");
                    }
                }
            }
        } else {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("showInteraction:: load status fail: ");
            sb7.append(hashCode());
            AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb7));
            C1566240qkd c1566240qkd12 = (C1566240qkd) this.b;
            if (c1566240qkd12 != null) {
                c1566250qke = c1566240qkd12.f;
            } else {
                c1566250qke = null;
            }
            C1570210qr2.LIZIZ(c1566250qke, "data_load_fail");
            C1566240qkd c1566240qkd13 = (C1566240qkd) this.b;
            if (c1566240qkd13 != null) {
                c1572920qvP3 = c1566240qkd13.g;
            }
            C1561470qcw.LIZIZ(c1572920qvP3, false, 2931, "load url fail");
            C1572520qul c1572520qul4 = this.h;
            if (c1572520qul4 != null && (qArchLiveData = c1572520qul4.d) != null) {
                qArchLiveData.setValue("data_load_fail");
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("showInteraction: !readyToShow(): ");
        sb8.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb8));
    }
}
