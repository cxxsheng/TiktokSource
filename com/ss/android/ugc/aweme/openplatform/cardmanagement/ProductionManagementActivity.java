package com.ss.android.ugc.aweme.openplatform.cardmanagement;

import X.C0LIP;
import X.C0LIT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1469405iL;
import X.C2273761DsR;
import X.C535900KtF;
import X.C544510LHa;
import X.C544600LHj;
import X.InterfaceC703110RbG;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public final class ProductionManagementActivity extends AmeSSActivity implements C0LIP {
    public InterfaceC703110RbG a;
    public ProductionViewModel b;
    public boolean c;
    public final long d = System.currentTimeMillis();

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void executeEnterAnimation() {
        C535900KtF.LIZ("ProductionManagementActivity", "executeEnterAnimation");
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void executeExitAnimation() {
        C535900KtF.LIZ("ProductionManagementActivity", "executeExitAnimation");
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC703110RbG interfaceC703110RbG = this.a;
        if (interfaceC703110RbG != null && interfaceC703110RbG.onBackPressed()) {
            return;
        }
        super.onBackPressed();
        ProductionViewModel productionViewModel = this.b;
        if (productionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel = null;
        }
        productionViewModel.cl1(20013, "Sharing canceled");
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.car30.pro147", "com_ss_android_ugc_aweme_openplatform_cardmanagement_ProductionManagementActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.o.car30.pro147", "com_ss_android_ugc_aweme_openplatform_cardmanagement_ProductionManagementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ProductionManagementActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0143);
        final Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        ProductionViewModel productionViewModel = (ProductionViewModel) ViewModelProviders.of(this, new ViewModelProvider.Factory(this, extras) { // from class: X.0BOF
            public final FragmentActivity a;
            public final Bundle b;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new ProductionViewModel(this.a, this.b);
            }

            {
                Intrinsics.checkNotNullParameter(this, "activity");
                Intrinsics.checkNotNullParameter(extras, "extra");
                this.a = this;
                this.b = extras;
            }
        }).get(ProductionViewModel.class);
        this.b = productionViewModel;
        if (productionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel = null;
        }
        Bundle extras2 = getIntent().getExtras();
        if (extras2 == null) {
            extras2 = new Bundle();
        }
        productionViewModel.getClass();
        productionViewModel.u = this;
        productionViewModel.c = new C544600LHj(extras2);
        productionViewModel.f11474t.observe(this, new C1469405iL(new ALambdaS933S0100000_49(productionViewModel, 217)));
        C2273761DsR c2273761DsR = new C2273761DsR(this, ProductionVideoScene.class);
        c2273761DsR.LJ = R.id.ez4;
        c2273761DsR.LJII = "ProductionManagementActivity";
        c2273761DsR.LJFF = false;
        this.a = c2273761DsR.LIZ();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.C0LIP
    public final void F1(C544600LHj c544600LHj, C544510LHa c544510LHa) {
        ProductionViewModel productionViewModel = this.b;
        if (productionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            productionViewModel = null;
        }
        productionViewModel.bl1("dysdk_video_manage_result", new ALambdaS485S0200000_12(c544510LHa, this, 194));
        if (!this.c) {
            C0LIT.LIZLLL(this, c544600LHj, c544510LHa);
        }
        this.c = true;
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProductionManagementActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
