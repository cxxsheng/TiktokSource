package com.bytedance.android.shopping.infeed;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes53.dex */
public final class InFeedProductActivity extends AbsActivity {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf8.InFeedProductActivity", "com_bytedance_android_shopping_infeed_InFeedProductActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.inf8.InFeedProductActivity", "com_bytedance_android_shopping_infeed_InFeedProductActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            java.lang.Class<com.bytedance.android.shopping.infeed.InFeedProductActivity> r0 = com.bytedance.android.shopping.infeed.InFeedProductActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            r1 = 2130772266(0x7f01012a, float:1.7147646E38)
            r0 = 2130772272(0x7f010130, float:1.7147658E38)
            r4.overridePendingTransition(r1, r0)
            android.content.Intent r0 = r4.getIntent()
            r3 = 0
            if (r0 == 0) goto Lb5
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto Lb5
            java.lang.String r0 = "inflow_feed_query_params"
            java.io.Serializable r2 = r1.getSerializable(r0)
        L3d:
            boolean r0 = r2 instanceof com.bytedance.android.shopping.infeed.data.InFeedQueryParam
            if (r0 == 0) goto Lb2
            com.bytedance.android.shopping.infeed.data.InFeedQueryParam r2 = (com.bytedance.android.shopping.infeed.data.InFeedQueryParam) r2
            if (r2 == 0) goto Lb3
            java.lang.String r0 = r2.getInnerTitle()
        L49:
            boolean r0 = X.C337620D5h.LIZJ(r0)
            if (r0 == 0) goto L9c
            java.lang.String r1 = "a1.b501589"
        L51:
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            if (r2 == 0) goto L59
            java.lang.String r3 = r2.getSourceBtmToken()
        L59:
            r0.registerBtmPageOnCreate(r4, r1, r3)
            super.onCreate(r5)
            r0 = 2131571782(0x7f0d3446, float:1.8769257E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r4, r0)
            com.gyf.barlibrary.ImmersionBar r0 = com.gyf.barlibrary.ImmersionBar.with(r4)
            r0.init()
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            r2 = 2131373651(0x7f0a2e53, float:1.83674E38)
            androidx.fragment.app.Fragment r1 = r0.findFragmentById(r2)
            boolean r0 = r1 instanceof com.bytedance.android.shopping.infeed.InFeedProductFragment
            if (r0 == 0) goto L7d
            if (r1 != 0) goto L8d
        L7d:
            com.bytedance.android.shopping.infeed.InFeedProductFragment r1 = new com.bytedance.android.shopping.infeed.InFeedProductFragment
            r1.<init>()
            android.content.Intent r0 = r4.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            r1.setArguments(r0)
        L8d:
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            r0.replace(r2, r1)
            r0.commitAllowingStateLoss()
            return
        L9c:
            if (r2 == 0) goto Lad
            java.lang.String r1 = r2.getProductActivityType()
        La2:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laf
            java.lang.String r1 = "a1.b4967"
            goto L51
        Lad:
            r1 = r3
            goto La2
        Laf:
            java.lang.String r1 = "a1.b59251"
            goto L51
        Lb2:
            r2 = r3
        Lb3:
            r0 = r3
            goto L49
        Lb5:
            r2 = r3
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.infeed.InFeedProductActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), InFeedProductActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
