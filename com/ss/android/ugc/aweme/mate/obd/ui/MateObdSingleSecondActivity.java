package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C118I;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1353730lDs;
import X.C510000JsZ;
import X.C859080XgF;
import Y.AObjectS153S0300000_8;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class MateObdSingleSecondActivity extends AppCompatActivity {
    public static final /* synthetic */ int k = 0;
    public DuxButton a;
    public ViewGroup b;
    public DoubleColorBallAnimationView c;
    public DuxVacantView d;
    public ScrollView e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 463));
    public final String g = "obd_full_screen";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 462));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 461));
    public final Lazy j;

    static {
        new C1353730lDs();
    }

    public final MateObdListVM W3() {
        return (MateObdListVM) this.j.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat1.obd.ui.MateObdSingleSecondActivity", "com_ss_android_ugc_aweme_mate_obd_ui_MateObdSingleSecondActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat1.obd.ui.MateObdSingleSecondActivity", "com_ss_android_ugc_aweme_mate_obd_ui_MateObdSingleSecondActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public MateObdSingleSecondActivity() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateObdListVM.class);
        this.j = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(this, orCreateKotlinClass, orCreateKotlinClass, 6));
    }

    public final void initData() {
        W3().h = ((Number) this.f.getValue()).intValue();
        MateObdListVM mateObdListVMW3 = W3();
        String str = (String) this.h.getValue();
        mateObdListVMW3.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        mateObdListVMW3.i = str;
        MateObdListVM mateObdListVMW32 = W3();
        String str2 = (String) this.i.getValue();
        mateObdListVMW32.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        mateObdListVMW32.j = str2;
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            MateObdListVM.hl1(W3(), this, false, false, 6);
            return;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.c;
        if (doubleColorBallAnimationView != null) {
            ViewExtensionsKt.makeGone(doubleColorBallAnimationView);
        }
        DuxVacantView duxVacantView = this.d;
        if (duxVacantView != null) {
            ViewExtensionsKt.makeGone(duxVacantView);
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        ScrollView scrollView = this.e;
        if (scrollView == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(scrollView);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String name = MateObdSingleSecondActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("key_force_bottom_to_top_enter_anim", false)) {
            overridePendingTransition(R.anim.__res_0x7f01010d, R.anim.__res_0x7f010257);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d12d3);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.init();
        TextView textView = (TextView) findViewById(R.id.go7);
        if (textView != null) {
            C118I c118i = MateObdConfigSettings.LIZ;
            textView.setText(MateObdConfigSettings.LIZIZ(((Number) this.f.getValue()).intValue()).LJFF());
        }
        TextView textView2 = (TextView) findViewById(R.id.go4);
        if (textView2 != null) {
            C118I c118i2 = MateObdConfigSettings.LIZ;
            String strLIZ = MateObdConfigSettings.LIZIZ(W3().h).LIZ();
            if (strLIZ == null) {
                strLIZ = "发送申请后，朋友将会收到申请通知";
            }
            textView2.setText(strLIZ);
        }
        TextView textView3 = (TextView) findViewById(R.id.go3);
        C118I c118i3 = MateObdConfigSettings.LIZ;
        String strLJ = MateObdConfigSettings.LIZIZ(W3().h).LJ();
        if (textView3 != null) {
            textView3.setText(strLJ);
            if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                z = false;
            } else {
                z = true;
            }
            ViewExtentionKt.LIZIZ(textView3, !z);
        }
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewFindViewById, new ALambdaS922S0100000_38(this, 596));
        }
        DuxButton duxButton = (DuxButton) findViewById(R.id.gon);
        DuxVacantView duxVacantView = null;
        if (duxButton != null) {
            duxButton.setText(MateObdConfigSettings.LIZJ(W3().h));
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS922S0100000_38(this, 597));
        } else {
            duxButton = null;
        }
        this.a = duxButton;
        this.c = (DoubleColorBallAnimationView) findViewById(R.id.gos);
        DuxVacantView duxVacantView2 = (DuxVacantView) findViewById(R.id.go9);
        if (duxVacantView2 != null) {
            duxVacantView2.setStatusImage(ContextCompat.getDrawable(duxVacantView2.getContext(), R.drawable.__res_0x7f083489));
            duxVacantView2.getTitleView().setText("网络错误");
            duxVacantView2.getDescView().setText("请检查网络连接后重试");
            ViewExtensionsKt.makeGone(duxVacantView2.getSolutionEntranceView());
            duxVacantView2.getBtnView().setText("重试");
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxVacantView2.getBtnView(), new ALambdaS922S0100000_38(this, 598));
            duxVacantView2.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView2.setAlignment(DuxVacantView.Alignment.CENTER);
            duxVacantView = duxVacantView2;
        }
        this.d = duxVacantView;
        this.e = (ScrollView) findViewById(R.id.zku);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.spn);
        if (recyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setChangeDuration(0L);
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            C859080XgF c859080XgF = new C859080XgF(this);
            c859080XgF.observeViewModel(W3());
            recyclerView.setAdapter(c859080XgF);
        }
        this.b = (ViewGroup) findViewById(R.id.pd1);
        String enterFrom = (String) this.h.getValue();
        String obdType = this.g;
        Integer numValueOf = Integer.valueOf(((Number) this.f.getValue()).intValue());
        String friendPanelPage = (String) this.i.getValue();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(obdType, "obdType");
        Intrinsics.checkNotNullParameter(friendPanelPage, "friendPanelPage");
        MateObdMobUtils.LIZJ(numValueOf, enterFrom, "addfriend_page", "show", obdType, friendPanelPage);
        W3().fl1().observe(this, new C510000JsZ(new ALambdaS922S0100000_38(this, 593)));
        W3().dl1().observe(this, new C510000JsZ(new ALambdaS922S0100000_38(this, 594)));
        W3().cl1().observe(this, new C510000JsZ(new ALambdaS922S0100000_38(this, 595)));
        initData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MateObdSingleSecondActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
