package com.ss.android.ugc.aweme.motivate.ui;

import X.AbstractC2269701Dlt;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2269671Dlq;
import X.C23615097a;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.motivate.manager.SearchMotivateServiceImpl;
import com.ss.android.ugc.aweme.motivate.viewmodel.SearchAdMotivateViewModel;
import com.ss.android.ugc.aweme.setting.SearchAdMotivateUrlExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class SearchAdMotivateActivity extends AmeSSActivity {
    public FrameLayout a;
    public VideoPlayerProgressbar b;
    public FrameLayout c;
    public AnnieXLynxView d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 220));

    public final SearchAdMotivateViewModel X3() {
        return (SearchAdMotivateViewModel) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws JSONException {
        super.onPause();
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", false);
            annieXLynxView.sendEvent("pageVisibilityChange", jSONObject, true);
        }
        if (this.e) {
            SearchAdMotivateViewModel searchAdMotivateViewModelX3 = X3();
            searchAdMotivateViewModelX3.getClass();
            LuckyDogSDK.stopTaskTimer(searchAdMotivateViewModelX3.c);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() throws JSONException {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", true);
            annieXLynxView.sendEvent("pageVisibilityChange", jSONObject, true);
        }
        FrameLayout frameLayout = this.c;
        if (frameLayout != null && this.e) {
            X3().Zk1(frameLayout);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.motivate.ui.SearchAdMotivateActivity", "com_ss_android_ugc_aweme_motivate_ui_SearchAdMotivateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.motivate.ui.SearchAdMotivateActivity", "com_ss_android_ugc_aweme_motivate_ui_SearchAdMotivateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ISearchMotivateService iSearchMotivateServiceLIZJ;
        String name = SearchAdMotivateActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d015f);
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.show(WindowInsets.Type.statusBars());
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 9472);
        }
        window.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), android.R.color.transparent));
        this.b = (VideoPlayerProgressbar) findViewById(R.id.progress_bar);
        this.a = (FrameLayout) findViewById(R.id.b_p_res_0x7f0a12b7);
        this.c = (FrameLayout) findViewById(R.id._3qn_res_0x7f0ac0fd);
        C23615097a.LIZ(LifecycleOwnerKt.getLifecycleScope(this), null, new SearchAdMotivateActivity$initIntentFlow$1(this, null), 3);
        SearchAdMotivateViewModel searchAdMotivateViewModelX3 = X3();
        MutableStateFlow<AbstractC2269701Dlt> mutableStateFlow = searchAdMotivateViewModelX3.a;
        String value = SearchAdMotivateUrlExperiment.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        Uri uri = Uri.parse(value);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableStateFlow.setValue(new C2269671Dlq(uri));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchMotivateService.class, false);
        if (serviceFromMap != null) {
            iSearchMotivateServiceLIZJ = (ISearchMotivateService) serviceFromMap;
        } else {
            iSearchMotivateServiceLIZJ = SearchMotivateServiceImpl.LIZJ();
        }
        iSearchMotivateServiceLIZJ.LIZ(searchAdMotivateViewModelX3.e);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchAdMotivateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
