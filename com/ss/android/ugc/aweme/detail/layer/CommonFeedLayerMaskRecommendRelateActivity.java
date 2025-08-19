package com.ss.android.ugc.aweme.detail.layer;

import X.C1229410hzM;
import X.C1229530hzY;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C554160Lhb;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.layer.CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class CommonFeedLayerMaskRecommendRelateActivity extends DetailActivity {
    public final Lazy H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 186));

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        super.onBackPressed();
        d5();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        d5();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void d5() {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        if (ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
            C1229530hzY c1229530hzY = (C1229530hzY) this.H1.getValue();
            if (c1229530hzY != null && (qLiveData2 = c1229530hzY.b) != null) {
                qLiveData2.setValue("single_column");
            }
            C554160Lhb c554160LhbLIZJ = C1229410hzM.LIZJ(this);
            if (c554160LhbLIZJ != null && (qLiveData = c554160LhbLIZJ.b) != null) {
                qLiveData.setValue("single_column");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.lay1.CommonFeedLayerMaskRecommendRelateActivity", "com_ss_android_ugc_aweme_detail_layer_CommonFeedLayerMaskRecommendRelateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.de.lay1.CommonFeedLayerMaskRecommendRelateActivity", "com_ss_android_ugc_aweme_detail_layer_CommonFeedLayerMaskRecommendRelateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Bundle bundle = new Bundle();
        bundle.putSerializable("feed_param", param);
        DetailFragment detailFragment = new DetailFragment() { // from class: X.0LhO
            public static final /* synthetic */ int H = 0;

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/detail/layer/CommonFeedLayerMaskRelateVideoPlayFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "CommonFeedLayerMaskRelateVideoPlayFragment";
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
            public final C858730Xfg BV() {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                C2209381BSj c2209381BSj = C2209211BRs.LIZ(fragmentActivityRequireActivity).g;
                c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
                c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
                C858730Xfg c858730Xfg = new C858730Xfg();
                c858730Xfg.LIZIZ(CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment.class, "page_feed", 0, 1.0f, getArguments());
                c858730Xfg.LIZ(null, "page_profile", C19512111Fk.LIZIZ.getProfilePageClass());
                return c858730Xfg;
            }
        };
        detailFragment.setArguments(bundle);
        return detailFragment;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CommonFeedLayerMaskRecommendRelateActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
            overridePendingTransition(R.anim.__res_0x7f0100d6, R.anim.__res_0x7f0100d7);
        } else {
            overridePendingTransition(R.anim.__res_0x7f0101d9, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommonFeedLayerMaskRecommendRelateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
