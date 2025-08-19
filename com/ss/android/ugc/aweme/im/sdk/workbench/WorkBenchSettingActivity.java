package com.ss.android.ugc.aweme.im.sdk.workbench;

import X.C0KHD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1485705ky;
import X.C1754050vdY;
import X.C1866710yZG;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchApi;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchSettingActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class WorkBenchSettingActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int l = 0;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 325));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 319));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 324));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 321));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 323));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 320));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 322));
    public boolean k = C1754050vdY.LJ().LJJLIIIJJI();

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "WorkBenchSettingActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    public final SwitchCompat X3() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SwitchCompat) value;
    }

    public final SwitchCompat Y3() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SwitchCompat) value;
    }

    public final SwitchCompat Z3() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SwitchCompat) value;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.wor2.WorkBenchSettingActivity", "com_ss_android_ugc_aweme_im_sdk_workbench_WorkBenchSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.wor2.WorkBenchSettingActivity", "com_ss_android_ugc_aweme_im_sdk_workbench_WorkBenchSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        int i;
        int i2;
        String name = WorkBenchSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1675);
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImTextTitleBar) value).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.05p9
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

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
        });
        Object value2 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS40S0100000_2(this, 2934));
        Z3().setChecked(this.k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(Z3(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0KDB
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String str;
                this.a.k = z;
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeBoolean("key_workbench_is_stick", this.a.k);
                this.a.getClass();
                BaseSessionListLogic.Companion.getClass();
                AbstractC1861480yQp abstractC1861480yQpLJFF = BaseSessionListLogic.Companion.LJFF("work_bench_cell_session_id");
                if (abstractC1861480yQpLJFF instanceof WorkBenchSessionInteract) {
                    abstractC1861480yQpLJFF.LJIJJ(false);
                    TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                    traceLog.LIZIZ("WorkBenchSettingActivity_updateWorkBenchPriorityInRips", true);
                    C1859830yOA.LJIIIIZZ().getClass();
                    C1859830yOA.LJIIL(abstractC1861480yQpLJFF, traceLog);
                }
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("task_shape", "message_model");
                pairArr[1] = TuplesKt.to("workbench_type", "workbench");
                if (this.a.k) {
                    str = "top_on";
                } else {
                    str = "top_off";
                }
                pairArr[2] = TuplesKt.to("setting_status", str);
                C1866710yZG.LJFF("setting_workbench_click", MapsKt__MapsKt.mapOf(pairArr));
            }
        });
        Object value3 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS40S0100000_2(this, 2935));
        SwitchCompat switchCompatY3 = Y3();
        Boolean boolLIZLLL = C0KHD.LIZLLL(1);
        boolean zBooleanValue2 = false;
        if (boolLIZLLL != null) {
            zBooleanValue = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        switchCompatY3.setChecked(zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(Y3(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0yUa
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String str;
                WorkBenchSettingActivity workBenchSettingActivity = this.a;
                SwitchCompat switchCompatY32 = workBenchSettingActivity.Y3();
                Intrinsics.checkNotNullParameter(switchCompatY32, "switch");
                WorkBenchApi.LIZ.getClass();
                C1831510xeU.LIZJ(WorkBenchApi.Companion.LIZ().muteWorkBench(1, z ? 1 : 0), new C1863800yUZ(workBenchSettingActivity, 1, z, switchCompatY32), null);
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("task_shape", "message_model");
                pairArr[1] = TuplesKt.to("workbench_type", "business_task");
                if (z) {
                    str = "disturb_on";
                } else {
                    str = "disturb_off";
                }
                pairArr[2] = TuplesKt.to("setting_status", str);
                C1866710yZG.LJFF("setting_workbench_click", MapsKt__MapsKt.mapOf(pairArr));
            }
        });
        Object value4 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value4, new ACListenerS40S0100000_2(this, 2936));
        SwitchCompat switchCompatX3 = X3();
        Boolean boolLIZLLL2 = C0KHD.LIZLLL(2);
        if (boolLIZLLL2 != null) {
            zBooleanValue2 = boolLIZLLL2.booleanValue();
        }
        switchCompatX3.setChecked(zBooleanValue2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(X3(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0yUb
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String str;
                WorkBenchSettingActivity workBenchSettingActivity = this.a;
                SwitchCompat switchCompatX32 = workBenchSettingActivity.X3();
                Intrinsics.checkNotNullParameter(switchCompatX32, "switch");
                WorkBenchApi.LIZ.getClass();
                C1831510xeU.LIZJ(WorkBenchApi.Companion.LIZ().muteWorkBench(2, z ? 1 : 0), new C1863800yUZ(workBenchSettingActivity, 2, z, switchCompatX32), null);
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("task_shape", "message_model");
                pairArr[1] = TuplesKt.to("workbench_type", "invite_cooperation");
                if (z) {
                    str = "disturb_on";
                } else {
                    str = "disturb_off";
                }
                pairArr[2] = TuplesKt.to("setting_status", str);
                C1866710yZG.LJFF("setting_workbench_click", MapsKt__MapsKt.mapOf(pairArr));
            }
        });
        if (C1485705ky.LIZ()) {
            i = R.color.__res_0x7f0607ec;
        } else {
            i = R.color.__res_0x7f0607eb;
        }
        if (C1485705ky.LIZ()) {
            i2 = R.color.__res_0x7f0607ea;
        } else {
            i2 = R.color.__res_0x7f0607e9;
        }
        Z3().setTrackTintList(AppCompatResources.getColorStateList(this, i));
        Z3().setThumbTintList(AppCompatResources.getColorStateList(this, i2));
        Y3().setTrackTintList(AppCompatResources.getColorStateList(this, i));
        Y3().setThumbTintList(AppCompatResources.getColorStateList(this, i2));
        X3().setTrackTintList(AppCompatResources.getColorStateList(this, i));
        X3().setThumbTintList(AppCompatResources.getColorStateList(this, i2));
        C1866710yZG.LJFF("setting_workbench_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_shape", "message_model")));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WorkBenchSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
