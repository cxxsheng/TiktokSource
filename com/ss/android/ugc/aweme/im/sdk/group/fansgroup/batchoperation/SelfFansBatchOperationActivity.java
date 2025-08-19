package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1748690vUu;
import X.C1835510xkw;
import X.C1835520xkx;
import X.C1835540xkz;
import X.C1846880y3H;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C397900Fc9;
import X.C782300Ufh;
import X.InterfaceC1847080y3b;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchOperationActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SelfFansBatchOperationActivity extends BackPressOwnerActivity {
    public static final /* synthetic */ int i = 0;
    public C782300Ufh c;
    public C1835540xkz d;
    public boolean g;
    public Map<Integer, View> b = new LinkedHashMap();
    public String e = "";
    public String f = "";
    public final C1835510xkw h = new C1835510xkw(this);

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ImmersionBar.with(this).destroy();
        super.onDestroy();
        ImMonitorHelper.LIZJ("batch_operation_monitor_event");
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
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void X3() {
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setTitle(R.string.__res_0x7f113f30);
        ViewGroup rightView = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
        if (rightView != null) {
            rightView.setVisibility(8);
        }
        ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xku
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
                this.LIZ.finish();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                int iIntValue;
                C1833130xh6 c1833130xh6LJJLIIIJLLLLLLLZ;
                C1833130xh6 c1833130xh6LJJLIIIJLLLLLLLZ2;
                Integer numLIZLLL;
                SelfFansBatchOperationActivity selfFansBatchOperationActivity = this.LIZ;
                BatchInfoResponse value = ((C1835520xkx) selfFansBatchOperationActivity.h.LJIJ()).LIZ.getValue();
                if (value != null && (c1833130xh6LJJLIIIJLLLLLLLZ2 = value.LJJLIIIJLLLLLLLZ()) != null && (numLIZLLL = c1833130xh6LJJLIIIJLLLLLLLZ2.LIZLLL()) != null) {
                    iIntValue = numLIZLLL.intValue();
                } else {
                    iIntValue = 0;
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIL(iIntValue, "remain_count");
                c1849320y7D.LJJIFFI("enter_from", "my_fans_group_page");
                C1866710yZG.LJFF("create_fan_group", c1849320y7D.builder());
                BatchInfoResponse value2 = ((C1835520xkx) selfFansBatchOperationActivity.h.LJIJ()).LIZ.getValue();
                if (value2 != null) {
                    c1833130xh6LJJLIIIJLLLLLLLZ = value2.LJJLIIIJLLLLLLLZ();
                } else {
                    c1833130xh6LJJLIIIJLLLLLLLZ = null;
                }
                C1833110xh4.LIZJ(selfFansBatchOperationActivity, c1833130xh6LJJLIIIJLLLLLLLZ, "my_fans_group_page", 2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.fan.bat3.sel18", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_SelfFansBatchOperationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.fan.bat3.sel18", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_SelfFansBatchOperationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i2) {
        super.setContentView(LayoutInflater.from(ZoomUtils.LJIILJJIL(this, C1846880y3H.LIZ)).inflate(i2, (ViewGroup) null));
        C1254810ieK.LIZ(this, getWindow().getDecorView());
    }

    public final View _$_findCachedViewById(int i2) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i2));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i2);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i2), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SelfFansBatchOperationActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ImMonitorHelper.LIZIZ("batch_operation_monitor_event");
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1665);
        String stringExtra = getIntent().getStringExtra("enter_from");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("previous_page");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.f = str;
        this.g = getIntent().getBooleanExtra("from_homepage_familiar", false);
        X3();
        this.c = (C782300Ufh) ViewModelProviders.of(this).get(C782300Ufh.class);
        this.d = (C1835540xkz) ViewModelProviders.of(this).get(C1835540xkz.class);
        C1835510xkw c1835510xkw = this.h;
        c1835510xkw.LJIILLIIL(c1835510xkw);
        C782300Ufh c782300Ufh = this.c;
        if (c782300Ufh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelEdu");
            c782300Ufh = null;
        }
        c1835510xkw.i = c782300Ufh;
        C1835540xkz c1835540xkz = this.d;
        if (c1835540xkz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelCreateInfo");
            c1835540xkz = null;
        }
        c1835510xkw.j = c1835540xkz;
        ((C1835520xkx) this.h.LJIJ()).LIZIZ.observe(this, new C397900Fc9(new ALambdaS912S0100000_28(this, 174)));
        ((C1835520xkx) this.h.LJIJ()).LIZ.observe(this, new C397900Fc9(new ALambdaS920S0100000_36(this, 250)));
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", this.e);
        if (C1748690vUu.LIZ(this.f)) {
            c1849320y7D.LJJIFFI("previous_page", this.f);
        }
        if (this.g) {
            c1849320y7D.LJJIFFI("from_homepage_familiar", ProfileManager.VERSION);
        }
        C1866710yZG.LJFF("enter_fans_batch", c1849320y7D.builder());
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("batch_operation_monitor_event");
        if (monitorDataLIZ != null) {
            MonitorData.traceTag$default(monitorDataLIZ, "after_activity_create", null, 2, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SelfFansBatchOperationActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("SelfFansBatchOperationActivity");
        }
        super.onActivityResult(i2, i3, intent);
        SceneContextTracker.pop(zPush);
    }
}
