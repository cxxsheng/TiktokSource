package com.ss.android.ugc.aweme.mate.managepage;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C19331110dG;
import X.C194935118g;
import X.C194937118i;
import X.C1CUO;
import X.C1CUX;
import X.InterfaceC1229760hzv;
import X.InterfaceC1229990i0I;
import X.InterfaceC194941118m;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mate.managepage.MateManagePageActivity;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes33.dex */
public final class MateManagePageActivity extends AmeSSActivity {
    public static final /* synthetic */ int h = 0;
    public ViewPager2 a;
    public C194937118i b;
    public String c;
    public String d;
    public String e;
    public final MateTabManager f = new MateTabManager();
    public InterfaceC194941118m g;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC194941118m interfaceC194941118m = this.g;
        if (interfaceC194941118m != null && interfaceC194941118m.LLLJIL()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        RelationLog.i("Social_Friends_MateManagePageActivity", "onDestroy");
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        RelationLog.i("Social_Friends_MateManagePageActivity", "setStatusBarColor");
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.init();
    }

    public final String Y3() {
        Intent intent;
        String stringExtra = this.e;
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (StringExtKt.isNotNullOrEmpty(stringExtra) || ((intent = getIntent()) != null && (stringExtra = intent.getStringExtra("enter_method")) != null)) {
            str = stringExtra;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterSubPageMethod: ");
        sb.append(str);
        RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb));
        return str;
    }

    public final int Z3() {
        Intent intent = getIntent();
        int intExtra = 0;
        if (intent != null) {
            intExtra = intent.getIntExtra("enter_with_notice", 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterSubPageWithNotice: ");
        sb.append(intExtra);
        RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb));
        return intExtra;
    }

    public final void a4() {
        ViewPager2 viewPager2 = this.a;
        if (viewPager2 != null) {
            this.d = ((C194935118g) ((ArrayList) this.f.LIZJ).get(viewPager2.getCurrentItem())).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLastSelectTabName, lastSelectTabName: ");
            sb.append(this.d);
            RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        RelationLog.i("Social_Friends_MateManagePageActivity", "finish");
        super.finish();
        String stringExtra = getIntent().getStringExtra("back_to");
        if (stringExtra != null && StringsKt__StringsJVMKt.startsWith$default(stringExtra, "familiar", false, 2, null)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://main");
            smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "FAMILIAR");
            smartRouteBuildRoute.withParam("route_cid", "MateManagePageActivity_finish");
            smartRouteBuildRoute.addFlags(67108864);
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat1.managepage.MateManagePageActivity", "com_ss_android_ugc_aweme_mate_managepage_MateManagePageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat1.managepage.MateManagePageActivity", "com_ss_android_ugc_aweme_mate_managepage_MateManagePageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047 A[PHI: r0
      0x0047: PHI (r0v6 java.lang.String) = (r0v3 java.lang.String), (r0v11 java.lang.String) binds: [B:16:0x0044, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String X3() {
        /*
            r3 = this;
            java.lang.String r0 = r3.d
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            java.lang.String r2 = ""
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.mate.managepage.MateTabManager r0 = r3.f
            java.lang.String r1 = r3.d
            if (r1 != 0) goto L11
            r1 = r2
        L11:
            r0.getClass()
            java.util.Map<java.lang.String, X.118g> r0 = r0.LIZ
            java.lang.Object r0 = r0.get(r1)
            X.118g r0 = (X.C194935118g) r0
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.LIZJ
            if (r0 != 0) goto L47
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterSubPageFrom: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Social_Friends_MateManagePageActivity"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r0, r1)
            return r2
        L38:
            android.content.Intent r1 = r3.getIntent()
            if (r1 == 0) goto L22
            java.lang.String r0 = "enter_from"
            java.lang.String r0 = r1.getStringExtra(r0)
            if (r0 != 0) goto L47
            goto L22
        L47:
            r2 = r0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.managepage.MateManagePageActivity.X3():java.lang.String");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int i;
        Resources resources = super.getResources();
        if (SettingsManager.getInstance().getBooleanValue("fix_mate_manage_skin_mode_enable", true) && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (TiktokSkinHelper.isNightMode()) {
                i = -419430401;
            } else {
                i = -15329245;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary) != i) {
                RelationLog.i("Social_Friends_MateManagePageActivity", "MateManagePageActivity supportResourceNightMode true");
                TiktokSkinHelper.supportResourceNightMode(resources, true);
            }
        }
        Intrinsics.checkNotNull(resources);
        return resources;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String name = MateManagePageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        RelationLog.i("Social_Friends_MateManagePageActivity", "onCreate");
        super.onCreate(bundle);
        if (ABManager.getInstance().getBooleanValue(true, "mate_apply_use_linearlayout_as_root", 31744, true)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23c5);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23c4);
        }
        if (((ArrayList) this.f.LIZJ).isEmpty()) {
            RelationLog.i("Social_Friends_MateManagePageActivity", "skip enter, tab empty");
            finish();
            return;
        }
        RelationLog.i("Social_Friends_MateManagePageActivity", "enter");
        Intent intent = getIntent();
        ViewPager2 viewPager2 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("tab_name");
        } else {
            stringExtra = null;
        }
        this.c = stringExtra;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initParams, tabName: ");
        sb.append(this.c);
        RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb));
        RelationLog.i("Social_Friends_MateManagePageActivity", "initTitleBar");
        View viewFindViewById = findViewById(R.id.iv_back);
        Intrinsics.checkNotNull(viewFindViewById);
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewFindViewById, new ALambdaS922S0100000_38(this, 572));
        ImageView imageView = (ImageView) findViewById(R.id.mi8);
        if (C19331110dG.LIZ()) {
            imageView.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(imageView);
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS922S0100000_38(this, 573));
        }
        RelationLog.i("Social_Friends_MateManagePageActivity", "initTabLayout");
        ViewPager2 viewPager22 = (ViewPager2) findViewById(R.id.znt);
        if (viewPager22 != null) {
            C194937118i c194937118i = new C194937118i(this.f.LIZJ, this);
            this.b = c194937118i;
            viewPager22.setAdapter(c194937118i);
            viewPager2 = viewPager22;
        }
        this.a = viewPager2;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.118j
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i) {
                    super.onPageScrollStateChanged(i);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPageScrollStateChanged, state: ");
                    sb2.append(i);
                    RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb2));
                    if (i == 1) {
                        MateManagePageActivity mateManagePageActivity = this.a;
                        mateManagePageActivity.e = "slide";
                        mateManagePageActivity.a4();
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    Fragment fragmentLLLLJI;
                    super.onPageSelected(i);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPageSelected ");
                    sb2.append(i);
                    sb2.append(", enterMethod ");
                    sb2.append(this.a.e);
                    sb2.append(", enterSubPageFrom:");
                    sb2.append(this.a.X3());
                    sb2.append(", lastSelectTabName:");
                    sb2.append(this.a.d);
                    RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb2));
                    C194937118i c194937118i2 = this.a.b;
                    InterfaceC194941118m interfaceC194941118m = null;
                    if (c194937118i2 != null) {
                        fragmentLLLLJI = c194937118i2.LLLLJI(i);
                    } else {
                        fragmentLLLLJI = null;
                    }
                    if (fragmentLLLLJI instanceof InterfaceC391260FFp) {
                        ((InterfaceC391260FFp) fragmentLLLLJI).vo(new C0FFR(this.a.X3(), this.a.Y3(), this.a.Z3()));
                    }
                    MateManagePageActivity mateManagePageActivity = this.a;
                    if (fragmentLLLLJI instanceof InterfaceC194941118m) {
                        interfaceC194941118m = (InterfaceC194941118m) fragmentLLLLJI;
                    }
                    mateManagePageActivity.g = interfaceC194941118m;
                }
            });
        }
        final DuxTabLayout duxTabLayout = (DuxTabLayout) findViewById(R.id.wn6);
        duxTabLayout.LIZIZ(new C1CUO() { // from class: X.118k
            @Override // X.C1CUO
            public final void LIZJ(DuxTabLayout.Tab tab) {
                if (tab == null) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTabSelected ");
                sb2.append(tab.getPosition());
                RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb2));
            }

            @Override // X.C1CUO
            public final void LIZ(DuxTabLayout.Tab tab) {
                ActivityResultCaller activityResultCallerLLLLJI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTabUnselected ");
                sb2.append(tab.getPosition());
                RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb2));
                C194937118i c194937118i2 = this.LIZ.b;
                if (c194937118i2 != null) {
                    activityResultCallerLLLLJI = c194937118i2.LLLLJI(tab.getPosition());
                } else {
                    activityResultCallerLLLLJI = null;
                }
                if (activityResultCallerLLLLJI instanceof InterfaceC391260FFp) {
                    ((InterfaceC391260FFp) activityResultCallerLLLLJI).Uv();
                }
            }

            @Override // X.C1CUO
            public final void LIZIZ(DuxTabLayout.Tab tab) {
                Integer numValueOf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTabReselected ");
                if (tab != null) {
                    numValueOf = Integer.valueOf(tab.getPosition());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb2));
            }
        });
        duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.118l
            @Override // X.InterfaceC1229990i0I
            public final void LIZ(DuxTabLayout.Tab tab) {
                MateManagePageActivity mateManagePageActivity = this.LIZ;
                mateManagePageActivity.e = "click";
                mateManagePageActivity.a4();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTabClick ");
                sb2.append(tab.getPosition());
                sb2.append(", enterMethod ");
                sb2.append(this.LIZ.e);
                RelationLog.i("Social_Friends_MateManagePageActivity", StringBuilderCache.release(sb2));
                tab.LIZ();
            }
        });
        ViewPager2 viewPager23 = this.a;
        if (viewPager23 == null) {
            return;
        }
        new C1CUX(duxTabLayout, viewPager23, new InterfaceC1229760hzv() { // from class: X.118h
            @Override // X.InterfaceC1229760hzv
            public final void LIZ(DuxTabLayout.Tab tab, int i) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                tab.LIZJ = ((C194935118g) ((ArrayList) this.LIZ.f.LIZJ).get(i)).LIZIZ;
                tab.LIZJ();
                duxTabLayout.invalidate();
            }
        }).LIZ();
        String str = this.c;
        if (str == null) {
            return;
        }
        MateTabManager mateTabManager = this.f;
        mateTabManager.getClass();
        Iterator it = ((ArrayList) mateTabManager.LIZJ).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C194935118g) it.next()).LIZ, str)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(i);
        if (tabLJIIJ == null) {
            return;
        }
        tabLJIIJ.LIZ();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MateManagePageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
