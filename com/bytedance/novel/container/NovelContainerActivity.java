package com.bytedance.novel.container;

import X.C1261510ip8;
import X.C1261570ipE;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.novel.open_novel_api.container.page.INovelContainerEventHandler;
import com.bytedance.novel.open_novel_api.container.page.NovelContainerPageConfig;
import com.bytedance.novel.open_novel_api.container.page.PageContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NovelContainerActivity extends AbsBulletContainerActivity {
    public NovelContainerPageConfig a;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        String bid;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
            return "aweme_novel";
        }
        return bid;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        NovelContainerPageConfig novelContainerPageConfig = this.a;
        if (novelContainerPageConfig != null) {
            Intrinsics.checkNotNull(novelContainerPageConfig);
            if (novelContainerPageConfig.LIZ.onBack()) {
                return;
            }
        }
        super.onBackPressed();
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
    public final void onActivityLoadUri() {
        INovelContainerEventHandler iNovelContainerEventHandler;
        String string;
        super.onActivityLoadUri();
        NovelContainerPageConfig novelContainerPageConfig = this.a;
        if (novelContainerPageConfig != null && (iNovelContainerEventHandler = novelContainerPageConfig.LIZ) != null) {
            Uri currentUri = getCurrentUri();
            if (currentUri == null || (string = currentUri.toString()) == null) {
                string = "";
            }
            iNovelContainerEventHandler.onBind(new PageContext(this, string));
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.nov.con.NovelContainerActivity", "com_bytedance_novel_container_NovelContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.nov.con.NovelContainerActivity", "com_bytedance_novel_container_NovelContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = NovelContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (this.a == null) {
            Uri data = getIntent().getData();
            Lazy lazy = NovelPluginUtil.LIZ;
            NovelPluginUtil.LIZ(new ALambdaS904S0100000_20(this, 93), AFLambdaS415S0000000_2.get$arr$(17), null, "novel_container", String.valueOf(data), null);
        }
        super.onCreate(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NovelContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
