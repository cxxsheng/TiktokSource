package com.bytedance.oscar.common.view.ui.settings;

import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingsActivity extends AppCompatActivity {
    public HashMap a;

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        View view = (View) this.a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.a.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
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
                CatcherTrace.reportThrowable(th, "c.b.os.com.v.ui.set1.SettingsActivity", "com_bytedance_oscar_common_view_ui_settings_SettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.v.ui.set1.SettingsActivity", "com_bytedance_oscar_common_view_ui_settings_SettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this, "oscar_sp_file", 0);
        String string = sharedPreferences.getString("account_id", "");
        String string2 = sharedPreferences.getString("anydoor_id", "");
        String string3 = sharedPreferences.getString("libra_id", "");
        TextView tv_passport_info = (TextView) _$_findCachedViewById(R.id._2u6_res_0x7f0abb5f);
        Intrinsics.checkExpressionValueIsNotNull(tv_passport_info, "tv_passport_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已绑定:");
        sb.append(string);
        tv_passport_info.setText(StringBuilderCache.release(sb));
        TextView tv_any_door_info = (TextView) _$_findCachedViewById(R.id._1ov_res_0x7f0ab418);
        Intrinsics.checkExpressionValueIsNotNull(tv_any_door_info, "tv_any_door_info");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("已绑定:");
        sb2.append(string2);
        tv_any_door_info.setText(StringBuilderCache.release(sb2));
        TextView tv_env_info = (TextView) _$_findCachedViewById(R.id._19n_res_0x7f0ab75a);
        Intrinsics.checkExpressionValueIsNotNull(tv_env_info, "tv_env_info");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("已绑定:");
        sb3.append(string3);
        tv_env_info.setText(StringBuilderCache.release(sb3));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SettingsActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2770);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bzu), new ACListenerS40S0100000_2(this, 1169));
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this, "oscar_sp_file", 0);
        String string = sharedPreferences.getString("anydoor_id", "");
        String string2 = sharedPreferences.getString("libra_id", "");
        View llPassport = findViewById(R.id.pdn);
        View llAnyDoor = findViewById(R.id.pdj);
        View llLibra = findViewById(R.id.pdm);
        if (TextUtils.isEmpty("")) {
            Intrinsics.checkExpressionValueIsNotNull(llPassport, "llPassport");
            llPassport.setVisibility(8);
            Intrinsics.checkExpressionValueIsNotNull(llAnyDoor, "llAnyDoor");
            llAnyDoor.setVisibility(8);
            Intrinsics.checkExpressionValueIsNotNull(llLibra, "llLibra");
            llLibra.setVisibility(8);
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(llPassport, "llPassport");
        llPassport.setVisibility(0);
        Intrinsics.checkExpressionValueIsNotNull(llAnyDoor, "llAnyDoor");
        llAnyDoor.setVisibility(0);
        Intrinsics.checkExpressionValueIsNotNull(llLibra, "llLibra");
        llLibra.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llPassport, new ACListenerS40S0100000_2(this, 1170));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llAnyDoor, new ACListenerS29S1100000_2(this, string, 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llLibra, new ACListenerS29S1100000_2(this, string2, 13));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SettingsActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
