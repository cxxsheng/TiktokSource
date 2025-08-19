package com.ss.android.ugc.aweme.search.vos.component;

import X.C043H;
import X.C1172860gW9;
import X.C1173580gXJ;
import X.C1173590gXK;
import X.C1173730gXY;
import X.C1173820gXh;
import X.C1173900gXp;
import X.C1174090gY8;
import X.C1175630gac;
import X.C1GBK;
import X.C783002uv;
import X.RunnableC1173800gXf;
import X.RunnableC1173940gXt;
import Y.AObjectS164S0100000_26;
import Y.ATListenerS105S0101000_26;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.voice.VoiceSearchParams;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.vos.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.vos.model.VosAsrModule;
import com.ss.android.ugc.aweme.search.vos.panel.FullPanel;
import com.ss.android.ugc.aweme.search.vos.panel.FullPanel$interactionTouchListener$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS116S1300000_26;
import kotlin.jvm.internal.ALambdaS189S1200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class VosComponent {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public ViewGroup LIZJ;
    public FullPanel LIZLLL;
    public C043H LJ;
    public VosAsrModule LJFF;
    public final Handler LJI;
    public final C1173730gXY LJII;
    public final long LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public final RunnableC1173940gXt LJIIL;
    public final RunnableC1173800gXf LJIILIIL;
    public boolean LJIILJJIL;
    public final ATListenerS105S0101000_26 LJIILL;

    public final FullPanel LIZLLL() {
        FullPanel fullPanel = this.LIZLLL;
        if (fullPanel != null) {
            return fullPanel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("panel");
        return null;
    }

    public final ViewGroup LJ() {
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vosContainer");
        return null;
    }

    public final C043H LJFF() {
        C043H c043h = this.LJ;
        if (c043h != null) {
            return c043h;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vosEntrance");
        return null;
    }

    public final void LJIIIIZZ() {
        C1172860gW9.LIZJ("show_entrance", "mid_page");
        C043H c043hLJFF = LJFF();
        if (c043hLJFF != null) {
            c043hLJFF.setVisibility(0);
        }
        Boolean value = this.LJII.g.getValue();
        if (value == null || !value.booleanValue() || !this.LJII.s) {
            this.LJII.g.setValue(Boolean.TRUE);
        }
    }

    public final void LJI(String str) {
        C1172860gW9.LIZJ("hide_entrance", str);
        LJFF().setVisibility(8);
        this.LJII.g.setValue(Boolean.FALSE);
    }

    public final SearchResultParam LIZ(String str) {
        String str2;
        int i;
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(str);
        searchResultParam.setSearchFrom("voice_input_middle_page");
        searchResultParam.setVosId(this.LJII.o);
        TouchModeEnum touchModeEnum = this.LJII.u;
        if (touchModeEnum != null && (i = C1173590gXK.LIZ[touchModeEnum.ordinal()]) != 1 && i == 2) {
            str2 = "press";
        } else {
            str2 = "click";
        }
        searchResultParam.setVosTouchType(str2);
        searchResultParam.setEnterType(this.LJII.b);
        Intrinsics.checkNotNull(searchResultParam);
        return searchResultParam;
    }

    public final void LIZIZ(String str) {
        Boolean value = this.LJII.f.getValue();
        if (value != null && value.booleanValue()) {
            FullPanel fullPanelLIZLLL = LIZLLL();
            if (fullPanelLIZLLL != null) {
                fullPanelLIZLLL.LIZIZ().setVisibility(4);
                LottieAnimationView lottieAnimationView = fullPanelLIZLLL.LJIIJJI;
                if (lottieAnimationView != null) {
                    lottieAnimationView.pauseAnimation();
                }
            }
            this.LJII.f.setValue(Boolean.FALSE);
            C1174090gY8.LIZ(this.LJII.h, VosSignalEnum.CLOSE_PANEL);
            C1173730gXY c1173730gXY = this.LJII;
            c1173730gXY.b = null;
            c1173730gXY.j.setValue(new C783002uv("mid_page"));
            C1173730gXY c1173730gXY2 = this.LJII;
            c1173730gXY2.getClass();
            c1173730gXY2.o = "";
            this.LJII.s = false;
            if (str == null) {
                str = "";
            }
            C1172860gW9.LIZJ("close_panel", str);
        }
    }

    public final boolean LIZJ(String str, boolean z) {
        boolean z2;
        C1173730gXY c1173730gXY = this.LJII;
        if (!c1173730gXY.a) {
            FragmentActivity activity = this.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!EzPermission.isGranted(activity, "android.permission.RECORD_AUDIO")) {
                C1GBK.LJI(6, "do not have voice permission", null);
                z2 = false;
            } else {
                z2 = true;
            }
            c1173730gXY.a = z2;
            C1173730gXY c1173730gXY2 = this.LJII;
            boolean z3 = c1173730gXY2.a;
            if (!z3) {
                if (this.LJIIIZ) {
                    return z3;
                }
                this.LJIIIZ = true;
                final VoiceSearchParams voiceSearchParams = new VoiceSearchParams(c1173730gXY2.c, z, "", str, "");
                C1173730gXY c1173730gXY3 = this.LJII;
                final FragmentActivity activity2 = this.LIZ;
                final String voiceButtonPosition = c1173730gXY3.e;
                final C1173900gXp callback = (C1173900gXp) this.LJIIJ.getValue();
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(voiceButtonPosition, "voiceButtonPosition");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final C1175630gac c1175630gac = new C1175630gac(activity2);
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, TokenCert.Companion.with("bpea-voice_search_request_permission"));
                ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0gaa
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z4, List<String> list, List<String> list2) {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        C1175630gac c1175630gac2 = c1175630gac;
                        QmiHandler.removeCallbacksAndMessages2(c1175630gac2.LIZIZ, null);
                        if (c1175630gac2.LIZJ) {
                            c1175630gac2.LIZ.LIZJ();
                        }
                        c1175630gac2.LIZJ = false;
                        if (!z4) {
                            FragmentActivity fragmentActivity = activity2;
                            VoiceSearchParams voiceSearchParams2 = voiceSearchParams;
                            String voiceButtonPosition2 = voiceButtonPosition;
                            InterfaceC1175590gaY interfaceC1175590gaY = callback;
                            String str2 = voiceSearchParams2.LIZIZ;
                            String enterFrom = voiceSearchParams2.LIZLLL;
                            String str3 = voiceSearchParams2.LJ;
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            Intrinsics.checkNotNullParameter(voiceButtonPosition2, "voiceButtonPosition");
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("btm", str2);
                            eventMapBuilder.appendParam("enter_from", enterFrom);
                            eventMapBuilder.appendParam("voice_button_position", voiceButtonPosition2);
                            eventMapBuilder.appendParamIfNotEmpty("enter_type", str3);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("window_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "onWindowShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                            duxAlertDialogBuilder.title(fragmentActivity.getString(R.string.__res_0x7f117a1b, AppContextManager.INSTANCE.getStringAppName()));
                            duxAlertDialogBuilder.message(fragmentActivity.getString(R.string.__res_0x7f117a1a));
                            String string = fragmentActivity.getString(R.string.__res_0x7f117a18);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            duxAlertDialogBuilder.positiveButton(string, new ALambdaS116S1300000_26(fragmentActivity, voiceSearchParams2, voiceButtonPosition2, interfaceC1175590gaY, 4));
                            String string2 = fragmentActivity.getString(R.string.__res_0x7f117a19);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            duxAlertDialogBuilder.negativeButton(string2, new ALambdaS189S1200000_26(voiceSearchParams2, voiceButtonPosition2, interfaceC1175590gaY, 3));
                            duxAlertDialogBuilder.show();
                            InterfaceC1175590gaY interfaceC1175590gaY2 = callback;
                            if (interfaceC1175590gaY2 != null) {
                                interfaceC1175590gaY2.LIZLLL(voiceSearchParams);
                                return;
                            }
                            return;
                        }
                        InterfaceC1175590gaY interfaceC1175590gaY3 = callback;
                        if (interfaceC1175590gaY3 == null) {
                            return;
                        }
                        interfaceC1175590gaY3.LIZIZ(voiceSearchParams);
                    }
                });
            }
        }
        return this.LJII.a;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0gXt] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0gXf] */
    public VosComponent(FragmentActivity activity, Fragment fragment) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LJI = SearchTool.LJII();
        C1173730gXY c1173730gXY = (C1173730gXY) ViewModelProviders.of(activity).get(C1173730gXY.class);
        this.LJII = c1173730gXY;
        this.LJIIIIZZ = 450L;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1128));
        this.LJIIL = new Runnable() { // from class: X.0gXt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII.Zk1(TouchModeEnum.PRESS);
                C1174090gY8.LIZ(this.a.LJII.h, VosSignalEnum.CLICK_ENTRANCE);
                this.a.LJII(null, false);
            }
        };
        this.LJIILIIL = new Runnable() { // from class: X.0gXf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII.Zk1(TouchModeEnum.PRESS);
                C1174090gY8.LIZ(this.a.LJII.h, VosSignalEnum.CLICK_RESUME);
                FullPanel fullPanelLIZLLL = this.a.LIZLLL();
                if (fullPanelLIZLLL != null) {
                    fullPanelLIZLLL.LJIIIZ.getActionFadeOutUpAnim().start();
                }
            }
        };
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0gXu
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                View viewLIZIZ;
                FullPanel fullPanelLIZLLL = this.a.LIZLLL();
                if (fullPanelLIZLLL != null && (viewLIZIZ = fullPanelLIZLLL.LIZIZ()) != null && viewLIZIZ.getVisibility() == 0 && !z) {
                    C1174090gY8.LIZ(this.a.LJII.h, VosSignalEnum.NOT_FOCUSABLE);
                }
            }
        };
        ATListenerS105S0101000_26 aTListenerS105S0101000_26 = new ATListenerS105S0101000_26(this, 1);
        this.LJIILL = aTListenerS105S0101000_26;
        View viewInflate = View.inflate(activity, R.layout.__res_0x7f0d0e35, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LIZJ = viewGroup;
        ViewGroup viewGroupLJ = LJ();
        if (viewGroupLJ != null) {
            viewGroupLJ.setVisibility(0);
        }
        FullPanel fullPanel = new FullPanel(this);
        fullPanel.LJ = 17;
        this.LIZLLL = fullPanel;
        ViewGroup viewGroupLJ2 = LJ();
        if (viewGroupLJ2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroupLJ2, aTListenerS105S0101000_26);
        }
        C1173580gXJ.LIZIZ(c1173730gXY.i, fragment, new AObjectS164S0100000_26(this, 210));
        ViewGroup viewGroupLJ3 = LJ();
        if (viewGroupLJ3 != null && (viewTreeObserver = viewGroupLJ3.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener);
        }
        this.LJFF = new VosAsrModule(this);
        new C1173820gXh(this);
    }

    public final void LJII(String str, boolean z) {
        this.LJII.b = str;
        if (z) {
            if (!LIZJ(str, z)) {
                return;
            }
            C1174090gY8.LIZ(this.LJII.h, VosSignalEnum.TOUCH_DOWN);
            this.LJII.Zk1(TouchModeEnum.CLICK);
            C1174090gY8.LIZ(this.LJII.h, VosSignalEnum.CLICK_ENTRANCE);
        }
        this.LJIIJJI = true;
        ViewGroup viewGroupLJ = LJ();
        if (viewGroupLJ != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroupLJ, this.LJIILL);
        }
        FullPanel fullPanelLIZLLL = LIZLLL();
        if (fullPanelLIZLLL != null) {
            FullPanel$interactionTouchListener$1 fullPanel$interactionTouchListener$1 = fullPanelLIZLLL.LJIIL;
            boolean z2 = fullPanelLIZLLL.LIZ.LJIILJJIL;
            fullPanel$interactionTouchListener$1.d = z2;
            fullPanel$interactionTouchListener$1.e = z2;
            int i = fullPanelLIZLLL.LJ;
            if (i != 17) {
                if (i == 80) {
                    Guideline guideline = fullPanelLIZLLL.LJFF;
                    guideline.setGuidelinePercent(-1.0f);
                    guideline.setGuidelineEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 140, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    fullPanelLIZLLL.LIZ(fullPanelLIZLLL.LJI);
                }
            } else {
                fullPanelLIZLLL.LIZ(fullPanelLIZLLL.LJFF);
                fullPanelLIZLLL.LIZ(fullPanelLIZLLL.LJI);
            }
            fullPanelLIZLLL.LIZIZ().setVisibility(0);
            LottieAnimationView lottieAnimationView = fullPanelLIZLLL.LJIIJJI;
            if (lottieAnimationView != null) {
                lottieAnimationView.playAnimation();
            }
        }
        this.LJII.f.setValue(Boolean.TRUE);
        C1174090gY8.LIZ(this.LJII.h, VosSignalEnum.OPEN_PANEL);
        this.LJII.j.setValue(new C783002uv("full_panel"));
        C1173730gXY.Yk1(this.LJII);
        if (str == null) {
            str = "";
        }
        C1172860gW9.LIZJ("open_panel", str);
    }
}
