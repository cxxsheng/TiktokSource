package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui;

import X.AbstractC1203350hJK;
import X.C0KJ3;
import X.C0KJ4;
import X.C1185200gq3;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1202970hIi;
import X.C1203130hIy;
import X.C1203740hJx;
import X.C1203960hKJ;
import X.C1204770hLc;
import X.C1206640hOd;
import X.C1212000hXH;
import X.C412001cB;
import X.C895700YyD;
import X.C901220ZGz;
import X.C942103fU;
import X.InterfaceC1071550dsk;
import X.InterfaceC1191290gzs;
import X.InterfaceC1202480hHv;
import X.InterfaceC1202680hIF;
import X.InterfaceC1202750hIM;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.ButtonBuilder;
import com.ss.android.ugc.aweme.local_test.services.IPanelController;
import com.ss.android.ugc.aweme.local_test.services.ISearchInfoView;
import com.ss.android.ugc.aweme.local_test.services.PanelItemInfo;
import com.ss.android.ugc.aweme.local_test.services.SwitchBuilder;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.sug.SearchAiSug;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.presenter.AiSystemUiPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut.SearchAiDesktopWidgetUtil;
import com.ss.android.ugc.aweme.search.api.hubble.DefaultNewStyleServiceImpl;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public class SearchAiActivity extends SearchBusinessBaseActivity implements InterfaceC1191290gzs, ChainLifecycleOwner, InterfaceC1071550dsk {
    public static final /* synthetic */ int k = 0;
    public C0KJ4 e;
    public View g;
    public final ChainLifecycleOwner.Scope c = ChainLifecycleOwner.Scope.ACTIVITY;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 541));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 539));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 538));
    public final C1185200gq3 i = new C1185200gq3();
    public final QUIManager j = new QUIManager();

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner SR() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean useImmerseMode() {
        return false;
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner.Scope kL() {
        return this.c;
    }

    public final C1202970hIi Z3() {
        return (C1202970hIi) this.h.getValue();
    }

    @Override // android.app.Activity
    public final void finishAfterTransition() {
        if (getIntent().getBooleanExtra("enable_share_element_anim", false)) {
            finish();
        } else {
            super.finishAfterTransition();
        }
    }

    @Override // X.InterfaceC1071550dsk
    public final QIPresenter uN() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new QPresenter() { // from class: X.0hI9
            /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r11) {
                /*
                    r10 = this;
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r10.getQContext()
                    androidx.fragment.app.FragmentActivity r8 = r0.activity()
                    X.0hEm r0 = X.C895680YyB.LIZ(r8)
                    r5 = 0
                    if (r0 == 0) goto Le2
                    X.0hI3 r7 = r0.Yk1()
                L13:
                    X.0KJ4 r4 = X.C0KJ3.LIZ(r8)
                    if (r7 == 0) goto Ldf
                    com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r7.LIZ
                    if (r0 == 0) goto Ldf
                    java.lang.String r0 = r0.getEnterType()
                L21:
                    java.lang.String r2 = "seven_split_screen"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                    r3 = 2
                    r6 = 1
                    r9 = 2130773027(0x7f010423, float:1.714919E38)
                    if (r0 == 0) goto Lb4
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
                L32:
                    if (r0 == 0) goto L3e
                    int r1 = r0.intValue()
                    r0 = 2130772567(0x7f010257, float:1.7148256E38)
                    r8.overridePendingTransition(r1, r0)
                L3e:
                    if (r7 == 0) goto Ldd
                L40:
                    X.0hI8 r0 = r7.LIZJ
                    if (r0 == 0) goto L73
                    boolean r0 = r0.LJ
                    if (r0 != r6) goto L73
                    r8.postponeEnterTransition()
                    android.view.Window r0 = r8.getWindow()
                    android.transition.Transition r9 = r0.getSharedElementEnterTransition()
                    r0 = 200(0xc8, double:9.9E-322)
                    r9.setDuration(r0)
                    android.view.Window r0 = r8.getWindow()
                    r0.setReenterTransition(r5)
                    android.view.Window r0 = r8.getWindow()
                    android.transition.Transition r1 = r0.getEnterTransition()
                    if (r1 == 0) goto L71
                    X.0hIH r0 = new X.0hIH
                    r0.<init>()
                    r1.addListener(r0)
                L71:
                    if (r7 == 0) goto Ldd
                L73:
                    com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r7.LIZ
                    if (r0 == 0) goto Ldd
                    java.lang.String r0 = r0.getEnterType()
                L7b:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                    r2 = 2130773028(0x7f010424, float:1.7149191E38)
                    if (r0 == 0) goto L8d
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                L88:
                    if (r4 == 0) goto L8c
                    r4.a = r5
                L8c:
                    return
                L8d:
                    if (r7 == 0) goto L88
                    X.0hI8 r0 = r7.LIZJ
                    if (r0 == 0) goto L88
                    int r0 = r0.LIZIZ
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    if (r1 == 0) goto L88
                    int r0 = r1.intValue()
                    if (r0 != r6) goto La6
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                    goto L88
                La6:
                    int r0 = r1.intValue()
                    if (r0 != r3) goto L88
                    r0 = 2130773092(0x7f010464, float:1.714932E38)
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                    goto L88
                Lb4:
                    if (r7 == 0) goto Ldd
                    X.0hI8 r0 = r7.LIZJ
                    if (r0 == 0) goto L40
                    int r0 = r0.LIZIZ
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    if (r1 == 0) goto L3e
                    int r0 = r1.intValue()
                    if (r0 != r6) goto Lce
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
                    goto L32
                Lce:
                    int r0 = r1.intValue()
                    if (r0 != r3) goto L3e
                    r0 = 2130773095(0x7f010467, float:1.7149327E38)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    goto L32
                Ldd:
                    r0 = r5
                    goto L7b
                Ldf:
                    r0 = r5
                    goto L21
                Le2:
                    r7 = r5
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1202620hI9.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        });
        qGroupPresenter2.add(new AiSystemUiPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C1202970hIi c1202970hIiZ3 = Z3();
        if (c1202970hIiZ3 != null) {
            C1206640hOd c1206640hOd = c1202970hIiZ3.h;
            if (c1206640hOd != null) {
                c1206640hOd.onPause();
            }
            C1204770hLc c1204770hLc = c1202970hIiZ3.o;
            if (c1204770hLc != null) {
                c1204770hLc.LIZLLL = true;
            }
        }
        ISearchInfoView.DefaultImpls.hideSearchInfoView$default(LocalTest.get().getSearchInfoView(), false, 1, null);
        DefaultNewStyleServiceImpl.LIZJ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        C1204770hLc c1204770hLc;
        KeyboardStatePopupWindow keyboardStatePopupWindow;
        super.onStop();
        C1202970hIi c1202970hIiZ3 = Z3();
        if (c1202970hIiZ3 != null && (c1204770hLc = c1202970hIiZ3.o) != null && (keyboardStatePopupWindow = c1204770hLc.LIZJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(keyboardStatePopupWindow.getContentView().getViewTreeObserver(), keyboardStatePopupWindow);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.sea351", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public View Y3() {
        View viewZ3;
        if (this.g == null) {
            boolean z = C942103fU.LIZ;
            if (C942103fU.LIZ) {
                viewZ3 = getLayoutInflater().inflate(R.layout.__res_0x7f0d2ecf, (ViewGroup) null);
            } else {
                viewZ3 = Z3();
            }
            this.g = viewZ3;
            if (viewZ3 != null) {
                this.j.init((QUIModule) new RootUIModule(viewZ3, this), (Context) this, true);
                QUIManager qUIManager = this.j;
                Bundle extras = getIntent().getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                qUIManager.bind(RootUIModule.class, new C895700YyD(this, extras));
            }
        }
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        String enterFrom;
        C1202560hI3 pageConfig;
        EnterMobParams enterMobParams;
        Integer num;
        super.finish();
        C0KJ4 c0kj4 = this.e;
        if (c0kj4 != null && (num = c0kj4.a) != null) {
            overridePendingTransition(0, num.intValue());
        }
        if (ActivityStack.getMainActivity() == null && ActivityStack.getActivityStack().length == 1) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://search");
            smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            C1202970hIi c1202970hIiZ3 = Z3();
            if (c1202970hIiZ3 != null && (pageConfig = c1202970hIiZ3.getPageConfig()) != null && (enterMobParams = pageConfig.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            smartRouteBuildRoute.withParam("enter_from", enterFrom);
            smartRouteBuildRoute.withParam("widget_type", getIntent().getStringExtra("widget_type"));
            smartRouteBuildRoute.withParam("add_widget_type", getIntent().getStringExtra("add_widget_type"));
            smartRouteBuildRoute.open();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        long j;
        C1203130hIy operationVM;
        C1202970hIi c1202970hIiZ3 = Z3();
        if (c1202970hIiZ3 != null) {
            if (C901220ZGz.LIZ && (operationVM = c1202970hIiZ3.getOperationVM()) != null && operationVM.Zk1()) {
                C1203130hIy operationVM2 = c1202970hIiZ3.getOperationVM();
                if (operationVM2 != null) {
                    operationVM2.Yk1(null, false);
                    return;
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1203740hJx pageSwitchVM = c1202970hIiZ3.getPageSwitchVM();
            if (pageSwitchVM != null) {
                j = pageSwitchVM.a;
            } else {
                j = 0;
            }
            long j2 = jCurrentTimeMillis - j;
            if (SearchAiDesktopWidgetUtil.LIZ(j2)) {
                SearchAiDesktopWidgetUtil.LIZIZ(j2, AFLambdaS324S0000000_26.get$arr$(623));
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws IllegalStateException, JSONException {
        SearchAiViewModel searchAiViewModelLIZJ;
        SearchAIInputEditBar searchAIInputEditBar;
        List<InterfaceC1202480hHv> list;
        super.onDestroy();
        this.j.unbind(RootUIModule.class);
        C1202970hIi c1202970hIiZ3 = Z3();
        if (c1202970hIiZ3 != null) {
            SearchAiSug searchAiSug = c1202970hIiZ3.g;
            if (searchAiSug != null && (searchAiViewModelLIZJ = searchAiSug.LIZJ()) != null && (searchAIInputEditBar = searchAiViewModelLIZJ.E) != null && (list = searchAIInputEditBar.LJII) != null) {
                ((ArrayList) list).remove(searchAiSug);
            }
            C1206640hOd c1206640hOd = c1202970hIiZ3.h;
            if (c1206640hOd != null) {
                c1206640hOd.onDestroy();
            }
            EventBusWrapper.unregister(c1202970hIiZ3);
            C1204770hLc c1204770hLc = c1202970hIiZ3.o;
            if (c1204770hLc != null) {
                c1204770hLc.LIZIZ();
            }
            AbstractC1203350hJK abstractC1203350hJK = c1202970hIiZ3.f3066m;
            if (abstractC1203350hJK != null) {
                abstractC1203350hJK.LJIIIIZZ();
            }
        }
        int i = C1212000hXH.LIZ;
        int[] iArr = {2, 8, 1, 16};
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            if (i3 != 1) {
                if (i3 != 8) {
                    if (i3 == 16) {
                        JatoXL.resetRenderThread();
                    }
                } else {
                    JatoXL.stopBlockGc("search_ai_scene");
                }
            } else {
                JatoXL.resetCoreBind();
            }
            i2++;
        } while (i2 < 4);
    }

    @Override // android.app.Activity
    public void onEnterAnimationComplete() {
        String enterMethod;
        C1202970hIi c1202970hIiZ3;
        C1202560hI3 pageConfig;
        C1202610hI8 c1202610hI8;
        C1202560hI3 pageConfig2;
        EnterMobParams enterMobParams;
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        C1202970hIi c1202970hIiZ32 = Z3();
        if (c1202970hIiZ32 != null && (pageConfig2 = c1202970hIiZ32.getPageConfig()) != null && (enterMobParams = pageConfig2.LIZ) != null) {
            enterMethod = enterMobParams.getEnterMethod();
        } else {
            enterMethod = null;
        }
        if (Intrinsics.areEqual(enterMethod, "long_press_voice_search") && ((c1202970hIiZ3 = Z3()) == null || (pageConfig = c1202970hIiZ3.getPageConfig()) == null || (c1202610hI8 = pageConfig.LIZJ) == null || !c1202610hI8.LJ)) {
            EventBusWrapper.post(new C412001cB(0));
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0103  */
    @Override // com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity.onResume():void");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        boolean zIsInMultiWindowMode;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.sea351", "INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            zIsInMultiWindowMode = isInMultiWindowMode();
        } else {
            zIsInMultiWindowMode = false;
        }
        if (SearchAiFoldAndPadUtils.LIZIZ() || SearchAiFoldAndPadUtils.LIZJ()) {
            this.i.LIZIZ(zIsInMultiWindowMode, newConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ViewGroup viewGroup;
        ISearchInfoView searchInfoView;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.e = C0KJ3.LIZ(this);
        C1200530hEm c1200530hEm = (C1200530hEm) this.d.getValue();
        if (c1200530hEm != null) {
            Object pageConfig = this.f.getValue();
            Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
            c1200530hEm.a.setValue(pageConfig);
            c1200530hEm.b = false;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, Y3());
        if (SearchTool.LJIIJJI()) {
            View view = this.g;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (searchInfoView = LocalTest.get().getSearchInfoView()) != null) {
                searchInfoView.addSearchInfoView(this, viewGroup);
            }
            ISearchInfoView searchInfoView2 = LocalTest.get().getSearchInfoView();
            if (searchInfoView2 != null) {
                searchInfoView2.setSearchInfoViewText("\n本地工具");
            }
            IPanelController searchPanel = LocalTest.get().getSearchPanel();
            if (searchPanel != null) {
                searchPanel.registerButton(this, new ButtonBuilder() { // from class: X.0hMT
                    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                    public final PanelItemInfo initPanelInfo() {
                        return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS857S0100000_26(this.LIZ, 540), "markdown 测试", "", "jiangzilai.zilai");
                    }
                });
            }
            boolean z = C1203960hKJ.LIZ;
            IPanelController searchPanel2 = LocalTest.get().getSearchPanel();
            if (searchPanel2 != null) {
                searchPanel2.registerButton(this, new ButtonBuilder() { // from class: X.0hMQ
                    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                    public final PanelItemInfo initPanelInfo() {
                        return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS857S0100000_26(this, 772), "[AI搜] 清理本地缓存", "", "jiangzilai.zilai");
                    }
                });
            }
            IPanelController searchPanel3 = LocalTest.get().getSearchPanel();
            if (searchPanel3 != null) {
                searchPanel3.registerSwitch(this, new SwitchBuilder() { // from class: X.0hKU
                    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                    public final PanelItemInfo initPanelInfo() {
                        return new SwitchBuilder.Companion.SwitchButtonInfo(C1203960hKJ.LIZIZ, new ALambdaS910S0100000_26(this, 379), "[AI搜] 不保存历史记录", "", "");
                    }
                });
            }
            IPanelController searchPanel4 = LocalTest.get().getSearchPanel();
            if (searchPanel4 != null) {
                searchPanel4.registerSwitch(this, new SwitchBuilder() { // from class: X.0hKS
                    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                    public final PanelItemInfo initPanelInfo() {
                        return new SwitchBuilder.Companion.SwitchButtonInfo(C1203960hKJ.LIZJ, new ALambdaS910S0100000_26(this, 380), "[AI搜] 展示 debug 工具", "", "");
                    }
                });
            }
        }
        if (SearchAiFoldAndPadUtils.LIZIZ() || SearchAiFoldAndPadUtils.LIZJ()) {
            this.i.LIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        List<Activity> listReversed;
        C1202610hI8 c1202610hI8;
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC1202750hIM interfaceC1202750hIMLJIIJJI;
        super.onNewIntent(intent);
        C1202970hIi c1202970hIiZ3 = Z3();
        C1202560hI3 c1202560hI3Yk1 = null;
        if (c1202970hIiZ3 != null) {
            SearchAiViewModel viewModel = c1202970hIiZ3.getViewModel();
            if (viewModel != null && (interfaceC1202680hIFYk1 = viewModel.Yk1()) != null && (interfaceC1202750hIMLJIIJJI = interfaceC1202680hIFYk1.LJIIJJI()) != null) {
                interfaceC1202750hIMLJIIJJI.LLLZLL();
            }
            C1203130hIy operationVM = c1202970hIiZ3.getOperationVM();
            if (operationVM != null) {
                operationVM.Yk1(null, false);
            }
        }
        if (intent == null) {
            return;
        }
        C1202560hI3 c1202560hI3A4 = a4(intent);
        C1200530hEm c1200530hEm = (C1200530hEm) this.d.getValue();
        if (c1200530hEm != null) {
            c1202560hI3Yk1 = c1200530hEm.Yk1();
        }
        if ((!c1202560hI3A4.LIZIZ.LIZ()) || c1202560hI3Yk1 == null || (c1202610hI8 = c1202560hI3Yk1.LIZJ) == null || c1202560hI3A4.LIZJ.LIZLLL != c1202610hI8.LIZLLL || (c1202560hI3A4.LIZJ.LIZLLL == 2 && !Intrinsics.areEqual(c1202560hI3A4.LIZ.getGroupId(), c1202560hI3Yk1.LIZ.getGroupId()))) {
            finish();
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNull(activityStack);
            List mutableList = ArraysKt___ArraysKt.toMutableList(activityStack);
            if (mutableList != null && (listReversed = CollectionsKt___CollectionsKt.reversed(mutableList)) != null) {
                boolean z = true;
                for (Activity activity : listReversed) {
                    if (activity instanceof SearchAiActivity) {
                        z = false;
                    } else if (z && (activity instanceof DetailActivity)) {
                        ((DetailActivity) activity).finish();
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        }
        C1200530hEm c1200530hEm2 = (C1200530hEm) this.d.getValue();
        if (c1200530hEm2 != null) {
            c1200530hEm2.a.setValue(c1202560hI3A4);
            c1200530hEm2.b = false;
        }
        C1200530hEm c1200530hEm3 = (C1200530hEm) this.d.getValue();
        if (c1200530hEm3 != null) {
            c1200530hEm3.c = true;
        }
        C1202970hIi c1202970hIiZ32 = Z3();
        if (c1202970hIiZ32 != null) {
            c1202970hIiZ32.LIZJ(c1202560hI3A4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1202560hI3 a4(android.content.Intent r50) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity.a4(android.content.Intent):X.0hI3");
    }
}
