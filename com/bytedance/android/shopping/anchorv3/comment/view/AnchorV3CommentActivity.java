package com.bytedance.android.shopping.anchorv3.comment.view;

import X.C0DFG;
import X.C0DMN;
import X.C0DMW;
import X.C0DOI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20563815Rx;
import X.C334340Cwv;
import X.C346430DbK;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV3CommentActivity extends AbsActivity {
    public static final C334340Cwv c = new C334340Cwv();
    public ImmersionBar a;
    public final String b = "AnchorV3CommentActivity";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ECommerceLogUtil.INSTANCE.iForCommentScene(this.b, " onBackPressed()");
        finish();
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(AnchorV3CommentActivity.class, "a1.b4757", true);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
        ECommerceLogUtil.INSTANCE.iForCommentScene(this.b, "finish() ");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.a;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        ECommerceLogUtil.INSTANCE.iForCommentScene(this.b, "onDestroy");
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
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.com4.v.AnchorV3CommentActivity", "com_bytedance_android_shopping_anchorv3_comment_view_AnchorV3CommentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.com4.v.AnchorV3CommentActivity", "com_bytedance_android_shopping_anchorv3_comment_view_AnchorV3CommentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            C346430DbK c346430DbK = C346430DbK.LIZ;
            Window window = getWindow();
            c346430DbK.getClass();
            C346430DbK.LIZ(window);
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            this.a = immersionBarWith;
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        CommentParams commentParams;
        String str;
        String str2;
        String name = AnchorV3CommentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ECommerceLogUtil.INSTANCE.iForCommentScene(this.b, "onCreate()");
        super.onCreate(bundle);
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0d5b);
        String sourceBtmToken = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("comment_param_key");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof CommentParams) || (commentParams = (CommentParams) serializable) == null) {
            Serializable serializableExtra = getIntent().getSerializableExtra("comment_param_key");
            if (serializableExtra instanceof CommentParams) {
                commentParams = (CommentParams) serializableExtra;
            } else {
                commentParams = null;
            }
        }
        boolean z = false;
        if (commentParams != null && commentParams.isStoreComment()) {
            BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
            if (commentParams != null) {
                sourceBtmToken = commentParams.getSourceBtmToken();
            }
            btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b994850", sourceBtmToken);
        } else {
            BtmSDKWrapper btmSDKWrapper2 = BtmSDKWrapper.INSTANCE;
            if (commentParams != null) {
                sourceBtmToken = commentParams.getSourceBtmToken();
            }
            btmSDKWrapper2.registerBtmPageOnCreate(this, "a1.b43005", sourceBtmToken);
        }
        if (commentParams != null && commentParams.isStoreComment()) {
            z = true;
        }
        boolean z2 = !z;
        C0DMN.LIZ.getClass();
        if (!z2) {
            str = "shop_comment";
        } else {
            str = "product_comment";
        }
        C0DMN.LIZIZ = str;
        if (Intrinsics.areEqual(str, "product_comment")) {
            C0DMN.LIZJ = "0";
        } else {
            C0DMN.LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (z2) {
            C0DMN.LIZLLL = "product_comment";
        } else {
            C0DMN.LIZLLL = "shop_comment";
        }
        String strLIZJ = C0DOI.LIZJ("ec_anchor_v3_comment_duration");
        C0DOI c0doiLJFF = C0DOI.LJFF(strLIZJ);
        c0doiLJFF.LIZ("duration");
        if (z) {
            str2 = "shop";
        } else {
            str2 = "goods";
        }
        c0doiLJFF.LJIIIIZZ("type", str2);
        if (commentParams != null) {
            commentParams.setCommentExtras(new CommentExtras(strLIZJ, null));
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C20563815Rx.LIZJ(R.id.usj, commentParams, supportFragmentManager, true, this);
        if (commentParams != null) {
            C0DFG.LIZ(this, C0DMW.LIZ(commentParams));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AnchorV3CommentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
