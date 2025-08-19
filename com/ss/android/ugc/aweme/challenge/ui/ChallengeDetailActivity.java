package com.ss.android.ugc.aweme.challenge.ui;

import X.C0J1W;
import X.C0L1M;
import X.C0XIN;
import X.C1107704Eu;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1330500kcP;
import X.C19X2;
import X.C1IUN;
import X.C21400218iD;
import X.InterfaceC1330510kcQ;
import X.InterfaceC1330530kcS;
import X.InterfaceC714370RtQ;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ChallengeDetailActivity extends AmeSSActivity implements C0XIN, C0L1M, InterfaceC1330530kcS {
    public static final /* synthetic */ int h = 0;
    public ChallengeDetailParam a;
    public ChallengeDetailFragment d;
    public ICommerceNationalTaskService e;
    public String b = "";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 36));
    public final ArrayList<InterfaceC714370RtQ> f = new ArrayList<>();
    public final InterfaceC1330510kcQ g = C21400218iD.LJFF().LJIIJ();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1330500kcP.LIZ();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ViewUtils.LJIIIZ(this);
    }

    public final ChallengeDetailViewModel Y3() {
        return (ChallengeDetailViewModel) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.g.onPause(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.g.onResume(this);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.ui.cha17", "com_ss_android_ugc_aweme_challenge_ui_ChallengeDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cha2.ui.cha17", "com_ss_android_ugc_aweme_challenge_ui_ChallengeDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1272600j71.LIZ(this);
        if (this.a != null && Y3().c) {
            ChallengeDetailParam challengeDetailParam = this.a;
            ChallengeDetailParam challengeDetailParam2 = null;
            if (challengeDetailParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParam");
                challengeDetailParam = null;
            }
            if (challengeDetailParam.getActivityStartTime() > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ChallengeDetailParam challengeDetailParam3 = this.a;
                if (challengeDetailParam3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailParam");
                } else {
                    challengeDetailParam2 = challengeDetailParam3;
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_page_load", new JSONObject().put("load_result", 2).put("load_time", jElapsedRealtime - challengeDetailParam2.getActivityStartTime()).put(Scene.SCENE_SERVICE, "challenge_detail"), "com.ss.android.ugc.aweme.network.monitor.PageNetMonitor", "com.ss.android.ugc.aweme.network.monitor.PageNetMonitor", "loadCancel", "(Ljava/lang/String;J)V", "0");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() throws JSONException, NumberFormatException {
        long j;
        ChallengeDetailParam challengeDetailParam = null;
        long j2 = 0;
        try {
            ChallengeDetailParam challengeDetailParam2 = this.a;
            if (challengeDetailParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParam");
                challengeDetailParam2 = null;
            }
            String cid = challengeDetailParam2.getCid();
            Intrinsics.checkNotNull(cid);
            j = Long.parseLong(cid);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.cha17", "gana", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            j = 0;
        }
        try {
            ChallengeDetailParam challengeDetailParam3 = this.a;
            if (challengeDetailParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParam");
                challengeDetailParam3 = null;
            }
            String awemeId = challengeDetailParam3.getAwemeId();
            Intrinsics.checkNotNull(awemeId);
            j2 = Long.parseLong(awemeId);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cha2.ui.cha17", "gana", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            ChallengeDetailParam challengeDetailParam4 = this.a;
            if (challengeDetailParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParam");
            } else {
                challengeDetailParam = challengeDetailParam4;
            }
            jSONObject.put("process_id", challengeDetailParam.getProcessId());
            jSONObject.put("challenge_id", this.b);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cha2.ui.cha17", "gana", "org/json/JSONException", ProfileManager.VERSION);
        }
        Analysis analysis = new Analysis();
        analysis.setLabelName("challenge");
        analysis.setExt_value(j);
        analysis.setValue(j2);
        analysis.setExt_json(jSONObject);
        return analysis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String retainWindowSchema;
        Challenge challenge;
        String cid;
        Challenge challenge2;
        CommerceChallengeUtils.Companion companion = CommerceChallengeUtils.LIZ;
        boolean z = Y3().w;
        int activityVideoType = Y3().b.getActivityVideoType();
        String activityExtraJsonStr = Y3().b.getActivityExtraJsonStr();
        ChallengeDetail challengeDetail = (ChallengeDetail) Y3().j.getValue();
        if (challengeDetail != null && (challenge2 = challengeDetail.getChallenge()) != null) {
            retainWindowSchema = challenge2.getRetainWindowSchema();
        } else {
            retainWindowSchema = null;
        }
        companion.getClass();
        String strLJIIIZ = CommerceChallengeUtils.Companion.LJIIIZ(activityVideoType, activityExtraJsonStr, retainWindowSchema);
        String str = "";
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        ChallengeDetail challengeDetail2 = (ChallengeDetail) Y3().j.getValue();
        if (challengeDetail2 != null && (challenge = challengeDetail2.getChallenge()) != null && (cid = challenge.getCid()) != null) {
            str = cid;
        }
        if (CommerceChallengeUtils.Companion.LIZLLL(z, strLJIIIZ, this, str, this)) {
            return;
        }
        if (this.g.onBackPressed()) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailActivity.init():void");
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC714370RtQ> arrayList = this.f;
        if (arrayList != null) {
            arrayList.remove(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.f.contains(listener)) {
            this.f.add(listener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean X3(MotionEvent ev) {
        Challenge challenge;
        ISearchTvSelectionService iSearchTvSelectionServiceK;
        C19X2 c19x2;
        ICommerceNationalTaskService iCommerceNationalTaskService;
        ChallengeDetailFragment challengeDetailFragment;
        Intrinsics.checkNotNullParameter(ev, "ev");
        String retainWindowSchema = null;
        if (this.d == null) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("challenge_detail_fragment_tag");
            if (fragmentFindFragmentByTag instanceof ChallengeDetailFragment) {
                challengeDetailFragment = (ChallengeDetailFragment) fragmentFindFragmentByTag;
            } else {
                challengeDetailFragment = null;
            }
            this.d = challengeDetailFragment;
        }
        ChallengeDetailFragment challengeDetailFragment2 = this.d;
        if (challengeDetailFragment2 != null) {
            LifecycleObserver lifecycleObserver = challengeDetailFragment2.d;
            if ((lifecycleObserver instanceof C19X2) && (c19x2 = (C19X2) lifecycleObserver) != null && (iCommerceNationalTaskService = this.e) != null) {
                iCommerceNationalTaskService.onDispatchTouchEvent(c19x2, ev);
            }
        }
        if (ev.getAction() == 0) {
            C1IUN c1iun = C1IUN.LIZJ;
            ISearchTvSelectionService iSearchTvSelectionServiceK2 = c1iun.k();
            if (iSearchTvSelectionServiceK2 != null && iSearchTvSelectionServiceK2.enable() && (iSearchTvSelectionServiceK = c1iun.k()) != null) {
                iSearchTvSelectionServiceK.hideSelectionActionMode();
            }
            ChallengeDetail challengeDetail = (ChallengeDetail) Y3().j.getValue();
            if (challengeDetail != null && (challenge = challengeDetail.getChallenge()) != null) {
                retainWindowSchema = challenge.getRetainWindowSchema();
            }
            if (!TextUtils.isEmpty(retainWindowSchema)) {
                int rawY = (int) ev.getRawY();
                if (!Y3().w && (rawY < 0 || rawY > Y3().x)) {
                    Y3().w = true;
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ChallengeDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C1330500kcP.LIZ();
        if (C1330500kcP.LIZ == 0) {
            C1330500kcP.LIZ = SystemClock.elapsedRealtime();
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2178);
        findViewById(R.id.container).setFitsSystemWindows(false);
        init();
        C1107704Eu c1107704EuLIZJ = this.g.LIZJ(this, this, getIntent());
        if (c1107704EuLIZJ != null) {
            this.g.LIZ(this);
            ((ViewGroup) findViewById(android.R.id.content)).addView(c1107704EuLIZJ);
            ChallengeDetailViewModel challengeDetailViewModelY3 = Y3();
            MutableLiveData<Object> mutableLiveDataLIZLLL = this.g.LIZLLL();
            challengeDetailViewModelY3.getClass();
            Intrinsics.checkNotNullParameter(mutableLiveDataLIZLLL, "<set-?>");
            challengeDetailViewModelY3.k = mutableLiveDataLIZLLL;
            Y3().y = this.g.LIZIZ();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChallengeDetailActivity.class.getName(), null);
        }
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return false;
        }
        Iterator<InterfaceC714370RtQ> it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC714370RtQ next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (next.onKeyDown(i, event)) {
                return true;
            }
        }
        return super.onKeyDown(i, event);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        ISearchTvSelectionService iSearchTvSelectionServiceK = C1IUN.LIZJ.k();
        if (iSearchTvSelectionServiceK != null) {
            ChallengeDetailParam challengeDetailParam = this.a;
            if (challengeDetailParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParam");
                challengeDetailParam = null;
            }
            if (iSearchTvSelectionServiceK.interceptSearchIntentAndJump(intent, this, "challenge", challengeDetailParam.getCid(), "introduction")) {
                return;
            }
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ChallengeDetailActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && i2 == -1) {
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        ISearchTvSelectionService iSearchTvSelectionServiceK = C1IUN.LIZJ.k();
        if (iSearchTvSelectionServiceK != null) {
            ChallengeDetailParam challengeDetailParam = this.a;
            if (challengeDetailParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParam");
                challengeDetailParam = null;
            }
            if (iSearchTvSelectionServiceK.interceptSearchIntentAndJump(intent, this, "challenge", challengeDetailParam.getCid(), "introduction")) {
                return;
            }
        }
        super.startActivityForResult(intent, i, bundle);
    }
}
