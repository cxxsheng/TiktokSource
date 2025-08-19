package com.ss.android.ugc.aweme.setting.newprivacylist;

import X.C08CP;
import X.C0X20;
import X.C0XE4;
import X.C0XKK;
import X.C0XKL;
import X.C0XKM;
import X.C0XKN;
import X.C0XKP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2258008mF;
import X.C556160Lkp;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public final class PrivacyListActivity extends C0XE4 {
    public ButtonTitleBar a;
    public DmtStatusView b;
    public RecyclerView c;
    public View d;
    public int e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 687));
    public C0XKN g;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d29f7;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final C0XKK Z3() {
        return (C0XKK) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        setResult(-1, getIntent());
        finish();
    }

    public final String Y3() {
        int i = this.e;
        if (i == BlockType.NOT_SHOW.getType()) {
            return "不让他(她)看我的内容";
        }
        if (i == BlockType.NOT_SEE.getType()) {
            return "不看他(她)的内容";
        }
        return "";
    }

    public final void a4() {
        if (Z3().getData().size() > 0) {
            return;
        }
        X3(3);
        C0XKN c0xkn = this.g;
        if (c0xkn != null) {
            EzListAdapter.LLLLLJIL(c0xkn);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        a4();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.new57.PrivacyListActivity", "com_ss_android_ugc_aweme_setting_newprivacylist_PrivacyListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.new57.PrivacyListActivity", "com_ss_android_ugc_aweme_setting_newprivacylist_PrivacyListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void setStatusBar(View view) {
        this.d = view;
    }

    public final void X3(int i) {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2 = this.b;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i == 4 && (dmtStatusView = this.b) != null) {
                        dmtStatusView.reset();
                        return;
                    }
                    return;
                }
                DmtStatusView dmtStatusView3 = this.b;
                if (dmtStatusView3 == null) {
                    return;
                }
                dmtStatusView3.showLoading();
                return;
            }
            DmtStatusView dmtStatusView4 = this.b;
            if (dmtStatusView4 == null) {
                return;
            }
            dmtStatusView4.showEmpty();
            return;
        }
        DmtStatusView dmtStatusView5 = this.b;
        if (dmtStatusView5 == null) {
            return;
        }
        dmtStatusView5.showError();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int type;
        DmtTextView titleView;
        String name = PrivacyListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, 0);
        int intExtra = getIntent().getIntExtra("block_type", 0);
        if (intExtra != 1) {
            if (intExtra != 2) {
                type = 0;
            } else {
                type = BlockType.NOT_SEE.getType();
            }
        } else {
            type = BlockType.NOT_SHOW.getType();
        }
        this.e = type;
        findViewById(R.id.root_view);
        this.c = (RecyclerView) findViewById(R.id.b0o);
        this.b = (DmtStatusView) findViewById(R.id.b0p);
        this.d = findViewById(R.id.status_bar);
        this.a = (ButtonTitleBar) findViewById(R.id.zub);
        View view = this.d;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = StatusBarUtil.getStatusBarHeight();
            }
            View view2 = this.d;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        C0XKN c0xkn = new C0XKN(Z3(), this);
        C0XKN c0xkn2 = new C0XKP(c0xkn).LIZ;
        final Pair pair = TuplesKt.to(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListHolderManager$register$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0XKL) obj).LIZIZ;
            }
        }, PrivacyListItemType.PAGE_HEADER);
        c0xkn2.getTypePool().getRealPool().register(C0XKL.class, C0XKM.class, new C0X20() { // from class: X.0M56
            @Override // X.C0X20
            public final boolean match(Object obj) {
                return Intrinsics.areEqual(((KProperty1) pair.getFirst()).get(obj), pair.getSecond());
            }
        });
        final Pair pair2 = TuplesKt.to(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListHolderManager$register$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0XKL) obj).LIZIZ;
            }
        }, PrivacyListItemType.NORMAL);
        c0xkn2.getTypePool().getRealPool().register(C0XKL.class, PrivacyListViewHolder.class, new C0X20() { // from class: X.0M57
            @Override // X.C0X20
            public final boolean match(Object obj) {
                return Intrinsics.areEqual(((KProperty1) pair2.getFirst()).get(obj), pair2.getSecond());
            }
        });
        this.g = c0xkn;
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this, 1);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setPadding(0, (int) UIUtils.dip2Px(recyclerView.getContext(), 6), 0, 0);
            recyclerView.setClipToPadding(false);
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.g);
            recyclerView2.setLayoutManager(wrapLinearLayoutManager);
        }
        ButtonTitleBar buttonTitleBar = this.a;
        if (buttonTitleBar != null && (titleView = buttonTitleBar.getTitleView()) != null) {
            titleView.setText(Y3());
        }
        ButtonTitleBar buttonTitleBar2 = this.a;
        if (buttonTitleBar2 != null) {
            buttonTitleBar2.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0XKO
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view3) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view3) {
                    this.a.onBackPressed();
                }
            });
        }
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(this, new ACListenerS40S0100000_2(this, 3753));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        String string = getString(R.string.__res_0x7f117f03, Y3());
        builderCreateDefaultBuilder.getClass();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
        builder.LIZIZ(string);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        builderCreateDefaultBuilder.LJIIJ(layoutParams2);
        DmtStatusView dmtStatusView = this.b;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        C0XKN c0xkn3 = this.g;
        if (c0xkn3 != null) {
            c0xkn3.observeViewModel(Z3());
        }
        Z3().observeLoadSuccess(new PrivacyListActivity$initViewModel$1(this, null));
        Z3().observeLoadError(new PrivacyListActivity$initViewModel$2(this, null));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIZ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 294)), new AObjectS158S0100000_20(this, 91));
        iUserService.LJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 295)), new AObjectS158S0100000_20(this, 92));
        iUserService.LJJIL(C08CP.LIZ(new ALambdaS904S0100000_20(this, 296)), new AObjectS158S0100000_20(this, 93));
        iUserService.LJIIJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 297)), new AObjectS158S0100000_20(this, 94));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PrivacyListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
