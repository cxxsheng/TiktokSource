package com.ss.android.ugc.aweme.music.ui;

import X.C0XIN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1332420kfV;
import X.C1334690kjA;
import X.C1336460km1;
import X.C1336870kmg;
import X.C2234501CQz;
import X.InterfaceC1335140kjt;
import X.InterfaceC714370RtQ;
import Y.AObjectS121S0000000_28;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy;
import com.ss.android.ugc.aweme.music.ui.MusicDetailActivity;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.DetailMobScene;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class MusicDetailActivity extends AmeSSActivity implements C0XIN {
    public static final /* synthetic */ int d = 0;
    public final List<InterfaceC714370RtQ> a = new ArrayList();
    public final IAVPerformance b = IExternalService.Companion.getOrDefault().monitorService().provideAVPerformance();
    public MusicDetailActivityData c;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1272600j71.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        IExternalService.Companion.getOrDefault().benchmarkService().startBenchmark(4);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        int iHashCode = hashCode();
        HashMap<Integer, InterfaceC1335140kjt> map = C1334690kjA.LJIIIZ;
        if (map.containsKey(Integer.valueOf(iHashCode))) {
            map.remove(Integer.valueOf(iHashCode));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.b.step("music_detail_page", "onResume");
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS121S0000000_28(8))).booleanValue()) {
            IPageWhitelistService iPageWhitelistServiceLIZ = DowngradePageWhitelistServiceImpl.LIZ();
            IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
            boolean zShouldShowInPage = iPageWhitelistServiceLIZ.shouldShowInPage("music_detail");
            if (iVideoPendantLIZIZ != null) {
                iVideoPendantLIZIZ.mobPendantVisible(zShouldShowInPage, "music_detail", this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        IExternalService.Companion.getOrDefault().benchmarkService().stopBenchmark();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ui.mus107", "com_ss_android_ugc_aweme_music_ui_MusicDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mu.ui.mus107", "com_ss_android_ugc_aweme_music_ui_MusicDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() throws JSONException, NumberFormatException {
        long j;
        long j2;
        String metaSongId;
        String musicId;
        String previousPage;
        JSONObject jSONObject = new JSONObject();
        long j3 = 0;
        try {
            j2 = Long.parseLong(this.c.getMusicId());
        } catch (Exception e) {
            e = e;
            j = 0;
        }
        try {
            j3 = Long.parseLong(this.c.getAwemeId());
            MusicDetailActivityData musicDetailActivityData = this.c;
            String enterMethod = "";
            if (musicDetailActivityData == null || musicDetailActivityData.getMetaSongId() == null) {
                metaSongId = "";
            } else {
                metaSongId = this.c.getMetaSongId();
            }
            MusicDetailActivityData musicDetailActivityData2 = this.c;
            if (musicDetailActivityData2 == null || musicDetailActivityData2.getMusicId() == null) {
                musicId = "";
            } else {
                musicId = this.c.getMusicId();
            }
            MusicDetailActivityData musicDetailActivityData3 = this.c;
            if (musicDetailActivityData3 == null || musicDetailActivityData3.getPreviousPage() == null) {
                previousPage = "";
            } else {
                previousPage = this.c.getPreviousPage();
            }
            MusicDetailActivityData musicDetailActivityData4 = this.c;
            if (musicDetailActivityData4 != null && musicDetailActivityData4.getEnterMethod() != null) {
                enterMethod = this.c.getEnterMethod();
            }
            jSONObject.put("enter_method", enterMethod).put("meta_song_id", metaSongId).put("music_id", musicId).put("previous_page", previousPage);
        } catch (Exception e2) {
            e = e2;
            j = j3;
            j3 = j2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ui.mus107", "gana", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            j2 = j3;
            j3 = j;
            Analysis analysis = new Analysis();
            analysis.setLabelName("single_song");
            analysis.setExt_value(j2);
            analysis.setValue(j3);
            analysis.setOpt_json(jSONObject);
            return analysis;
        }
        Analysis analysis2 = new Analysis();
        analysis2.setLabelName("single_song");
        analysis2.setExt_value(j2);
        analysis2.setValue(j3);
        analysis2.setOpt_json(jSONObject);
        return analysis2;
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        List<InterfaceC714370RtQ> list = this.a;
        if (list != null) {
            ((ArrayList) list).remove(interfaceC714370RtQ);
        }
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        if (!((ArrayList) this.a).contains(interfaceC714370RtQ)) {
            ((ArrayList) this.a).add(interfaceC714370RtQ);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b.start("music_detail_page", "onCreate_start");
        C1332420kfV.LIZ(hashCode(), DetailMobScene.MUSIC_DETAIL);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, C2234501CQz.LIZ(this, R.layout.__res_0x7f0d2178));
        findViewById(R.id.container).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        NavigationBarUtil.setNavigationBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060004), Boolean.valueOf(!TiktokSkinHelper.isNightMode()));
        this.c = MusicDetailActivityDataProxy.create(getIntent().getExtras());
        if (!C1336870kmg.LIZ() && TextUtils.isEmpty(this.c.getMusicId()) && TextUtils.isEmpty(this.c.getPartnerMusicId())) {
            finish();
        } else {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("music_detail_fragment_tag");
            if (fragmentFindFragmentByTag == null) {
                C1336460km1 c1336460km1 = new C1336460km1(this.c.originBundle);
                fragmentFindFragmentByTag = new MusicDetailFragment();
                fragmentFindFragmentByTag.setArguments(c1336460km1.LIZ);
            }
            fragmentFindFragmentByTag.setUserVisibleHint(true);
            fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "music_detail_fragment_tag");
            fragmentTransactionBeginTransaction.commit();
            if (this.c.getEnterTimestamp() != null) {
                final long jLongValue = jCurrentTimeMillis - this.c.getEnterTimestamp().longValue();
                Task.callInBackground(new Callable() { // from class: X.0kfU
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        MusicDetailActivity musicDetailActivity = this.a;
                        long j = jLongValue;
                        musicDetailActivity.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", musicDetailActivity.c.getPreviousPage());
                        eventMapBuilderNewBuilder.appendParam("enter_method", musicDetailActivity.c.getEnterMethod());
                        eventMapBuilderNewBuilder.appendParam("duration", j);
                        eventMapBuilderNewBuilder.appendParam("music_id", musicDetailActivity.c.getMusicId());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("event_enter_music_detail_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "com.ss.android.ugc.aweme.music.ui.MusicDetailActivity", "lambda$mobEnterDuration$6", "(J)Ljava/lang/Object;", "0");
                        return null;
                    }
                });
            }
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS121S0000000_28(9))).booleanValue() && DowngradePageWhitelistServiceImpl.LIZ().shouldShowInPage("music_detail")) {
            PendantConfigImpl.LIZ().showVideoPendantWithDefaultConfig((ViewGroup) findViewById(android.R.id.content), "single_song");
        }
        this.b.step("music_detail_page", "onCreate_end");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        if (!isViewValid()) {
            return false;
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            if (((InterfaceC714370RtQ) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && i2 == -1) {
            MusicPassThroughResult musicPassThroughResult = (MusicPassThroughResult) intent.getSerializableExtra(MusicPassThroughResult.class.getName());
            if (musicPassThroughResult != null && this.c.getChooseMusicRequest() != null) {
                musicPassThroughResult.setMusicOrigin("banner");
            }
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
        }
        SceneContextTracker.pop(zPush);
    }
}
