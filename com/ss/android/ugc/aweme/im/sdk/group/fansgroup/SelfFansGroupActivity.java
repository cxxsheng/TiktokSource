package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C0FQE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C1830460xcn;
import X.C1835540xkz;
import X.C1835670xlC;
import X.C1837020xnN;
import X.C1847060y3Z;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C398280Fcl;
import X.InterfaceC1847080y3b;
import X.InterfaceC398260Fcj;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS173S0100000_36;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class SelfFansGroupActivity extends IMCustomUiModeActivity implements InterfaceC398260Fcj, WeakHandler.IHandler {
    public static final /* synthetic */ int l = 0;
    public SelfFansGroupViewModel f;
    public C1835540xkz g;
    public boolean h;
    public boolean k;
    public final /* synthetic */ C1847060y3Z c = new C1847060y3Z(0);
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 494));
    public boolean i = true;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 495));

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.c.getDp(i);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final ImTextTitleBar a4() {
        return (ImTextTitleBar) this.e.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    @Deprecated(message = "为了适配沉浸式状态栏，不走该方法")
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060004);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        SelfFansGroupViewModel selfFansGroupViewModel = this.f;
        if (selfFansGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel = null;
        }
        if (selfFansGroupViewModel.L) {
            overridePendingTransition(0, R.anim.__res_0x7f010405);
        } else {
            overridePendingTransition(0, R.anim.slide_out_right);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        SelfFansGroupViewModel selfFansGroupViewModel = this.f;
        if (selfFansGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel = null;
        }
        if (selfFansGroupViewModel.L) {
            overridePendingTransition(0, R.anim.__res_0x7f010405);
        } else {
            overridePendingTransition(0, R.anim.slide_out_right);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode, com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Scope> X3() {
        /*
            r3 = this;
            android.content.Intent r2 = r3.getIntent()
            if (r2 == 0) goto L2d
            java.lang.String r1 = "dark_mode"
            r0 = 0
            int r0 = r2.getIntExtra(r1, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L2d
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L23
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Mode r1 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode.LIGHT
        L1c:
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Scope r0 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Scope.GLOBAL
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L23:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L2d
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Mode r1 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode.DARK
            goto L1c
        L2d:
            com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity$Mode r1 = com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity.Mode.DEFAULT
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity.X3():kotlin.Pair");
    }

    public final String c4() throws Resources.NotFoundException {
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            String string = getResources().getString(R.string.__res_0x7f113de9);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (C0FQE.LIZIZ().getCanCreatePublicGroup()) {
            String string2 = getResources().getString(R.string.__res_0x7f113de2);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy：this Activity is:");
        sb.append(this);
        IMLog.i("SelfFansGroupEducationFragment", StringBuilderCache.release(sb));
        super.onDestroy();
        EventBusWrapper.unregister(this);
        ImmersionBar.with(this).destroy();
        ImMonitorHelper.LIZJ("im_self_fans_group_activity");
        PlatformAbility.LIZIZ.getLive().LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.fan.sel16", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.fan.sel16", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        Intent intent = getIntent();
        if (intent != null && intent.getIntExtra("need_float_mode", 0) == 1) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
            return;
        }
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
        immersionBarWith2.statusBarColor(R.color.transparent);
        immersionBarWith2.statusBarDarkFont(true ^ C1865790yXm.LJIILJJIL());
        immersionBarWith2.fitsSystemWindows(false);
        immersionBarWith2.init();
    }

    public final void Z3() {
        SelfFansGroupViewModel selfFansGroupViewModel = this.f;
        SelfFansGroupViewModel selfFansGroupViewModel2 = null;
        if (selfFansGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel = null;
        }
        if (selfFansGroupViewModel.f10725O <= 0) {
            SelfFansGroupViewModel selfFansGroupViewModel3 = this.f;
            if (selfFansGroupViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                selfFansGroupViewModel2 = selfFansGroupViewModel3;
            }
            selfFansGroupViewModel2.bl1();
            return;
        }
        SelfFansGroupViewModel selfFansGroupViewModel4 = this.f;
        if (selfFansGroupViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel4 = null;
        }
        selfFansGroupViewModel4.g.setValue(Boolean.TRUE);
        Handler handler = (Handler) this.j.getValue();
        Runnable runnable = new Runnable() { // from class: X.0xlA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SelfFansGroupViewModel selfFansGroupViewModel5 = this.a.f;
                if (selfFansGroupViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    selfFansGroupViewModel5 = null;
                }
                selfFansGroupViewModel5.bl1();
            }
        };
        SelfFansGroupViewModel selfFansGroupViewModel5 = this.f;
        if (selfFansGroupViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            selfFansGroupViewModel2 = selfFansGroupViewModel5;
        }
        handler.postDelayed(runnable, selfFansGroupViewModel2.f10725O * 1000);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume：Activity :");
        sb.append(this);
        IMLog.i("SelfFansGroupEducationFragment", StringBuilderCache.release(sb));
        super.onResume();
        SelfFansGroupViewModel selfFansGroupViewModel = null;
        if (this.h) {
            SelfFansGroupViewModel selfFansGroupViewModel2 = this.f;
            if (selfFansGroupViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                selfFansGroupViewModel2 = null;
            }
            if (selfFansGroupViewModel2.f10725O > 0) {
                SelfFansGroupViewModel selfFansGroupViewModel3 = this.f;
                if (selfFansGroupViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    selfFansGroupViewModel3 = null;
                }
                selfFansGroupViewModel3.g.setValue(Boolean.TRUE);
                Handler handler = (Handler) this.j.getValue();
                Runnable runnable = new Runnable() { // from class: X.0xl9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SelfFansGroupActivity selfFansGroupActivity = this.a;
                        selfFansGroupActivity.h = false;
                        SelfFansGroupViewModel selfFansGroupViewModel4 = selfFansGroupActivity.f;
                        if (selfFansGroupViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            selfFansGroupViewModel4 = null;
                        }
                        selfFansGroupViewModel4.cl1();
                    }
                };
                SelfFansGroupViewModel selfFansGroupViewModel4 = this.f;
                if (selfFansGroupViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    selfFansGroupViewModel = selfFansGroupViewModel4;
                }
                handler.postDelayed(runnable, selfFansGroupViewModel.f10725O * 1000);
            } else {
                this.h = false;
                SelfFansGroupViewModel selfFansGroupViewModel5 = this.f;
                if (selfFansGroupViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    selfFansGroupViewModel = selfFansGroupViewModel5;
                }
                selfFansGroupViewModel.cl1();
            }
        } else if (!this.i) {
            SelfFansGroupViewModel selfFansGroupViewModel6 = this.f;
            if (selfFansGroupViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                selfFansGroupViewModel = selfFansGroupViewModel6;
            }
            selfFansGroupViewModel.ml1();
        } else {
            SelfFansGroupViewModel selfFansGroupViewModel7 = this.f;
            if (selfFansGroupViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                selfFansGroupViewModel = selfFansGroupViewModel7;
            }
            if (Intrinsics.areEqual(selfFansGroupViewModel.F, "operation_link")) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", selfFansGroupViewModel.F);
                String str = selfFansGroupViewModel.H;
                if (str == null) {
                    str = "";
                }
                c1849320y7D.LJJIFFI("schema_link", str);
                C1866710yZG.LJFF("enter_my_fan_group_list", c1849320y7D.builder());
            }
        }
        this.i = false;
    }

    @Subscribe
    public final void onFinishEvent(C1835670xlC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("SelfFansGroupActivity", "onFinshEvent LiveFinishSelfGroupActEvent");
        finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.c.LIZ(new ALambdaS212S1100000_36(this, name, 27));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Subscribe
    public final void onRefreshEvent(C1830460xcn c1830460xcn) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChangeEvent call ");
        SelfFansGroupViewModel selfFansGroupViewModel = null;
        if (c1830460xcn != null) {
            str = c1830460xcn.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog.i("SelfFansGroupActivity", StringBuilderCache.release(sb));
        SelfFansGroupViewModel selfFansGroupViewModel2 = this.f;
        if (selfFansGroupViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel2 = null;
        }
        selfFansGroupViewModel2.gl1().clear();
        selfFansGroupViewModel2.fl1().clear();
        selfFansGroupViewModel2.el1().clear();
        selfFansGroupViewModel2.w.clear();
        selfFansGroupViewModel2.j.setValue(Boolean.FALSE);
        this.h = true;
        SelfFansGroupViewModel selfFansGroupViewModel3 = this.f;
        if (selfFansGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            selfFansGroupViewModel = selfFansGroupViewModel3;
        }
        selfFansGroupViewModel.C = true;
    }

    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        boolean z;
        boolean z2;
        boolean z3;
        int intExtra;
        ViewGroup.LayoutParams layoutParams;
        String name = SelfFansGroupActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ImMonitorHelper.LIZIZ("im_self_fans_group_activity");
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savedInstanceState:");
        sb.append(bundle);
        IMLog.i("SelfFansGroupEducationFragment", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1666);
        this.f = (SelfFansGroupViewModel) ViewModelProviders.of(this).get(SelfFansGroupViewModel.class);
        this.g = (C1835540xkz) ViewModelProviders.of(this).get(C1835540xkz.class);
        SelfFansGroupViewModel selfFansGroupViewModel = this.f;
        if (selfFansGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel = null;
        }
        C1835540xkz c1835540xkz = this.g;
        if (c1835540xkz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelCreateInfo");
            c1835540xkz = null;
        }
        selfFansGroupViewModel.a = c1835540xkz;
        SelfFansGroupViewModel selfFansGroupViewModel2 = this.f;
        if (selfFansGroupViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel2 = null;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "personal_homepage";
        }
        selfFansGroupViewModel2.getClass();
        selfFansGroupViewModel2.K = Intrinsics.areEqual(stringExtra, "live");
        selfFansGroupViewModel2.F = stringExtra;
        SelfFansGroupViewModel selfFansGroupViewModel3 = this.f;
        if (selfFansGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel3 = null;
        }
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra("enter_method")) == null) {
            stringExtra2 = "";
        }
        selfFansGroupViewModel3.getClass();
        selfFansGroupViewModel3.G = stringExtra2;
        SelfFansGroupViewModel selfFansGroupViewModel4 = this.f;
        if (selfFansGroupViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel4 = null;
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            stringExtra3 = intent3.getStringExtra("schema_link");
        } else {
            stringExtra3 = null;
        }
        selfFansGroupViewModel4.H = stringExtra3;
        SelfFansGroupViewModel selfFansGroupViewModel5 = this.f;
        if (selfFansGroupViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel5 = null;
        }
        Intent intent4 = getIntent();
        if (intent4 != null) {
            stringExtra4 = intent4.getStringExtra("source");
        } else {
            stringExtra4 = null;
        }
        selfFansGroupViewModel5.I = stringExtra4;
        SelfFansGroupViewModel selfFansGroupViewModel6 = this.f;
        if (selfFansGroupViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel6 = null;
        }
        Intent intent5 = getIntent();
        if (intent5 != null && intent5.getIntExtra("hide_create_button", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        selfFansGroupViewModel6.f10724J = z;
        SelfFansGroupViewModel selfFansGroupViewModel7 = this.f;
        if (selfFansGroupViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel7 = null;
        }
        Intent intent6 = getIntent();
        if (intent6 != null && intent6.getIntExtra("need_float_mode", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        selfFansGroupViewModel7.L = z2;
        SelfFansGroupViewModel selfFansGroupViewModel8 = this.f;
        if (selfFansGroupViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel8 = null;
        }
        Intent intent7 = getIntent();
        float floatExtra = 1.0f;
        if (intent7 != null) {
            floatExtra = intent7.getFloatExtra("panel_height_bias", 1.0f);
        }
        selfFansGroupViewModel8.M = floatExtra;
        SelfFansGroupViewModel selfFansGroupViewModel9 = this.f;
        if (selfFansGroupViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel9 = null;
        }
        Intent intent8 = getIntent();
        if (intent8 != null && intent8.getIntExtra("restore_edit_info_in_live_room", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        selfFansGroupViewModel9.N = z3;
        SelfFansGroupViewModel selfFansGroupViewModel10 = this.f;
        if (selfFansGroupViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel10 = null;
        }
        Intent intent9 = getIntent();
        if (intent9 != null) {
            intExtra = intent9.getIntExtra("force_loading_time", 0);
        } else {
            intExtra = 0;
        }
        selfFansGroupViewModel10.f10725O = intExtra;
        SelfFansGroupViewModel selfFansGroupViewModel11 = this.f;
        if (selfFansGroupViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel11 = null;
        }
        if (selfFansGroupViewModel11.L) {
            overridePendingTransition(R.anim.__res_0x7f010404, 0);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(ContextCompat.getDrawable(this, R.drawable.im_activity_self_fans_group_half_panel_bg));
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.d0e);
            if (view_$_findCachedViewById2 != null && (layoutParams = view_$_findCachedViewById2.getLayoutParams()) != null) {
                float screenHeight = ScreenUtil.INSTANCE.getScreenHeight();
                SelfFansGroupViewModel selfFansGroupViewModel12 = this.f;
                if (selfFansGroupViewModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    selfFansGroupViewModel12 = null;
                }
                layoutParams.height = (int) (screenHeight * selfFansGroupViewModel12.M);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.root_view);
            if (view_$_findCachedViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 2763));
            }
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.title(R.string.__res_0x7f113df4);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(this);
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.title(R.string.__res_0x7f11b48d);
        builder2.desc(R.string.__res_0x7f11b489);
        builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2779));
        builderCreateDefaultBuilder.setErrorViewStatus(builder2.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ImTextTitleBar imTextTitleBarA4 = a4();
        SelfFansGroupViewModel selfFansGroupViewModel13 = this.f;
        if (selfFansGroupViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel13 = null;
        }
        if (!selfFansGroupViewModel13.L) {
            IMExtKt.LJIILL(imTextTitleBarA4, StatusBarUtil.getStatusBarHeight());
        }
        ViewGroup rightView = imTextTitleBarA4.getRightView();
        if (rightView != null) {
            rightView.setVisibility(8);
        }
        ViewGroup rightView2 = a4().getRightView();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((Object) a4().getRightTexView().getText());
        sb2.append("停用");
        C1435805cv.LIZIZ(rightView2, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(imTextTitleBarA4.getContext(), "getContext(...)");
        imTextTitleBarA4.setRightTextSize(ZoomUtils.LJI(r1, 15));
        imTextTitleBarA4.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.05er
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                Fragment fragmentFindFragmentByTag = this.LIZ.getSupportFragmentManager().findFragmentByTag("SelfFansGroupListFragment");
                if (fragmentFindFragmentByTag != null) {
                    ((SelfFansGroupListFragment) fragmentFindFragmentByTag).goBack();
                } else {
                    this.LIZ.finish();
                }
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                Fragment fragmentFindFragmentByTag = this.LIZ.getSupportFragmentManager().findFragmentByTag("SelfFansGroupListFragment");
                if (fragmentFindFragmentByTag != null) {
                    SelfFansGroupListFragment selfFansGroupListFragment = (SelfFansGroupListFragment) fragmentFindFragmentByTag;
                    if (!selfFansGroupListFragment.IV().ll1()) {
                        selfFansGroupListFragment.IV().ol1();
                    }
                }
            }
        });
        a4().setTitle(R.string.__res_0x7f114693);
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ(a4());
        }
        String strC4 = c4();
        if (strC4.length() > 0) {
            ViewGroup rightView3 = a4().getRightView();
            if (rightView3 != null) {
                rightView3.setVisibility(0);
            }
            a4().setRightText(strC4);
        } else {
            ViewGroup rightView4 = a4().getRightView();
            if (rightView4 != null) {
                rightView4.setVisibility(8);
            }
        }
        SelfFansGroupViewModel selfFansGroupViewModel14 = this.f;
        if (selfFansGroupViewModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel14 = null;
        }
        selfFansGroupViewModel14.B.observe(this, new AObjectS173S0100000_36(this, 41));
        SelfFansGroupViewModel selfFansGroupViewModel15 = this.f;
        if (selfFansGroupViewModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel15 = null;
        }
        selfFansGroupViewModel15.f.observe(this, new AObjectS173S0100000_36(this, 42));
        SelfFansGroupViewModel selfFansGroupViewModel16 = this.f;
        if (selfFansGroupViewModel16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel16 = null;
        }
        selfFansGroupViewModel16.f10726m.observe(this, new AObjectS173S0100000_36(this, 27));
        SelfFansGroupViewModel selfFansGroupViewModel17 = this.f;
        if (selfFansGroupViewModel17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel17 = null;
        }
        selfFansGroupViewModel17.g.observe(this, new AObjectS142S0100000_2(this, 82));
        SelfFansGroupViewModel selfFansGroupViewModel18 = this.f;
        if (selfFansGroupViewModel18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel18 = null;
        }
        selfFansGroupViewModel18.h.observe(this, new AObjectS142S0100000_2(this, 83));
        SelfFansGroupViewModel selfFansGroupViewModel19 = this.f;
        if (selfFansGroupViewModel19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel19 = null;
        }
        selfFansGroupViewModel19.A = getIntent().getStringExtra("conversation_id_from");
        PlatformAbility.LIZIZ.getAccount().LJIJJ(selfFansGroupViewModel19);
        selfFansGroupViewModel19.ul1();
        Z3();
        EventBusWrapper.register(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        new C1837020xnN(supportFragmentManager, lifecycle);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onCreate：Activity :");
        sb3.append(this);
        IMLog.i("SelfFansGroupEducationFragment", StringBuilderCache.release(sb3));
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_self_fans_group_activity");
        if (monitorDataLIZ != null) {
            MonitorData.traceTag$default(monitorDataLIZ, "after_activity_create", null, 2, null);
        }
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SelfFansGroupActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
