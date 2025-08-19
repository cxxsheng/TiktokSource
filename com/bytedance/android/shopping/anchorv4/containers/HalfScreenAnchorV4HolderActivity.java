package com.bytedance.android.shopping.anchorv4.containers;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C333940CwH;
import X.C335490Cym;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class HalfScreenAnchorV4HolderActivity extends AppCompatActivity {
    public static final C335490Cym a = new C335490Cym();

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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.HalfScreenAnchorV4HolderActivity", "com_bytedance_android_shopping_anchorv4_containers_HalfScreenAnchorV4HolderActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.con19.HalfScreenAnchorV4HolderActivity", "com_bytedance_android_shopping_anchorv4_containers_HalfScreenAnchorV4HolderActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zAreEqual;
        Serializable serializable;
        final AnchorV4Param anchorV4Param;
        AnchorV4Fragment anchorV4Fragment;
        Bundle extras;
        String name = HalfScreenAnchorV4HolderActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            zAreEqual = Intrinsics.areEqual(extras.getSerializable("key_will_show_product_list"), Boolean.TRUE);
            serializable = extras.getSerializable("half_screen_anchor_v4_params");
        } else {
            zAreEqual = false;
            serializable = null;
        }
        if ((serializable instanceof AnchorV4Param) && (anchorV4Param = (AnchorV4Param) serializable) != null) {
            if (zAreEqual) {
                BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1.b8094", anchorV4Param.getNativeParams().getSourceBtmToken());
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                String sessionId = anchorV4Param.getSessionId();
                anchorV4DataManager.getClass();
                AnchorV4DataManager.LJIIJ(this, sessionId);
                AnchorV4MultiPdManager anchorV4MultiPdManager = new AnchorV4MultiPdManager(this, anchorV4Param);
                anchorV4MultiPdManager.LIZLLL = new ALambdaS838S0100000_7(this, 322);
                AnchorV4Fragment.Companion.getClass();
                VideoZoomableToggleBottomSheetFragment videoZoomableToggleBottomSheetFragmentLIZ = C333940CwH.LIZ(this, anchorV4Param, null, null);
                if ((videoZoomableToggleBottomSheetFragmentLIZ instanceof AnchorV4Fragment) && (anchorV4Fragment = (AnchorV4Fragment) videoZoomableToggleBottomSheetFragmentLIZ) != null) {
                    anchorV4Fragment.attachMultiPdManager(anchorV4MultiPdManager);
                    return;
                }
                return;
            }
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.containers.HalfScreenAnchorV4HolderActivity$onCreate$1$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C333940CwH c333940CwH = AnchorV4Fragment.Companion;
                    HalfScreenAnchorV4HolderActivity halfScreenAnchorV4HolderActivity = this.a;
                    AnchorV4Param anchorV4Param2 = anchorV4Param;
                    ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(halfScreenAnchorV4HolderActivity, 321);
                    c333940CwH.getClass();
                    C333940CwH.LIZ(halfScreenAnchorV4HolderActivity, anchorV4Param2, null, aLambdaS838S0100000_7);
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), HalfScreenAnchorV4HolderActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
