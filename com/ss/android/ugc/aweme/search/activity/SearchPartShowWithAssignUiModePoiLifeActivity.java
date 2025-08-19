package com.ss.android.ugc.aweme.search.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1E8I;
import X.C458560Hrn;
import X.InterfaceC1180920gj9;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.mob.UseNewSkinSchemeMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchPartShowWithAssignUiModePoiLifeActivity extends SearchPartShowResultActivity implements C1E8I {
    public final Lazy V = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS884S0100000_53(this, 56));

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.act.SearchPartShowWithAssignUiModePoiLifeActivity", "com_ss_android_ugc_aweme_search_activity_SearchPartShowWithAssignUiModePoiLifeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.act.SearchPartShowWithAssignUiModePoiLifeActivity", "com_ss_android_ugc_aweme_search_activity_SearchPartShowWithAssignUiModePoiLifeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ((InterfaceC1180920gj9) this.V.getValue()).LIZJ(newBase);
        super.attachBaseContext(((InterfaceC1180920gj9) this.V.getValue()).LIZIZ(newBase));
        ((InterfaceC1180920gj9) this.V.getValue()).LIZ(newBase);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String enterSearchFrom;
        C458560Hrn c458560Hrn;
        String name = SearchPartShowWithAssignUiModePoiLifeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        UseNewSkinSchemeMobEvent useNewSkinSchemeMobEvent = new UseNewSkinSchemeMobEvent();
        useNewSkinSchemeMobEvent.LJJI("activity_class", SearchPartShowWithAssignUiModePoiLifeActivity.class.getCanonicalName());
        useNewSkinSchemeMobEvent.LJJI("configuration_string", getResources().getConfiguration().toString());
        SearchEnterParam searchEnterParamL4 = l4();
        String string = null;
        if (searchEnterParamL4 != null) {
            enterSearchFrom = searchEnterParamL4.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        useNewSkinSchemeMobEvent.LJJIJIIJI(enterSearchFrom);
        InterfaceC1180920gj9 interfaceC1180920gj9 = (InterfaceC1180920gj9) this.V.getValue();
        if ((interfaceC1180920gj9 instanceof C458560Hrn) && (c458560Hrn = (C458560Hrn) interfaceC1180920gj9) != null) {
            string = Boolean.valueOf(c458560Hrn.d).toString();
        }
        useNewSkinSchemeMobEvent.LJJI("set_split_res_dirs_success", string);
        useNewSkinSchemeMobEvent.post();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchPartShowWithAssignUiModePoiLifeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
