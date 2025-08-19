package com.ss.android.ugc.aweme.setting.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2251331CxM;
import X.C816430Vte;
import X.InterfaceC817150Vuo;
import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.ab.HPModeDescTextAB;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class HPModeSwitchActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public int b = 1;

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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("leave_from", "speed_performance_setting_page");
        eventMapBuilderNewBuilder.appendParam("status", this.b);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_performance_page_leave", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.HPModeSwitchActivity", "com.ss.android.ugc.aweme.setting.ui.HPModeSwitchActivity", "onBackPressed", "()V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.HPModeSwitchActivity", "com_ss_android_ugc_aweme_setting_ui_HPModeSwitchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.HPModeSwitchActivity", "com_ss_android_ugc_aweme_setting_ui_HPModeSwitchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = HPModeSwitchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d326e);
        ((ButtonTitleBar) findViewById(R.id.zub)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Vtf
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        ((TextView) findViewById(R.id.title)).setText(getText(R.string.__res_0x7f117cd4));
        boolean z = C816430Vte.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_performance_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.HPModeSwitchActivity", "com.ss.android.ugc.aweme.setting.ui.HPModeSwitchActivity", "initSwitchMode", "()V", "0");
        ((CommonItemView) _$_findCachedViewById(R.id.knu)).setChecked(z);
        this.b = z ? 1 : 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.knu), new ACListenerS56S0100000_19(this, 73));
        TextView textView = (TextView) _$_findCachedViewById(R.id.kvp);
        ABManager aBManager = ABManager.getInstance();
        HPModeDescTextAB.HOModeTextConfig hOModeTextConfig = HPModeDescTextAB.LIZ;
        HPModeDescTextAB.HOModeTextConfig hOModeTextConfig2 = (HPModeDescTextAB.HOModeTextConfig) aBManager.getValueSafely(true, "hpmode_desctext_ab", 31744, HPModeDescTextAB.HOModeTextConfig.class, hOModeTextConfig);
        if (hOModeTextConfig2 == null) {
            hOModeTextConfig2 = new HPModeDescTextAB.HOModeTextConfig();
        }
        String[] descList = hOModeTextConfig2.getDescList();
        if (descList == null) {
            descList = new String[0];
        }
        StringBuilder sb = new StringBuilder();
        for (String str : descList) {
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        textView.setText(string);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.kvt);
        HPModeDescTextAB.HOModeTextConfig hOModeTextConfig3 = (HPModeDescTextAB.HOModeTextConfig) ABManager.getInstance().getValueSafely(true, "hpmode_desctext_ab", 31744, HPModeDescTextAB.HOModeTextConfig.class, hOModeTextConfig);
        if (hOModeTextConfig3 == null) {
            hOModeTextConfig3 = new HPModeDescTextAB.HOModeTextConfig();
        }
        String[] superioritList = hOModeTextConfig3.getSuperioritList();
        if (superioritList == null) {
            superioritList = new String[0];
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : superioritList) {
            sb2.append(str2);
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        textView2.setText(string2);
        C2251331CxM.LJ(null, (ViewGroup) findViewById(R.id.root), getIntent());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), HPModeSwitchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
