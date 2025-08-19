package com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel;

import X.C1200530hEm;
import X.C1201590hGU;
import X.C1202650hIC;
import X.C1203050hIq;
import X.C1203740hJx;
import X.C1203820hK5;
import X.C1205480hMl;
import X.C1205490hMm;
import X.C1205500hMn;
import X.C2016907oS;
import X.C515060K1t;
import X.InterfaceC1203140hIz;
import X.InterfaceC1205880hNP;
import Y.ACListenerS41S0100000_3;
import Y.AObserverS256S0100000_26;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CopilotPanelPresenter extends BaseAiInputPresenter {
    public final C1205490hMm i = new C1205490hMm();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 480));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 479));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 481));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11996m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 482));
    public InterfaceC1203140hIz n;

    public final C1203740hJx c0() {
        return (C1203740hJx) this.k.getValue();
    }

    public final C1205480hMl d0() {
        return (C1205480hMl) this.l.getValue();
    }

    public final void b0() {
        NextLiveData<String> nextLiveData;
        NextLiveData<C2016907oS> nextLiveData2;
        NextLiveData<String> nextLiveData3;
        NextLiveData<List<String>> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        C1205480hMl c1205480hMlD0 = d0();
        if (c1205480hMlD0 != null && (nextLiveData5 = c1205480hMlD0.k) != null) {
            nextLiveData5.setValue(Boolean.FALSE);
        }
        C1205480hMl c1205480hMlD02 = d0();
        if (c1205480hMlD02 != null && (nextLiveData4 = c1205480hMlD02.i) != null) {
            nextLiveData4.setValue(null);
        }
        C1205480hMl c1205480hMlD03 = d0();
        if (c1205480hMlD03 != null && (nextLiveData3 = c1205480hMlD03.h) != null) {
            nextLiveData3.setValue(null);
        }
        C1205480hMl c1205480hMlD04 = d0();
        if (c1205480hMlD04 != null && (nextLiveData2 = c1205480hMlD04.j) != null) {
            nextLiveData2.setValue(null);
        }
        C1205480hMl c1205480hMlD05 = d0();
        if (c1205480hMlD05 != null && (nextLiveData = c1205480hMlD05.g) != null) {
            nextLiveData.setValue(null);
        }
        InterfaceC1203140hIz interfaceC1203140hIz = this.n;
        if (interfaceC1203140hIz != null) {
            interfaceC1203140hIz.LLILZLL(false);
        }
    }

    public final void e0(String str) {
        boolean zBooleanValue;
        AiPageStateV2 value;
        boolean z;
        boolean zLJLIIL;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        NextLiveData<Boolean> nextLiveData;
        Boolean value2;
        NextLiveData<Boolean> nextLiveData2;
        Boolean value3;
        NextLiveData<AiPageStateV2> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        Boolean value4;
        C1205480hMl c1205480hMlD0 = d0();
        if (c1205480hMlD0 != null && (nextLiveData4 = c1205480hMlD0.l) != null && (value4 = nextLiveData4.getValue()) != null) {
            zBooleanValue = value4.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C1203740hJx c1203740hJxC0 = c0();
        if (c1203740hJxC0 != null && (nextLiveData3 = c1203740hJxC0.i) != null) {
            value = nextLiveData3.getValue();
        } else {
            value = null;
        }
        if (value == AiPageStateV2.CONVERSATION) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1203140hIz interfaceC1203140hIz = this.n;
        if (interfaceC1203140hIz != null) {
            zLJLIIL = interfaceC1203140hIz.LJLIIL();
        } else {
            zLJLIIL = false;
        }
        C1205480hMl c1205480hMlD02 = d0();
        if (c1205480hMlD02 != null && (nextLiveData2 = c1205480hMlD02.k) != null && (value3 = nextLiveData2.getValue()) != null) {
            zBooleanValue2 = value3.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        C1205480hMl c1205480hMlD03 = d0();
        if (c1205480hMlD03 != null && (nextLiveData = c1205480hMlD03.n) != null && (value2 = nextLiveData.getValue()) != null) {
            zBooleanValue3 = value2.booleanValue();
        } else {
            zBooleanValue3 = false;
        }
        C1205500hMn c1205500hMn = new C1205500hMn(zBooleanValue, z, zLJLIIL, zBooleanValue2, zBooleanValue3);
        C1205490hMm c1205490hMm = this.i;
        c1205490hMm.LIZ(c1205500hMn, str);
        InterfaceC1205880hNP interfaceC1205880hNP = c1205490hMm.LIZIZ;
        if (interfaceC1205880hNP != null) {
            interfaceC1205880hNP.shouldShow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0hND, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC1203140hIz interfaceC1203140hIz;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<String> nextLiveData3;
        MutableLiveData<C1203820hK5> mutableLiveData;
        NextLiveData<AiPageStateV2> nextLiveData4;
        NextLiveData<Unit> nextLiveData5;
        NextLiveData<Unit> nextLiveData6;
        NextLiveData<Boolean> nextLiveData7;
        NextLiveData<C1201590hGU> nextLiveData8;
        C1203050hIq c1203050hIq = (C1203050hIq) this.j.getValue();
        if (c1203050hIq != null) {
            interfaceC1203140hIz = c1203050hIq.b;
        } else {
            interfaceC1203140hIz = null;
        }
        this.n = interfaceC1203140hIz;
        if (interfaceC1203140hIz != null && d0() != null && this.f11996m.getValue() != null) {
            final QContext qContext = getQContext();
            final View view = getView();
            final C1205480hMl c1205480hMlD0 = d0();
            Intrinsics.checkNotNull(c1205480hMlD0);
            final C1200530hEm c1200530hEm = (C1200530hEm) this.f11996m.getValue();
            Intrinsics.checkNotNull(c1200530hEm);
            final InterfaceC1203140hIz interfaceC1203140hIz2 = this.n;
            Intrinsics.checkNotNull(interfaceC1203140hIz2);
            final ALambdaS963S0100000_26 aLambdaS963S0100000_26 = new ALambdaS963S0100000_26(this, 24);
            ?? r5 = new InterfaceC1205880hNP(qContext, view, c1205480hMlD0, c1200530hEm, interfaceC1203140hIz2, aLambdaS963S0100000_26) { // from class: X.0hND
                public final View LIZ;
                public final InterfaceC1203140hIz LIZIZ;
                public final Function2<? super View, ? super String, Unit> LIZJ;
                public final C1205770hNE LIZLLL;

                @Override // X.InterfaceC1205880hNP
                public final void shouldShow() {
                    C1205770hNE c1205770hNE = this.LIZLLL;
                    c1205770hNE.LIZIZ.setVisibility(0);
                    c1205770hNE.LJIIJJI.setVisibility(0);
                    c1205770hNE.LJIIL.setVisibility(0);
                    List<String> value = c1205770hNE.LIZJ.i.getValue();
                    if (value == null || value.isEmpty()) {
                        c1205770hNE.LJIIIZ.setVisibility(8);
                    }
                }

                public final void LIZ() {
                    C1205770hNE c1205770hNE = this.LIZLLL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1205770hNE.LJII, new ACListenerS41S0100000_3(c1205770hNE, 401));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1205770hNE.LJIIJ, new View.OnClickListener() { // from class: X.04jc
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1222504jc.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1222504jc viewOnClickListenerC1222504jc, View view2) {
                            String simpleName;
                            viewOnClickListenerC1222504jc.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1222504jc.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.inp.copilotpanel.str.OptionalManager$init$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_input_copilotpanel_strategy_OptionalManager$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1205770hNE.LJIIJJI, new ACListenerS41S0100000_3(c1205770hNE, 400));
                    c1205770hNE.LIZJ.j.observe(c1205770hNE.LIZ.activity(), new C06S1(new ALambdaS910S0100000_26(c1205770hNE, 256)));
                    c1205770hNE.LIZJ.h.observe(c1205770hNE.LIZ.activity(), new C06S1(new ALambdaS910S0100000_26(c1205770hNE, 257)));
                    c1205770hNE.LIZJ.i.observe(c1205770hNE.LIZ.activity(), new C06S1(new ALambdaS910S0100000_26(c1205770hNE, 258)));
                }

                {
                    Intrinsics.checkNotNullParameter(qContext, "qContext");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(c1205480hMlD0, "viewModel");
                    Intrinsics.checkNotNullParameter(c1200530hEm, "mobViewModel");
                    Intrinsics.checkNotNullParameter(interfaceC1203140hIz2, "inputProvider");
                    Intrinsics.checkNotNullParameter(aLambdaS963S0100000_26, "onClickListener");
                    this.LIZ = view;
                    this.LIZIZ = interfaceC1203140hIz2;
                    this.LIZJ = aLambdaS963S0100000_26;
                    ConstraintLayout rootView = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e8c);
                    Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
                    this.LIZLLL = new C1205770hNE(qContext, rootView, c1205480hMlD0, interfaceC1203140hIz2, c1200530hEm, aLambdaS963S0100000_26);
                }
            };
            r5.LIZ();
            final QContext qContext2 = getQContext();
            final View view2 = getView();
            final C1205480hMl c1205480hMlD02 = d0();
            Intrinsics.checkNotNull(c1205480hMlD02);
            final InterfaceC1203140hIz interfaceC1203140hIz3 = this.n;
            Intrinsics.checkNotNull(interfaceC1203140hIz3);
            InterfaceC1205880hNP interfaceC1205880hNP = new InterfaceC1205880hNP(qContext2, view2, c1205480hMlD02, interfaceC1203140hIz3) { // from class: X.0hMo
                public final View LIZ;
                public final InterfaceC1203140hIz LIZIZ;

                @Override // X.InterfaceC1205880hNP
                public final void shouldShow() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.e8b).setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.e7__res_0x7f0a25cd).setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.e8c).setVisibility(8);
                }

                {
                    Intrinsics.checkNotNullParameter(qContext2, "qContext");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(c1205480hMlD02, "viewModel");
                    Intrinsics.checkNotNullParameter(interfaceC1203140hIz3, "inputProvider");
                    this.LIZ = view2;
                    this.LIZIZ = interfaceC1203140hIz3;
                }
            };
            C1205490hMm c1205490hMm = this.i;
            c1205490hMm.getClass();
            c1205490hMm.LIZ.put("OPTIONAL", r5);
            c1205490hMm.LIZ.put("NONE", interfaceC1205880hNP);
            c1205490hMm.LIZ(new C1205500hMn(0), "NONE");
            InterfaceC1205880hNP interfaceC1205880hNP2 = c1205490hMm.LIZIZ;
            if (interfaceC1205880hNP2 != null) {
                interfaceC1205880hNP2.shouldShow();
            }
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData8 = c1202650hICZ.r) != null) {
            nextLiveData8.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 255)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData7 = c1202650hICZ2.o) != null) {
            nextLiveData7.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 251)));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData6 = c1202650hICZ3.p) != null) {
            nextLiveData6.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 252)));
        }
        C1202650hIC c1202650hICZ4 = Z();
        if (c1202650hICZ4 != null && (nextLiveData5 = c1202650hICZ4.q) != null) {
            nextLiveData5.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 253)));
        }
        C1203740hJx c1203740hJxC0 = c0();
        if (c1203740hJxC0 != null && (nextLiveData4 = c1203740hJxC0.i) != null) {
            nextLiveData4.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 254)));
        }
        C1203740hJx c1203740hJxC02 = c0();
        if (c1203740hJxC02 != null && (mutableLiveData = c1203740hJxC02.d) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 248)));
        }
        C1205480hMl c1205480hMlD03 = d0();
        if (c1205480hMlD03 != null && (nextLiveData3 = c1205480hMlD03.g) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 250)));
        }
        C1205480hMl c1205480hMlD04 = d0();
        if (c1205480hMlD04 != null && (nextLiveData2 = c1205480hMlD04.k) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 249)));
        }
        C1205480hMl c1205480hMlD05 = d0();
        if (c1205480hMlD05 != null && (nextLiveData = c1205480hMlD05.d) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C515060K1t(new ALambdaS910S0100000_26(this, 247)));
        }
        InterfaceC1203140hIz interfaceC1203140hIz4 = this.n;
        if (interfaceC1203140hIz4 != null) {
            interfaceC1203140hIz4.LJJJJZI(new AObserverS256S0100000_26(this, 36));
        }
        InterfaceC1203140hIz interfaceC1203140hIz5 = this.n;
        if (interfaceC1203140hIz5 != null) {
            interfaceC1203140hIz5.LJJLIL(new AObserverS256S0100000_26(this, 37));
        }
        InterfaceC1203140hIz interfaceC1203140hIz6 = this.n;
        if (interfaceC1203140hIz6 != null) {
            interfaceC1203140hIz6.LJJJJL(new AObserverS256S0100000_26(this, 35));
        }
    }
}
