package com.bytedance.android.ug.legacy.material;

import X.C1110190et4;
import X.C1116980f41;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;

/* loaded from: classes19.dex */
public final class AuctionAdsActivity extends AmeSSActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 18));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 21));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 19));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 22));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 20));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 23));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 134));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 17));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 16));
    public boolean j;

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (!this.j) {
            X3("cancel");
        }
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.AuctionAdsActivity", "com_bytedance_android_ug_legacy_material_AuctionAdsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ug.leg.mat.AuctionAdsActivity", "com_bytedance_android_ug_legacy_material_AuctionAdsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(String str) {
        String str2 = (String) this.f.getValue();
        String str3 = (String) this.g.getValue();
        String str4 = (String) this.h.getValue();
        String str5 = (String) this.i.getValue();
        HashMap map = new HashMap();
        map.put("channel", "auction_ads_for_desktop_app");
        C1110190et4.LJ(str2, str3, str4, str5, "auction_page", str, null, map);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AuctionAdsActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00d7);
        RemoteImageView remoteImageView = (RemoteImageView) findViewById(R.id.blj);
        if (remoteImageView != null) {
            C1116980f41.LIZ(remoteImageView, (String) this.a.getValue(), (String) this.c.getValue());
        }
        RemoteImageView remoteImageView2 = (RemoteImageView) findViewById(R.id.c_2_res_0x7f0a1960);
        if (remoteImageView2 != null) {
            C1116980f41.LIZ(remoteImageView2, (String) this.b.getValue(), (String) this.d.getValue());
        }
        TextView textView = (TextView) findViewById(R.id.c_b);
        if (textView != null) {
            textView.setText((String) this.e.getValue());
        }
        View viewFindViewById = findViewById(R.id.i6p);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 960));
        }
        View viewFindViewById2 = findViewById(R.id.c_b);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS62S0100000_25(this, 8));
        }
        String str = (String) this.f.getValue();
        String str2 = (String) this.g.getValue();
        String str3 = (String) this.h.getValue();
        String str4 = (String) this.i.getValue();
        HashMap map = new HashMap();
        map.put("channel", "auction_ads_for_desktop_app");
        C1110190et4.LJFF(str, str2, str3, str4, "auction_page", null, map);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AuctionAdsActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
