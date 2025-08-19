package com.ss.android.ugc.aweme.backflow.command;

import X.C1155710g4U;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ADListenerS17S0210000_28;
import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.invitefriends.SmsInviteFriendDialog;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.ShareExtraInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class ShareCommandActivity extends AmeActivity {
    public boolean a;
    public String b;
    public Bundle c = new Bundle();
    public UgCommandDialogHandler d;
    public long e;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.com9.ShareCommandActivity", "com_ss_android_ugc_aweme_backflow_command_ShareCommandActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bac.com9.ShareCommandActivity", "com_ss_android_ugc_aweme_backflow_command_ShareCommandActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        ShareExtraInfo shareExtraInfo;
        String canShowShareUser;
        String name = ShareCommandActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00f6);
        this.e = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始时间 ");
        sb.append(this.e);
        CrashlyticsWrapper.log(4, "ShareCommandActivity", StringBuilderCache.release(sb));
        String stringExtra = getIntent().getStringExtra("command_code");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("command_type");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "params");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = new Bundle();
        }
        this.c = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        int intExtra = getIntent().getIntExtra("qr_code_type", 0);
        String stringExtra3 = getIntent().getStringExtra("clip_str");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.a = getIntent().getBooleanExtra("is_go_to_page_directly", false);
        String stringExtra4 = getIntent().getStringExtra("reflow_time");
        if (stringExtra4 == null) {
            stringExtra4 = "hot";
        }
        getIntent().getBooleanExtra("IS_FROM_SCAN", false);
        getIntent().getBooleanExtra("from_tc", false);
        Schema schema = (Schema) getIntent().getSerializableExtra("schema_result");
        User user = (User) getIntent().getSerializableExtra("user");
        if (schema != null && (shareExtraInfo = schema.getShareExtraInfo()) != null && (canShowShareUser = shareExtraInfo.getCanShowShareUser()) != null) {
            canShowShareUser.equals(ProfileManager.VERSION);
        }
        if (this.c.getBoolean("backflow_check_isteenmodeon", true) && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            HashMap map = new HashMap(1);
            map.put("msg", "teen mode on");
            C1155710g4U.LIZ("start show command dialog", map);
            finish();
            return;
        }
        String str = null;
        if (!this.a && (schema == null || schema.getSchemaType() != 20)) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b328026", (String) null);
        }
        boolean z = this.c.getBoolean("key_clear_clip_board", false);
        String string = this.c.getString("enter_from");
        if (string == null) {
            string = "";
        }
        UgCommandDialogHandler ugCommandDialogHandler = new UgCommandDialogHandler(this, true, z);
        this.d = ugCommandDialogHandler;
        if (user != null) {
            boolean z2 = this.a;
            Dialog dialog = ugCommandDialogHandler.LIZLLL;
            if (dialog != null) {
                dialog.dismiss();
            }
            SmsInviteFriendDialog smsInviteFriendDialog = new SmsInviteFriendDialog(this, user);
            if (z2) {
                smsInviteFriendDialog.onConfirmButtonClick();
                UgCommandDialogHandler.LIZIZ(this, true, false);
                return;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(smsInviteFriendDialog, new ADListenerS17S0210000_28(ugCommandDialogHandler, this, 17));
            ugCommandDialogHandler.LJIIIZ(smsInviteFriendDialog);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(smsInviteFriendDialog);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("invite_friend_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler", "com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler", "showSMSInviteDialog", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/content/Context;ZZ)V", "0");
            return;
        }
        String stringExtra5 = getIntent().getStringExtra("command_code");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        boolean z3 = this.c.getBoolean("show_dialog_in_current_share_user_page");
        UgCommandDialogHandler ugCommandDialogHandler2 = this.d;
        if (ugCommandDialogHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ugCommandDialogHandler");
            ugCommandDialogHandler2 = null;
        }
        String str2 = this.b;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushCommandMessage.KEY_COMMAND);
        } else {
            str = str2;
        }
        ugCommandDialogHandler2.LJ(schema, stringExtra2, intExtra, stringExtra3, str, this.a, stringExtra4, stringExtra5, z3, string);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShareCommandActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
