package com.ss.android.ugc.aweme.search.activity;

import X.C1E8I;
import X.C458560Hrn;
import X.InterfaceC1180920gj9;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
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
public class SearchResultWithAssignUiModeActivity extends SearchResultActivity implements C1E8I {
    public final Lazy N = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS884S0100000_53(this, 57));

    public int L4() {
        return 16;
    }

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.act.SearchResultWithAssignUiModeActivity", "com_ss_android_ugc_aweme_search_activity_SearchResultWithAssignUiModeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ((InterfaceC1180920gj9) this.N.getValue()).LIZJ(newBase);
        super.attachBaseContext(((InterfaceC1180920gj9) this.N.getValue()).LIZIZ(newBase));
        ((InterfaceC1180920gj9) this.N.getValue()).LIZ(newBase);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String enterSearchFrom;
        C458560Hrn c458560Hrn;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        UseNewSkinSchemeMobEvent useNewSkinSchemeMobEvent = new UseNewSkinSchemeMobEvent();
        useNewSkinSchemeMobEvent.LJJI("activity_class", getClass().getCanonicalName());
        useNewSkinSchemeMobEvent.LJJI("configuration_string", getResources().getConfiguration().toString());
        SearchEnterParam searchEnterParamL4 = l4();
        String string = null;
        if (searchEnterParamL4 != null) {
            enterSearchFrom = searchEnterParamL4.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        useNewSkinSchemeMobEvent.LJJIJIIJI(enterSearchFrom);
        InterfaceC1180920gj9 interfaceC1180920gj9 = (InterfaceC1180920gj9) this.N.getValue();
        if ((interfaceC1180920gj9 instanceof C458560Hrn) && (c458560Hrn = (C458560Hrn) interfaceC1180920gj9) != null) {
            string = Boolean.valueOf(c458560Hrn.d).toString();
        }
        useNewSkinSchemeMobEvent.LJJI("set_split_res_dirs_success", string);
        useNewSkinSchemeMobEvent.post();
    }
}
