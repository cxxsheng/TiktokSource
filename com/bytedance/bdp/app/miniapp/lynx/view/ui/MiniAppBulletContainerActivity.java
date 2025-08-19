package com.bytedance.bdp.app.miniapp.lynx.view.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1535640pxH;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.lynx.service.MiniAppBulletPageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletOptContext;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MiniAppBulletContainerActivity extends AbsBulletContainerActivity implements IBulletUIComponent {
    public IBulletUILifecycleListener a;

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final IBulletViewProvider.IBulletTitleBarProvider offerTitleBarProvider() {
        IBulletViewProvider.IBulletTitleBarProvider iBulletTitleBarProviderOfferTitleBarProvider = super.offerTitleBarProvider();
        if (iBulletTitleBarProviderOfferTitleBarProvider == null) {
            return new BaseBulletTitleBarProvider() { // from class: X.08aG
                /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
                @Override // com.bytedance.ies.bullet.ui.common.view.BaseBulletTitleBarProvider, com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBar provideTitleBar() {
                    /*
                        Method dump skipped, instructions count: 276
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2183708aG.provideTitleBar():com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar");
                }
            };
        }
        return iBulletTitleBarProviderOfferTitleBarProvider;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        IBulletUILifecycleListener iBulletUILifecycleListener = this.a;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onClose(this);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        String bid;
        BulletSdk.INSTANCE.ensureDefaultBidReady(this);
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (bid = bulletContext.getBid()) != null) {
            return bid;
        }
        return super.getBid();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void onInitUI() {
        String sessionId;
        super.onInitUI();
        Lazy<ConcurrentHashMap<String, IBulletUILifecycleListener>> lazy = MiniAppBulletPageService.c;
        BulletContext bulletContext = getBulletContext();
        IBulletUILifecycleListener iBulletUILifecycleListenerRemove = null;
        if (bulletContext != null && (sessionId = bulletContext.getSessionId()) != null) {
            iBulletUILifecycleListenerRemove = MiniAppBulletPageService.c.getValue().remove(sessionId);
        }
        this.a = iBulletUILifecycleListenerRemove;
        if (iBulletUILifecycleListenerRemove != null) {
            iBulletUILifecycleListenerRemove.onOpen(this);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ly.v.ui.MiniAppBulletContainerActivity", "com_bytedance_bdp_app_miniapp_lynx_view_ui_MiniAppBulletContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.ly.v.ui.MiniAppBulletContainerActivity", "com_bytedance_bdp_app_miniapp_lynx_view_ui_MiniAppBulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        OutAnimationParam needOutAnimation;
        OutAnimation value;
        super.finish();
        BDXPageModel uiModel = getUiModel();
        if (uiModel != null && (needOutAnimation = uiModel.getNeedOutAnimation()) != null && (value = needOutAnimation.getValue()) != null) {
            int i = C1535640pxH.LIZ[value.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 || i == 5) {
                        overridePendingTransition(0, 0);
                        return;
                    }
                } else {
                    overridePendingTransition(0, R.anim.__res_0x7f010088);
                    return;
                }
            } else {
                overridePendingTransition(0, R.anim.__res_0x7f010085);
                return;
            }
        }
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = MiniAppBulletContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null && bundle.getBoolean("mini_app_activity_is_restore", false)) {
            finish();
            return;
        }
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null || Build.VERSION.SDK_INT < 28) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        IBulletUILifecycleListener iBulletUILifecycleListener = this.a;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onLoadSuccess(this);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        IBulletUILifecycleListener iBulletUILifecycleListener = this.a;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onLoadFailed(this, e);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        outState.putBoolean("mini_app_activity_is_restore", true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MiniAppBulletContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        OutAnimation value;
        int i;
        OutAnimationParam needOutAnimation;
        BulletOptContext optimizeContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (optimizeContext = bulletContext.getOptimizeContext()) != null && optimizeContext.getSkipAnimation()) {
            return;
        }
        BDXPageModel uiModel = getUiModel();
        if (uiModel != null && (needOutAnimation = uiModel.getNeedOutAnimation()) != null) {
            value = needOutAnimation.getValue();
        } else {
            value = null;
        }
        if (value == null) {
            i = -1;
        } else {
            i = C1535640pxH.LIZ[value.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (getIntent() != null && getIntent().getIntExtra("key_bundle_slide_anim_type", -1) == 3) {
                        overridePendingTransition(R.anim.__res_0x7f0103dd, R.anim.__res_0x7f0103de);
                        return;
                    } else {
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        return;
                    }
                }
                overridePendingTransition(0, 0);
                return;
            }
            overridePendingTransition(R.anim.slide_in_right, R.anim.__res_0x7f0103dc);
            return;
        }
        if (getIntent() != null && getIntent().getBooleanExtra("key_bundle_need_bottom_in_anim", false)) {
            overridePendingTransition(R.anim.__res_0x7f0103dd, 0);
        } else {
            overridePendingTransition(R.anim.__res_0x7f0103dd, R.anim.__res_0x7f0103dc);
        }
    }
}
