package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FXQ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1847060y3Z;
import X.C1866710yZG;
import X.C20433414qf;
import X.InterfaceC398260Fcj;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.manager.ui.GroupManagerSettingFragment2;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupManagerSettingActivity extends BaseImSlideActivity implements InterfaceC398260Fcj, C0FXQ {
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "group_manager_setting";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.init();
        StatusBarUtil.LJ(this, !PlatformAbility.LIZIZ.getApplication().isNightMode());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupManagerSettingActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupManagerSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupManagerSettingActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupManagerSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS184S1100000_8(this, name, 5));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        Serializable serializableExtra2;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String name = GroupManagerSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1647);
        Intent intent = getIntent();
        String stringExtra6 = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("conversation");
        } else {
            serializableExtra = null;
        }
        if (!(serializableExtra instanceof Conversation)) {
            serializableExtra = null;
        }
        if (serializableExtra == null) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Intent intent2 = getIntent();
            if (intent2 != null) {
                stringExtra5 = intent2.getStringExtra("conversation_id");
            } else {
                stringExtra5 = null;
            }
            if (c20433414qfLIZ.LJII(stringExtra5) == null) {
                finish();
                return;
            }
        }
        GroupManagerSettingFragment2 groupManagerSettingFragment2 = new GroupManagerSettingFragment2();
        Bundle bundle2 = new Bundle();
        Intent intent3 = getIntent();
        if (intent3 != null) {
            serializableExtra2 = intent3.getSerializableExtra("conversation");
        } else {
            serializableExtra2 = null;
        }
        Intent intent4 = getIntent();
        if (intent4 != null) {
            stringExtra = intent4.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        bundle2.putSerializable("conversation", serializableExtra2);
        bundle2.putString("enter_from", stringExtra);
        bundle2.putInt("fragment_container", R.id.i56);
        Intent intent5 = getIntent();
        if (intent5 != null) {
            stringExtra2 = intent5.getStringExtra("conversation_id");
        } else {
            stringExtra2 = null;
        }
        bundle2.putString("conversation_id", stringExtra2);
        bundle2.putBoolean("live_half_screen", false);
        groupManagerSettingFragment2.setArguments(bundle2);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.i56, groupManagerSettingFragment2, "group_manager_setting_fragment");
        fragmentTransactionBeginTransaction.commit();
        Intent intent6 = getIntent();
        if (intent6 != null) {
            stringExtra6 = intent6.getStringExtra("enter_from");
        }
        if (!Intrinsics.areEqual(stringExtra6, "operation_link")) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent7 = getIntent();
        String str = "";
        if (intent7 == null || (stringExtra3 = intent7.getStringExtra("conversation_id")) == null) {
            stringExtra3 = "";
        }
        linkedHashMap.put("conversation_id", stringExtra3);
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        linkedHashMap.put("enter_from", stringExtra6);
        Intent intent8 = getIntent();
        if (intent8 != null && (stringExtra4 = intent8.getStringExtra("schema_link")) != null) {
            str = stringExtra4;
        }
        linkedHashMap.put("schema_link", str);
        C1866710yZG.LJFF("im_group_management_enter", linkedHashMap);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupManagerSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
