package com.ss.android.ugc.aweme.search.vision;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1178960gfz;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.vision.result.abtest.ShortVideoCommentOptimizationExperiment;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;

/* loaded from: classes20.dex */
public final class VideoSearchActivity extends CommoditySearchActivity implements InterfaceC1178960gfz {
    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        PhotoSearchResultFragment photoSearchResultFragment;
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(X3());
        if ((fragmentFindFragmentByTag instanceof VideoSearchFragment) && ShortVideoCommentOptimizationExperiment.LIZ()) {
            photoSearchResultFragment = (PhotoSearchResultFragment) ((VideoSearchFragment) fragmentFindFragmentByTag).d.getValue();
        } else {
            photoSearchResultFragment = null;
        }
        super.onBackPressed();
        if (photoSearchResultFragment != null) {
            photoSearchResultFragment.eW("back_key_return");
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity, com.ss.android.ugc.aweme.search.vision.PhotoSearchWithAssignUiModeActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.VideoSearchActivity", "com_ss_android_ugc_aweme_search_vision_VideoSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis.VideoSearchActivity", "com_ss_android_ugc_aweme_search_vision_VideoSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VideoSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
