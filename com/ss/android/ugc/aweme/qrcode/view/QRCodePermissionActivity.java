package com.ss.android.ugc.aweme.qrcode.view;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2360451HLk;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.newmedia.message.SmartIntentUtil;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanCheckLoginSettings;
import com.ss.android.ugc.aweme.qrcode.utils.ScanLoggerImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class QRCodePermissionActivity extends AppCompatActivity {
    public boolean a;
    public boolean c;
    public boolean d;
    public int b = -1;
    public final SocialCampaignExpressParam e = new SocialCampaignExpressParam(null, null, null);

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

    public final void W3() {
        C2360451HLk.LIZIZ.getClass();
        C2360451HLk.LIZJ.LIZJ("权限通过，相机服务开始加载");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this);
        asyncServiceAsyncSpi.execute(new ALambdaS910S0100000_26(this, 232)).onFailure(new ALambdaS910S0100000_26(this, 233));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.v.QRCodePermissionActivity", "com_ss_android_ugc_aweme_qrcode_view_QRCodePermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.v.QRCodePermissionActivity", "com_ss_android_ugc_aweme_qrcode_view_QRCodePermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = QRCodePermissionActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.a = SmartIntentUtil.getBooleanExtra(getIntent(), "is_from_user_qr_code_card", false);
        this.b = SmartIntentUtil.getIntExtra(getIntent(), "page_from", -1);
        this.c = SmartIntentUtil.getBooleanExtra(getIntent(), "finishAfterScan", false);
        this.d = SmartIntentUtil.getBooleanExtra(getIntent(), "camera_only", false);
        C2360451HLk.LIZIZ.getClass();
        ScanLoggerImpl scanLoggerImpl = C2360451HLk.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("进入扫码权限页, page_from=");
        sb.append(this.b);
        scanLoggerImpl.LIZJ(StringBuilderCache.release(sb));
        Intent intent = getIntent();
        if (intent != null) {
            SocialCampaignExpressParam socialCampaignExpressParam = this.e;
            socialCampaignExpressParam.a = intent.getStringExtra("activity_id");
            socialCampaignExpressParam.b = intent.getStringExtra(MiPushMessage.KEY_TOPIC);
            socialCampaignExpressParam.c = intent.getStringExtra("task_token");
        }
        if (((Boolean) ScanCheckLoginSettings.LIZ.getValue()).booleanValue() && !AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this, "scan", "scan", null, new AccountProxyService.OnLoginCallback() { // from class: X.0hrU
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.W3();
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle2) {
                    this.a.finish();
                }
            });
        } else {
            W3();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), QRCodePermissionActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
