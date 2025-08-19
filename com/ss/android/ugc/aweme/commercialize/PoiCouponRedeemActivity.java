package com.ss.android.ugc.aweme.commercialize;

import X.C10787043q;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS65S0100000_28;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.coupon.api.CouponRedeemApi;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;

/* loaded from: classes22.dex */
public class PoiCouponRedeemActivity extends AmeActivity {
    public static final /* synthetic */ int f = 0;
    public String a;
    public String b;
    public boolean c;
    public CouponRedeemApi.CouponDetailApiResponse d;
    public CouponRedeemApi.CouponDetail e;

    public final void X3() {
        if (isFinishing()) {
            return;
        }
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.c) {
            X3();
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.poi112", "com_ss_android_ugc_aweme_commercialize_PoiCouponRedeemActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.poi112", "com_ss_android_ugc_aweme_commercialize_PoiCouponRedeemActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CouponRedeemApi.CouponDetail couponDetail;
        TextView textView;
        TextView textView2;
        TextView textView3;
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        this.d = (CouponRedeemApi.CouponDetailApiResponse) getIntent().getSerializableExtra("coupon");
        this.a = getIntent().getStringExtra("code");
        String stringExtra = getIntent().getStringExtra("action_type");
        this.b = stringExtra;
        this.c = TextUtils.equals(stringExtra, "scan");
        CouponRedeemApi.CouponDetailApiResponse couponDetailApiResponse = this.d;
        if (couponDetailApiResponse != null && couponDetailApiResponse.statusCode == 0 && (couponDetail = couponDetailApiResponse.coupon) != null) {
            this.e = couponDetail;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d013e);
            UrlModel urlModel = this.e.headImage;
            if (urlModel != null && (remoteImageView2 = (RemoteImageView) findViewById(R.id.kjk)) != null) {
                FrescoHelper.LJIIJJI(urlModel, remoteImageView2);
            }
            UrlModel urlModel2 = this.e.avatar;
            if (urlModel2 != null && (remoteImageView = (RemoteImageView) findViewById(R.id.avatar)) != null) {
                FrescoHelper.LJIIJJI(urlModel2, remoteImageView);
            }
            String str = this.e.title;
            if (str != null && (textView3 = (TextView) findViewById(R.id.title)) != null) {
                textView3.setText(str);
            }
            String str2 = this.e.merchantName;
            if (str2 != null && (textView2 = (TextView) findViewById(R.id.qr6)) != null) {
                textView2.setText(str2);
            }
            String str3 = this.e.username;
            if (str3 != null && (textView = (TextView) findViewById(R.id._5gw_res_0x7f0acc2d)) != null) {
                textView.setText(str3);
            }
            ACListenerS65S0100000_28 aCListenerS65S0100000_28 = new ACListenerS65S0100000_28(this, 15);
            View viewFindViewById = findViewById(R.id.b5b);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, aCListenerS65S0100000_28);
            }
            ACListenerS65S0100000_28 aCListenerS65S0100000_282 = new ACListenerS65S0100000_28(this, 16);
            View viewFindViewById2 = findViewById(R.id.d5y);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, aCListenerS65S0100000_282);
            }
            C10787043q.LIZ(findViewById(R.id.d5y));
            C10787043q.LIZ(findViewById(R.id.b5b));
            return;
        }
        View view = new View(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        view.setBackgroundColor(0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
        CouponRedeemApi.CouponDetailApiResponse couponDetailApiResponse2 = this.d;
        if (couponDetailApiResponse2 != null && !TextUtils.isEmpty(couponDetailApiResponse2.statusMsg)) {
            DmtToast.makeNegativeToast(getApplicationContext(), this.d.statusMsg).show();
        }
        if (this.c) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "PoiCouponRedeemActivity_com_ss_android_ugc_aweme_commercialize_PoiCouponRedeemActivity__onCreate$___twin___");
            transmitHandler.postDelayed(new ARunnableS364S0100000_28(this, 5), 700L);
            return;
        }
        X3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(Context context, String str, CouponRedeemApi.CouponDetailApiResponse couponDetailApiResponse, String str2) {
        if (context != null && couponDetailApiResponse != null) {
            Intent intent = new Intent(context, (Class<?>) PoiCouponRedeemActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("code", str);
            intent.putExtra("coupon", couponDetailApiResponse);
            intent.putExtra("action_type", str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
