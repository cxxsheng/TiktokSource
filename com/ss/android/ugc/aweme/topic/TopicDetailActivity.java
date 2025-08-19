package com.ss.android.ugc.aweme.topic;

import X.C0J1W;
import X.C0L1M;
import X.C0XIN;
import X.C0YQZ;
import X.C0YR2;
import X.C0Z8X;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C877430YNm;
import X.C878120YQd;
import X.C878130YQe;
import X.C878160YQh;
import X.C878270YQs;
import X.C900380ZDt;
import X.C900400ZDv;
import X.InterfaceC714370RtQ;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.selection.SearchTvSelectionService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class TopicDetailActivity extends AmeSSActivity implements C0XIN, C0L1M {
    public ChallengeDetailParam a;

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIJ(this);
        C0YR2.LJFF(hashCode());
        ImmersionBar.with(this).destroy();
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!C0Z8X.LIZ(this));
        immersionBarWith.init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        super.onBackPressed();
        ChallengeDetailParam challengeDetailParam = this.a;
        if (challengeDetailParam != null) {
            C900380ZDt c900380ZDtLIZIZ = C900400ZDv.LIZIZ(challengeDetailParam, 0);
            c900380ZDtLIZIZ.getClass();
            C900380ZDt c900380ZDt = C900400ZDv.LIZIZ;
            if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
                c900380ZDtLIZIZ.LJIJ = 1;
                c900380ZDtLIZIZ.LJIJI = 2;
                c900380ZDtLIZIZ.LIZ();
            }
            C900380ZDt c900380ZDtLIZIZ2 = C900400ZDv.LIZIZ(challengeDetailParam, 1);
            c900380ZDtLIZIZ2.getClass();
            if (!Intrinsics.areEqual(c900380ZDtLIZIZ2, c900380ZDt)) {
                c900380ZDtLIZIZ2.LJIJ = 1;
                c900380ZDtLIZIZ2.LJIJI = 2;
                c900380ZDtLIZIZ2.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.TopicDetailActivity", "com_ss_android_ugc_aweme_topic_TopicDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.top6.TopicDetailActivity", "com_ss_android_ugc_aweme_topic_TopicDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.TopicDetailActivity.init():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TopicDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2ec5);
        C878160YQh.LIZ.getClass();
        int iHashCode = hashCode();
        C878160YQh.LJJI(iHashCode);
        C878160YQh.LJJ(iHashCode);
        C878160YQh.LJIL(iHashCode);
        C878160YQh.LJIILIIL(iHashCode);
        C878160YQh.LJJIIZ(iHashCode, "pass_to_feed_inner");
        C878160YQh.LJJIII(iHashCode);
        C878130YQe c878130YQe = C878160YQh.LIZJ;
        C0YR2.LJI("video_pause", "search_params", c878130YQe, iHashCode);
        C0YR2.LJI("video_play_pause", "search_params", c878130YQe, iHashCode);
        C0YR2.LJI("seek_progress_bar", "search_params", c878130YQe, iHashCode);
        C0YR2.LJI("click_progress_bar", "search_params", c878130YQe, iHashCode);
        C878160YQh.LJIJ(iHashCode);
        C878160YQh.LJJIIJ(iHashCode);
        C878160YQh.LJIIIZ(iHashCode);
        C878160YQh.LJIIJ(iHashCode);
        C878160YQh.LJIIIIZZ(iHashCode);
        C878160YQh.LJI(iHashCode);
        C878160YQh.LJII(iHashCode);
        C878160YQh.LJJII(iHashCode);
        C878160YQh.LJIILJJIL(iHashCode);
        C878160YQh.LJIILL(iHashCode);
        C878160YQh.LJIILLIIL(iHashCode);
        C878160YQh.LIZLLL(iHashCode);
        C878160YQh.LJIJI(iHashCode);
        C0YR2.LJI("post_comment_finish", "lynx_fixed_params", C878160YQh.LJIILLIIL, iHashCode);
        C878120YQd c878120YQd = C878160YQh.LIZLLL;
        C0YR2.LJI("post_comment_finish", "search_params", c878120YQd, iHashCode);
        C878160YQh.LJIIZILJ(iHashCode);
        C878160YQh.LJ(iHashCode);
        C878160YQh.LJJIFFI(iHashCode);
        C878160YQh.LJFF(iHashCode);
        C0YQZ c0yqz = C878160YQh.LIZIZ;
        C0YR2.LJI("pinch_zoom", "search_id", c0yqz, iHashCode);
        C877430YNm c877430YNm = C878160YQh.LJIIIIZZ;
        C0YR2.LJI("pinch_zoom", "search_result_id", c877430YNm, iHashCode);
        C0YR2.LJI("pinch_zoom", "search_params", c878120YQd, iHashCode);
        C878160YQh.LJIIJJI(iHashCode);
        C0YR2.LJI("enter_graphic_detail", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("enter_graphic_detail", "search_result_id", c877430YNm, iHashCode);
        C0YR2.LJI("enter_graphic_detail", "search_params", c878120YQd, iHashCode);
        C878160YQh.LJIIL(iHashCode);
        C878160YQh.LIZJ(iHashCode);
        C0YR2.LJI("enter_poi_detail", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("enter_poi_detail", "search_keyword", C878160YQh.LJ, iHashCode);
        C0YR2.LJI("enter_poi_detail", "search_result_id", c877430YNm, iHashCode);
        C878160YQh.LJIJJ(iHashCode);
        C878160YQh.LJIJJLI(iHashCode);
        C878160YQh.LJJIIZI(iHashCode, "search_live_play");
        C878160YQh.LJJIIZI(iHashCode, "search_live_duration");
        C0YR2.LJI("search_related_video_bar_show", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("search_related_video_bar_click", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("life_anchor_entrance_show", "search_params", c878120YQd, iHashCode);
        C878270YQs c878270YQs = C878160YQh.LJJIJIIJIL;
        C0YR2.LJI("life_anchor_entrance_show", "column_type", c878270YQs, iHashCode);
        C0YR2.LJI("life_anchor_entrance_click", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("life_anchor_entrance_show", "column_type", c878270YQs, iHashCode);
        C0YR2.LJI("close_comment", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("graphic_playtime", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("graphic_detail_finish", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("graphic_detail_playtime", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("video_title", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("finish_tuji", "search_params", c878120YQd, iHashCode);
        C0YR2.LIZIZ.push(Integer.valueOf(hashCode()));
        init();
        ChallengeDetailParam challengeDetailParam = this.a;
        if (challengeDetailParam != null) {
            C900380ZDt c900380ZDtLIZ = C900400ZDv.LIZ(challengeDetailParam, 0);
            C900380ZDt c900380ZDt = C900400ZDv.LIZIZ;
            if (!Intrinsics.areEqual(c900380ZDtLIZ, c900380ZDt)) {
                c900380ZDtLIZ.LIZJ = System.currentTimeMillis();
            }
            C900380ZDt c900380ZDtLIZ2 = C900400ZDv.LIZ(challengeDetailParam, 1);
            if (!Intrinsics.areEqual(c900380ZDtLIZ2, c900380ZDt)) {
                c900380ZDtLIZ2.LIZJ = System.currentTimeMillis();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TopicDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        String cid;
        SearchTvSelectionService searchTvSelectionService = SearchTvSelectionService.LIZ;
        ChallengeDetailParam challengeDetailParam = this.a;
        if (challengeDetailParam != null) {
            cid = challengeDetailParam.getCid();
        } else {
            cid = null;
        }
        if (searchTvSelectionService.interceptSearchIntentAndJump(intent, this, "challenge", cid, "introduction")) {
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, this);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, this);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(this, intent);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        String cid;
        SearchTvSelectionService searchTvSelectionService = SearchTvSelectionService.LIZ;
        ChallengeDetailParam challengeDetailParam = this.a;
        if (challengeDetailParam != null) {
            cid = challengeDetailParam.getCid();
        } else {
            cid = null;
        }
        if (searchTvSelectionService.interceptSearchIntentAndJump(intent, this, "challenge", cid, "introduction")) {
            return;
        }
        super.startActivityForResult(intent, i, bundle);
    }
}
